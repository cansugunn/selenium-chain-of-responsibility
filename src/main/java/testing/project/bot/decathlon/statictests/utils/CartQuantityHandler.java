package testing.project.bot.decathlon.statictests.utils;

public class CartQuantityHandler {

    public static int handleQuantityInput(String input, int previousValidQuantity) {
        try {
            int quantity = Integer.parseInt(input);

            if (quantity < 1) {
                return previousValidQuantity; // if 0 or negative, return the previous valid value
            } else if (quantity > 25) {
                return 25; // if above upper limit, set to 25
            } else {
                return quantity; // if valid range, accept the input
            }
        } catch (NumberFormatException e) {
            return previousValidQuantity; // if not a number, keep the previous valid value
        }
    }
}
