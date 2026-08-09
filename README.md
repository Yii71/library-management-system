# 📚 图书馆管理系统

基于 Spring Boot + MyBatis + MySQL 的 RESTful API 后端服务。

---

## 🛠️ 技术栈

- Java 17
- Spring Boot 4.0.7
- MyBatis 4.0.1
- MySQL 8.0
- Maven

---

## ✨ 功能列表

| 方法 | 接口 | 说明 |
|------|------|------|
| GET | /books | 查询所有图书 |
| POST | /books | 新增图书 |
| PUT | /books/{id}/stock | 更新库存 |
| DELETE | /books/{id} | 删除图书 |

---

## 🗄️ 数据库设计

三张核心表：book（图书）、user（用户）、borrow_record（借阅记录）

### 核心查询：查询未归还图书的借阅人

```sql
SELECT u.name, b.title, r.borrow_date
FROM borrow_record r
JOIN user u ON r.user_id = u.id
JOIN book b ON r.book_id = b.id
WHERE r.return_date IS NULL;
