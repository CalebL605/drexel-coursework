{-# LANGUAGE ScopedTypeVariables #-}

module LambdaSpec where

import Data.List ( sort )
import Test.Hspec
import Test.QuickCheck hiding ( within )
import Text.Printf ( printf )

import TestUtil (within)

import Eval
import Lambda
import ParseLambda
import Subst

-- 1 second, in microseconds (for within)
sec :: Int
sec = 1000000

spec :: Spec
spec = do
  describe "Problem 2: fvs" $ do
    fvsSpec
  describe "Problem 3: eval" $ do
    evalSpec
  describe "Problem 4: church and inc" $ do
    churchSpec

fvsSpec :: Spec
fvsSpec = describe "fvs" $ do
    it "x" $ unsafeParseExp "x" `hasFvs` ["x"]
    it "\\x -> x y" $ unsafeParseExp "\\x -> x y" `hasFvs` ["y"]
    it "(\\x -> x) z" $ unsafeParseExp "(\\x -> x) z" `hasFvs` ["z"]
  where
    hasFvs :: Exp -> [Var] -> Expectation
    hasFvs e vs = sort (fvs e) `shouldBe` sort vs

evalSpec :: Spec
evalSpec = describe "Call-by-value evaluation" $ do
    it "(\\x -> \\x -> x) (\\y -> y)" $ within sec $
      eval' "(\\x -> \\x -> x) (\\y -> y)" `shouldEvalTo` "\\x -> x"
    it "id omega" $ expectFailure $ within sec $
      eval' "id omega" `shouldEvalTo` "\\x -> x"

churchSpec :: Spec
churchSpec = describe "Church numerals and inc" $ do
    it "inc 0" $ within sec $
      eval' "inc 0" `shouldEvalTo` "1"
    it "church 1 inc 0" $ within sec $
      eval' "church 1 inc 0" `shouldEvalTo` "1"
    it "church 10 inc 0" $ within sec $
      eval' "church 10 inc 0" `shouldEvalTo` "10"
    it "add (church 3) (church 4) inc 0" $ within sec $
      eval' "add (church 3) (church 4) inc 0" `shouldEvalTo` "7"
    it "mult (church 3) (church 4) inc 10" $ within sec $
      eval' "mult (church 3) (church 4) inc 10" `shouldEvalTo` "22"

eval' :: String -> Either String Exp
eval' s = eval env (unsafeParseExp s)

env :: Env
env = [ ("id",    unsafeParseExp "\\x -> x")
      , ("omega", unsafeParseExp "(\\x -> x x) (\\x -> x x)")
      , ("succ",  unsafeParseExp "\\n -> \\f -> \\z -> f (n f z)")
      , ("add",   unsafeParseExp "\\m -> \\n -> \\f -> \\z -> m f (n f z)")
      , ("mult",  unsafeParseExp "\\m -> \\n -> \\f -> \\z -> m (n f) z")
      ]

shouldEvalTo :: Either String Exp -> String -> Expectation
shouldEvalTo e s = e `shouldBe` Right (unsafeParseExp s)
