<?php
	session_start();
	require ('./JemsAPI.php');
	$connection = new JEMSConnection("localhost", 6667);
 	echo $connection->query("GET ".$_SESSION['auth']."\n");
 ?>
