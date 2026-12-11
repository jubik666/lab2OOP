package entities;

public abstract class LowerClothing extends Clothing {

    private int pocketCount;
    private double hipWidth;
    private double legLength;

    protected LowerClothing(String name, double price, String size, int pocketCount, double hipWidth, double legLength) {
        super(name, price, size);
        this.pocketCount = pocketCount;
        this.hipWidth = hipWidth;
        this.legLength = legLength;
    }

    public int getPocketCount() {
        return this.pocketCount;
    }

    public double getHipWidth() {
        return this.hipWidth;
    }

    public double getLegLength() {
        return this.legLength;
    }

    public void setPocketCount(int value) {
        this.pocketCount = value;
    }

    public void setHipWidth(double value) {
        this.hipWidth = value;
    }

    public void setLegLength(double value) {
        this.legLength = value;
    }

    public boolean hasEnoughPockets(int count) {
        return this.pocketCount >= count;
    }

    public boolean fits(double hipWidth, double legLength) {
        return this.hipWidth == hipWidth && this.legLength == legLength;
    }

    public double calcAlterationPrice(double targetLength, double pricePerCm) {
        return (this.legLength - targetLength) * pricePerCm;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nКоличество карманов: %d, ширина в бёдрах: %.2f, длина штанины: %.2f",
            this.pocketCount, this.hipWidth, this.legLength);
    }
}