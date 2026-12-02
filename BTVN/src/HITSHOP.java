import model.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class HITSHOP {
    private static final Scanner sc = new Scanner(System.in);
    private static final ProductService khoSanPham = new ProductServiceImpl();
    private static final OrderService quanLyDonHang = new OrderServiceImpl(sc);

    public static void main(String[] args) {
        int luaChon = -1;

        do {
            hienthiMenu();
            try {
                luaChon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so nguyen hop le!");
                continue;
            }

            switch (luaChon) {
                case 1:
                    try {
                        taoHang();
                    } catch (RuntimeException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 2:
                    quanLyDonHang.printOrders();
                    break;
                case 3:
                    System.out.print("Nhap ma don hang muon cap nhat: ");
                    String maCanSua = sc.nextLine().trim();
                    try {
                        quanLyDonHang.updateOrder(maCanSua);
                    } catch (RuntimeException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Nhap ma don hang muon xoa: ");
                    String maCanXoa = sc.nextLine().trim();
                    try {
                        quanLyDonHang.deleteOrder(maCanXoa);
                    } catch (RuntimeException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 5:
                    ktra();
                    break;
                case 6:
                    try {
                        thanhToan();
                    } catch (RuntimeException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 7:
                    try {
                        OrderFileStore.ghiFile(((OrderServiceImpl) quanLyDonHang).getOrders());
                        System.out.println("Da luu danh sach don hang ra file thanh cong!");
                    } catch (IOException e) {
                        System.out.println("Loi khi luu du lieu ra file: " + e.getMessage());
                    }
                    break;
                case 8:
                    try {
                        OrderFileStore.docfile();
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh. Hen gap lai!");
                    break;
                default:
                    System.out.println("Lua chon khong ton tai, vui long chon lai!");
            }
        } while (luaChon != 0);
    }

    private static void hienthiMenu() {
        System.out.println("\n========== QUAN LY CUA HANG HITSHOP ==========");
        System.out.println("1. Tao don hang moi");
        System.out.println("2. Hien thi tat ca don hang");
        System.out.println("3. Cap nhat don hang theo ma");
        System.out.println("4. Xoa don hang theo ma");
        System.out.println("5. Kiem tra muc gia san pham");
        System.out.println("6. Thanh toan don hang");
        System.out.println("7. Xuat danh sach don hang ra file");
        System.out.println("8. Doc du lieu don hang tu file");
        System.out.println("0. Thoat");
        System.out.print("Moi ban chon chuc nang: ");
    }
    private static void taoHang() {
        System.out.print("Nhap ma khach hang: ");
        String idKhach = sc.nextLine();
        System.out.print("Nhap ho ten khach hang: ");
        String hoTenKhach = sc.nextLine();
        System.out.print("Nhap so dien thoai: ");
        String soDienThoai = sc.nextLine();
        Customer customer = new Customer(idKhach, hoTenKhach, soDienThoai);
        System.out.print("Nhap ma don hang: ");
        String maDH = sc.nextLine();
        Order donHang = new Order(maDH, customer);
        System.out.print("Nhap so loai san pham: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n <= 0) {
            throw new IllegalArgumentException("So loai san pham phai lon hon 0!");
        }
        for (int i= 1;i<=n;i++) {
            System.out.println("Chọn loại sản phẩm");
            System.out.println("1.Product");
            System.out.println("2.Book");
            System.out.println("3.Cake");
            System.out.print("Chọn loại: ");
            int loaisp = Integer.parseInt(sc.nextLine());
            System.out.print("Nhập id: ");
            String id = sc.nextLine();
            System.out.print("Nhập tên sản phẩm: ");
            String name = sc.nextLine();
            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine());
            System.out.print("Nhập tồn kho: ");
            int stock = Integer.parseInt(sc.nextLine());
            Product sp = null;;
            switch (loaisp) {
                case 1:
                    sp = new GeneralProduct(id,name,price,stock);
                    break;
                case 2:
                    System.out.print("Tac gia: ");
                    String tacGia = sc.nextLine().trim();
                    sp = new Book(id,name,price,stock, tacGia);
                    break;
                case 3:
                    System.out.print("Thuong hieu: ");
                    String hangSanXuat = sc.nextLine().trim();
                    sp = new Cake(id,name,price,stock, hangSanXuat);
                    break;
                default:
                    throw new IllegalArgumentException("Nhom san pham khong hop le!");
            }
            System.out.print("So luong dat mua: ");
            int soLuongMua = Integer.parseInt(sc.nextLine().trim());
            sp.decreaseStock(soLuongMua);
            CartItem mucGioHang = new CartItem(sp, soLuongMua);
            khoSanPham.addProduct(sp);
            donHang.addItem(mucGioHang);
        }
        quanLyDonHang.addOrder(donHang);
        System.out.println("Tao don hang thanh cong! Tong thanh tien: " + donHang.getTotal());
    }
    private static void ktra() {
        System.out.print("Nhap ma san pham can tra cuu: ");
        String maSp = sc.nextLine().trim();
        try {
            Product spTimThay = khoSanPham.findById(maSp);
            System.out.println("Thong tin: " + spTimThay.getDescription());
            if (spTimThay.isExpensive()) {
                System.out.println("Ket luan: San pham thuoc phan khuc gia cao (dat).");
            } else {
                System.out.println("Ket luan: San pham co muc gia binh thuong (khong dat).");
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void thanhToan() {
        System.out.print("Nhap ma don hang can thanh toan: ");
        String maDonHang = sc.nextLine().trim();
        System.out.println("1. Vi dien tu MoMo");
        System.out.println("2. Ngan hang HITBank");
        System.out.print("Chon phuong thuc thanh toan: ");
        int phuongThuc = Integer.parseInt(sc.nextLine().trim());
        PaymentService congThanhToan;
        switch (phuongThuc) {
            case 1:
                congThanhToan = new MoMoPaymentSevices();
                break;
            case 2:
                congThanhToan = new BankPaymentServices();
                break;
            default:
                throw new IllegalArgumentException("Phuong thuc thanh toan khong duoc ho tro!");
        }
        congThanhToan.pay(maDonHang);
    }
}
