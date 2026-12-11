<?php

/* listIdentifiers($metadataPrefix) - Lists all the records in a database, using the metadataPrefix given.
	This function will look for "from", "until", "set", and "resumptionToken" parameters from GET
	or POST inputs.  "set" and "resumptionToken" aren't supported and will generate errors.  "from"
	and "until" will be used to limit the returned results to the time period given by "from" and "until"
	as described by the OAI-PMH documentation for the parameters.
    @parm $metadataPrefix: The metadataPrefix to return results in.  Currently only "oai_dc" is supported.*/
function listIdentifiers($metadataPrefix) {
  require("config.php");
  
  if($metadataPrefix != "oai_dc") { /* We only support oai_dc */
    badArgument("cannotDisseminateFormat", "metadataPrefix=\"".$metadataPrefix."\"", "This repository only supports the \"oai_dc\" metadataPrefix.");
  }
  if($_GET["set"] || $_POST["set"]) { /* Did they ask for a set? */
    /* We don't support sets. */
    badArgument("noSetHierarchy", "metadataPrefix=\"".$metadataPrefix."\"", "This repositry doesn't support sets.");
  }
  
  /* Make sure the dates/times in $from and $until are valid. */
  if($_GET["from"]) {
    if(validDates($_GET["from"], $_GET["until"]) == false) {
      badArgument("badArgument", "", "The from and/or until parameters are invalid.");
    }
  } elseif ($_POST["from"]) {
    if(validDates($_POST["from"], $_POST["until"]) == false) {
      badArgument("badArgument", "", "The from and/or until parameters are invalid.");
    }
  }
  
  /* The following block will ensure the times in from and until are the same granularity, if both from and until are
     given.  It works by making sure that if from ends in "Z" (indicating a time), until also ends in "Z" and vice-versa.*/
  /*if($_GET["from"] && $_GET["until"]) {
    if($_GET["from"][strlen($_GET["from"])-1] == "Z" && $_GET["until"][strlen($_GET["until"])-1] != "Z") {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "from and until must have the same granularity.");
    } elseif($_GET["until"][strlen($_GET["until"])-1] == "Z" && $_GET["from"][strlen($_GET["from"])-1] != "Z") {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "from and until must have the same granularity.");
    }
  }
  if($_POST["from"] && $_POST["until"]) {
    if($_GET["from"][strlen($_GET["from"])-1] == "Z" && $_GET["until"][strlen($_GET["until"])-1] != "Z") {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "from and until must have the same granularity.");
    } elseif($_GET["until"][strlen($_GET["until"])-1] == "Z" && $_GET["from"][strlen($_GET["from"])-1] != "Z") {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "from and until must have the same granularity.");
    }
  }*/
  
  
  if($_GET["from"]) {
    $from = datesToMySQL($_GET["from"]);
  } elseif($_POST["from"]) {
    $from = datesToMySQL($_POST["from"]);
  }
  if($_GET["until"]) {
    $until = datesToMySQL($_GET["until"]);
  } elseif($_POST["until"]) {
    $until = datesToMySQL($_POST["until"]);
  }
  
  

  if($until && !$from) { //If only $until
    $queryAdd="WHERE Date <= \"".$until."\";";
  }
  if(!$until && $from) { //If only $from
    $queryAdd="WHERE Date >= \"".$from."\";";
  }
  if($until && $from) { //If $until AND $from
    if(strtotime($from) > strtotime($until)) {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "from can not be larger than until.");
    }
    if(strtotime($until) < strtotime($from)) {
      badArgument("badArgument", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "until cann not be smaller than from.");
    }
    $queryAdd="WHERE Date >=\"".$from."\" AND DATE <= \"".$until."\";";
  }
  if(!$until && !$from) { //IF neither $until of $from given
    $queryAdd=";";
  }
  
  $moduleIDs = Array();
  $dates = Array();
  
  $dbconnection = mysql_connect($DBSERVERSERVERNAME, $DBUSERNAME, $DBPASSWORD);
  if(!$dbconnection) {
    die("Failed to connect to database.");
  }
  mysql_select_db($DB, $dbconnection);
  
  $result = mysql_query("SELECT ModuleID, Date FROM module ".$queryAdd);
  $row = mysql_fetch_row($result);
  while($row != FALSE) {
    $moduleIDs[] = $row[0];
    $dates[] = $row[1];
    $row = mysql_fetch_row($result);
  }
  
  if(count($moduleIDs)==0) { //If true, than no records mathed queryAdd
    if($from && !$until) {
      badArgument("noRecordsMatch", "from=\"".datesToOAI($from)."\"", "Sorry, but your query returned no results.");
    }
    if($until && !$from) {
      badArgument("noRecordsMatch", "until=\"".datesToOAI($until)."\"", "Sorry, but your query returned no results.");
    }
    if($until && $from) {
      badArgument("noRecordsMatch", "from=\"".datesToOAI($from)."\" until=\"".datesToOAI($until)."\"", "Sorry, but your query returned no results.");
    }
    if(!$until && !$from) {
      badArgument("noRecordsMatch", "", "Sorry, but your query returned no results.  Either the repository isn't working right or it is empty.");
    }
  }
  
  mysql_close($dbconnection);
  
  echo $OAI_TOP."\n";
  echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
  echo "<request verb=\"ListIdentifiers\" metadataPrefix=\"$metadataPrefix\">".$BASE_URL."</request>\n";
  echo "<ListIdentifiers>\n";
  for($i=0; $i<count($moduleIDs); $i++) { //Get all the records except first and last, doing print headers or footers
    echo "<header>\n";
    echo "<identifier>".$REPOSITORY_IDENTIFIER.":".$moduleIDs[$i]."</identifier>\n";
    echo "<datestamp>".datesToOAI($dates[$i])."</datestamp>\n";
    echo "</header>\n";
  }
  echo "</ListIdentifiers>\n";
  echo "</OAI-PMH>";  
}

?>