{-# OPTIONS_GHC -fwarn-tabs #-}

module Lambda (
  Var,
  Exp(..),
  Cmd(..)
) where

-- | A variable
type Var = String

-- | A lambda expression
data Exp = Var Var
         | Lam Var Exp
         | App Exp Exp
         | Nat Int
         | Church
         | Inc
  deriving (Eq, Show)

-- | An evaluator command
data Cmd = Let Var Exp
         | Eval Exp
  deriving (Eq, Show)
