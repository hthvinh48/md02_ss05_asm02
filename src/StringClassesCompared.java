public class StringClassesCompared {
    public static void main(String[] args) {
        int LOOP = 100000;
        String str = "Hello";
        StringBuilder sb = new StringBuilder("Hello");
        StringBuffer sf = new StringBuffer("Hello");

        long start = System.currentTimeMillis();
        for (int i = 0; i < LOOP; i++) {
            str += " World";
        }
        long end = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " + (end - start) + " ms");

        // StringBuilder
        start = System.currentTimeMillis();
        for (int i = 0; i < LOOP; i++) {
            sb.append(" World");
        }
        end = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " + (end - start) + " ms");

        // StringBuffer
        start = System.currentTimeMillis();
        for (int i = 0; i < LOOP; i++) {
            sf.append(" World");
        }
        end = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer: " + (end - start) + " ms");

        System.out.println();
        System.out.println("Nhận xét:");
        System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới.");
        System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng.");
        System.out.println("- StringBuffer: Tương tự StringBuilder nhưng an toàn với đa luồng, có thể chậm hơn một chút do đồng bộ hóa.");
    }
}
