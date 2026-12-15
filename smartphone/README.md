# truyentep — app quét mã trên điện thoại (Android)

Quét QR / mã vạch bằng camera sau, hiện mã vừa quét và lưu vào danh sách + lịch sử.
**Không còn kết nối / gửi dữ liệu sang máy tính.** Thanh màu ở đầu màn hình luôn sáng.

## Cách hoạt động

- `CameraActivity`: màn hình duy nhất — khung quét CameraX + ML Kit, ô hiển thị mã vừa quét, danh sách mã hôm nay, nút Cài đặt.
- `ScanSettingsActivity`: giới hạn quét lặp, lọc ký tự đặc biệt, lịch sử (xuất Excel), chụp ảnh khi quét (mặc định tắt).

Build: tab **Actions** của repo → *Android-APK-…*.
