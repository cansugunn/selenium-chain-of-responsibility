package testing.project.bot.decathlon.usecases;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.steps.*;

public class ComplexDecathlon {
    public void run(){
        DecathlonBot decathlonBot = new DecathlonBot();
        decathlonBot.initialize();
        decathlonBot.connect();

        DecathlonAcceptCookies acceptCookies = new DecathlonAcceptCookies(decathlonBot);
        DecathlonSearchProduct searchTop = new DecathlonSearchProduct(decathlonBot, "top");
        acceptCookies.setNext(searchTop);

        DecathlonApplyRandomCriteria applyRandomCriteria = new DecathlonApplyRandomCriteria(decathlonBot);
        searchTop.setNext(applyRandomCriteria);

        DecathlonPickFirstSearchedProduct pickFirstSearchedProduct = new DecathlonPickFirstSearchedProduct(decathlonBot);
        applyRandomCriteria.setNext(pickFirstSearchedProduct);

        DecathlonAddToCartAndValidate addToCartAndValidate = new DecathlonAddToCartAndValidate(decathlonBot);
        pickFirstSearchedProduct.setNext(addToCartAndValidate);

        DecathlonSearchProduct searchPaddleBoard = new DecathlonSearchProduct(decathlonBot, "paddle board");
        addToCartAndValidate.setNext(searchPaddleBoard);

        acceptCookies.executeNext();

        decathlonBot.quit();
    }
}
