import java.util.Scanner;

public class 自分で練習 {
    public static void main(String[] args) {
//        Bai 1: viet chuong trinh nhap vao 2 so nguyen m,n. Xac dinh va xuat so nguyen lon nhat
//        Input: so nguyen nhap tu ban phim => Scanner
//        Output: So lon nhat la:...
//        Process:
//        if m > n => m = max
//        if m < n => n = max
//        ** Giai:
//        Input:
        Scanner scanner = new Scanner(System.in);

//        System.out.print("Nhap vao so nguyen M: ");
//        int soM = scanner.nextInt();
//        System.out.print("Nhap vao so nguyen N: ");
//        int soN = scanner.nextInt();
////        process:
//        int Max;
//        Max = soM;
//        if (Max < soN) {
//            Max = soN;
//        }
////        output:
//        System.out.print("Vay so lon nhat la: " + Max);

//        Bai 2: viet chuong trinh nhap vao 2 so nguyen m,n. Xac dinh va xuat so nguyen be nhat
//        Input: so nguyen nhap tu ban phim => scanner
//        Output: vay so be nhat la:...
//        Process:
//        if soM < soN => soM = Min
//        if soM > soN => soN = Min
//        ** Giai:
//        Input:
//        System.out.print("Nhap vao so nguyen M: ");
//        int soM = scanner.nextInt();
//        System.out.print("Nhap vao so nguyen N: ");
//        int soN = scanner.nextInt();
////        Process:
//        int Min;
//        Min = soM;
//        if (Min > soN) {
//            Min = soN;
//        }
////        Output:
//        System.out.print("Vay so nguyen nho nhat la: " + Min);

//       Bài 3: viet chuong trinh cho phep nhap so nguyen co 2 chu so. hay in ra cach doc so nguyen do
//        Input: so nguyen a co 2 chu so
//        Output: xuat ra  ket qua doc so:...
//        Process:
//        b1: lay du lieu tu nguoi dung nhap
//        int a; (co 2 chu so)
//        b2: tach so nguyen thanh 2 ky tu so
//        int soHangDonVi = a % 10
//        int soHangChuc = ( a-soHangDonVi) / 10
//        b3: Kiem tra tung so tuong ung
//        soHangChuc => ta gan cach doc
//        Kiem tra tung so tuong ung voi soHangDonVi
//        => ta gan cach doc
//        **Giai:

//        Code dau vao:
        System.out.print("Vui long nhap vao so nguyen gom 2 chu so: ");
        int soNguyen = scanner.nextInt();
//        Code xu ly:
        int soHangDonVi = (soNguyen % 10);
        int soHangChuc = (soNguyen - soHangDonVi) / 10;
        String hangChuc = "";
        String hangDonVi = "";
        switch (soHangChuc) {
            case 0:
                hangChuc = "Khong ";
                break;
            case 1:
                hangChuc = "Muoi ";
                break;
            case 2:
                hangChuc = "Hai muoi ";
                break;
            case 3:
                hangChuc = "Ba muoi ";
                break;
            case 4:
                hangChuc = "Bon muoi ";
                break;
            case 5:
                hangChuc = "Nam muoi ";
                break;
            case 6:
                hangChuc = "Sau muoi ";
                break;
            case 7:
                hangChuc = "Bay muoi ";
                break;
            case 8:
                hangChuc = "Tam muoi ";
                break;
            case 9:
                hangChuc = "Chin muoi ";
                break;
            default:
                break;
        }
        switch (soHangDonVi) {
            case 0:
                hangDonVi = "khong";
                break;
            case 1:
                hangDonVi = "mot";
                break;
            case 2:
                hangDonVi = "hai";
                break;
            case 3:
                hangDonVi = "ba";
                break;
            case 4:
                hangDonVi = "bon";
                break;
            case 5:
                hangDonVi = "nam";
                break;
            case 6:
                hangDonVi = "sau";
                break;
            case 7:
                hangDonVi = "bay";
                break;
            case 8:
                hangDonVi = "tam";
                break;
            case 9:
                hangDonVi = "chin";
                break;
            default:
                break;
        }
//        code dau ra
        System.out.print(hangChuc + hangDonVi);
    }
}
