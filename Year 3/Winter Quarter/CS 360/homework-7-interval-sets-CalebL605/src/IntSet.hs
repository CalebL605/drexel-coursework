{-# OPTIONS_GHC -fwarn-tabs #-}

module IntSet (
    IntSet(..),

    empty,
    member,
    insert,
    merge,
    delete,

    fromList,
    toList
  ) where

import Data.List (foldl', nub, sort)

newtype IntSet = IntSet [(Int, Int)]
  deriving (Eq, Ord, Show)

-- | Create an empty set
empty :: IntSet
empty = IntSet []

-- | Check if an integer is in the set
member :: Int -> IntSet -> Bool
member _ (IntSet [])            = False
member x (IntSet ((lo, hi):xs)) | x < lo    = False
                                | x > hi    = member x (IntSet xs)
                                | otherwise = True

-- | Insert an element into the set
insert :: Int -> IntSet -> IntSet
insert x (IntSet xs) = merge (IntSet [(x,x)]) (IntSet xs)

-- | Union two sets
merge :: IntSet -> IntSet -> IntSet
merge (IntSet xs) (IntSet ys) = IntSet (combineIntervals (mergeHelper xs ys))
  where
    -- | Merge two lists of intervals disregarding overlaps
    mergeHelper :: [(Int, Int)] -> [(Int, Int)] -> [(Int, Int)]
    mergeHelper xs1 []  = xs1
    mergeHelper []  xs2 = xs2
    mergeHelper xs1@((lo1, hi1):rest1) xs2@((lo2, hi2):rest2) 
      | lo1 < lo2 = (lo1, hi1) : mergeHelper rest1 xs2
      | otherwise = (lo2, hi2) : mergeHelper xs1   rest2

    -- | Combine overlapping intervals
    combineIntervals :: [(Int, Int)] -> [(Int, Int)]
    combineIntervals []      = []
    combineIntervals (x:xs1) = reverse (foldl combineHelper [x] xs1)

    -- | Helper function to combine two intervals if they overlap
    combineHelper :: [(Int, Int)] -> (Int, Int) -> [(Int, Int)]
    combineHelper [] _ = error "combineHelper: the impossible happened"
    combineHelper acc@((lo1, hi1):rest) (lo2, hi2) 
      | lo2 <= hi1 + 1 = (lo1, max hi1 hi2) : rest
      | otherwise      = (lo2, hi2)         : acc

-- | Delete an element from the set
delete :: Int -> IntSet -> IntSet
delete _ (IntSet []) = empty
delete x (IntSet ((lo, hi):xs))
  | x < lo    = IntSet ((lo, hi):xs)
  | x > hi    = merge (IntSet [(lo, hi)]) (delete x (IntSet xs))
  | lo == hi  = IntSet xs
  | x == lo   = IntSet ((lo+1, hi): xs)
  | x == hi   = IntSet ((lo, hi-1): xs)
  | otherwise = merge (IntSet [(lo, x-1), (x+1, hi)]) (IntSet xs)

-- | Convert a list of @Int@s to an @IntSet@
fromList :: [Int] -> IntSet
fromList is = foldl' (flip insert) empty is

-- | Convert an @IntSet@ to a list of @Int@s
toList :: IntSet -> [Int]
toList (IntSet xs) = nub $ sort $ concat [[lo..hi] | (lo,hi) <- xs]
