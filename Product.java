class Product {
    int id;
    String name;
    double price;
    int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = formatName(name);
        this.price = price;
        this.quantity = quantity;
    }

    public static String formatName(String name) {
        if (name == null) return "";
        name = name.trim().toLowerCase();
        if (name.isEmpty()) return "";

        String[] words = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1))
              .append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product other = (Product) obj;
        return id == other.id && name.equalsIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id)
          .append(" | Name: ").append(name)
          .append(" | Price: ").append(price)
          .append(" | Quantity: ").append(quantity);
        return sb.toString();
    }
}
