<?php

function badArgument($errCode, $extraParms, $message) {
  require("config.php");
  echo $OAI_TOP."\n";
  echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
  if($extraParms != "") {
    echo "<request ".$extraParms.">".$BASE_URL."</request>\n";
  }
  else {
    echo "<request>".$BASE_URL."</request>\n";
  }
  echo "<error code=\"".$errCode."\">".$message."</error>\n";
  echo "</OAI-PMH>\n";
  die("");
}

?>