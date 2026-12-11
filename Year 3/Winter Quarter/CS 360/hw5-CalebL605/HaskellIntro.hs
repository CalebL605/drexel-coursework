{-# OPTIONS_GHC -fwarn-tabs #-}

module HaskellIntro where

-- You can start GHCi at the UNIX prompt with the command `stack ghci`.
--
-- You can also load the file into GHCi after starting it by typing `:load
-- HaskellIntro.hs` once GHCi has started.
--
-- You can reload a file in GHCi after making changes by typing `:reload`.
--
-- Load this file into GHCi and type `isThisWorking` at the prompt. GHCi will
-- tell you whether it's working!
--

isThisWorking :: String
isThisWorking = "Yes"

--
-- Problem 1
--

lastDigit :: Integer -> Integer
lastDigit x = x `mod` 10

dropLastDigit :: Integer -> Integer
dropLastDigit x = x `div` 10

toDigits :: Integer -> [Integer]
toDigits x = 
  if x <= 0 
    then [] 
    else toDigits (dropLastDigit x) ++ [lastDigit x]

doubleEveryOther :: [Integer] -> [Integer]
doubleEveryOther xs = reverse (zipWith (*) (cycle [1,2]) (reverse xs))

sumDigits :: [Integer] -> Integer
sumDigits [] = 0
sumDigits (x:xs) = 
  if x < 10
    then x + sumDigits xs
    else sumDigits (toDigits x) + sumDigits xs

validate :: Integer -> Bool
validate x = (sumDigits (doubleEveryOther (toDigits x))) `mod` 10 == 0

--
-- Problem 2
--

data Wobbly a = Stable a | Wobbly a
  deriving (Eq, Ord, Show)

onlyStable :: [Wobbly a] -> [a]
onlyStable xs = [x | Stable x <- xs]

mapWobbly :: (a -> b) -> [Wobbly a] -> [Wobbly b]
mapWobbly _ [] = []
mapWobbly f (Stable x : xs) = Stable (f x) : mapWobbly f xs
mapWobbly f (Wobbly x : xs) = Wobbly (f x) : mapWobbly f xs

splitWobbly :: [Wobbly a] -> ([a], [a])
splitWobbly xs = (onlyStable xs, [x | Wobbly x <- xs])

--
-- Problem 3
--

pow :: (a -> a) -> Int -> a -> a
pow f x = 
  if x == 0 
    then id 
    else f . pow f (x - 1)

g :: Integer -> Integer
g 0 = 0
g x = x - pow g 2 (x - 1)

h :: Integer -> Integer
h 0 = 0
h x = x - pow h 3 (x - 1)

d :: Int -> Integer -> Integer
d _ 0 = 0
d i x = x - pow (d i) i (x - 1)
