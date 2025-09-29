public class Product {
    private int itemNumber;
    private String productName;
    private int unitsAvailable;
    private double unitPrice;
    private boolean active = true;

    public Product(int itemNumber, String productName, int unitsAvailable, double unitPrice) {
        this.itemNumber = itemNumber;
        this.productName = productName;
        this.unitsAvailable = unitsAvailable;
        this.unitPrice = unitPrice;
    }

    // getter
    public int getItemNumber() { return itemNumber; }
    public String getProductName() { return productName; }
    public int getUnitsAvailable() { return unitsAvailable; }
    public double getUnitPrice() { return unitPrice; }
    public boolean isActive() { return active; }

    public void setActive(boolean active) { this.active = active; }

    // hitung nilai persediaan (umum, tanpa biaya tambahan)
    public double getInventoryValue() {
        return unitsAvailable * unitPrice;
    }

    public void addToInventory(int jumlah) {
        if (!active) {
            System.out.println("Produk ini sudah dihentikan, tidak bisa menambah persediaan!");
            return;
        }
        this.unitsAvailable += jumlah;
    }

    public void deductFromInventory(int jumlah) {
        if (jumlah <= unitsAvailable) {
            this.unitsAvailable -= jumlah;
        }
    }

    @Override
    public String toString() {
        return "Nomor Item : " + itemNumber +
               "\nNama : " + productName +
               "\nJumlah yang tersedia : " + unitsAvailable +
               "\nHarga : " + unitPrice +
               "\nNilai Persediaan : " + getInventoryValue() +
               "\nStatus Produk : " + (active ? "Aktif" : "Dihentikan");
    }
}
