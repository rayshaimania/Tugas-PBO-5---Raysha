public class Person {
    // Atribut privat sesuai prinsip Emcapsulation
    private String name;
    private String address;

    // Constructor untuk inisialisasi nama dan alamat
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getter untuk mengambil nama
    public String getName() {
        return name;
    }

    // Getter untuk mengambil alamat
    public String getAddress() {
        return address;
    }

    // Setter untuk mengubah alamat
    public void setAddress(String address) {
        this.address = address;
    }

    // Method toString untuk mencetak format "name(address)"
    @Override
    public String toString() {
        return name + "(" + address + ")";
    }
}
