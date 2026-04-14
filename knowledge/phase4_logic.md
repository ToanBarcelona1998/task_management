# Giải thích Giai đoạn 4: Logic Nghiệp vụ & Dashboard

Giai đoạn này là lúc chúng ta thổi hồn vào ứng dụng, kết nối dữ liệu từ Database lên giao diện người dùng một cách sinh động.

## 1. ViewModel và StateFlow (The Nervous System)
*   **HomeViewModel**: Đóng vai trò là bộ não của màn hình Home.
    *   *Nó làm gì?*: Nó lắng nghe dữ liệu từ Repository, tính toán % hoàn thành tổng quát và chuẩn bị sẵn một `HomeUiState` để UI chỉ việc hiển thị.
    *   **StateFlow**: Chúng ta dùng StateFlow thay vì LiveData vì nó hiện đại hơn, thuộc về ngôn ngữ Kotlin và hoạt động cực kỳ mượt mà với Jetpack Compose thông qua hàm `collectAsState()`.

---

## 2. Dashboard với Compose Canvas
Trong `HomeFragment`, chúng ta đã viết một Dashboard "xịn xò" bằng Compose:
*   **Canvas**: Đây là công cụ mạnh mẽ để vẽ các đồ họa tùy chỉnh. Chúng ta dùng `drawArc` để vẽ biểu đồ vòng tròn % hoàn thành.
*   *Lợi thế*: Vẽ bằng code giúp giao diện cực kỳ nhẹ, sắc nét trên mọi độ phân giải màn hình và dễ dàng tạo hiệu ứng chuyển động sau này.

---

## 3. Input Responsive với BottomSheet
Để thêm Task mới, chúng ta không dùng một màn hình mới hoàn toàn mà dùng `BottomSheetDialogFragment`.
*   *Tại sao?*: 
    1.  **UX**: Người dùng không cảm thấy bị ngắt quãng luồng đang làm việc.
    2.  **Responsive**: Trên Tablet, nó sẽ hiển thị như một bảng nhỏ ở giữa, trên Mobile nó trượt từ dưới lên, rất tự nhiên.

---

## 4. Database Seeding (Khởi tạo dữ liệu)
Chúng ta đã thêm một `Callback` vào Room để tự động tạo ra 3 nhóm công việc mặc định (`Work`, `Personal`, `Study`) ngay khi app được cài đặt lần đầu.
*   *Công dụng*: Đảm bảo app không bị trống rỗng và người dùng có thể bắt đầu tạo Task ngay lập tức.

---

## 5. Luồng dữ liệu một chiều (UDF)
Bạn có thể thấy luồng hoạt động rất rõ:
1.  Người dùng nhập tên Task -> Nhấn Save.
2.  `AddTaskBottomSheet` gọi `viewModel.addTask()`.
3.  `ViewModel` bảo `Repository` lưu vào Room.
4.  Room cập nhật xong và phát ra (emit) danh sách mới.
5.  `HomeViewModel` nhận được danh sách mới -> Cập nhật `HomeUiState`.
6.  `HomeFragment` thấy State thay đổi -> Vẽ lại Dashboard trong tích tắc.

---

### Mẹo nhỏ cho Giai đoạn tiếp theo:
Bây giờ app đã có thể hoạt động cơ bản. Bước tiếp theo (Giai đoạn 5) sẽ là về **Thông báo (WorkManager)** để nhắc nhở người dùng khi task đến hạn, đảm bảo họ không bỏ lỡ công việc nào!
