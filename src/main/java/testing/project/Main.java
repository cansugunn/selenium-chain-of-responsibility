package testing.project;

import testing.project.bot.Bot;
import testing.project.bot.decathlon.usecases.ComplexDecathlon;
import testing.project.bot.decathlon.usecases.chainofresponsibility.steps.DecathlonAddToCartAndValidate;
import testing.project.bot.decathlon.usecases.chainofresponsibility.steps.DecathlonPickFirstSearchedProduct;
import testing.project.bot.decathlon.usecases.chainofresponsibility.steps.DecathlonSearchOverShops;
import testing.project.bot.decathlon.usecases.chainofresponsibility.steps.DecathlonApplyRandomCriteria;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String productName = "paddle board";
        String city = "izmir";

        ComplexDecathlon complexDecathlon = new ComplexDecathlon();
        complexDecathlon.run();
    }
}
