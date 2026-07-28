<?php
require_once "config.php";

$id = isset($_POST['id']) ? intval($_POST['id']) : 0;

if ($id <= 0) {
    http_response_code(400);
    echo json_encode([
        "success" => false,
        "message" => "ID tidak valid"
    ]);
    exit();
}

$stmt = $conn->prepare("DELETE FROM catatan WHERE id = ?");
$stmt->bind_param("i", $id);

if ($stmt->execute()) {
    echo json_encode([
        "success" => true,
        "message" => "Data berhasil dihapus"
    ]);
} else {
    http_response_code(500);
    echo json_encode([
        "success" => false,
        "message" => "Gagal menghapus data: " . $stmt->error
    ]);
}

$stmt->close();
$conn->close();
?>
