package factories;

import entities.Clothing;
import entities.SportUpperClothing;
import entities.SportLowerClothing;
import entities.LowerClothing;
import entities.UpperClothing;
import java.util.ArrayList;
import java.util.List;

public class SportClothingFactory implements ClothingFactory {

    private String size;
    private double upperPrice;
    private double lowerPrice;

    public SportClothingFactory(String size, double upperPrice, double lowerPrice) {
        this.size = size;
        this.upperPrice = upperPrice;
        this.lowerPrice = lowerPrice;
    }

    public String getSize() {
        return this.size;
    }

    public double getUpperPrice() {
        return this.upperPrice;
    }

    public double getLowerPrice() {
        return this.lowerPrice;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setUpperPrice(double price) {
        this.upperPrice = price;
    }

    public void setLowerPrice(double price) {
        this.lowerPrice = price;
    }

    @Override
    public UpperClothing createUpperClothing() {
        return createUpperClothing(12, 50, 45);
    }

    @Override
    public LowerClothing createLowerClothing() {
        return createLowerClothing(2, 52, 100);
    }

    public UpperClothing createUpperClothing(double sleeveLength, double chestWidth, double shoulderWidth) {
        return new SportUpperClothing(this.upperPrice, this.size,
            sleeveLength, chestWidth, shoulderWidth, true, true, 15);
    }

    public LowerClothing createLowerClothing(int pocketCount, double hipWidth, double legLength) {
        return new SportLowerClothing(this.lowerPrice, this.size,
            pocketCount, hipWidth, legLength, true, true, 10);
    }

    public List<Clothing> createOutfits(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        List<Clothing> items = new ArrayList<>();
        for (int i = 0; i < amount; ++i) {
            items.add(createUpperClothing());
            items.add(createLowerClothing());
        }
        return items;
    }
}