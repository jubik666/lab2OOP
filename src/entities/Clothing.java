package entities;

public abstract class Clothing {

    private String name;
    private double price;
    private String size;

    public Clothing(String name, double price, String size) {
        this.name = name;
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
        this.size = size;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public String getSize() {
        return this.size;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Invalid discount");
        }
        setPrice(this.price - this.price * percent / 100);
    }

    public void increasePrice(double percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Percent cannot be negative");
        }
        setPrice(this.price + this.price * percent / 100);
    }

    public boolean matchesSize(String size) {
        return size.equals(this.size);
    }

    @Override
    public String toString() {
        return String.format("Тип одежды: %s, стоимость: %.2f рублей, размер: %s", this.name, this.price, this.size);
    }
}