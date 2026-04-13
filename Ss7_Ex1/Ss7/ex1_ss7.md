Phần 1 -- Phân tích logic lỗi

1.  Tên cửa hàng bị null

    - Trong class RestaurantProfile có field name.

    - Nhưng trong form HTML, input lại đặt name=\"restaurantName\".

    - Spring Data Binding chỉ map khi tên thuộc tính trong form trùng với tên field trong POJO. Vì khác nhau (restaurantName khác name), nên giá trị không được bind -\> profile.getName() luôn null.

2.  Checkbox active không hoạt động đúng

    - Field trong POJO là boolean active.

    - Trong form HTML, checkbox lại có value=\"MỞ_CỬA\".

    - Spring khi bind boolean sẽ mong nhận \"on\" hoặc \"true\" khi checkbox được tick. Giá trị \"MỞ_CỬA\" không thể ép kiểu sang boolean -\> gây lỗi hoặc sai logic.

    - Ngoài ra, nếu checkbox không tick thì form không gửi gì cả -\> biến active mặc định là false.
