# Kế hoạch triển khai: Task Management Android App

Lộ trình này giúp bạn đi từ con số 0 đến một ứng dụng hoàn thiện, sử dụng cách tiếp cận Hybrid (XML + Compose) và kiến trúc MVVM.

## Giai đoạn 1: Thiết lập nền móng (The Foundation)
1.  **Khởi tạo Project**: Chọn "Empty Views Activity" trong Android Studio (để có sẵn XML) sau đó enable Compose.
2.  **Cấu hình Build.gradle**:
    *   Thêm dependencies: Room, Navigation Component, Coroutines, Compose Activity, Hilt (Dependency Injection).
    *   Bật `buildFeatures { viewBinding true; compose true }`.
3.  **Hệ thống màu sắc & Theme**:
    *   Định nghĩa `string.xml` để đảm bảo có multi languages
    *   Định nghĩa `Colors.kt` cho Compose.
    *   Định nghĩa `themes.xml` cho XML Views.
    *   Đảm bảo cả hai đồng bộ về mặt thẩm mỹ (Primary, Secondary, Background).

## Giai đoạn 2: Lớp Dữ liệu (Data Layer)
1.  **Định nghĩa thực thể (Entities)**:
    *   `Task`: id, name, desc, progress, dates, status, groupId.
    *   `TaskGroup`: id, name, color, icon.
    *   `Note`: id, taskId, content, date.
2.  **Xây dựng Room Database**:
    *   Tạo các DAO (Data Access Objects) với các hàm `Flow<List<Task>>` để quan sát dữ liệu real-time.
3.  **Repository Pattern**:
    *   `TaskRepository`: Làm nhiệm vụ điều phối dữ liệu (sau này có thể thêm logic sync API tại đây).

## Giai đoạn 3: UI Hybrid - Kết hợp XML & Compose
1.  **Màn hình chính (MainActivity)**:
    *   Dùng XML để chứa `BottomNavigationView` và `FragmentContainerView`.
2.  **Home Fragment (XML + Compose)**:
    *   Layout XML chứa một `ComposeView`.
    *   Sử dụng Compose để vẽ "Task Progress Dashboard" (Dùng Canvas vẽ vòng tròn % cực đẹp).
3.  **Task List Fragment (Compose)**:
    *   Sử dụng `LazyColumn` để hiển thị danh sách task.
    *   Cung cấp các Filter Chips (Todo, In Progress, Done).

## Giai đoạn 4: Logic Nghiệp vụ & Thông báo
1.  **Tạo Task mới**: Một màn hình Fragment XML với các `TextInputLayout` hoặc một `ModalBottomSheet` bằng Compose.
2.  **Hệ thống thông báo (WorkManager)**:
    *   Viết một `CheckDeadlineWorker` chạy định kỳ.
    *   Tạo `NotificationHelper` để hiển thị thông báo "Task sắp trễ hạn".
3.  **Báo cáo (Reports)**:
    *   Tính toán dữ liệu theo tuần/tháng/năm trong ViewModel.
    *   Dùng Compose vẽ biểu đồ cột (Bar Chart) hoặc biểu đồ đường (Line Chart).

## Giai đoạn 5: Tối ưu hóa & Đồng bộ (Future-proofing)
1.  **Mô phỏng Sync**: Tạo một class `SyncManager` để giả lập việc gửi dữ liệu lên server.
2.  **Responsive UI**: Kiểm tra app trên màn hình lớn (Tablet). Sử dụng `SlidingPaneLayout` hoặc Compose adaptive layouts.
3.  **Unit Test**: Viết test cho Room DAO và ViewModel logic.
