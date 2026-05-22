package BTVN;

import java.util.ArrayList;
import java.util.Scanner;

public class KiemTraSoDienThoai {
    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Không được chứa khoảng trắng");
        }
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Số điện thoại phải gồm đúng 10 chữ số");
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSachHopLe = new ArrayList<>();
        ArrayList<String> danhSachKhongHopLe = new ArrayList<>();

        System.out.println("Nhập danh sách số điện thoại:");
        String input = sc.nextLine();
        String[] phones = input.split(",");
        for (String phone : phones) {
            phone = phone.trim();
            try {
                validatePhoneNumber(phone);
                danhSachHopLe.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                danhSachKhongHopLe.add(
                        phone + " : " + e.getMessage());
            }
        }
        System.out.println("\n===== KẾT QUẢ =====");

        System.out.println("\nSố điện thoại hợp lệ:");
        for (String s : danhSachHopLe) {
            System.out.println("- " + s);
        }
        System.out.println("\nSố điện thoại không hợp lệ:");
        for (String s : danhSachKhongHopLe) {
            System.out.println("- " + s);
        }
        sc.close();
    }
}
