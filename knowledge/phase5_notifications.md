# Giải thích Giai đoạn 5: Thông báo & Hoàn thiện

Đây là bước cuối cùng để ứng dụng trở nên thông minh và hữu ích hơn bằng cách chủ động nhắc nhở người dùng.

## 1. WorkManager (Người làm việc thầm lặng)
*   *Nó là gì?*: Một thư viện giúp chạy các tác vụ nền (background tasks) ngay cả khi ứng dụng đã đóng hoặc máy khởi động lại.
*   **DeadlineWorker**: 
    *   Chúng ta đã lập lịch cho nó chạy định kỳ mỗi 1 tiếng một lần.
    *   Nó sẽ kiểm tra trong Database xem có Task nào sắp đến hạn (trong 2 tiếng tới) hoặc đã trễ hạn hay không.
*   **Lợi ích**: Giúp người dùng luôn bám sát kế hoạch mà không cần phải mở app liên tục.

---

## 2. Notification System (Hệ thống thông báo)
*   **NotificationChannel**: Từ Android 8.0+, mọi thông báo phải thuộc về một "Kênh". Chúng ta tạo kênh "Task Deadlines" để người dùng có thể tùy chỉnh âm báo hoặc tắt/mở riêng cho loại thông báo này.
*   **NotificationCompat**: Giúp tạo giao diện thông báo đẹp và tương thích với các phiên bản Android cũ hơn.

---

## 3. Hilt & WorkManager (Sự kết hợp hoàn hảo)
Việc sử dụng `@HiltWorker` cho phép chúng ta truyền (inject) `TaskRepository` trực tiếp vào Worker. Điều này cực kỳ tiện lợi vì Worker cần truy cập Database để kiểm tra thông tin task.

---

## 4. Giải pháp tương đương
*   **AlarmManager**: Nếu bạn cần thông báo chính xác từng giây (như đồng hồ báo thức). Tuy nhiên, `WorkManager` tốt hơn cho việc quét database định kỳ vì nó tối ưu pin rất tốt.
*   **Firebase Cloud Messaging (FCM)**: Nếu bạn có server và muốn gửi thông báo từ server xuống máy người dùng.

---

### Tổng kết dự án:
Chúc mừng bạn! Bạn đã xây dựng thành công một ứng dụng **Task Management** chuẩn Mobile Native với:
1.  Kiến trúc **MVVM + Clean Architecture** chuyên nghiệp.
2.  Giao diện **Hybrid XML & Jetpack Compose** hiện đại, responsive.
3.  Cơ sở dữ liệu Local mạnh mẽ với **Room**.
4.  Tính năng nhắc nhở thông minh với **WorkManager**.

Hy vọng dự án này giúp bạn có cái nhìn tổng quan và sâu sắc về thế giới Android Native!
