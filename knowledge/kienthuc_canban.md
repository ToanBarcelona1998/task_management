# Kiến Thức Căn Bản Android Native

Để phát triển ứng dụng task management này, bạn cần nắm vững các khái niệm nền tảng sau:

## 1. Thành phần ứng dụng (App Components)

*   **Activity**: Đại diện cho một màn hình duy nhất có giao diện người dùng. Đây là điểm vào cho sự tương tác của người dùng.
*   **Fragment**: Một phần của giao diện người dùng bên trong một Activity. Fragment có vòng đời (lifecycle) riêng nhưng phụ thuộc vào Activity chứa nó. Rất quan trọng khi làm màn hình responsive (Tablet/Mobile).
*   **Context**: "Bối cảnh" của ứng dụng. Nó cho phép bạn truy cập các tài nguyên (strings, images), khởi chạy Activity, hoặc lấy service của hệ thống.
    *   *Application Context*: Tồn tại suốt đời ứng dụng.
    *   *Activity Context*: Gắn liền với vòng đời của một màn hình.

## 2. Giao diện người dùng (UI Components)

*   **XML (View-based)**: Cách truyền thống. Bạn thiết kế UI bằng thẻ XML (LinearLayout, ConstraintLayout). Dùng `findViewById` hoặc `ViewBinding` để kết nối với code Kotlin.
*   **Jetpack Compose**: Cách hiện đại. UI được viết bằng hàm (function) trong Kotlin. Đây là "Declarative UI" (giống React/Flutter).
*   **Responsive**: 
    *   Dùng **ConstraintLayout** trong XML giúp UI linh hoạt trên nhiều kích cỡ màn hình.
    *   Dùng **WindowSizeClass** trong Compose để quyết định layout cho Mobile, Foldable, hay Tablet.

## 3. Quản lý bất đồng bộ (Async & Sync)

Trong Android, **CẤM** thực hiện các tác vụ nặng (Network, Database) trên UI Thread (Main Thread) vì sẽ làm app bị treo (ANR - App Not Responding).

*   **Coroutines (Kotlin)**: Giải pháp hiện đại nhất. Giúp viết code bất đồng bộ nhìn giống như đồng bộ.
    *   `launch`: Chạy một công việc mà không cần chờ kết quả.
    *   `async`: Chạy công việc và trả về kết quả qua `await()`.
    *   `withContext(Dispatchers.IO)`: Chuyển sang luồng xử lý dữ liệu (Input/Output).
*   **Flow**: Dùng để quan sát dữ liệu thay đổi theo thời gian (ví dụ: danh sách task thay đổi thì UI tự cập nhật).

## 4. Vòng đời (Lifecycle)

Hiểu vòng đời giúp bạn tránh leak bộ nhớ:
*   `onCreate()`: Khởi tạo.
*   `onStart()`, `onResume()`: Hiển thị và tương tác.
*   `onPause()`, `onStop()`: Khi màn hình bị che khuất.
*   `onDestroy()`: Giải phóng tài nguyên.

## 5. ViewBinding vs DataBinding
*   **ViewBinding**: Chỉ đơn giản là truy cập View từ XML an toàn hơn (không bị NullPointer).
*   **DataBinding**: Cho phép gán dữ liệu trực tiếp vào XML (phù hợp với MVVM đời cũ). Trong dự án này, chúng ta sẽ ưu tiên ViewBinding kết hợp Compose để tối ưu hiệu năng.

## 6. Quản lý Dependency (Version Catalog)

Trong dự án này, chúng ta sử dụng **Version Catalog** (file `.toml`) để quản lý thư viện. Đây là cách hiện đại nhất (Modern Android Development).

### Ba thành phần chính:
1.  **`libs.versions.toml`**: Nơi khai báo tập trung tên thư viện và phiên bản. Nó giống như một "Menu" của ứng dụng.
2.  **`settings.gradle.kts`**: Nơi đăng ký Version Catalog để Gradle biết sự tồn tại của file TOML.
3.  **`build.gradle.kts`**: Nơi thực sự sử dụng các thư viện từ "Menu" đó thông qua biến `libs`.

---

### Câu hỏi thường gặp về TOML:

#### Q1: Không dùng TOML có được không?
**Trả lời: ĐƯỢC.** 
*   Bạn có thể nhập trực tiếp chuỗi ký tự vào `build.gradle.kts`, ví dụ: `implementation("androidx.core:core-ktx:1.10.0")`.
*   *Nhược điểm*: Khi dự án có nhiều Module (app, data, domain), bạn sẽ phải sửa phiên bản ở rất nhiều nơi, dễ gây ra xung đột phiên bản.

#### Q2: Chỉ dùng duy nhất file TOML được không?
**Trả lời: KHÔNG.**
*   File TOML chỉ là file dữ liệu (Data). Nó không có khả năng thực thi.
*   Gradle vẫn cần các file `.gradle.kts` (Kotlin Script) để đọc dữ liệu từ TOML và thực hiện lệnh tải thư viện từ Server về máy. Do đó, TOML và Gradle Script là cặp bài trùng không thể tách rời.

#### Q3: Tại sao nên dùng TOML?
*   **Quản lý tập trung**: Chỉ cần sửa phiên bản ở 1 nơi duy nhất.
*   **Type-safe**: Android Studio sẽ gợi ý code (autocomplete) khi bạn gõ `libs.androidx...`, giúp tránh lỗi gõ sai tên thư viện.
*   **Chia sẻ dễ dàng**: Có thể chia sẻ file TOML giữa nhiều project khác nhau.
