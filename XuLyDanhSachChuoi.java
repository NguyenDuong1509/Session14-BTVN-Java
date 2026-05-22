import java.util.ArrayList;
import java.util.Scanner;

public class XuLyDanhSachChuoi {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> danhSachHopLe = new ArrayList<>();

        int soHopLe = 0;
        int soKhongHopLe = 0;

        System.out.println("Nhập các chuỗi (gõ 'exit' để kết thúc):");

        while (true) {

            System.out.print("Nhập chuỗi: ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            try {
                int number = Integer.parseInt(input);
                danhSachHopLe.add(number);
                soHopLe++;

            } catch (NumberFormatException e) {
                System.out.println("Chuỗi không hợp lệ: " + input);
                soKhongHopLe++;
            }
        }
        System.out.println("\n===== KẾT QUẢ =====");
        System.out.println("Số chuỗi hợp lệ: " + soHopLe);
        System.out.println("Số chuỗi không hợp lệ: " + soKhongHopLe);
        System.out.println("Danh sách số nguyên hợp lệ: " + danhSachHopLe);
        sc.close();
    }
}