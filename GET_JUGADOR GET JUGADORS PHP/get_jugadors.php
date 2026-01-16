<?php
$servername="localhost";
$username="root";
$password="";
$dbname="voleyball";

// Connexió
$conn=new mysqli($servername,$username,$password,$dbname);
if($conn->connect_error){
	http_response_code(500);
	die("Connexió fallida: ".$conn->connect_error);
}

// Charset per emojis/flags, accents, etc.
$conn->set_charset("utf8mb4");

// Capçaleres JSON
header("Content-Type: application/json; charset=utf-8");

// Consulta (tria els camps que tens a la taula de pilots)
$sql="
  SELECT *
  FROM jugadors
  ORDER BY nom ASC
";
$result=$conn->query($sql);

$jugadors=[];
if($result&&$result->num_rows>0){
  while($row=$result->fetch_assoc()){
    $jugadors[]=$row;
  }
}

// Sortida JSON (sense escapar Unicode ni slashes)
echo json_encode($jugadors,JSON_UNESCAPED_UNICODE|JSON_UNESCAPED_SLASHES);

$conn->close();
?>