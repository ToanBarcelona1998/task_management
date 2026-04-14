# Luồng Hoạt Động Của Ứng Dụng (App Flow)

Dưới đây là mô tả chi tiết cách ứng dụng Task Management vận hành:

## 1. Bản đồ màn hình (Navigation Map)

1.  **Intro Screen (Splash/Onboarding)**:
    *   Giới thiệu ứng dụng.
    *   Kiểm tra dữ liệu ban đầu hoặc cấu hình người dùng.
    *   Chuyển sang Home Screen.
2.  **Home Screen (Bottom Navigation)**:
    *   **Dashboard (Home)**: Tổng quan các task đang làm, task hôm nay, progress chung.
    *   **Calendar**: Xem task theo ngày tháng.
    *   **Task List**: Danh sách tất cả task, filter theo Task Group.
    *   **Profile**: Thông tin cá nhân, cài đặt thông báo, báo cáo tổng quát.
3.  **Task Detail**:
    *   Xem chi tiết 1 task: description, ngày bắt đầu/kết thúc, ghi chú.
    *   Nơi người dùng cập nhật % hoàn thành hoặc thêm Note hàng ngày.
4.  **Create/Edit Task (Modal/Screen)**:
    *   Form nhập liệu: Tên, Group, Deadline, Ghi chú ban đầu.
5.  **Create/Edit Task Group**:
    *   Quản lý các danh mục công việc (ví dụ: Work, Personal, Gym).

## 2. Luồng dữ liệu (Data Flow)

Ứng dụng tuân theo nguyên lý **Unidirectional Data Flow (UDF)**:

1.  **User Action**: Người dùng nhấn "Hoàn thành Task".
2.  **ViewModel**: Nhận sự kiện, gọi Component `UpdateTaskUseCase`.
3.  **Repository**: Cập nhật dữ liệu vào **Room Database**.
4.  **Database**: Lưu trữ thành công và phát ra (emit) một danh sách mới qua **Flow**.
5.  **ViewModel**: Quan sát Flow, cập nhật `UI State`.
6.  **UI (XML/Compose)**: Tự động render lại giao diện theo trạng thái mới.

## 3. Hệ thống Thông báo (Notification System)

*   **WorkManager**: Sử dụng để lập lịch kiểm tra các task sắp đến hạn (ví dụ: trước 1 tiếng).
*   **AlarmManager**: Để kích hoạt thông báo chính xác vào giờ deadline nếu task chưa "Done".
*   **BroadcastReceiver**: Nhận sự kiện từ hệ thống (ví dụ: khi boot lại máy) để đặt lại lịch báo thức.

## 4. Xử lý Trễ Hạn (Overdue Logic)

Mỗi khi người dùng mở app hoặc thông qua một tác vụ chạy ngầm định kỳ:
1.  Quét database tìm các task có `end_date < current_date` và `status != Done`.
2.  Cập nhật status sang `Not Completed` hoặc gắn tag `Late`.
3.  Gửi thông báo nhắc nhở người dùng "Bạn có một task đã trễ!".

## 5. Báo cáo (Reporting)

*   Sử dụng dữ liệu từ Room kết hợp với logic tính toán để xuất ra báo cáo Daily, Weekly thông qua biểu đồ (có thể dùng Canvas trong Compose để vẽ chart).
