package entities;

public final class SportLowerClothing extends LowerClothing {

    private boolean elasticWaistband;
    private boolean zipPockets;
    private double stretchPercent;

    public SportLowerClothing(double price, String size, int pocketCount,
                             double hipWidth, double legLength,
                             boolean elasticWaistband, boolean zipPockets,
                             double stretchPercent) {
        super("Спортивные штаны", price, size, pocketCount, hipWidth, legLength);
        this.elasticWaistband = elasticWaistband;
        this.zipPockets = zipPockets;
        setStretchPercent(stretchPercent);
    }

    public boolean hasElasticWaistband() {
        return this.elasticWaistband;
    }

    public boolean hasZipPockets() {
        return this.zipPockets;
    }

    public double getStretchPercent() {
        return this.stretchPercent;
    }

    public void setElasticWaistband(boolean value) {
        this.elasticWaistband = value;
    }

    public void setZipPockets(boolean value) {
        this.zipPockets = value;
    }

    public void setStretchPercent(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("Invalid stretch percent");
        }
        this.stretchPercent = value;
    }

    public boolean canSecureItems(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        return count == 0 || (this.zipPockets && hasEnoughPockets(count));
    }

    public double calcStretchedHipWidth() {
        return getHipWidth() * (1 + this.stretchPercent / 100);
    }

    public boolean isSuitableForTraining() {
        return this.elasticWaistband && this.stretchPercent > 0;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nЭластичный пояс: %b, карманы на молнии: %b, растяжимость: %.2f%%",
            this.elasticWaistband, this.zipPockets, this.stretchPercent);
    }
}