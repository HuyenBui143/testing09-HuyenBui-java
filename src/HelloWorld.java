
import java.util.Locale;
import java.util.Scanner;

public class HelloWorld {
            public static void main(String[] args) {
//      println (print and line): in ra ngoai mam hinh va xuong dong
                System.out.println("Hello World");

                System.out.println("Hello " + "Testing09");

//        1. Khai bao bien
//        - So (so nguyen, so thuc)
//        - Chuoi (string)
//        Cach khai bao bien;
//        <kieu du lieu> <ten bien> = <du lieu>;
                int number1 = 10;
                int number2 = 20;

                float number3 = 3.5f ;
                double number4 = 7.0f;

        String string1 = "Hello World";
        String string2 = "testing09";

        boolean bool1 = true;
        boolean bool2 = false;

        System.out.println(number3);
//        chuoi + so => println se tu dong convert tu so -> chuoi
//        vd: 10 => "10"
        System.out.println(string1 + number1);

//        Nhap gia tri tu ban phim
//        => Scanner (doi tuong cua java, ho tro nhap value tu ban phim)
//        Khai bao doi tuong Scanner
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
//        System.out.println("Please enter a number: ");
//        int number6 = scanner.nextInt();
//        System.out.println("so ban nhap la " + number6);

//        System.out.println("Moi ban nhap so thuc: ");
//        float number7 = scanner.nextFloat();
//        System.out.println("So thuc ban nhap la: " + number7);

//        System.out.println("moi ban nhap chuoi: ");
//        String string9 = scanner.nextLine();
//        System.out.println("chuoi ban nhap la: " + string9);

//      phep tinh +, -, *, / (chia lay nguyen), % (chia lay du)
//        di chung voi bien (variable)
//        +
//        cach 1:
//        int number8 = 10;
//        int number9 = 20;
//        int result = number8 + number9;
//        System.out.println("Ket qua cong 2 so la " + result);
//        cach 2:
//        int number8 = 10;
//        int number9 = 20;
//        int result = number8 + number9;
//        System.out.println("Ket qua cong 2 so la " + (number8 + number9)) ;

//        -
//        cach 1:
//        int number10 = 30;
//        int number11 = 20;
//        int result1 = number10 - number11;
//        System.out.println("Ket qua tru 2 so la " + result1);
//        cach 2: tuong tu nhu phep +
//        ....

//        *
//        int number12 = 68;
//        int number13 = 79;
//        int result2 = number12 * number13;
//        System.out.println("Ket qua nhan 2 so la " + result2);

//        chia lay nguyen (/)
        int number14 = 80;
        int number15 = 7;
        int result3 = number14 / number15;
        System.out.println("Ket qua chia lay nguyen la " + result3);

//        chia lay du (%)
        int result4 = number14 % number15;
        System.out.println("Ket qua chia lay phan du la " + result4);

//        result = number1 + number2
        int number16 = 10;
        System.out.println("Before number16: "+ number16);
        number16++; // number16 = number16 + 1
        System.out.println("After number16: " + number16);

//        number16++: gan gia tri hien tai cua number16 (11)
//        va gan vao bien number17 (11)
//        va tang gia tri number16 len 1 don vi

//        ++number16: tang gia tri number16 len 1 don vi (12)
//        va gan gia tri moi nay cho number17 (12); "-" cung vay
        int number17 = number16++;
        System.out.println("After number17: " + number17);
        System.out.println(number16);

//        result +=2 => result = result + 2
//        result -=5 => result = result -5

//        true - false
//        (>, >=, <, <=, == (ss bang), !=(khac nhau))
//        phai di kem voi keyword if-else
//        Ket qua cua phep so sanh la boolean
        int number18 = 30;
        int number19 = 20;
        boolean check1 = number18 > number19;
        boolean check2 = number18 < number19;
        boolean check3 = number18 == number19;
        boolean check4 = number18 != number19;
        System.out.println(check1);
        System.out.println(check2);
        System.out.println(check3);
        System.out.println(check4);
    }
}
