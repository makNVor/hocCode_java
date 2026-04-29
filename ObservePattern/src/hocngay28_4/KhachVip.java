package hocngay28_4;

public class KhachVip {
    public KhachVip(String ten) {
        this.ten = ten;
    }

    @Override
    public void receive(String message) {
        System.out.println("Vip" + ten + "nhan thong bao:" + message);
    }
}
