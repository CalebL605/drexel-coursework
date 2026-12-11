<?php

/* This is the main file for a OAI-PMH provider for SWEnet.
   This file analyzes verbs and either handles them here or passes them off to other functions
   (in other files) which handle the verbs.  This file takes care of ensuring all required
   parameters for verbs are met before calling a verb's function.
   
   Copyright 2010 Ethan Greer.  Use at your own risk.
   This is my first work of any kind in PHP, so I apologize here and now for any mistakes or poor coding. */

require("identify.php");
require("getRecord.php");
require("badArgument.php");
require("listMetadataFormats.php");
require("listRecords.php");
require("listIdentifiers.php");
require("dateFunctions.php");

/* Start by making sure no illegal parameters were given. */
$allowedParms = Array("verb", "from", "until", "metadataPrefix", "set", "resumptionToken", "identifier");

/* This next block will check to make sure only valid parameters are passed and no parameter is used more than once. */
$query  = explode('&', $_SERVER['QUERY_STRING']);
$params = array();
foreach( $query as $param ) //Create a double array $params which has keys of each parameter and values of an array containing the value of each istance of the parameter.
{
  list($name, $value) = explode('=', $param);
  $params[urldecode($name)][] = urldecode($value);
}
foreach(array_keys($params) as $arg) {
  if(!in_array($arg, $allowedParms)) { //If the parameter isn't in $allowedParms, than its an invalid parameter.
     badArgument("badArgument", "", "Some invalid parameter was passed.");
  }
  print_r(array_keys($arg));
  if(count($params[$arg]) > 1) { //If a parameter has multiple values, it must have been given more than once.
      badArgument("badArgument", "", "The perameter ".$arg." was found more than once.");
  }
}
/* If here, than all parameters given have valid names and there are no duplicates.  Its safe to
   return to using $_GET and $_POST */


/* Now collect the verbs from either GET or POST methods */
if($_GET["verb"]) $verb=$_GET["verb"];
elseif($_POST["verb"]) $verb=$_POST["verb"];

if($verb == "GetRecord") {  //Is the verb GetRecord?
  if($_GET["identifier"] && $_GET["metadataPrefix"]) {
    $identifier=$_GET["identifier"];
    $metadataPrefix=$_GET["metadataPrefix"];
  } elseif($_POST["identifier"] && $_POST["metadataPrefix"]) {
    $identifier=$_POST["identifier"];
    $metadataPrefix=$_POST["metadataPrefix"];
  } else badArgument("badArgument", "", "Either the \"identifier\" or \"metadataPrefix\" arguments are missing.  Both are required.");
  getRecord($identifier, $metadataPrefix, TRUE, TRUE);
}
elseif($verb == "Identify") { //Is the verb Identify?
  identify();
}
elseif($verb == "ListMetadataFormats") { //Is the verb ListMetadataFormats?
  listMetadataFormats();
}
elseif($verb == "ListRecords") { //Is the verb ListRecords?
  if($_GET["resumptionToken"] || $_POST["resumptionToken"]) { /* Did they give a resumption token? */
    /* We actually don't support resumption tokens (we'll never give them).  Just cheat here any say any resumption
     * token is bad, since we never give them out. */
    badArgument("badResumptionToken", "resumptionToken=\"".$resumptionToken."\"", "Actually, this repository doesn't even support resumption tokens.");
  }
  if($_GET["metadataPrefix"]) {
    $metadataPrefix=$_GET["metadataPrefix"];
  } elseif($_POST["metadataPrefix"]) {
    $metadataPrefix=$_POST["metadataPrefix"];
  } else {
    badArgument("badArgument", "", "The metadataPrefix argument is missing.");
  }
  listRecords($metadataPrefix);
}
elseif($verb == "ListSets") { //Is the verb ListSets?
  //This is super easy to handle because we don't support sets!
  badArgument("noSetHierarchy", "verb=\"".$verb."\"", "This repository doesn't support sets.");
}
elseif($verb == "ListIdentifiers") { //Is the verb ListIdentifiers?
  if($_GET["resumptionToken"] || $_POST["resumptionToken"]) { /* Did they give a resumption token? */
    /* We actually don't support resumption tokens (we'll never give them).  Just cheat here any say any resumption
     * token is bad, since we never give them out. */
    badArgument("badResumptionToken", "resumptionToken=\"".$resumptionToken."\"", "Actually, this repository doesn't even support resumption tokens.");
  }
  if($_GET["metadataPrefix"]) {
    $metadataPrefix=$_GET["metadataPrefix"];
  } elseif($_POST["metadataPrefix"]) {
    $metadataPrefix=$_POST["metadataPrefix"];
  } else {
    badArgument("badArgument", "", "The metadataPrefix argument is missing.");
  }
  listIdentifiers($metadataPrefix);
}
elseif($verb) { /* If here, an unknown verb was given. */
  badArgument("badVerb", "", "The verb given is unrecognized and can not be processed.");
}
else { /*If here, no verb was given. */
  badArgument("badVerb", "", "No verb was given.  The request can not be processed without a valid verb.");
}

?>
