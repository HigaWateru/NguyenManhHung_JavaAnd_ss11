package entity;

public class Doctor {
    private int id;
    private String name;
    private int specialtyId;

    public Doctor(String name, int specialtyId) {
        this.name = name;
        this.specialtyId = specialtyId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSpecialtyId() {
        return specialtyId;
    }

    public void setSpecialtyId(int specialtyId) {
        this.specialtyId = specialtyId;
    }
}
