{-# OPTIONS_GHC -fwarn-tabs #-}

module Eval where

import Lambda
import Pretty
import Subst

-- | An environment is a list of bindings
type Env = [(Var, Exp)]

-- | Look up a variable in an environment.
lookupVar :: Var -> Env -> Either String Exp
lookupVar v env = case lookup v env of
                    Nothing -> Left $ "Unbound variable: " ++ v
                    Just e  -> Right e

-- | Convert an `Int` to a Church numeral
church :: Int -> Exp
church m = Lam "f" (Lam "x" (church' m))
  where
    church' :: Int -> Exp
    church' 0 = Var "x"
    church' n = App (Var "f") (church' (n-1))

-- | Check that teh argument is a `Nat` expression
checkNat :: Exp -> Either String Int
checkNat (Nat n) = Right n
checkNat e       = Left $ "Not a nat: " ++ ppr e

-- | Call-by-value evaluation
eval :: Env -> Exp -> Either String Exp
eval _   (Nat n)     = Right (Nat n)
eval _   Church      = Right Church
eval _   Inc         = Right Inc
eval env (Var x)     = lookupVar x env
eval _   (Lam x e)   = Right (Lam x e)
eval env (App e1 e2) = do v1 <- eval env e1
                          v2 <- eval env e2
                          apply env v1 v2

-- | Apply a function value to an argument value.
apply :: Env -> Exp -> Exp -> Either String Exp
apply env (Lam x e) arg     = eval env (subst arg x e)
apply _   Church    (Nat n) = Right (church n)
apply _   Inc       (Nat n) = Right (Nat (n+1))
apply _   f         arg     = Left ("Attempted to apply a non-function: " ++ ppr f ++ " to " ++ ppr arg)