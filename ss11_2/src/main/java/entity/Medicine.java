package entity;

public class Medicine {
    private int id, stock;
    private String medicine_name;

    public Medicine(int id, int stock, String medicine_name) {
        this.id = id;
        this.stock = stock;
        this.medicine_name = medicine_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getMedicine_name() {
        return medicine_name;
    }

    public void setMedicine_name(String medicine_name) {
        this.medicine_name = medicine_name;
    }

    @Override
    public String toString() {
        return "Pharmacy{" +
                "id=" + id +
                ", medicine_name='" + medicine_name + '\'' +
                ", stock=" + stock +
                '}';
    }
}
