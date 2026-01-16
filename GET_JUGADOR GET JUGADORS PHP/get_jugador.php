<?php
header('Content-Type: application/json; charset=utf-8');

// Validació bàsica
$id = isset($_GET['id']) ? intval($_GET['id']) : -1;
if ($id < 0) {
    echo json_encode([]);
    exit;
}

// Connexió
$mysqli = new mysqli("localhost", "root", "", "voleyball");
if ($mysqli->connect_errno) {
    echo json_encode([]);
    exit;
}
$mysqli->set_charset("utf8mb4");

$sql = "SELECT *
        FROM jugadors
        WHERE id = ?";
$stmt = $mysqli->prepare($sql);
$stmt->bind_param("i", $id);
$stmt->execute();
$res = $stmt->get_result();

if ($row = $res->fetch_assoc()) {
    $pilot = [
        "id"           => (string)$row["id"],
        "nom"          => $row["nom"],
        "nacionalitat" => $row["nacionalitat"],
        "data_naix"    => $row["data_naix"],
        "debut_year"   => $row["debut_year"],
        "current_team" => $row["current_team"],
        "ruta_foto"    => $row["ruta_foto"],
        "equips"       => []
    ];

    // SQL JOIN stints + equips
    $sql2 = "SELECT e.nom AS team,
                    CONCAT(YEAR(s.date_begin), '–', IFNULL(YEAR(s.date_end), '...')) AS years,
                    e.logo AS logo
             FROM stints s
             JOIN equips e ON s.equip_id = e.id
             WHERE s.jugador_id = ?
             ORDER BY s.date_begin ASC";
    $stmt2 = $mysqli->prepare($sql2);
    $stmt2->bind_param("i", $id);
    $stmt2->execute();
    $res2 = $stmt2->get_result();

    while ($e = $res2->fetch_assoc()) {
        $logoPath = trim($e["logo"]);

        // Normalització per assegurar que el camí comença amb /img/
        if ($logoPath && !str_starts_with($logoPath, "/img/")) {
            $logoPath = "/img/equips/" . ltrim($logoPath, "/");
        }

        $pilot["equips"][] = [
            "team"  => $e["team"],
            "years" => $e["years"],
            "logo"  => $logoPath
        ];
    }

    echo json_encode([$pilot], JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES);
} else {
    echo json_encode([]);
}

$mysqli->close();
?>
