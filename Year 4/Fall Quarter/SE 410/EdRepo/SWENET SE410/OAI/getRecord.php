<?php

/* getRecord($identifier, $metadataPrefix, $header, $footer) - Gets a single record referenced by $identifier 
	  in format $metadataPrefix and optionally modifys the header and footer based on $header and $footer.
    @parm $identifier: A full identifier to the record to get.  This should be in $REPOSITORY_IDENTIFIER:record format
      (for example, oai:localhost.localdomain:190).  When this is used with SWEnet, the final number is excepted to 
      be a ModuleID from the module table in the SWEnet database.
    @parm $metadataPrefix: The metadata format to return results in.  This should be "oai_dc" at this time.
    @parm $header: Should be either TRUE, FALSE, "", or a string with a tag (for example "<ListRecords>".  If FALSE, 
      no header is printed, only the record inside <record> tags.  If TRUE or "", the default header (<OAI-PMH>, 
      <responseDate>, <request>, and <GetRecord> tags) are included.  If a non-empty string, the result is the same as 
      using TRUE or "" except that the <GetRecord> tag is replaced by whatever is passed to this function via $header.
      This parameter is useful for for other functions which want to call getRecord repeatedly to get many records, but 
      don't want to print the full header every time (for exmaple, the listRecords function).
    @parm $footer: Like $header, expect prints a footer.  FALSE will print no footer, TRUE or "" with print the 
      default footer (</GetRecord> and </OAI-PMH>) and a non-empty string acts like TRUE or "" except that
      </GetRecord> is replaced by the text of the string.  */
function getRecord($identifier, $metadataPrefix, $header, $footer) {
  require("config.php");
  //require("dateFunctions.php");
  
  $len = strlen($REPOSITORY_IDENTIFIER);
  $requestedRepository = substr($identifier, 0, $len+1);
  if($requestedRepository != $REPOSITORY_IDENTIFIER.":") {
    badArgument("badArgument", "identifier=\"".str_replace(Array("\"", "\\"), "", $identifier)."\"", "The repository requested (".str_replace(Array("\"", "\\"), "", $identifier).") does not match this repository (".$REPOSITORY_IDENTIFIER.").");
  }
  $record = substr($identifier, $len+1, strlen($identifier));

  if($metadataPrefix != "oai_dc") {
    echo $OAI_TOP;
    echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
    echo "<request verb=\"GetRecord\" identifier=\"".str_replace(Array("\"", "\\"), "", $identifier)."\" metadataPrefix=\"$metadataPrefix\">".$BASE_URL."</request>\n";
    echo "<error code=\"cannotDisseminateFormat\">The metadata format requesed can not be served.  This repository only supports oai_dc metadataPrefix-es.</error>\n";
    echo "</OAI-PMH>";
    die("");
  }
  
  $dbconnection = mysql_connect($DBSERVERSERVERNAME, $DBUSERNAME, $DBPASSWORD);
  if(!$dbconnection) {
    die("Failed to connect to database.");
  }
  mysql_select_db($DB, $dbconnection);
  
  /* Get the ModuleID of the module */
  $result = mysql_query("SELECT ModuleID FROM module WHERE ModuleID=".$record.";");
  $row = mysql_fetch_array($result);
  $moduleID = $row['ModuleID'];
  
  /* Get the Title of the module */
  $result = mysql_query("SELECT modulebases.Title FROM modulebases INNER JOIN module ON module.BaseID=modulebases.BaseID WHERE module.moduleID=".$record.";");
  $row = mysql_fetch_array($result);
  $title = $row['Title'];
  
  /*Get the Description (abstract) */
  $result = mysql_query("SELECT Abstract FROM module WHERE ModuleID=".$record.";");
  $row = mysql_fetch_array($result);
  $description = $row["Abstract"];
  
  /* Get the Date */
  $result = mysql_query("SELECT Date FROM module WHERE ModuleID=".$record.";");
  $row = mysql_fetch_array($result);
  $date = $row["Date"];

  $result = mysql_query("SELECT topics.TopicText FROM topics WHERE ModuleID=".$record.";");
  $row = mysql_fetch_row($result);
  while($row != FALSE) {
    $topics[] = $row[0];
    $row = mysql_fetch_row($result);
  }
  
  mysql_close($dbconnection);
  
  if($moduleID == "") { /* No data was returned by the database.  The ID probably doesn't exist, so its an idDoesNotExist. */
    badArgument("idDoesNotExist", "identifier=\"".str_replace(Array("\"", "\\"), "", $identifier)."\"", "The record (".str_replace(Array("\"", "\\"), "", $identifier).") requested does not exist in this repository.</error>\n");
  }
  
  /* We have everything SWEnet can provide, so print it out. */
  if($header !== FALSE) {
    echo $OAI_TOP."\n";
    echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
    echo "<request verb=\"GetRecord\" identifier=\"".str_replace(Array("\"", "\\"), "", $identifier)."\" metadataPrefix=\"$metadataPrefix\">".$BASE_URL."</request>\n";
    if($header === TRUE || $header == "") {
      echo "<GetRecord>\n";
    } else {
      echo $header;
    }
  }
  echo "<record>\n";
  echo "<header>\n<identifier>".$identifier."</identifier>\n";
  echo "<datestamp>".datesToOai($date)."</datestamp>\n</header>\n";
  echo "<metadata>\n";
  echo "<oai_dc:dc xmlns:oai_dc=\"http://www.openarchives.org/OAI/2.0/oai_dc/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"http://www.openarchives.org/OAI/2.0/oai_dc/ http://www.openarchives.org/OAI/2.0/oai_dc.xsd\">\n";
  echo "<dc:title>".$title."</dc:title>\n";
  echo "<dc:description>".str_replace(Array("<", ">", "</"), "", $description)."</dc:description>\n";
  echo "<dc:date>".datesToOAI($date)."</dc:date>\n";
  foreach($topics as $topic) {
    echo "<dc:subject>".str_replace(Array("<", ">", "</"), "", $topic)."</dc:subject>\n";
  }
  echo "</oai_dc:dc>\n";
  echo "</metadata>\n";
  echo "</record>\n";
  if($footer !== FALSE) {
    if($footer === TRUE || $footer == "") {
      echo "</GetRecord>\n";
    } else {
      echo $footer;
    }
    echo "</OAI-PMH>";
  }
}
?>