
import java.util.Scanner;

public class conditionAndLoop {
    public static void main(String[] args) {
//        Bai 1: nhap so nguyen tu ban phim. Kiem tra so do la so chan hay la so le
//        input: So nguyen nhap tu ban phim => Scanner
//        Output: So do la so .... (chan hoac le)
//        process:
//        => dung cai if-else de xu ly
//        so chan la so chia het cho 2 => number1 % 2 == 0
//        so le => (number1 % 2 == 1) hoac (number1 % 2 != 0)
        Scanner scanner = new Scanner(System.in);
//        System.out.println("moi ban nhap so nguyen: ");
//        int number1 = scanner.nextInt();
//        if (number1 % 2 == 0) {
//            System.out.println("so " + number1 + " la so chan");
//        } else {
//            System.out.println("So" + number1 + "la so le");
//        }

//        Bai 2: nhap so nguyen tu ban phim. Kiem tra so do la so nguyen duong, nguyen am hay la so 0
//        Input: So nguyen nhap tu ban phim => Scanner
//        Output: So am, so duong hoac so 0
//        Process:
//        cach 1: if- else if -else => correct
//        cach 2: if - if -if => correct
//        so nguyen duong => > 0
//        so nguyen am => < 0
//        so 0 => == 0
//        Giai:
//        * Cach 1:
//        if (number1 > 0) {
//            System.out.println("so " + number1 + " la so nguyen duong");
//        } else if(number1 < 0) {
//            System.out.println("so " + number1 + " la so nguyen am");
//        } else {
//            System.out.println("So " + number1 + " la so 0");
//        }
////        cach 2: 3 if rieng biet
//        if(number1 > 0) {
//            System.out.println("so " + number1 + " la so nguyen duong");
//        }
//        if(number1 < 0) {
//            System.out.println("so " + number1 + " la so nguyen am");
//        }
//        if (number1 == 0) {
//            System.out.println("so " + number1 + " la so 0");
//        }

//        Luu y: neu if else qua nhieu => dung switch-case

//        Bai 3: tim so maximum trong 3 so
//        input: 3 so nguyen nhap tu ban phim
//        Output: So maximum
//        Process:
//        5  2  8
//        max
//        flagn(chon 1 so lam so maximum - so dau tien)
//        if so thu 2 > max => gan max = so thu 2
//        lam tuong tu cho cac so con lai
//        cach 1: (ban cang lam)

//        System.out.println("please enter 3 numbers");
//        System.out.print("number 2: ");
//        int number2 = scanner.nextInt();
//        System.out.print("number 3: ");
//        int number3 = scanner.nextInt();
//        System.out.print("number 4: ");
//        int number4 = scanner.nextInt();
//        int max = number2;
//        if (number3 > max) {
//            max = number3;
//        }
//        if (number4 > max) {
//            max = number4;
//        }
//        System.out.println("Max number is " + max);

//        cach 2: (Thay lam)
//        ve lam tiep nhe ^^

//        Bai 4: tinh tien taxi
//        1km dau tien: 15000 VND
//        tu km thu 2 tro di: 12000 VND
//        tinh tien cuoc taxi voi so km nhap tu ban phim
//        VD: 3km => 15000 + 2*12000
//        VD2: 1.2km => 15000 + 1*12000 (0.2km thu 2 => 1km thu hai)
//        intput: so km (kieu float, double: so thuc)
//        output: tien taxi (int: so chan)
//        process:
//        DEFAULT: nhap so km > 0
//        bai lien quan den tien bac va chi co 2 bien nen chon if-else, if-if
//        System.out.println("Moi ban nhap so km: ");
//        float soKm = scanner.nextFloat();
//        int tienTaxi = 0;
////        Cach 1: if-else
////        0 < soKm < 1
////        0 < soKm && sokm < 1
//        if(0.0f <= soKm && soKm <= 1.0f) {
//            tienTaxi = tienTaxi + 15000;
//        } else {
////            B1: tru 1km dau tien, lam tron len (ceil) so Km con lai
//            int soKmConlai = (int)Math.ceil(soKm - 1);
////            "(int)Math.ceil": ep kieu, vi "int soKmConlai =(soKm - 1);" la so thuc
//            tienTaxi = 15000 + soKmConlai*12000;
//        }
//        System.out.println("Tien taxi la: " + tienTaxi);
//       ** cach tinh tien khac
//        int soKm1 = (int)Math.ceil(soKm);
//        if (soKm1 > 1) {
//            int soKmConLai = soKm1 - 1;
//            int tien = soKmConLai*12000 + 15000;
//            System.out.println("Tien taxi la: " + tien);
//        }
//        if (soKm1 <= 1) {
//            System.out.println("Tien taxi la: 15000");
//        }

//        vong lap (loop)
//        B1: tinh tong cac so tu 1 -> 100
//        input: nhap so n de tinh tong tu 1 den n
//        Output: tong cac so tu 1 den n
//        Process:
//        Dung for de xu ly
//        for(<dieu kien bat dau loop>; <dieu kien di vao loop>; <logic de dung vong lap>) {
//        <code o day>
//        }
//        dk bat dau vong lap: iterator = 1
//        dk di vao vong lap: iterator <= n thi di vao vong lap
//        logic de dung vong lap: iterator = iterator + 1
//        int sum = 0;
//        for(int iterator = 1; iterator <= 100; iterator = iterator + 1) {
////            "iterator + 1" hoac "iterator++"
//            sum = sum + iterator;
//        }
//        System.out.println("sum: " + sum);

//        B2: tinh tong cac so chan tu 1 -> 100
//        cach 1:
//        dk bat dau vong lap: iterator = 1
//        dk di vao vong lap: iterator <= n thi di vao vong lap
//        logic dung vong lap: iterator = iterator + 1
//        int sum1 = 0;
//        for(int iterator = 1; iterator <= 100; iterator++) {
//            if(iterator % 2 == 0) {
//                sum1 = sum1 + iterator;
////                sum1 += iterator
//            }
//        }
//        System.out.println("Tong so chan la: " + sum1);

//        cach 2:
//        dk bat dau vong lap: iterator = 2
//        dk di vao vong lap: iterator <= n thi di vao vong lap
//        logic dung vong lap: iterator = iterator + 2 hoac iterator += 2
//        "iterator" viet tat la "i"
//        VE NHA LAM NHE ^^......

//        BAI 3: in bang cuu chuong
//        input: nhap voi n la bang cuu chuong thu n (vd bang cuu chuong 5)
//        output: in ra bang cuu chuong thu n
//        process:
//        for
//        dk bat dau vong lap: iterator = 1
//        dk di vao vong lap: iterator <= 10
//        logic dung vong lap: iterator++
//        5x1 = 5
//        5x2 = 10
//        ...
//        5x10 = 50
//        for (int i = 1; i <= 10; i++) {
//            System.out.println("5 x " + i + " = " + 5 * i);
//        }
    }
}

