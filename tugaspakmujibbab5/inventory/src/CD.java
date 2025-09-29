public class CD extends Product {
    private String artist;
    private int numSongs;
    private String label;

    public CD(int itemNumber, String productName, int unitsAvailable, double unitPrice,
              String artist, int numSongs, String label) {
        super(itemNumber, productName, unitsAvailable, unitPrice);
        this.artist = artist;
        this.numSongs = numSongs;
        this.label = label;
    }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public int getNumSongs() { return numSongs; }
    public void setNumSongs(int numSongs) { this.numSongs = numSongs; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    @Override
    public String toString() {
        return "Item Number : " + getItemNumber() +
               "\nNama : " + getProductName() +
               "\nArtis : " + artist +
               "\nLagu di Album : " + numSongs +
               "\nLabel Rekaman : " + label +
               "\nJumlah yang tersedia : " + getUnitsAvailable() +
               "\nHarga : " + getUnitPrice() +
               "\nNilai Persediaan : " + getInventoryValue() +
               "\nStatus Produk : " + (isActive() ? "Aktif" : "Dihentikan");
    }
}
