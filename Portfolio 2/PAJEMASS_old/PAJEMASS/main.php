<!DOCTYPE html>
<?php
	session_start();

	if (!isset($_SESSION['auth'])) {
		header( 'Location: http://localhost/index.html');
	}
	echo '<script>
		function getSchedule() {
			var xmlhttp = new XMLHttpRequest();
			xmlhttp.onreadystatechange = function() {
				//4 = finished, 200 = found. 404 !!!! 404!!!!!!!!!
				if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
					return xmlhttp.responseText;
				}
			}
			xmlhttp.open("POST", "./GetSchedule.php", true);
			xmlhttp.send();
		}

		function getShift(month, day) {
			var xmlhttp = new XMLHttpRequest();
			xmlhttp.onreadystatechange = function() {
				//4 = finished, 200 = found. 404 !!!! 404!!!!!!!!!
				if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
					return xmlhttp.responseText;
				}
			}
			xmlhttp.open("POST", "./GetShift.php?month=" + month + "&day=" + day, true);
			xmlhttp.send();
		}
	';

	if ($_SESSION['type'] === "MANAGER") {
		echo '
			function scheduleEmployees() {
				var xmlhttp = new XMLHttpRequest();
				xmlhttp.onreadystatechange = function() {
					//4 = finished, 200 = found. 404 !!!! 404!!!!!!!!!
					if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
						console.log(xmlhttp.responseText);
					}
				}
				xmlhttp.open("POST", "./ScheduleEmployees.php", true);
				xmlhttp.send();
			}
			';
		}
		echo '</script>';
?>
<html>
	<head>
		<meta charset="utf-8">
		<title>Main</title>
		<meta charset="utf-8" />
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<link rel="stylesheet" href="./calendarview-1.2/stylesheets/calendarview.css">
		<link rel="stylesheet" type="text/css" href="css/style.css" />
		<script src="./calendarview-1.2/javascripts/prototype.js"></script>
	    <script src="./calendarview-1.2/javascripts/calendarview.js"></script>
		<script>
	      function setupCalendar() {
	        // Embedded Calendar
	        Calendar.setup(
	          {
	            parentElement: 'embeddedCalendar'
	          }
	        )
	      }
	    </script>
		<script>
		function clickButton(button) {
			var xmlhttp = new XMLHttpRequest();
			switch (button) {
				case "logout":
					xmlhttp.onreadystatechange = function() {
						//4 = finished, 200 = found. 404! 404 NF!!!!
	            		if (xmlhttp.readyState == 4 && xmlhttp.status == 200) {
							window.location = "http://localhost/index.html";
	            		}
	        		};
					xmlhttp.open("POST", "./logout.php", true);
		        	xmlhttp.send();
				break;
				case "my_schedule":
					document.getElementById("content_area").innerHTML = "<div id='embeddedCalendar'></div>"
					setupCalendar();
				break;
				case "schedule_appt":
					console.log("Pressed Schedule Appt");
				break;
				case "request_time":
					console.log("Pressed Request time");
				break;
				case "add_employee":
					console.log("Pressed add employee");
				break;
				case "edit_employee":
					console.log("Pressed edit employee");
				break;
				case "view_clocked_in":
					console.log("Pressed view clocked in");
				break;
				case "view_points":
					console.log("Pressed View Points");
				break;
				case "view_employee_schedule":
					console.log("Pressed employee schedule");
				break;
			}
		}
		</script>
	</head>

	<body>

		<div class="container">
  			<div class="header"><?php echo '
				<input class="content" id="logout" type="button" value="Logout" onclick="clickButton(\'logout\');" />
				<input class="content" id="my_schedule" type="button" value="My Schedule" onclick="clickButton(\'my_schedule\');" />
				<input class="content" id="schedule_appt" type="button" value="Schedule Appt." onclick="clickButton(\'schedule_appt\');" />
				<input class="content" id="request_time" type="button" value="Request Time Off" onclick="clickButton(\'request_time\');" />'; if ($_SESSION['type'] == "MANAGER") { echo '
				<input class="content" id="add_employee" type="button" value="Add Employee" onclick="clickButton(\'add_employee\');" />
				<input class="content" id="edit_employee" type="button" value="Edit Employee" onclick="clickButton(\'edit_employee\');" />
				<input class="content" id="view_clocked_in" type="button" value="View Clocked In" onclick="clickButton(\'view_clocked_in\');" />
				<input class="content" id="view_points" type="button" value="View Points" onclick="clickButton(\'view_points\');" />
				<input class="content" id="view_employee_schedule" type="button" value="View Employee Schedule" onclick="clickButton(\'view_employee_schedule\');" />
				'; } ?>
  			</div>
			<hr>
  			<div id="content_area" class="content">

    		</div>
			<hr>
  			<div class="footer">
				Copyright© 2015-2016 Group 30, Inc.
    		</div>
</div>
</body>
</html>
