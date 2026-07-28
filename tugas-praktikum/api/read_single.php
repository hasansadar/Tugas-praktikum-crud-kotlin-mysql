<?php
require_once "config.php";

$id = isset($_GET['id']) ? intval($_GET['id']) : 0;

if ($id <= 0) {
    http_response_code(400);
    echo json_encode([
        "success" => false,
        "message" => "ID tidak valid"
    ]);
    exit();
}

$stmt = $conn->prepare("SELECT id, judul, isi, tanggal, status FROM catatan WHERE id = ?");
$stmt->bind_param("i", $id);
$stmt->execute();
$result = $stmt->get_result();

if ($row = $result->fetch_assoc()) {
    echo json_encode([
        "success" => true,
        "message" => "Data ditemukan",
        "data" => $row
    ]);
} else {
    http_response_code(404);
    echo json_encode([
        "success" => false,
        "message" => "Data tidak ditemukan"
    ]);
}

$stmt->close();
$conn->close();
?>
