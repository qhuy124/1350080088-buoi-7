import java.util.Scanner;

class Bank {
    public int getInterest() {
        return 0;
    }
}

class SBI extends Bank {
    @Override
    public int getInterest() {
        return 8;
    }
}

class ICICI extends Bank {
    @Override
    public int getInterest() {
        return 7;
    }
}

class AXIS extends Bank {
    @Override
    public int getInterest() {
        return 9;
    }
}

public class MainBank {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = null;

        System.out.println("Chọn ngân hàng:");
        System.out.println("1. SBI");
        System.out.println("2. ICICI");
        System.out.println("3. AXIS");
        System.out.print("Nhập lựa chọn: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                bank = new SBI();
                break;
            case 2:
                bank = new ICICI();
                break;
            case 3:
                bank = new AXIS();
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                sc.close();
                return;
        }

        System.out.println("Lãi suất là: " + bank.getInterest() + "%");

        sc.close();
    }
}