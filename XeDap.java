// Lớp cha
class XeDap {
    public void run() {
        System.out.println("Xe đạp chạy bằng sức người");
    }
}

// Lớp con
class XeDapDien extends XeDap {
    @Override
    public void run() {
        System.out.println("Xe đạp điện chạy bằng pin");
    }
}

// Chạy chương trình
public class Main {
    public static void main(String[] args) {
        XeDap x1 = new XeDap();
        XeDap x2 = new XeDapDien();  // đa hình

        x1.run();
        x2.run();
    }
}