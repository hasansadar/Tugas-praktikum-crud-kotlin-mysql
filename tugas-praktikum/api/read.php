<?php
require_once "config.php";

$result = $conn->query("SELECT id, judul, isi, tanggal, status FROM catatan ORDER BY tanggal DESC, id DESC");

$data = [];
while ($row = $result->fetch_assoc()) {
    $data[] = $row;
}

echo json_encode([
    "success" => true,
    "message" => "Data berhasil diambil",
    "data" => $data
]);

$conn->close();
?>
