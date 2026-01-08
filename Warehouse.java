class Warehouse {
    private static final int MAX_CATEGORY = 5;
    private static final int MAX_PRODUCT = 20;

    private Product[][] products = new Product[MAX_CATEGORY][MAX_PRODUCT];
    private int[] counts = new int[MAX_CATEGORY];

    public String addProduct(int categoryId, Product p) {
        StringBuilder sb = new StringBuilder();

        if (counts[categoryId] >= MAX_PRODUCT)
            return "Danh mục đã đầy, không thể thêm sản phẩm";

        for (int i = 0; i < counts[categoryId]; i++) {
            if (products[categoryId][i].equals(p))
                return "Sản phẩm đã tồn tại trong danh mục";
        }

        products[categoryId][counts[categoryId]++] = p;
        return "Đã thêm sản phẩm " + p.name + " vào danh mục " + categoryId;
    }

    public void searchByName(String keyword) {
        boolean found = false;
        keyword = keyword.toLowerCase();

        for (int i = 0; i < MAX_CATEGORY; i++)
            for (int j = 0; j < counts[i]; j++)
                if (products[i][j].name.toLowerCase().contains(keyword)) {
                    System.out.println(products[i][j]);
                    found = true;
                }

        if (!found) System.out.println("Không tìm thấy sản phẩm phù hợp");
    }

    public void deleteById(int id) {
        for (int i = 0; i < MAX_CATEGORY; i++)
            for (int j = 0; j < counts[i]; j++)
                if (products[i][j].id == id) {
                    for (int k = j; k < counts[i] - 1; k++)
                        products[i][k] = products[i][k + 1];
                    products[i][--counts[i]] = null;
                    System.out.println("Đã xóa sản phẩm ID: " + id);
                    return;
                }

        System.out.println("Không tìm thấy sản phẩm cần xóa");
    }

    public void sortByPriceDesc() {
        int total = 0;
        for (int c : counts) total += c;

        Product[] arr = new Product[total];
        int idx = 0;
        for (int i = 0; i < MAX_CATEGORY; i++)
            for (int j = 0; j < counts[i]; j++)
                arr[idx++] = products[i][j];

        quickSort(arr, 0, arr.length - 1);

        for (Product p : arr) System.out.println(p);
    }

    private void quickSort(Product[] arr, int l, int r) {
        if (l >= r) return;
        double pivot = arr[(l + r) / 2].price;
        int i = l, j = r;

        while (i <= j) {
            while (arr[i].price > pivot) i++;
            while (arr[j].price < pivot) j--;
            if (i <= j) {
                Product t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                i++; j--;
            }
        }
        quickSort(arr, l, j);
        quickSort(arr, i, r);
    }

    public void statistic() {
        double[] total = new double[MAX_CATEGORY];
        for (int i = 0; i < MAX_CATEGORY; i++)
            for (int j = 0; j < counts[i]; j++)
                total[i] += products[i][j].price * products[i][j].quantity;

        int max = 0;
        System.out.println("Danh mục | Tổng giá trị");
        for (int i = 0; i < MAX_CATEGORY; i++) {
            System.out.println(i + "        | " + (long) total[i]);
            if (total[i] > total[max]) max = i;
        }
        System.out.println("Danh mục có giá trị lớn nhất: " + max);
    }
}
