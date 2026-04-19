PHẦN 1:
1. Chọn CookieLocaleResolver để nhớ ngôn ngữ
Vì Cookie lưu trên máy user nhiều ngày còn Session mất khi đóng trình duyệt

2. Bị lỗi 400 vì
@CookieValue("lang") String lang

Giải pháp:
@CookieValue(value = "lang", required = false, defaultValue = "vi")
String lang
vì
required = false không có cookie vẫn được
defaultValue = "vi" xử lý fallback