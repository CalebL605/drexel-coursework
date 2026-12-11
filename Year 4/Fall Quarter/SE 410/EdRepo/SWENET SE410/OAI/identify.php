<?php
function identify() {
	include("config.php");
	echo $OAI_TOP;
	echo "<responseDate>".strftime("%Y-%m-%dT%H:%M:%SZ", time())."</responseDate>\n";
	echo "<request verb=\"Identify\">".$BASE_URL."</request>\n";
	echo "<Identify>\n";
	echo "<repositoryName>".$REPOSITORY_NAME."</repositoryName>\n";
	echo "<baseURL>".$BASE_URL."</baseURL>\n";
	echo "<protocolVersion>2.0</protocolVersion>\n";
	foreach($ADMIN_EMAILS as $emailAddress) {
		echo "<adminEmail>".$emailAddress."</adminEmail>\n";
	}
	echo "<earliestDatestamp>".$EARLIEST_DATESTAMP."</earliestDatestamp>\n";
	echo "<deletedRecord>".$DELETED_RECORDS_SYSTEM."</deletedRecord>\n";
	echo "<granularity>".$GRANULARITY."</granularity>\n";
	//If compression support is added to this provider, add an Identify record for it here
	
	echo "</Identify>\n";
	echo "</OAI-PMH>";
}
?>
