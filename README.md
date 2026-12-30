# 📚 YiYi Book - Website Bán Sách Trực Tuyến & Hệ Thống Quản Trị Toàn Diện

![YiYi Book Banner](https://thietkelogo.edu.vn/uploads/images/thiet-ke-do-hoa-khac/banner-sach/15.png)

---

## 📋 I. Giới Thiệu Đề Tài

Dự án **YiYi Book** là một nền tảng thương mại điện tử (E-Commerce) hiện đại, chuyên biệt cho lĩnh vực phân phối sách trực tuyến và các văn phòng phẩm đi kèm. Dự án được phát triển theo kiến trúc **Decoupled (Tách biệt hoàn toàn Frontend & Backend)** để đạt hiệu năng tối ưu, tính bảo mật cao và khả năng chịu tải tốt.

Hệ thống được thiết kế hướng tới việc tối ưu hóa trải nghiệm khách hàng (Customer Experience - CX) và tự động hóa quy trình quản trị cho doanh nghiệp thông qua các giải pháp công nghệ tiên tiến:

- **🤖 Trợ Lý AI Cá Nhân Hóa (YiYi AI):** Chatbot thông minh tích hợp Groq API (Llama 3.3 70B), được trang bị Intent Detection Engine, RAG (Retrieval-Augmented Generation) đọc toàn bộ kho hàng thực tế, và khả năng học hỏi từng khách hàng riêng biệt.
- **💰 Hệ Thống Điểm Thưởng Thông Minh (Y-Point System):** Cơ chế tích lũy điểm dựa trên giá trị đơn hàng thực tế, cho phép người dùng đổi điểm thành mã giảm giá hoặc trừ trực tiếp vào hóa đơn.
- **🏆 Chiến Lược Giữ Chân Khách Hàng (Membership Gamification):** Tự động phân hạng thành viên (Đồng, Bạc, Vàng, Kim Cương) dựa trên điểm tích lũy, mang đến đặc quyền miễn phí vận chuyển và ưu đãi riêng.
- **💳 Thanh Toán Số & Đăng Nhập Mạng Xã Hội:** Tích hợp thanh toán nhanh qua VNPAY, mã VietQR động, và đăng nhập cực nhanh qua Google/Apple (Firebase Auth).
- **🌐 Hệ Thống Đa Ngôn Ngữ (Multilingual):** Hỗ trợ song ngữ Tiếng Việt - Tiếng Anh (i18n) với cơ chế đồng bộ mượt mà.

---

## 🛠 II. Kiến Trúc & Công Nghệ Sử Dụng

Hệ thống áp dụng mô hình kiến trúc Client-Server tiêu chuẩn công nghiệp:

```
┌─────────────────────────────────┐          ┌─────────────────────────────────┐
│        FRONTEND CLIENT          │          │         BACKEND SERVICES        │
│    (ReactJS SPA - Vercel)       │          │     (Spring Boot - Render)      │
├─────────────────────────────────┤          ├─────────────────────────────────┤
│  • React 19 + Vite              │  HTTP/   │  • Java 17 + Spring Boot 3      │
│  • Tailwind CSS (v4)            │  JSON    │  • Spring Security (JWT Auth)   │
│  • Context API (Auth/Cart/Lang) ├─────────►│  • Spring Data JPA + Hibernate  │
│  • Firebase Auth (Social Login) │◄─────────┤  • Brevo API & Spring Mail     │
│  • Axios (HTTP client)          │          │  • VNPAY & QR Payment Gateways  │
│  • Groq API (AI Chatbot)        │          │  • MySQL (Clever Cloud)         │
└─────────────────────────────────┘          └─────────────────────────────────┘
                │
                ▼
┌─────────────────────────────────┐
│        AI / LLM LAYER           │
├─────────────────────────────────┤
│  • Groq Cloud (Llama 3.3 70B)  │
│  • Client-side RAG Engine       │
│  • Intent Detection System      │
│  • Per-user Memory (localStorage)│
└─────────────────────────────────┘
```

---

## 🔍 III. Phân Tích Yêu Cầu Chức Năng Chi Tiết

### 1. Phân Hệ Khách Hàng (Customer App)

- **Xác Thực Tài Khoản (Authentication):** Đăng ký bằng Email/OTP, Đăng nhập an toàn qua Social Login (Google, Apple) tích hợp Firebase, cơ chế lưu phiên JWT, tự động đính kèm Token qua Axios Interceptors.
- **Đa Ngôn Ngữ (i18n):** Chuyển đổi linh hoạt giữa Tiếng Việt và Tiếng Anh với React Context và Google Translate fallback.
- **Trang Chủ Động (Dynamic Homepage):**
  - **Hero Slider:** Trình chiếu các chương trình khuyến mãi lớn, hỗ trợ autoplay và chạm vuốt.
  - **Flash Sale Board:** Hiển thị sản phẩm giảm giá với bộ đếm ngược thời gian thực.
  - **Best Sellers Category Tab Cycling:** Tự động chuyển tab danh mục và cuộn đổi thứ hạng sách.
  - **Partner Brands Marquee:** Băng chuyền cuộn ngang vô hạn logo các nhà xuất bản.
- **Tìm Kiếm & Lọc Nâng Cao:** Tìm kiếm theo từ khóa, tác giả, tên sách; bộ lọc đa tiêu chí (danh mục, khoảng giá, sắp xếp).
- **Chi Tiết Sản Phẩm & Tương Tác Cộng Đồng:**
  - Xem album ảnh chi tiết, đánh giá kèm hình ảnh (Review Rating).
  - Bình luận phản hồi nhiều tầng (Multi-level Nested Replies), Wishlist.
- **Giỏ Hàng & Thanh Toán (Cart & Checkout):**
  - Lưu trữ giỏ hàng trong database, đồng bộ trên mọi thiết bị.
  - Áp dụng đồng thời Coupon, Coupon Freeship và Điểm Y-Point.
  - Thanh toán: VNPAY, Ví điện tử, Quét mã QR, COD.
- **Theo Dõi & Quản Lý Đơn Hàng:**
  - Theo dõi trạng thái thời gian thực qua Stepper 5 bước.
  - Yêu cầu trả hàng/hoàn tiền kèm minh chứng hình ảnh.
- **Trang Cá Nhân (User Profile & Membership):**
  - Hiển thị hạng thành viên, quản lý địa chỉ nhận hàng, lịch sử Y-Point.
  - **🆕 Tab "Huấn Luyện AI":** Người dùng tự dặn dò AI theo ý muốn riêng (giọng xưng hô, sở thích thể loại sách, v.v.).

### 2. Phân Hệ Quản Trị Viên (Admin Portal)

- **Dashboard Thống Kê Tổng Quan:** Biểu đồ dữ liệu kinh doanh, danh sách đơn hàng cần xử lý.
- **Quản Lý Sách & Kho Hàng:** Thêm, cập nhật giá, hình ảnh, số lượng tồn kho.
- **Quản Lý Danh Mục:** Cây danh mục sách và văn phòng phẩm.
- **Quản Lý Đơn Hàng:** Cập nhật trạng thái, duyệt giao hàng, hoàn tiền.
- **Quản Lý Khuyến Mãi & Voucher:** Thiết lập mã Coupon, quản lý kho Voucher.
- **Kiểm Duyệt Review & Reply:** Duyệt, xóa nội dung vi phạm.
- **Hệ Thống Thông Báo Đẩy:** Gửi Broadcast hoặc Private message.
- **Quản Lý Thành Viên & Cài Đặt:** Quản lý người dùng, banner quảng cáo.

### 3. 🤖 Hệ Thống AI Chatbot (YiYi AI Assistant)

Đây là tính năng nổi bật nhất, được xây dựng hoàn toàn trên Frontend với kiến trúc **Mini RAG (Retrieval-Augmented Generation)**:

#### Kiến Trúc RAG & Intent Engine

```
Tin nhắn của User
        │
        ▼
┌─────────────────────────────────────────────┐
│          INTENT DETECTION ENGINE            │
│  Phân tích 8 loại ý định:                   │
│  🎯 Cần gợi ý  │ 💰 So sánh giá            │
│  🎁 Mua quà    │ 🔍 Xem tổng quan           │
│  ⚡ Cần gấp    │ 👶 Sách thiếu nhi          │
│  🚀 Self-help  │ 📖 Thích tiểu thuyết       │
└─────────────────────┬───────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────┐
│           CLIENT-SIDE RAG ENGINE            │
│  1. Tải toàn bộ kho hàng (5000 sản phẩm)   │
│  2. Thống kê: tổng SP, phân bổ danh mục    │
│  3. Keyword extraction (bỏ stopwords VN)    │
│  4. Fuzzy match: title + author + category  │
│  5. Inject context vào System Prompt        │
└─────────────────────┬───────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────┐
│        GROQ API (Llama 3.3 70B)             │
│  Stream response với ngữ cảnh đầy đủ        │
└─────────────────────────────────────────────┘
```

#### Tính Năng Nổi Bật

| Tính năng               | Mô tả                                                         |
| ----------------------- | ------------------------------------------------------------- |
| **Bộ nhớ bất tử**       | Lịch sử chat lưu localStorage, không mất khi F5               |
| **Nhớ theo tài khoản**  | Mỗi user có lịch sử riêng biệt (`yiyi_chat_history_{userId}`) |
| **AI cá nhân hóa**      | Người dùng tự "dặn dò" AI qua tab Huấn luyện AI trong Profile |
| **Nhận biết thời gian** | Bot biết giờ, ngày, múi giờ Việt Nam                          |
| **Đọc toàn kho hàng**   | Biết tổng số SP, phân bổ danh mục, tồn kho chi tiết           |
| **Intent Detection**    | Tự động nhận diện 8 loại ý định mua hàng                      |
| **Chủ động gợi ý**      | Luôn đề xuất sản phẩm liên quan không cần chờ hỏi             |
| **Mở rộng fullscreen**  | Nút ⤢ phóng to cửa sổ chat toàn màn hình                      |
| **Streaming response**  | Chữ hiện ra từng từ như đang gõ, không chờ toàn bộ            |

---

## 📊 IV. Cấu Trúc Hệ Thống & Cơ Sở Dữ Liệu (System & Database Architecture)

### 1. Usecase Diagram (Sơ đồ Use Case)

Mô tả các hành động chính mà các nhóm người dùng (Khách Hàng và Quản Trị Viên) có thể thực hiện trên hệ thống.

```mermaid
flowchart LR
    subgraph Users
        C[👤 Khách Hàng]
        A[🛡️ Quản Trị Viên]
    end

    subgraph "Tính năng Khách Hàng (Customer Usecases)"
        C --> UC1(Đăng ký / Đăng nhập / Social Auth)
        C --> UC2(Tìm kiếm, Lọc & Xem Sách)
        C --> UC3(Quản lý Giỏ Hàng & Thanh toán)
        C --> UC4(Theo dõi Đơn Hàng & Lịch sử)
        C --> UC5(Chat với AI Assistant - YiYi)
        C --> UC6(Đánh giá & Bình luận Sách)
        C --> UC7(Tích lũy & Đổi điểm Y-Point)
    end

    subgraph "Tính năng Quản Trị Viên (Admin Usecases)"
        A --> UA1(Xem Dashboard Thống Kê)
        A --> UA2(Quản lý Kho Sách & Danh Mục)
        A --> UA3(Quản lý & Duyệt Đơn Hàng)
        A --> UA4(Quản lý Người Dùng & Hạng)
        A --> UA5(Quản lý Khuyến Mãi / Coupon)
        A --> UA6(Cài đặt Banners & Web Settings)
        A --> UA7(Kiểm duyệt Đánh Giá)
    end
```

### 2. Mô Hình Cơ Sở Dữ Liệu Quan Hệ (Entity-Relationship Diagram - ERD)

Hệ thống sử dụng cơ sở dữ liệu quan hệ (RDBMS) được thiết kế chuẩn hóa để đảm bảo tính toàn vẹn dữ liệu.

```mermaid
erDiagram
    USERS {
        Long id PK
        String email
        String password
        String fullName
        String role
        Integer yPoints
        String membershipRank
    }
    BOOKS {
        Long id PK
        String title
        String author
        Double price
        Integer stock
        Long category_id FK
    }
    CATEGORIES {
        Long id PK
        String name
        String slug
    }
    ORDERS {
        Long id PK
        Long user_id FK
        String status
        Double total_amount
        String payment_method
        DateTime created_at
    }
    ORDER_ITEMS {
        Long id PK
        Long order_id FK
        Long book_id FK
        Integer quantity
        Double price
    }
    REVIEWS {
        Long id PK
        Long user_id FK
        Long book_id FK
        Integer rating
        String content
    }
    BANNERS {
        Long id PK
        String image_url
        String position
    }
    COUPONS {
        Long id PK
        String code
        Double discount_value
    }
    CART {
        Long id PK
        Long user_id FK
    }
    CART_ITEMS {
        Long id PK
        Long cart_id FK
        Long book_id FK
        Integer quantity
    }
    POINT_TRANSACTIONS {
        Long id PK
        Long user_id FK
        Integer points
        String description
    }

    USERS ||--o{ ORDERS : "places"
    USERS ||--o{ REVIEWS : "writes"
    USERS ||--|| CART : "owns"
    USERS ||--o{ POINT_TRANSACTIONS : "earns/spends"
    CATEGORIES ||--o{ BOOKS : "contains"
    ORDERS ||--o{ ORDER_ITEMS : "has"
    BOOKS ||--o{ ORDER_ITEMS : "included in"
    CART ||--o{ CART_ITEMS : "contains"
    BOOKS ||--o{ CART_ITEMS : "added to"
    BOOKS ||--o{ REVIEWS : "receives"
```

### 3. Danh sách các bảng (Tables) và Mô tả quan hệ (Relationships)

#### Các bảng cốt lõi (Core Tables):

- **USERS**: Lưu trữ thông tin người dùng, mật khẩu đã mã hóa, phân quyền (Role), số điểm thưởng Y-Point hiện tại, và thứ hạng thành viên.
- **BOOKS**: Thông tin chi tiết về sách (tiêu đề, tác giả, giá cả, số lượng tồn kho, hình ảnh).
- **CATEGORIES**: Danh mục sách (Văn học, Kỹ năng, Truyện tranh...). Hỗ trợ đường dẫn thân thiện (slug).
- **ORDERS & ORDER_ITEMS**: `ORDERS` lưu tổng quan hóa đơn (tổng tiền, phương thức thanh toán, trạng thái). `ORDER_ITEMS` lưu chi tiết từng cuốn sách, số lượng và mức giá tại thời điểm mua (để bảo toàn lịch sử giao dịch khi giá sách thay đổi).
- **CART & CART_ITEMS**: Giỏ hàng của người dùng. Dữ liệu giỏ hàng được lưu trữ bền vững trong DB để đồng bộ đa thiết bị (máy tính, điện thoại).
- **REVIEWS**: Phản hồi của người dùng về sách (có kèm hình ảnh, xếp hạng sao).

#### Mô tả quan hệ (Relationships):

1.  **One-to-Many (1-N) - `USERS` và `ORDERS`**: Một khách hàng (User) có thể thực hiện nhiều Đơn hàng (Order). Một đơn hàng chỉ thuộc về một khách hàng duy nhất.
2.  **One-to-Many (1-N) - `CATEGORIES` và `BOOKS`**: Một Danh mục (Category) chứa nhiều Sách (Book).
3.  **One-to-Many (1-N) - `ORDERS` và `ORDER_ITEMS`**: Một Đơn hàng (Order) chứa nhiều mặt hàng (OrderItem).
4.  **One-to-Many (1-N) - `BOOKS` và `ORDER_ITEMS` / `CART_ITEMS`**: Một cuốn Sách (Book) có thể được mua hoặc được thêm vào giỏ hàng của nhiều người khác nhau thông qua bảng trung gian.
5.  **One-to-One (1-1) - `USERS` và `CART`**: Mỗi User chỉ sở hữu duy nhất một Giỏ hàng (Cart) đang hoạt động.
6.  **One-to-Many (1-N) - `USERS` và `POINT_TRANSACTIONS`**: Hệ thống lưu vết (audit) chi tiết từng lần cộng/trừ điểm thưởng Y-Point của người dùng thông qua bảng lịch sử giao dịch điểm.

---

## 🗺️ V. Thiết Kế Sơ Đồ Quy Trình & Workflow Nghiệp Vụ

### 1. Luồng Xác Thực Tài Khoản & Phân Quyền (Security JWT Workflow)

```mermaid
sequenceDiagram
  autonumber
  actor User as Khách Hàng
  participant FE as Frontend (React)
  participant BE as Backend (Spring Boot)
  participant Firebase as Firebase Auth
  participant DB as Database (MySQL/SQL Server)

  alt Đăng nhập Truyền thống
      User->>FE: Nhập email & password
      FE->>BE: POST /api/auth/login
  else Social Login (Google/Apple)
      User->>FE: Bấm đăng nhập Google
      FE->>Firebase: Gọi signInWithPopup
      Firebase-->>FE: Trả về ID Token
      FE->>BE: POST /api/auth/social-login (kèm Token)
  end

  BE->>DB: Truy vấn thông tin User
  alt Tồn tại User hợp lệ
    BE->>BE: Tạo chuỗi JWT Token chứa Username & Roles
    BE-->>FE: Trả về HTTP 200 OK + JWT Token
    FE->>FE: Lưu JWT Token vào LocalStorage
    FE-->>User: Chuyển hướng về Trang Chủ / Dashboard
  else Lỗi xác thực
    BE-->>FE: Trả về HTTP 401 Unauthorized
  end
```

### 2. Luồng Đặt Hàng & Thanh Toán Chi Tiết (Checkout Flow)

```mermaid
flowchart TD
  A([Khách hàng nhấn 'Đặt Hàng']) --> B{Chọn Phương Thức?}

  B -- COD --> C1[Tạo Đơn Hàng: Trạng thái PENDING]
  C1 --> D1[Trừ tồn kho & Khấu trừ điểm Y-Point]
  C1 --> G1[Đưa đơn hàng vào tab 'Chờ Giao Hàng']
  G1 --> H1[Admin chuyển trạng thái sang SHIPPING]
  H1 --> I1[Shipper giao hàng thành công]
  I1 --> J1[Cập nhật trạng thái thành COMPLETED]
  J1 --> K1[Cộng điểm tích lũy Y-Point] --> M1([Kết thúc])

  B -- Online/VNPAY/QR --> C2[Tạo Đơn Hàng: PENDING_PAYMENT]
  C2 --> D2[Tạo link thanh toán VNPAY/QR Code]
  D2 --> E2[Chuyển hướng đến Cổng thanh toán]
  E2 --> F2{Thanh toán thành công?}

  F2 -- Thất bại --> G2[Đơn hàng giữ ở tab 'Chờ Thanh Toán']
  F2 -- Thành công --> G3[Cập nhật đơn hàng thành PENDING]
  G3 --> H3[Trừ tồn kho, áp dụng Coupon/Y-Point]
  H3 --> J3[Đưa vào tab 'Chờ Giao Hàng']
  J3 --> K3[Admin bàn giao]
  K3 --> L3[Giao hàng thành công: COMPLETED]
  L3 --> M3[Cộng điểm Y-Point] --> N3([Kết thúc])
```

### 3. Luồng AI Chatbot (YiYi AI Workflow)

```mermaid
sequenceDiagram
  autonumber
  actor User as Khách Hàng
  participant Chat as AIChatWidget (React)
  participant RAG as RAG Engine (Client-side)
  participant Groq as Groq API (Llama 3.3 70B)

  User->>Chat: Gửi tin nhắn
  Chat->>RAG: Phân tích ngữ cảnh (2 tin nhắn gần nhất)

  RAG->>RAG: Intent Detection (8 loại ý định)
  RAG->>RAG: Keyword extraction (bỏ stopwords tiếng Việt)
  RAG->>RAG: Fuzzy match toàn bộ kho hàng (5000 SP)
  RAG->>RAG: Build store context (thống kê + sản phẩm khớp)

  RAG-->>Chat: Trả về storeContext + intentSummary
  Chat->>Groq: POST /chat/completions (stream=true)<br/>System prompt = KnowledgeBase + storeContext + intentSummary<br/>History = 20 tin nhắn gần nhất

  loop Streaming response
    Groq-->>Chat: SSE chunk (delta content)
    Chat->>Chat: Render từng từ lên UI
  end

  Chat->>Chat: Lưu lịch sử vào localStorage[userId]
```

---

## 🛠 VI. Triển Khai Thực Tế (Deployment)

Dự án đã được cấu hình tối ưu để triển khai mượt mà trên các dịch vụ Cloud:

| Dịch vụ      | Công nghệ          | Ghi chú                                                    |
| ------------ | ------------------ | ---------------------------------------------------------- |
| **Frontend** | Vercel             | Auto-deploy khi push `main`, CDN toàn cầu                  |
| **Backend**  | Render             | Java 17, HikariCP Pool Size=2 (tránh vượt limit free tier) |
| **Database** | Clever Cloud MySQL | Cloud DB, tự động backup                                   |
| **Email**    | Brevo API          | Dự phòng bằng SMTP khi không có API key                    |
| **AI / LLM** | Groq Cloud         | Llama 3.3 70B, tốc độ inference cực nhanh (~500 tokens/s)  |

---

## 💻 VII. Hướng Dẫn Cài Đặt (Chạy Local)

### Cấu trúc

```
backend/        API Spring Boot (cổng 8081)
frontend/       Giao diện React (cổng 5173)
test-scripts/   Kiểm thử API đầu-cuối
yiyi-book-api.postman_collection.json
```

### Yêu cầu

- JDK 17 trở lên
- Node.js 20.19+ hoặc 22.12+
- SQL Server hoặc MySQL 8

### 1. Tạo database

**SQL Server** (bật TCP/IP cổng 1433 và SQL Server Authentication):

```sql
CREATE DATABASE bookstore;
GO
CREATE LOGIN bookstore_user WITH PASSWORD = 'DoiMatKhau@123';
GO
USE bookstore;
CREATE USER bookstore_user FOR LOGIN bookstore_user;
ALTER ROLE db_owner ADD MEMBER bookstore_user;
```

**MySQL:**

```sql
CREATE DATABASE bookstore CHARACTER SET utf8mb4;
```

Bảng được Hibernate tự tạo khi backend khởi động.

### 2. Chạy backend

Spring Boot **không tự đọc file `.env`**, hãy đặt biến môi trường trong terminal hoặc trong Run Configuration của IDE.

`JWT_SECRET` là chuỗi Base64 của ít nhất 32 byte. Tạo bằng `openssl rand -base64 32`.

macOS / Linux / Git Bash:

```bash
cd backend
export JWT_SECRET="$(openssl rand -base64 32)"
export DB_PASSWORD="DoiMatKhau@123"
export ADMIN_EMAIL="admin@example.com"
export ADMIN_PASSWORD="DoiMatKhauAdmin@123"
./mvnw spring-boot:run
```

Windows PowerShell:

```powershell
cd backend
$env:JWT_SECRET = [Convert]::ToBase64String((1..32 | % { [byte](Get-Random -Max 256) }))
$env:DB_PASSWORD = "DoiMatKhau@123"
$env:ADMIN_EMAIL = "admin@example.com"
$env:ADMIN_PASSWORD = "DoiMatKhauAdmin@123"
.\mvnw.cmd spring-boot:run
```

Lệnh tạo secret trên chỉ dùng cho môi trường dev.

**Dùng MySQL** thì thay `DB_PASSWORD` bằng các biến sau:

| Biến                     | Ví dụ          |
| ------------------------ | -------------- |
| `SPRING_PROFILES_ACTIVE` | `prod`         |
| `MYSQLHOST`              | `localhost`    |
| `MYSQLPORT`              | `3306`         |
| `MYSQLDATABASE`          | `bookstore`    |
| `MYSQLUSER`              | `root`         |
| `MYSQLPASSWORD`          | mật khẩu MySQL |

Tài khoản admin chỉ được tạo khi bảng `users` **đang trống** và có đủ `ADMIN_EMAIL`, `ADMIN_PASSWORD`.

### Biến tùy chọn

Thiếu các biến này backend vẫn chạy, chỉ tính năng tương ứng không hoạt động.

| Biến                                                      | Dùng cho                                                                              |
| --------------------------------------------------------- | ------------------------------------------------------------------------------------- |
| `DB_URL`, `DB_USERNAME`                                   | Đổi kết nối SQL Server                                                                |
| `BREVO_API_KEY`                                           | Gửi OTP qua Brevo                                                                     |
| `MAIL_USERNAME`, `MAIL_PASSWORD`                          | Gửi email qua Gmail SMTP (App Password)                                               |
| `FIREBASE_SERVICE_ACCOUNT_JSON`                           | Đăng nhập Google/Apple (hoặc đặt `serviceAccountKey.json` trong `src/main/resources`) |
| `VNPAY_TMN_CODE`, `VNPAY_HASH_SECRET`                     | VNPAY                                                                                 |
| `MOMO_PARTNER_CODE`, `MOMO_ACCESS_KEY`, `MOMO_SECRET_KEY` | MoMo                                                                                  |
| `ZALOPAY_APP_ID`, `ZALOPAY_KEY1`, `ZALOPAY_KEY2`          | ZaloPay                                                                               |
| `FRONTEND_URL`                                            | Địa chỉ quay về sau thanh toán (mặc định `http://localhost:5173`)                     |

### 3. Chạy frontend

Tạo file `frontend/.env`:

```env
VITE_API_URL=http://localhost:8081/api
VITE_GROQ_API_KEY=your_groq_key
```

`VITE_GROQ_API_KEY` là tùy chọn. Nếu bỏ trống, chatbot dùng key dự phòng đang ghép sẵn (`p1`, `p2`, `p3`) trong `src/components/common/AIChatWidget.jsx`. Khi dùng key riêng thì điền vào đây, còn nếu không thì xóa hẳn dòng này.

> **Lưu ý bảo mật:** key dự phòng nằm trong mã nguồn nên ai xem repo cũng lấy được. Nếu key đã bị thu hồi, chatbot sẽ không trả lời cho đến khi bạn đặt `VITE_GROQ_API_KEY` mới.

```bash
cd frontend
npm ci
npm run dev
```

Mở http://localhost:5173.

Cấu hình Firebase phía web nằm ở `src/config/firebase.js`. Nếu dùng project Firebase riêng, hãy đổi cả file này và service account của backend.

Build bản production: `npx vite build` (kết quả trong `frontend/dist`).

### 4. Kiểm thử API

- Import `yiyi-book-api.postman_collection.json` vào Postman.

### Lỗi thường gặp

| Lỗi                                                               | Cách xử lý                                      |
| ----------------------------------------------------------------- | ----------------------------------------------- |
| `Could not resolve placeholder 'JWT_SECRET'` hoặc `'DB_PASSWORD'` | Chưa đặt biến trong đúng terminal/IDE đang chạy |
| Không kết nối được SQL Server                                     | Kiểm tra TCP/IP, cổng 1433, SQL Authentication  |
| Không đăng nhập được admin                                        | Database đã có user trước khi đặt `ADMIN_*`     |
| Không nhận được OTP                                               | Chưa cấu hình Brevo hoặc SMTP                   |

---

## 📝 IX. Lời Kết

Dự án **YiYi Book** là giải pháp hoàn chỉnh cho một website bán sách trực tuyến hiện đại. Điểm nổi bật nhất là **YiYi AI** — trợ lý chatbot thông minh tích hợp LLM thực thụ, có khả năng đọc toàn bộ kho hàng, nhận diện ý định khách hàng, cá nhân hóa trải nghiệm cho từng người dùng và ghi nhớ lịch sử hội thoại lâu dài.

Toàn bộ hệ thống được xây dựng bằng **Spring Boot 3** (Backend) + **ReactJS** (Frontend) + **Groq/Llama** (AI Layer) với chuẩn cấu trúc công nghiệp, thích hợp để tham khảo hoặc phát triển lên quy mô lớn hơn.
