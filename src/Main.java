import entities.Clothing;
import entities.LowerClothing;
import entities.UpperClothing;
import factories.ClassicClothingFactory;
import factories.ClothingFactory;
import factories.SportClothingFactory;

public class Main {

    public static void main(String[] args) {
        ClothingFactory factory = new SportClothingFactory("M", 1500, 2500);
        demonstrateFactory(factory);

        factory = new ClassicClothingFactory("L", 3000, 4500);
        demonstrateFactory(factory);
    }

    private static void demonstrateFactory(ClothingFactory factory) {
        UpperClothing upper = factory.createUpperClothing();
        LowerClothing lower = factory.createLowerClothing();

        Clothing[] outfit = {upper, lower};
        System.out.println("Комплект одежды:");
        for (Clothing item : outfit) {
            System.out.println(item);
        }

        upper.applyDiscount(10);
        lower.increasePrice(5);

        System.out.println("Цена верхней одежды со скидкой: " + upper.getPrice());
        System.out.println("Цена нижней одежды с наценкой: " + lower.getPrice());
        System.out.println("Подходит ли размер M: " + upper.matchesSize("M"));
        System.out.println("Длинный рукав: " + upper.isLongSleeve());
        System.out.println("Не менее 3 карманов: " + lower.hasEnoughPockets(3));
        System.out.println();
    }
}