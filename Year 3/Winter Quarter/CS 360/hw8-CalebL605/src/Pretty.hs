{-# OPTIONS_GHC -fwarn-tabs #-}

module Pretty where

import Lambda (Exp(..))

class Pretty a where
    {-# MINIMAL pprPrec | ppr #-}

    pprPrec :: Int -> a -> ShowS
    ppr     :: a -> String
    pprList :: [a] -> ShowS

    pprPrec _ x s = ppr x ++ s
    ppr x         = pprs x ""
    pprList xs s  = pprList__ pprs xs s

pprList__ :: (a -> ShowS) ->  [a] -> ShowS
pprList__ _     []     s = "[]" ++ s
pprList__ showx (x:xs) s = '[' : showx x (showl xs)
  where
    showl []     = ']' : s
    showl (y:ys) = ',' : showx y (showl ys)

pprs :: Pretty a => a -> ShowS
pprs =  pprPrec 0

instance Pretty a => Pretty [a] where
    pprPrec _ x s = pprList x s

instance Pretty Char where
    ppr c = [c]

    pprPrec _ c s = c : s

    pprList x s = x ++ s

instance Pretty Exp where
    pprPrec p (Var v)    =  pprPrec p v

    pprPrec p (Lam v e)  =  showParen (p > 0) $
                            showString "\\" .
                            pprs v .
                            showString " -> " .
                            pprs e

    pprPrec p (App e1 e2) = showParen (p > 1) $
                            pprPrec 1 e1 .
                            showString " " .
                            pprPrec 2 e2

    pprPrec _ (Nat n)     = shows n
    pprPrec _ Church      = showString "church"
    pprPrec _ Inc         = showString "inc"
