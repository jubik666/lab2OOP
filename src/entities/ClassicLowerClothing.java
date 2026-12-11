package entities;

public final class ClassicLowerClothing extends LowerClothing {

    private int beltLoopCount;
    private double hemAllowance;
    private boolean pressedCrease;

    public ClassicLowerClothing(double price, String size, int pocketCount,
                               double hipWidth, double legLength,
                               int beltLoopCount, double hemAllowance,
                               boolean pressedCrease) {
        super("Классические брюки", price, size, pocketCount, hipWidth, legLength);
        setBeltLoopCount(beltLoopCount);
        setHemAllowance(hemAllowance);
        this.pressedCrease = pressedCrease;
    }

    public int getBeltLoopCount() {
        return this.beltLoopCount;
    }

    public double getHemAllowance() {
        return this.hemAllowance;
    }

    public boolean hasPressedCrease() {
        return this.pressedCrease;
    }

    public void setBeltLoopCount(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Belt loop count cannot be negative");
        }
        this.beltLoopCount = value;
    }

    public void setHemAllowance(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("Invalid hem allowance");
        }
        this.hemAllowance = value;
    }

    public void setPressedCrease(boolean value) {
        this.pressedCrease = value;
    }

    public boolean supportsBelt(int minimumLoops) {
        return minimumLoops > 0 && this.beltLoopCount >= minimumLoops;
    }

    public boolean canLengthenTo(double targetLength) {
        return Double.isFinite(targetLength) && targetLength >= getLegLength()
            && targetLength - getLegLength() <= this.hemAllowance;
    }

    public void lengthenTo(double targetLength) {
        if (!canLengthenTo(targetLength)) {
            throw new IllegalArgumentException("Invalid target length");
        }
        double difference = targetLength - getLegLength();
        setLegLength(targetLength);
        setHemAllowance(this.hemAllowance - difference);
    }

    public boolean isReadyForFormalWear(int minimumLoops) {
        return this.pressedCrease && supportsBelt(minimumLoops);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nШлёвки для ремня: %d, запас длины: %.2f, стрелки: %b",
            this.beltLoopCount, this.hemAllowance, this.pressedCrease);
    }
}