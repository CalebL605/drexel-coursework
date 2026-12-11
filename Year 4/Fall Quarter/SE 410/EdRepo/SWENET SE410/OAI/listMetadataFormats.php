<?php

/* Lists metadata formats available.  Since this only supports oai_dc, this will be the only format returned. */
function listMetadataFormats() {
  require("config.php");
  
  if($_GET["identifier"]) {
    $identifier = $_GET["identifier"];
  } elseif($_POST["identifier"]) {
    $identifier = $_POST["identifier"];
  }
  
  if($identifier) {
    $len = strlen($REPOSITORY_IDENTIFIER);
    $requestedRepository = substr($identifier, 0, $len+1);
    if($requestedRepository != $REPOSITORY_IDENTIFIER.":") {
      badArgument("badArgument", "identifier=\"".$identifier."\"", "The repository requested repository (".$requestedRepository.") does not match this repository (".$REPOSITORY_IDENTIFIER.").");
    }
    $record = substr($identifier, $len+1, strlen($identifier));
  
    $dbconnection = mysql_connect($DBSERVERSERVERNAME, $DBUSERNAME, $DBPASSWORD);
    if(!$dbconnection) {
      die("Failed to connect to database.");
    }
    mysql_select_db($DB, $dbconnection);
    
    /* Get the Title of the module.  The point is just to prove the module exists. */
    $result = mysql_query("SELECT modulebases.Title FROM modulebases INNER JOIN module ON module.BaseID = modulebases.BaseID WHERE module.moduleID = ".$record.";");
    $row = mysql_fetch_array($result);
    $title = $row['Title'];
    
    mysql_close($dbconnection);
    
    if($title == "") { /* No data was returned by the database.  The ID probably doesn't exist, so its an idDoesNotExist. */
      badArgument("idDoesNotExist", "identifier=\"".$identifier."\"", "The record (".$record.") requested does not exist in this repository.</error>\n");
    }
    
    /*If we got to here, we know they requested a vaild record.  We only support oai_dc, though.*/
    listOaiDC($identifier);
  } /* End of if($identifier) */
  else { /* Run is no identifier is given. */
    listOaiDC("");
  }
}
  
function listOaiDC($identifier) {
  require("config.php");
  echo $OAI_TOP."\n";
  echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
  if($identifier) {
    echo "<request verb=\"ListMetadataFormats\" identifier=\"".$identifier."\">".$BASE_URL."</request>\n"; /* Its safe to hardcore "listMetadataFormats" because this function
													  * wouldn't be called unless this was the verb. */
  }
  else {
    echo "<request verb=\"ListMetadataFormats\">".$BASE_URL."</request>\n"; /* Its safe to hardcode "listMetadataFormats becuase this function
									     * wouldn't be called if this wasn't the verb. */
  }
  echo "<ListMetadataFormats>\n";
  echo " <metadataFormat>\n";
  echo "  <metadataPrefix>oai_dc</metadataPrefix>\n";
  echo "  <schema>http://www.openarchives.org/OAI/2.0/oai_dc.xsd</schema>\n";
  echo "  <metadataNamespace>http://www.openarchives.org/OAI/2.0/oai_dc/</metadataNamespace>\n";
  echo " </metadataFormat>\n";
  echo "</ListMetadataFormats>\n";
  echo "</OAI-PMH>\n";
}

?>