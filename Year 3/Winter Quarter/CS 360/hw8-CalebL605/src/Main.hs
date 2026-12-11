{-# OPTIONS_GHC -fwarn-tabs #-}

module Main where

import System.IO ( hFlush, isEOF, hPutStrLn, stderr, stdout )

import Eval ( Env, eval )
import Lambda ( Cmd(..), Exp, Var )
import ParseLambda ( parseCmd, unsafeParseExp )
import Parsing ( parse )
import Pretty ( Pretty(ppr) )

-- | Print a prompt and get a line of input. Return the input or `Nothing` if
-- stdin has been closed.
getInputLine :: String -> IO (Maybe String)
getInputLine prompt = do putStr prompt
                         hFlush stdout
                         eof <- isEOF
                         if eof
                           then return Nothing
                           else do l <- getLine
                                   return (Just l)

main :: IO ()
main = loop env
  where
    env :: Env
    env = [ ("id",    unsafeParseExp "\\x -> x")
          , ("omega", unsafeParseExp "(\\x -> x x) (\\x -> x x)")
          , ("succ",  unsafeParseExp "\\n -> \\f -> \\z -> f (n f z)")
          , ("add",   unsafeParseExp "\\m -> \\n -> \\f -> \\z -> m f (n f z)")
          , ("mult",  unsafeParseExp "\\m -> \\n -> \\f -> \\z -> m (n f) z")
          ]

loop :: Env -> IO ()
loop env = do maybe_l <- getInputLine "> "
              case maybe_l of
                Nothing -> return ()
                Just l  -> process l
  where
    process :: String -> IO ()
    process cmd = case words cmd of
                    [":quit"] -> return ()
                    [":env"]  -> do mapM_ printBinding env
                                    loop env
                    _          -> evalCommand cmd

    printBinding :: (Var, Exp) -> IO ()
    printBinding (v, e) = putStrLn $ v ++ " = " ++ ppr e

    evalCommand :: String -> IO ()
    evalCommand s =
      case parse parseCmd s of
        [(Let v e, "")] -> do putStrLn (ppr e)
                              loop ((v, e) : env)
        [(Eval e, "")]  -> do case eval env e of
                                Left err  -> hPutStrLn stderr err
                                Right val -> putStrLn (ppr val)
                              loop env
        _               -> do putStrLn "Parse error"
                              loop env
