<?php
require_once "config.php";

$judul = isset($_POST['judul']) ? trim($_POST['judul']) : '';
$isi = isset($_POST['isi']) ? trim($_POST['isi']) : '';
$tanggal = isset($_POST['tanggal']) ? trim($_POST['tanggal']) : '';
$status = isset($_POST['status']) ? trim($_POST['status']) : 'Belum Selesai';

if ($judul === '' || $isi === '' || $tanggal === '') {
    http_response_code(400);
    echo json_encode([
        "success" => false,
        "message" => "Judul, isi, dan tanggal wajib diisi"
    ]);
    exit();
}

$stmt = $conn->prepare("INSERT INTO catatan (judul, isi, tanggal, status) VALUES (?, ?, ?, ?)");
$stmt->bind_param("ssss", $judul, $isi, $tanggal, $status);

if ($stmt->execute()) {
    echo json_encode([
        "success" => true,
        "message" => "Data berhasil ditambahkan",
        "id" => $stmt->insert_id
    ]);
} else {
    http_response_code(500);
    echo json_encode([
        "success" => false,
        "message" => "Gagal menambahkan data: " . $stmt->error
    ]);
}

$stmt->close();
$conn->close();
?>
