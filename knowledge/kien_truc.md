# Kiến Trúc Ứng Dụng (Architecture Analysis)

Chào mừng bạn đến với dự án **Task Management**. Để xây dựng một ứng dụng Android hiện đại, dễ bảo trì và có khả năng mở rộng (scalable), việc chọn kiến trúc là bước quan trọng nhất.

Dưới đây là phân tích các loại kiến trúc phổ biến:

## 1. So sánh các loại Kiến trúc

| Kiến trúc | Ưu điểm | Nhược điểm | Độ phù hợp |
| :--- | :--- | :--- | :--- |
| **MVC** (Model-View-Controller) | Đơn giản, dễ tiếp cận cho người mới. | Activity/Fragment gánh quá nhiều logic. Khó viết Unit Test. | Thấp (Dễ gây ra "Massive Activity"). |
| **MVVM** (Model-View-ViewModel) | **Khuyến khích bởi Google.** Tách biệt rõ ràng UI và Logic. Hoạt động cực tốt với Jetpack Compose và LiveData/Flow. | Có thể gây phức tạp cho project siêu nhỏ. | **Rất cao (Lựa chọn ưu tiên).** |
| **Clean Architecture** | Độc lập hoàn toàn với Framework/Database. Dễ dàng Unit Test từng module. Chống lại sự thay đổi techstack (ví dụ đổi DB). | Nhiều boilerplate code (nhiều lớp như Interactors, Mapers). | **Cao (Dành cho scalable app).** |
| **DDD** (Domain Driven Design) | Tập trung vào bài toán nghiệp vụ phức tạp. | Quá mức cần thiết (overkill) cho ứng dụng quản lý task thông thường. | Trung bình. |

## 2. Lựa chọn: MVVM kết hợp Clean Architecture

Chúng ta sẽ sử dụng cấu trúc kết hợp để tận dụng sức mạnh của cả hai:

### Các lớp chính:
1.  **Data Layer**:
    *   **Room Database**: Lưu trữ local offline.
    *   **Repository Pattern**: Làm trung gian giữa database và logic. Đây là nơi bạn chuẩn bị cho việc sync server sau này.
2.  **Domain Layer (Optional but recommended)**:
    *   **UseCases**: Chứa các business logic độc lập (ví dụ: `CalculateTaskProgressUseCase`).
3.  **Presentation Layer (UI Layer)**:
    *   **ViewModel**: Giữ trạng thái của màn hình (UI State) và xử lý sự kiện từ người dùng.
    *   **Views**: Kết hợp **XML Layouts** và **Jetpack Compose**.

---

## 3. Database Local: Tại sao chọn Room?

Để lưu trữ dữ liệu local, có 3 ứng viên sáng giá:

1.  **Room (SQLite wrapper)**: 
    *   *Tính khả thi*: Cao nhất. Được Google hỗ trợ chính thức.
    *   *Ưu điểm*: Hỗ trợ kiểm tra câu lệnh SQL lúc compile, tích hợp sẵn Flow/Coroutines.
2.  **SQLDelight**:
    *   *Tính khả thi*: Cao. 
    *   *Ưu điểm*: Type-safe hoàn toàn, dùng cho cả Kotlin Multiplatform. Hơi phức tạp hơn Room ở khâu setup.
3.  **Realm (NoSQL)**: 
    *   *Tính khả thi*: Trung bình. 
    *   *Ưu điểm*: Tốc độ nhanh, không dùng SQL. Tuy nhiên, Room vẫn là tiêu chuẩn vàng của Native Android hiện nay.

**Chốt**: Sử dụng **Room Database** để đảm bảo tính ổn định và kiến thức chuẩn.

---

## 4. Cách tiếp cận Hybrid (XML + Compose)

Đây là yêu cầu thú vị nhất của bạn. Chúng ta sẽ tiếp cận như sau:
*   **Navigation**: Sử dụng `Navigation Component` với **Fragments** (XML) để quản lý luồng chuyển màn hình.
*   **UI Screen**: 
    *   Các màn hình đơn giản hoặc dashboard tổng thể dùng **XML**.
    *   Các component phức tạp, danh sách task (LazyColumn) hoặc các widget animation dùng **Jetpack Compose** nhúng vào bên trong XML qua `ComposeView`.
    *   Ngược lại, dùng `AndroidView` bên trong Compose nếu cần nhúng các View cổ điển.
