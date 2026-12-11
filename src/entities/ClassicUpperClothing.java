package entities;

public final class ClassicUpperClothing extends UpperClothing {

    private double collarSize;
    private int spareButtonCount;
    private boolean cufflinksRequired;

    public ClassicUpperClothing(double price, String size, double sleeveLength,
                               double chestWidth, double shoulderWidth,
                               double collarSize, int spareButtonCount,
                               boolean cufflinksRequired) {
        super("Классическая рубашка", price, size, sleeveLength, chestWidth, shoulderWidth);
        setCollarSize(collarSize);
        setSpareButtonCount(spareButtonCount);
        this.cufflinksRequired = cufflinksRequired;
    }

    public double getCollarSize() {
        return this.collarSize;
    }

    public int getSpareButtonCount() {
        return this.spareButtonCount;
    }

    public boolean isCufflinksRequired() {
        return this.cufflinksRequired;
    }

    public void setCollarSize(double value) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException("Invalid collar size");
        }
        this.collarSize = value;
    }

    public void setSpareButtonCount(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Button count cannot be negative");
        }
        this.spareButtonCount = value;
    }

    public void setCufflinksRequired(boolean value) {
        this.cufflinksRequired = value;
    }

    public boolean fitsCollar(double size) {
        return this.collarSize == size;
    }

    public boolean canReplaceButtons(int count) {
        return count >= 0 && this.spareButtonCount >= count;
    }

    public void replaceButtons(int count) {
        if (!canReplaceButtons(count)) {
            throw new IllegalArgumentException("Invalid replacement count");
        }
        setSpareButtonCount(this.spareButtonCount - count);
    }

    public boolean canWearWithoutCufflinks() {
        return !this.cufflinksRequired;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nРазмер воротника: %.2f, запасные пуговицы: %d, нужны запонки: %b",
            this.collarSize, this.spareButtonCount, this.cufflinksRequired);
    }
}