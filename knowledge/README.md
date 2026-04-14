# Android Task Management App (Hybrid XML & Compose)

Dự án học tập xây dựng ứng dụng quản lý công việc trên Android, tập trung vào việc kết hợp các công nghệ hiện đại và truyền thống.

## 🚀 Mục tiêu
*   Làm chủ **Kotlin** native.
*   Thực hành giao diện **Responsive** kết hợp giữa **XML Layouts** và **Jetpack Compose**.
*   Áp dụng kiến trúc **MVVM + Clean Architecture**.
*   Quản lý dữ liệu local bền vững với **Room Database**.

## 🛠 Techstack
*   **Language**: Kotlin
*   **UI**: XML (ConstraintLayout, ViewBinding) + Jetpack Compose (Hybrid)
*   **Architecture**: MVVM + Clean Architecture
*   **Database**: Room (SQLite)
*   **Concurrency**: Kotlin Coroutines & Flow
*   **Components**: Jetpack Navigation, ViewModel, WorkManager, Hilt (Dependency Injection - đề xuất thêm).

## 📂 Cấu trúc dự án đề xuất
```text
com.example.taskmanager/
├── data/               # Room DB, Entities, Repositories
├── domain/             # UseCases, Model interfaces
├── ui/
│   ├── components/     # Các UI Component viết bằng Compose
│   ├── screens/        # Fragments (XML) hoặc Compose Screens
│   ├── viewmodels/     # ViewModel xử lý logic UI
│   └── main/           # MainActivity & Navigation logic
└── utils/              # Extensions, Helpers
```

## 📅 Kế hoạch triển khai (Roadmap)

### Giai đoạn 1: Khởi tạo và Thiết kế (Tuần 1)
- [ ] Thiết lập Gradle, dependencies (Room, Compose, Navigation).
- [ ] Tạo cấu trúc folder & base classes.
- [ ] Thiết kế `TaskEntity` và `TaskGroupEntity`.

### Giai đoạn 2: Lớp Dữ liệu (Week 1-2)
- [ ] Implement Room Database, DAO.
- [ ] Viết Repository để tương tác với DB.
- [ ] Tạo dữ liệu mẫu (Mock data).

### Giai đoạn 3: UI & Tính năng Cơ bản (Week 2-3)
- [ ] Xây dựng Home Screen (XML chứa ComposeView).
- [ ] Tạo Task List sử dụng `LazyColumn` (Compose).
- [ ] Implement tính năng thêm mới Task & Task Group.

### Giai đoạn 4: Tính năng nâng cao (Week 3-4)
- [ ] Hệ thống thông báo (WorkManager).
- [ ] Bộ lọc (Filter) và Tìm kiếm.
- [ ] Xây dựng màn hình báo cáo (Charts).

### Giai đoạn 5: Tối ưu & Đánh bóng (Week 4+)
- [ ] Fix bug, tối ưu hiệu năng.
- [ ] Làm mượt hiệu ứng chuyển cảnh (Transitions).
- [ ] Hoàn thiện document.

---

*Xem thêm chi tiết tại thư mục `/knowledge`.*
