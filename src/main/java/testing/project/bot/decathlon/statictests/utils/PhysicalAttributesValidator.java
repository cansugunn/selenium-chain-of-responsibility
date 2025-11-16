package testing.project.bot.decathlon.statictests.utils;

public class PhysicalAttributesValidator {
    public static boolean isValidHeight(int height) {
        return height >= 80 && height <= 255;
    }

    public static boolean isValidWeight(int weight) {
        return weight >= 20 && weight <= 300;
    }
}
