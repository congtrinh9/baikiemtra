public class Main {
    public static void main(String[] args) {
        Warehouse w = new Warehouse();

        System.out.println(w.addProduct(0, new Product(1, "iphone 15", 25000000, 10)));
        System.out.println(w.addProduct(0, new Product(2, "TV", 15000000, 5)));
        System.out.println(w.addProduct(1, new Product(3, "Laptop", 30000000, 3)));

        System.out.println("\n=== Tìm kiếm ===");
        w.searchByName("iphone");

        System.out.println("\n=== Xóa ===");
        w.deleteById(2);

        System.out.println("\n=== Sắp xếp ===");
        w.sortByPriceDesc();

        System.out.println("\n=== Thống kê ===");
        w.statistic();
    }
}
