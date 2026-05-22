import java.util.InputMismatchException;
import java.util.Scanner;

public class RutTienNganHang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double soDu = 1000000;
        final double SO_DU_TOI_THIEU = 50000;
        try {
            System.out.println("Số dư hiện tại: " + soDu + " đồng");
            System.out.print("Nhập số tiền muốn rút: ");
            double soTienRut = sc.nextDouble();

            if (soTienRut <= 0) {

                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");

            }
            else if (soTienRut > soDu) {

                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");

            }
            else if ((soDu - soTienRut) < SO_DU_TOI_THIEU) {

                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng");

            }else {

                soDu = soDu - soTienRut;

                System.out.println("\nRút tiền thành công!");
                System.out.println("Số tiền đã rút: " + soTienRut + " đồng");
                System.out.println("Số dư còn lại: " + soDu + " đồng");
            }

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } finally {
            sc.close();
        }
    }
}