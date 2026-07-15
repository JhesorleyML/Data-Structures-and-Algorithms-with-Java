public class Shoe {
    String brand;
    String color;
    int size;

    public Shoe(String brand, String color, int size) {
        this.brand = brand;
        this.color = color;
        this.size = size;
    }

    @Override
    public String toString() {
        String str = String.format("Brand: %s Color: %s Size: %d", brand, color,
                size);
        return str;
    }
}
