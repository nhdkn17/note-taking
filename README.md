# Note-Taking App (JavaFX + MongoDB)

Ứng dụng quản lý ghi chú viết bằng **JavaFX** với cơ sở dữ liệu **MongoDB**.  
Người dùng có thể thêm, sửa, xóa, tìm kiếm và quản lý ghi chú một cách dễ dàng.

---

## Tính năng
- ✍️ Thêm ghi chú mới (tiêu đề, nội dung, tag).
- 📝 Xem danh sách ghi chú dưới dạng bảng.
- 🔍 Tìm kiếm ghi chú theo tiêu đề hoặc tag.
- ✏️ Chỉnh sửa ghi chú.
- 🗑️ Xóa ghi chú.

---

## Kiến trúc
- **Frontend (UI):** JavaFX
- **Backend:** MongoDB Java Driver
- **Database:** MongoDB (NoSQL)

**Cấu trúc MongoDB (collection `notes`):**
```json
{
  "_id": ObjectId("..."),
  "title": "Học JavaFX",
  "content": "Học cách dùng TableView và TextArea",
  "tags": ["java", "javafx"],
  "createdAt": "2025-09-05T12:00:00"
}
