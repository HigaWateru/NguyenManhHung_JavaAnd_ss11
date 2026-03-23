package entity;

public class Bed {
    private int bed_id;
    private String status;

    public Bed(int bed_id, String status) {
        this.bed_id = bed_id;
        this.status = status;
    }

    public int getBed_id() {
        return bed_id;
    }

    public void setBed_id(int bed_id) {
        this.bed_id = bed_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
