package entities;

public abstract class UpperClothing extends Clothing {

    private double sleeveLength;
    private double chestWidth;
    private double shoulderWidth;

    protected UpperClothing(String name, double price, String size, double sleeveLength, double chestWidth, double shoulderWidth) {
        super(name, price, size);
        this.sleeveLength = sleeveLength;
        this.chestWidth = chestWidth;
        this.shoulderWidth = shoulderWidth;
    }

    public double getSleeveLength() {
        return this.sleeveLength;
    }

    public double getChestWidth() {
        return this.chestWidth;
    }

    public double getShoulderWidth() {
        return this.shoulderWidth;
    }

    public void setSleeveLength(double value) {
        this.sleeveLength = value;
    }

    public void setChestWidth(double value) {
        this.chestWidth = value;
    }

    public void setShoulderWidth(double value) {
        this.shoulderWidth = value;
    }

    public boolean fits(double chestWidth, double shoulderWidth, double sleeveLength) {
        return this.chestWidth == chestWidth && this.shoulderWidth == shoulderWidth && this.sleeveLength == sleeveLength;
    }

    public double calcAlterationPrice(double targetLength, double pricePerCm) {
        return (this.sleeveLength - targetLength) * pricePerCm;
    }

    public boolean isLongSleeve() {
        return this.sleeveLength > 15;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nДлина рукавов: %.2f, ширина груди: %.2f, ширина плеч: %.2f",
            this.sleeveLength, this.chestWidth, this.shoulderWidth);
    }
}