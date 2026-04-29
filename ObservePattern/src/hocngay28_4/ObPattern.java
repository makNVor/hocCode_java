package hocngay28_4;

public class ObPattern {

    public static void main(String[] args) {
        // Lập trình hiện thực bài toán truyền sự kiện giảm giá của cửa hàng cho
        // các khách hàng VIP
        CuaHang shop = new CuaHang();
        KhachVip vip1 = new KhachVip("nam");
        KhachVip vip2 = new KhachVip("vy");

        shop.notifyAllVip("discount 50%");
        

     }
}
