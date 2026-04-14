# Giải thích Giai đoạn 1: Thiết lập nền móng (The Foundation)

Giai đoạn này tập trung vào việc chuẩn bị "vũ khí" và cấu trúc cơ bản để ứng dụng có thể chạy mượt mà và dễ mở rộng.

## 1. Cấu hình Gradle & Dependencies

### Các Plugin mới:
*   **Hilt (`dagger.hilt.android`)**: 
    *   *Nó là gì?*: Một thư viện Dependency Injection (DI).
    *   *Công dụng*: Tự động hóa việc tạo và cung cấp các đối tượng (như Database, Repository) cho các lớp như ViewModel hay Activity. Giúp code không bị phụ thuộc lằng nhằng (loose coupling).
    *   *Giải pháp tương đương*: **Koin** (Dễ học hơn nhưng không mạnh bằng Hilt trong việc kiểm tra lỗi lúc compile).
*   **KSP (`com.google.devtools.ksp`)**:
    *   *Nó là gì?*: Kotlin Symbol Processing.
    *   *Công dụng*: Giúp xử lý các annotation (ghi chú code như `@Entity`, `@Dao`) nhanh hơn nhiều so với KAPT cũ. Nó cần thiết cho Room và Hilt.
*   **Jetpack Compose & ViewBinding**:
    *   Chúng ta bật cả hai để thực hiện đúng yêu cầu **Hybrid UI**. XML sẽ dùng ViewBinding để truy cập views an toàn, còn Compose sẽ dùng engine riêng.

### Các Thư viện chính:
*   **Room**: Thư viện quản lý database local.
*   **Navigation Component**: Giúp quản lý luồng chuyển màn hình (Fragment) một cách trực quan qua file XML Graph.
*   **Coroutines & Flow**: Xử lý các tác vụ bất đồng bộ (giống như `async/await` trong JS) và dòng dữ liệu liên tục.

---

## 2. Hệ thống UI Foundation

### String Resources (`strings.xml`)
*   *Ý nghĩa*: Lưu trữ tất cả văn bản hiển thị trong app.
*   *Công dụng*: Giúp bạn dễ dàng thay đổi ngôn ngữ (Ví dụ: tạo thêm `strings_vi.xml` cho tiếng Việt) mà không cần sửa code Kotlin. Đây là quy chuẩn bắt buộc trong Android chuyên nghiệp.

### Color & Theme (Hybrid Sync)
*   **Color.kt (Compose)** & **colors.xml (XML)**: Chúng ta định nghĩa một bảng màu "Premium" với tông màu tối (Slate & Indigo) để tạo cảm giác hiện đại.
*   **Theme.kt**: Đây là nơi chúng ta định nghĩa cách UI phản ứng với chế độ Sáng/Tối (Dark/Light Mode).
*   *Lưu ý*: Vì bạn chọn làm Hybrid, việc đồng bộ màu sắc giữa XML và Compose cực kỳ quan trọng để người dùng không cảm thấy sự khác biệt khi chuyển đổi giữa các phần của app.

---

## 3. Bước tiếp theo: Hilt Application

Để Hilt có thể hoạt động, chúng ta cần tạo một lớp kế thừa `Application`.

### `MainApplication.kt`:
Đây là điểm khởi đầu thực sự của toàn bộ ứng dụng. Nếu không có lớp này và annotation `@HiltAndroidApp`, Hilt sẽ không thể khởi tạo các dependency.

---

### Các câu hỏi thường gặp:
1. **Tại sao không dùng SQL trực tiếp mà dùng Room?**
   -> Room giúp bạn tránh viết code SQL lặp đi lặp lại và đảm bảo rằng nếu bạn viết sai tên cột, app sẽ báo lỗi ngay khi bạn đang code, thay vì crash khi người dùng đang xài.
2. **ViewBinding có thay thế được Compose không?**
   -> Không, ViewBinding chỉ là cách "gọi tên" các View trong XML. Còn Compose là cách "vẽ" ra UI hoàn toàn mới.
