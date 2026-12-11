{-# OPTIONS_GHC -fwarn-tabs #-}

module Subst where

import Data.List

import Lambda

-- | Free variables of an expression
fvs :: Exp -> [Var]
fvs (Var x)     = [x]
fvs (Lam x e)   = x `delete` (fvs e)
fvs (App e1 e2) = fvs e1 `union` fvs e2
fvs (Nat _)     = []
fvs Church      = []
fvs Inc         = []

-- | All variables. This is an infinite list!
allVars :: [Var]
allVars = [[c] | c <- ['a'..'z']] ++
          [cs++[c] | cs <- allVars, c <- ['a'..'z']]

-- | @subst e1 v e2@ substitutes @e1@ for @v@ in @e2@
subst :: Exp -> Var -> Exp -> Exp
subst e1 x e2@(Var y)
    | y == x     = e1
    | otherwise  = e2

subst e1 x (Lam y e2)
    | y == x                       = Lam y  e2
    | y /= x && y `notElem` fvs e1 = Lam y  (subst e1 x e2)
    | otherwise                    = Lam y' (subst e1 x e2')
  where
    y'  = head (allVars \\ insert x (fvs e1 `union` fvs e2))
    e2' = subst (Var y') y e2

subst e v (App e1 e2) =
    App (subst e v e1) (subst e v e2)

subst _ _ e@(Nat _) = e
subst _ _ Church    = Church
subst _ _ Inc       = Inc
