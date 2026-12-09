# Add2Num – MyBigNumber (core)

Thư viện Java cộng 2 số nguyên không âm rất lớn biểu diễn dạng chuỗi, theo đúng cách cộng tay của học sinh Tiểu học: duyệt từ phải sang trái, cộng từng kí số, có nhớ. Mỗi bước được ghi lại bằng logging (SLF4J).

- Requirement: `Add2Num_High-level-requirement_v1.8` (Task 1)
- Repository: https://github.com/D07Doan/Add2Num
- Phiên bản: **0.0.1** (tag `0.0.1` trên nhánh `core`)

## Yêu cầu môi trường

| Công cụ | Phiên bản | Ghi chú |
|---|---|---|
| JDK | 17 trở lên | Kiểm tra: `java -version` |
| Maven | không cần cài | Dự án có sẵn Maven Wrapper (`mvnw`, `mvnw.cmd`) |
| Git | bất kỳ | |

## Lấy mã nguồn

Windows (PowerShell):

```powershell
git clone -b core https://github.com/D07Doan/Add2Num.git D:\Projects\github.com\D07Doan\Add2Num
cd D:\Projects\github.com\D07Doan\Add2Num
```

macOS / Linux:

```bash
git clone -b core https://github.com/D07Doan/Add2Num.git ~/Projects/github.com/D07Doan/Add2Num
cd ~/Projects/github.com/D07Doan/Add2Num
```

## Biên dịch, chạy Unit Test, đo coverage

Chạy trong thư mục dự án:

Windows (PowerShell):

```powershell
.\mvnw.cmd clean verify
```

macOS / Linux:

```bash
./mvnw clean verify
```

Lần chạy đầu tiên, Maven Wrapper tự tải Maven 3.9.11 và các thư viện cần thiết (cần Internet).

Lệnh trên sẽ:
1. Biên dịch mã nguồn (`src/main/java`).
2. Chạy toàn bộ Unit Test (`src/test/java`) bằng JUnit 5. Log từng bước cộng in ra console.
3. Tạo báo cáo coverage JaCoCo tại `target/site/jacoco/index.html`.
4. Kiểm tra coverage: build **thất bại** nếu line hoặc branch coverage < 100%.
5. Đóng gói thư viện: `target/add2num-core-0.0.1.jar`.

Kết quả mong đợi: `Tests run: 16, Failures: 0, Errors: 0, Skipped: 0`, `All coverage checks have been met.`, `BUILD SUCCESS`.

Các lệnh khác:

| Mục đích | Windows (PowerShell) | macOS / Linux |
|---|---|---|
| Chỉ chạy test | `.\mvnw.cmd test` | `./mvnw test` |
| Chạy 1 test | `.\mvnw.cmd test "-Dtest=MyBigNumberTest#exampleFromRequirement"` | `./mvnw test -Dtest=MyBigNumberTest#exampleFromRequirement` |
| Cài jar vào Maven local | `.\mvnw.cmd install` | `./mvnw install` |

## Cấu trúc dự án

```
Add2Num/
├── pom.xml                         cấu hình Maven: phụ thuộc, JUnit, JaCoCo
├── mvnw, mvnw.cmd, .mvn/           Maven Wrapper
├── src/main/java/io/github/d07doan/bignumber/MyBigNumber.java      mã nguồn chính (core)
├── src/test/java/io/github/d07doan/bignumber/MyBigNumberTest.java  Unit Test, tách riêng khỏi mã nguồn chính
└── src/test/resources/simplelogger.properties  cấu hình log khi chạy test
```

## Cách dùng (cho nhóm làm giao diện)

Cài thư viện vào Maven local (`.\mvnw.cmd install` hoặc `./mvnw install`), rồi thêm vào `pom.xml` của dự án dùng nó:

```xml
<dependency>
    <groupId>io.github.d07doan</groupId>
    <artifactId>add2num-core</artifactId>
    <version>0.0.1</version>
</dependency>
```

```java
import io.github.d07doan.bignumber.MyBigNumber;

MyBigNumber myBigNumber = new MyBigNumber();
String result = myBigNumber.sum("1234", "897"); // "2131"
```

Log mẫu của `sum("1234", "897")`:

```
sum("1234", "897")
Step 1: 4 + 7 = 11, plus carry 0 = 11. Write 1, result so far "1". Carry 1.
Step 2: 3 + 9 = 12, plus carry 1 = 13. Write 3, result so far "31". Carry 1.
Step 3: 2 + 8 = 10, plus carry 1 = 11. Write 1, result so far "131". Carry 1.
Step 4: 1 + 0 = 1, plus carry 1 = 2. Write 2, result so far "2131". Carry 0.
Result: 1234 + 897 = 2131
```

Thư viện chỉ phụ thuộc `slf4j-api`. Ứng dụng dùng nó tự chọn backend log (Spring Boot có sẵn Logback). Nếu không có backend nào, SLF4J in một cảnh báo và bỏ qua log, phép cộng vẫn chạy đúng.

## Thiết kế và giả định

- **Thuật toán:** duyệt 2 chuỗi từ phải sang trái, `kí số = kí tự - '0'`, `tổng = d1 + d2 + nhớ`, ghi `tổng % 10`, nhớ `tổng / 10`. Chuỗi ngắn hơn coi như có số 0 ở bên trái. Hết vòng lặp còn nhớ thì ghi thêm vào đầu.
- **Độ phức tạp:** O(n) thời gian và bộ nhớ, n = độ dài chuỗi dài hơn. Kết quả ghi vào mảng `char[]` dài `n + 1` từ phải sang trái nên không phải nối chuỗi hay đảo chuỗi.
- **Logging:** dùng câu log có tham số `{}` và `CharBuffer.wrap(...)` để chuỗi kết quả tạm chỉ được tạo khi log INFO đang bật.
- **Giả định (theo requirement):** tham số hợp lệ, không rỗng, chỉ chứa kí số. Không xử lý `null`, số âm, dấu cách.
- **Số 0 ở đầu:** giữ nguyên như khi cộng tay, ví dụ `sum("007", "5")` trả về `"012"`.

## Unit Test

| Nhóm | Ví dụ |
|---|---|
| Ví dụ trong requirement | `1234 + 897 = 2131` |
| Một chữ số, có/không nhớ | `1+2`, `5+5`, `9+9`, `0+0` |
| Độ dài khác nhau, cả 2 chiều | `897+1234`, `1+999`, `999+1` |
| Nhớ lan suốt chuỗi, tràn thêm chữ số | `99999999999999999999 + 1` |
| Vượt giới hạn `long` | `Long.MAX_VALUE + Long.MAX_VALUE` |
| Giao hoán | `sum(a, b) == sum(b, a)` |
| Số 0 ở đầu | `007 + 5 = 012` |
| Đối chiếu ngẫu nhiên | 20 cặp số ngẫu nhiên, so với `BigInteger.add` (seed cố định) |

Tổng cộng 16 test case. Coverage hiện tại: 100% line, 100% branch (xem `target/site/jacoco/index.html` sau khi chạy `verify`).
