# Giải thích Giai đoạn 3: UI Hybrid (XML + Compose)

Giai đoạn này hiện thực hóa yêu cầu thú vị nhất: Kết hợp giữa thiết kế giao diện truyền thống bằng XML và giao diện hiện đại bằng Jetpack Compose.

## 1. Navigation Component (XML)
*   *Nó là gì?*: Một thư viện mạnh mẽ của Google giúp quản lý việc di chuyển giữa các Fragment.
*   *Cách hoạt động*: Chúng ta định nghĩa một file `nav_graph.xml` chứa danh sách các đích đến (Destinations).
*   *Ưu điểm*: 
    *   Tự động quản lý Backstack (nhấn nút quay lại).
    *   Dễ dàng kết nối với `BottomNavigationView` chỉ bằng một dòng code: `setupWithNavController`.

---

## 2. Kỹ thuật nhúng Compose vào XML (The Hybrid Magic)

Đây là kỹ thuật quan trọng nhất trong giai đoạn này.
*   **Bước 1**: Trong file Layout XML (ví dụ `fragment_home.xml`), chúng ta thêm thẻ `<androidx.compose.ui.platform.ComposeView />`.
*   **Bước 2**: Trong code Kotlin (`HomeFragment.kt`), chúng ta gọi `binding.compose_view.setContent { ... }`.
*   **Ý nghĩa**: 
    1.  Bạn có thể giữ lại các UI truyền thống phức tạp (như Toolbar, CoordinatorLayout) nhưng vẫn vẽ được các component hiện đại, diễn hoạt mượt mà bằng Compose.
    2.  Nó cho phép chuyển đổi ứng dụng sang Compose một cách từ từ chứ không cần làm lại từ đầu tất cả.

---

## 3. ViewBinding trong Fragments
Chúng ta sử dụng `FragmentHomeBinding` để truy cập các View từ XML một cách an toàn (Type-safe).
*   *Lưu ý quan trọng*: Trong Fragment, bộ nhớ của Binding phải được giải phóng trong `onDestroyView` (gán bằng `null`) để tránh rò rỉ bộ nhớ (Memory Leak).

---

## 4. Các giải pháp tương đương
*   **Fragment-to-Fragment**: Cách cũ (dùng `FragmentManager.beginTransaction`). Khó quản lý và hay gây lỗi khi app phức tạp.
*   **Compose Navigation**: Nếu bạn muốn bỏ hoàn toàn XML và Fragment, bạn dùng Compose Navigation. Tuy nhiên, theo mục tiêu học tập "kết hợp cả hai", cách chúng ta đang làm là tối ưu nhất.
*   **AndroidView (Ngược lại)**: Nếu bạn ở trong một màn hình hoàn toàn bằng Compose nhưng muốn nhúng một View truyền thống (như MapView, WebView), bạn sẽ dùng component `AndroidView`.

---

### Mẹo nhỏ cho Giai đoạn tiếp theo:
Bây giờ chúng ta đã có khung nhà. Bước tiếp theo (Giai đoạn 4) sẽ là đưa dữ liệu từ "não" (Data Layer) lên "mặt" (UI Layer) thông qua **ViewModel** và vẽ các Dashboard bằng Compose thật chuyên nghiệp!
