Phần 1 - Phân tích logic
Câu lệnh UPDATE của bạn không tác động được vào Database dù không báo lỗi biên dịch là do thiếu cơ chế đánh dấu lệnh thay đổi dữ liệu (DML) và quản lý giao dịch (Transaction) của Spring Data JPA. Cụ thể:

Thiếu @Modifying: Mặc định, annotation @Query chỉ được thiết kế để thực thi các lệnh ĐỌC (SELECT). Khi bạn viết lệnh UPDATE hoặc DELETE mà không có @Modifying, Hibernate sẽ không hiểu đây là lệnh làm thay đổi dữ liệu. (Lưu ý: Thông thường Spring sẽ ném ra lỗi InvalidDataAccessApiUsageException, việc hệ thống báo "Thành công" có thể do tầng Controller/Service đã dùng try-catch nuốt mất lỗi này).

Thiếu @Transactional: Mọi hành động làm thay đổi dữ liệu trong Database (Insert, Update, Delete) đều yêu cầu phải nằm trong một giao dịch (Transaction) để đảm bảo tính toàn vẹn (nếu lỗi thì rollback). Không có nó, câu lệnh sẽ không được commit xuống CSDL.