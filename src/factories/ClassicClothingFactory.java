package factories;

import entities.Clothing;
import entities.ClassicUpperClothing;
import entities.ClassicLowerClothing;
import entities.LowerClothing;
import entities.UpperClothing;
import java.util.ArrayList;
import java.util.List;

public class ClassicClothingFactory implements ClothingFactory {

    private String size;
    private double upperPrice;
    private double lowerPrice;

    public ClassicClothingFactory(String size, double upperPrice, double lowerPrice) {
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
        return createUpperClothing(65, 52, 46);
    }

    @Override
    public LowerClothing createLowerClothing() {
        return createLowerClothing(4, 50, 105);
    }

    public UpperClothing createUpperClothing(double sleeveLength, double chestWidth, double shoulderWidth) {
        return new ClassicUpperClothing(this.upperPrice, this.size,
            sleeveLength, chestWidth, shoulderWidth, 40, 2, false);
    }

    public LowerClothing createLowerClothing(int pocketCount, double hipWidth, double legLength) {
        return new ClassicLowerClothing(this.lowerPrice, this.size,
            pocketCount, hipWidth, legLength, 6, 4, true);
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