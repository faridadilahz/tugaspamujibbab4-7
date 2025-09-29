public class DVD extends Product {
    private int duration;     // durasi dalam menit
    private int ageRating;    // nilai usia
    private String studio;

    public DVD(int itemNumber, String productName, int unitsAvailable, double unitPrice,
               int duration, int ageRating, String studio) {
        super(itemNumber, productName, unitsAvailable, unitPrice);
        this.duration = duration;
        this.ageRating = ageRating;
        this.studio = studio;
    }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public int getAgeRating() { return ageRating; }
    public void setAgeRating(int ageRating) { this.ageRating = ageRating; }

    public String getStudio() { return studio; }
    public void setStudio(String studio) { this.studio = studio; }

    // Override inventory value (tambah biaya 5%)
    @Override
    public double getInventoryValue() {
        return super.getInventoryValue() * 1.05;
    }

    @Override
    public String toString() {
        return "Item Number : " + getItemNumber() +
               "\nNama : " + getProductName() +
               "\nDurasi Film : " + duration +
               "\nNilai Usia : " + ageRating +
               "\nStudio Film : " + studio +
               "\nJumlah yang tersedia : " + getUnitsAvailable() +
               "\nHarga : " + getUnitPrice() +
               "\nNilai Persediaan : " + getInventoryValue() +
               "\nStatus Produk : " + (isActive() ? "Aktif" : "Dihentikan");
    }
}
