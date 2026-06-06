Phân tích lỗi logic trong ShippingFeeCalculator

1. Sai công thức tính phí cân nặng với kg lẻ
Dòng code Math.floor(weightKg - 1) * 10000 sử dụng Math.floor nên khi cân nặng là số lẻ (vd 1.5kg), phần lẻ bị làm tròn xuống, dẫn đến chỉ tính phí cho phần nguyên. Theo nghiệp vụ "mỗi kg tiếp theo (hoặc phân số của kg)" thì cần dùng `Math.ceil` để làm tròn lên.

- 1.5kg: floor(0.5)=0 -> weightFee = 50,000 (sai), đúng phải là 60,000
- 2.3kg: floor(1.3)=1 -> weightFee = 60,000 (sai), đúng phải là 70,000

2. Khoảng cách 49km và 50km không sai về mặt logic điều kiện
Điều kiện distanceKm < 50 chính xác phân tách giữa mức 5.000đ/km (10 ≤ km < 50) và 4.000đ/km (km ≥ 50). Tuy nhiên tồn tại bất thường: 49km × 5.000 = 245.000đ, trong khi 50km × 4.000 = 200.000đ, nghĩa là quãng đường xa hơn lại rẻ hơn. Đây là bất cập nghiệp vụ do nhân toàn bộ quãng đường với đơn giá thay vì tính theo bậc thang.

3. Kiểu dữ liệu double có thể gây sai số
Sử dụng double cho tiền tệ có thể dẫn đến sai số làm tròn. Nên dùng BigDecimal hoặc long (đơn vị đồng) trong thực tế
