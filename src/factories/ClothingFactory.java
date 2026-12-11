package factories;

import entities.LowerClothing;
import entities.UpperClothing;

public interface ClothingFactory {

    UpperClothing createUpperClothing();

    LowerClothing createLowerClothing();
}