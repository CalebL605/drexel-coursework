{-# OPTIONS_GHC -fwarn-tabs #-}

module ParseLambda where

import Control.Monad (void)
import Data.List (foldl1')

import Lambda ( Exp(..), Cmd(..), Var )
import Parsing

separators :: Parser ()
separators = void $ many space

parseVar :: Parser Var
parseVar = do
    v   <- lower
    vs  <- many alphanum
    return (v:vs)

parseVarExp :: Parser Exp
parseVarExp = do
    v <- parseVar
    return $ Var v

parseLamExp :: Parser Exp
parseLamExp = do
    _ <- symbol "\\"
    v <- parseVar
    _ <- symbol "->"
    e <- parseExp
    return $ Lam v e

parseNatExp :: Parser Exp
parseNatExp = do n <- nat
                 return (Nat n)

parseChurchExp :: Parser Exp
parseChurchExp = do _ <- symbol "church"
                    return Church

parseIncExp :: Parser Exp
parseIncExp = do _ <- symbol "inc"
                 return Inc

surroundedBy :: Parser a
             -> Parser b
             -> Parser c
             -> Parser c
surroundedBy open close parser = do
    _ <- open
    x <- parser
    _ <- close
    return x

parens :: Parser a -> Parser a
parens p = do _ <- symbol "("
              x <- p
              _ <- symbol ")"
              return x

parseSimpleExp :: Parser Exp
parseSimpleExp = parseChurchExp <|>
                 parseIncExp <|>
                 parseVarExp <|>
                 parseLamExp <|>
                 parseNatExp <|>
                 parens parseExp

-- | Parse a lambda expression
parseExp :: Parser Exp
parseExp = do
    es <- some (token parseSimpleExp)
    return $ foldl1' App es

parseLet :: Parser Cmd
parseLet = do _ <- symbol "let"
              v <- parseVar
              _ <- symbol "="
              e <- parseExp
              return (Let v e)

-- | Parse a top-level command
parseCmd :: Parser Cmd
parseCmd = parseLet <|> do e <- parseExp
                           return (Eval e)

-- | Parse a lambda expression throwing an error if the parse is unsuccessful.
unsafeParseExp :: String -> Exp
unsafeParseExp s = case parse parseExp s of
                     [(e, "")] -> e
                     _         -> error "Parse error"
