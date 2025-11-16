package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonSearchProduct extends DecathlonBaseHandler {
    private String productName;

    public DecathlonSearchProduct(DecathlonBot decathlonBot, String productName) {
        super(decathlonBot);
        this.productName = productName;
    }

    @Override
    public void executeNext() {
        decathlonBot.writeTextByXpath("/html/body/div[2]/header/div[1]/nav[1]/div[3]/div/div/form/div/input", productName);
        decathlonBot.pause(Duration.ofSeconds(1).toMillis());
        decathlonBot.clickByXpath("/html/body/div[2]/header/div[1]/nav[1]/div[3]/div/div/form/div/div/button[2]");
        decathlonBot.pause(Duration.ofSeconds(3).toMillis());

        super.executeNext();
    }
}
