# Giải thích Giai đoạn 2: Lớp Dữ liệu (Data Layer)

Giai đoạn này là việc xây dựng "trí nhớ" cho ứng dụng. Chúng ta sử dụng Room Persistence Library - một thư viện mạnh mẽ của Google nằm trên nền SQLite.

## 1. Thành phần của Room Database

### Entities (Thực thể)
*   *Nó là gì?*: Các class Kotlin mô tả cấu trúc bảng trong database.
*   *Các bảng đã tạo*:
    *   `TaskGroupEntity`: Lưu các nhóm (Work, Personal...).
    *   `TaskEntity`: Lưu thông tin task (tên, ngày tháng, trạng thái...). Có khóa ngoại (Foreign Key) trỏ tới Group.
    *   `NoteEntity`: Lưu ghi chú chi tiết cho từng Task.
*   *Ý nghĩa*: Việc tách bảng giúp dữ liệu được tổ chức khoa học (Normalization), tránh trùng lặp và dễ dàng quản lý mối quan hệ (ví dụ: xóa một Group thì tất cả Task của Group đó cũng tự động bị xóa nhờ `onDelete = CASCADE`).

### DAO (Data Access Object)
*   *Nó là gì?*: Là interface chứa các câu lệnh SQL hoặc các annotation như `@Insert`, `@Update`.
*   *Công dụng*: Đây là nơi bạn định nghĩa cách lấy dữ liệu. Chúng ta sử dụng `Flow<List<...>>` để dữ liệu luôn "sống". Mỗi khi database thay đổi, UI sẽ tự cập nhật mà không cần truy vấn lại.

### Database
*   Lớp trung tâm gắn kết các Entity và DAO lại với nhau.

---

## 2. Repository Pattern & Clean Architecture

### Tại sao cần `TaskRepository` interface?
Chúng ta định nghĩa interface trong gói `domain` và implementation trong gói `data`.
*   *Lý do*: 
    1.  **Dự phòng cho tương lai**: Nếu sau này bạn muốn đổi từ Room sang Server (Firebase/API), bạn chỉ cần tạo một lớp Implementation mới mà không cần sửa bất kỳ dòng code nào ở lớp UI (ViewModel/View).
    2.  **Dễ Unit Test**: Bạn có thể dễ dàng tạo một bản "giả" (Mock Repository) để test logic mà không cần chạy database thật.

---

## 3. Dependency Injection với Hilt

Chúng ta đã tạo `DatabaseModule` để chỉ cho Hilt biết cách:
1.  Khởi tạo `AppDatabase` (chỉ khởi tạo 1 lần duy nhất - `@Singleton`).
2.  Cung cấp `TaskDao`.
3.  Cung cấp `TaskRepository` cho bất kỳ đâu cần đến nó.

Việc này giúp bạn không bao giờ phải viết code khởi tạo database thủ công trong Activity hay Fragment.

---

## 4. Các giải pháp tương đương
*   **SQLDelight**: Thay thế cho Room. Nó cho phép bạn viết SQL thuần túy và tự sinh code Kotlin. Rất tốt cho các dự án đa nền tảng (Kotlin Multiplatform).
*   **Realm**: Một database NoSQL. Tốc độ rất nhanh nhưng không phổ biến bằng Room trong cộng đồng Native Android.
*   **Koin**: Một giải pháp DI (Dependency Injection) nhẹ nhàng hơn Hilt, viết hoàn toàn bằng Kotlin DSL.

---

### Mẹo nhỏ cho Giai đoạn tiếp theo:
Mọi thứ đã sẵn sàng về mặt dữ liệu. Bước tiếp theo chúng ta sẽ chuyển sang phần **UI Hybrid**, nơi bạn sẽ bắt đầu thấy giao diện app hình thành!
