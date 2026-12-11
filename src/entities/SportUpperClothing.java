package entities;

public final class SportUpperClothing extends UpperClothing {

    private boolean moistureWicking;
    private boolean ventilationPanels;
    private double stretchPercent;

    public SportUpperClothing(double price, String size, double sleeveLength,
                             double chestWidth, double shoulderWidth,
                             boolean moistureWicking, boolean ventilationPanels,
                             double stretchPercent) {
        super("Спортивная футболка", price, size, sleeveLength, chestWidth, shoulderWidth);
        this.moistureWicking = moistureWicking;
        this.ventilationPanels = ventilationPanels;
        setStretchPercent(stretchPercent);
    }

    public boolean isMoistureWicking() {
        return this.moistureWicking;
    }

    public boolean hasVentilationPanels() {
        return this.ventilationPanels;
    }

    public double getStretchPercent() {
        return this.stretchPercent;
    }

    public void setMoistureWicking(boolean value) {
        this.moistureWicking = value;
    }

    public void setVentilationPanels(boolean value) {
        this.ventilationPanels = value;
    }

    public void setStretchPercent(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("Invalid stretch percent");
        }
        this.stretchPercent = value;
    }

    public boolean isSuitableForIntenseTraining() {
        return this.moistureWicking && this.ventilationPanels;
    }

    public double calcStretchedChestWidth() {
        return getChestWidth() * (1 + this.stretchPercent / 100);
    }

    public boolean canStretchToChestWidth(double width) {
        return width >= getChestWidth() && width <= calcStretchedChestWidth();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
            "\nОтвод влаги: %b, вентиляция: %b, растяжимость: %.2f%%",
            this.moistureWicking, this.ventilationPanels, this.stretchPercent);
    }
}