# Note-Taking App (JavaFX + MongoDB)

Ứng dụng quản lý ghi chú viết bằng **JavaFX** với cơ sở dữ liệu **MongoDB**.  
Người dùng có thể thêm, sửa, xóa, tìm kiếm và quản lý ghi chú (bao gồm cả hình ảnh và video).

---

## Tính năng
- ✍️ Thêm ghi chú mới (tiêu đề, nội dung có thể để trống).
- 🖼️ Hỗ trợ ghi chú kèm hình ảnh, video (lưu đường dẫn).
- 🔍 Tìm kiếm ghi chú theo tiêu đề.
- ✏️ Chỉnh sửa ghi chú, cập nhật thời gian chỉnh sửa.
- 🗑️ Xóa ghi chú.

---

## Kiến trúc
- **Frontend (UI):** JavaFX
- **Backend:** MongoDB Java Driver
- **Database:** MongoDB (NoSQL)

---

## 📂 Cấu trúc MongoDB

**Database:** `note_taking`  
**Collection:** `notes`

**Document mẫu:**
```json
{
  "_id": ObjectId("64f7a5c5d8c9d82d6cfae345"),
  "title": "Học JavaFX",
  "content": "Học cách dùng TableView và TextArea",
  "images": ["C:/notes/img1.png", "C:/notes/img2.jpg"],
  "videos": ["C:/notes/video1.mp4"],
  "createdAt": "05/09 22:15",
  "updatedAt": null
}
