# Luồng hoạt động & Giao diện cơ bản (Standardized Flow)

Dựa trên yêu cầu, chúng ta đã chuẩn hóa luồng hoạt động của ứng dụng từ lúc mở app cho đến khi quản lý task chi tiết.

## 1. Luồng Người dùng (User Journey)
1.  **Màn hình Intro (SplashScreen)**: Người dùng bắt đầu tại đây để hiểu giá trị ứng dụng -> Chuyển đến Home.
2.  **Màn hình Home (Dashboard)**: Xem tổng quan tiến độ (Progress Chart) và các task gần đây.
3.  **Điều hướng Bottom Navigation**:
    *   **Calendar**: Xem lịch trình theo dòng thời gian (Timeline).
    *   **Task List**: Danh sách tất cả task với bộ lọc trạng thái (TODO, DONE...).
    *   **Profile**: Quản lý thông tin cá nhân và xem thống kê nhanh.
4.  **Chi tiết & Tạo mới**:
    *   Nhấn vào Task ở Home/TaskList -> Mở **Task Detail**.
    *   Nhấn FAB (+) -> Mở **Add Task BottomSheet**.

---

## 2. Các thành phần UI đã chuẩn hóa

### A. Intro Screen (Jetpack Compose)
*   Sử dụng **Brush Gradient** để tạo hiệu ứng nền hiện đại.
*   Tập trung vào Call-to-Action (Button Get Started).

### B. Task List với Filter Chips
*   Sử dụng **LazyRow** cho các chip lọc (All, Todo, Done...).
*   Sử dụng **LazyColumn** cho danh sách Task, giúp tối ưu hiệu năng khi có hàng trăm task.

### C. Calendar Timeline
*   **Day Picker**: Một hàng ngang chứa các ngày trong tuần, người dùng có thể chọn ngày.
*   **Timeline View**: Hiển thị các mốc thời gian và task tương ứng bằng các đường kẻ (Dash/Line).

### D. Task Detail
*   Phân chia thông tin rõ ràng giữa mô tả (Description) và ghi chú (Notes).
*   Giao diện thiết kế theo dạng thẻ (Card-based) để tạo cảm giác sạch sẽ.

---

## 3. Kiến trúc Resource
*   **Navigation Graph**: Tất cả các Fragment được quản lý tập trung trong `nav_graph.xml`.
*   **Theme Integration**: Mọi màn hình Compose đều bọc trong `TaskManagementTheme` để đảm bảo đồng bộ màu sắc với XML.
*   **Hilt Support**: Các Fragment quan trọng (`Home`, `TaskList`) đều được đánh dấu `@AndroidEntryPoint` để sẵn sàng nhận dữ liệu từ ViewModel.

---

### Bước tiếp theo:
Bây giờ chúng ta đã có bộ khung giao diện hoàn chỉnh. Tiếp theo sẽ là kết nối dữ liệu thực từ Room Database vào các màn hình Calendar và Task Detail để app hoạt động thực tế 100%.
