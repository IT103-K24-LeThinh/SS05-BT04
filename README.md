| Tiêu chí                     | (A) Copy-paste Header/Footer vào từng file             | (B) Sử dụng `layout:decorate`                           |
| ---------------------------- | ------------------------------------------------------ | ------------------------------------------------------- |
| **Ý tưởng**                  | Mỗi trang HTML tự chứa phần `header` và `footer` riêng | Tạo layout chung, các trang con chỉ “gắn vào” layout đó |
| **Tốc độ làm ban đầu**       | Nhanh với project rất nhỏ, ít trang                    | Mất công thiết lập ban đầu hơn                          |
| **Độ lặp code**              | Rất cao                                                | Rất thấp                                                |
| **Dễ bảo trì**               | Kém, vì sửa header/footer phải sửa nhiều file          | Tốt, chỉ cần sửa ở layout chung                         |
| **Tính nhất quán giao diện** | Dễ bị lệch giữa các trang nếu quên cập nhật            | Cao, vì mọi trang dùng chung khung                      |
| **Khả năng mở rộng**         | Kém khi số lượng trang tăng                            | Tốt cho project vừa và lớn                              |
| **Nguy cơ sai sót**          | Cao do copy-paste nhiều lần                            | Thấp hơn vì tái sử dụng cấu trúc chung                  |
| **Khả năng tái sử dụng**     | Thấp                                                   | Cao                                                     |
| **Độ rõ ràng về cấu trúc**   | Mỗi file dài, dễ rối                                   | Tách biệt phần layout và nội dung, rõ hơn               |
| **Phù hợp với team**         | Dễ phát sinh không đồng bộ khi nhiều người cùng sửa    | Phù hợp hơn cho teamwork                                |
| **Debug / đọc nhanh 1 file** | Dễ nhìn toàn bộ trang trong một file                   | Cần hiểu cơ chế layout mới thấy đầy đủ trang            |
| **Phụ thuộc công nghệ**      | Hầu như không cần thêm cách tổ chức                    | Cần dùng đúng cú pháp và tư duy layout của Thymeleaf    |
| **Phù hợp dự án nhỏ**        | Có thể chấp nhận được                                  | Vẫn dùng được, nhưng hơi “nặng” nếu quá ít trang        |
| **Phù hợp dự án lớn**        | Không nên                                              | Rất nên                                                 |
