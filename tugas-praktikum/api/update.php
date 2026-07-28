<?php
require_once "config.php";

$id = isset($_POST['id']) ? intval($_POST['id']) : 0;
$judul = isset($_POST['judul']) ? trim($_POST['judul']) : '';
$isi = isset($_POST['isi']) ? trim($_POST['isi']) : '';
$tanggal = isset($_POST['tanggal']) ? trim($_POST['tanggal']) : '';
$status = isset($_POST['status']) ? trim($_POST['status']) : 'Belum Selesai';

if ($id <= 0 || $judul === '' || $isi === '' || $tanggal === '') {
    http_response_code(400);
    echo json_encode([
        "success" => false,
        "message" => "ID, judul, isi, dan tanggal wajib diisi"
    ]);
    exit();
}

$stmt = $conn->prepare("UPDATE catatan SET judul = ?, isi = ?, tanggal = ?, status = ? WHERE id = ?");
$stmt->bind_param("ssssi", $judul, $isi, $tanggal, $status, $id);

if ($stmt->execute()) {
    echo json_encode([
        "success" => true,
        "message" => "Data berhasil diperbarui"
    ]);
} else {
    http_response_code(500);
    echo json_encode([
        "success" => false,
        "message" => "Gagal memperbarui data: " . $stmt->error
    ]);
}

$stmt->close();
$conn->close();
?>
