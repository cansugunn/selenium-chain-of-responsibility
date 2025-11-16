package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonPickFirstSearchedProduct extends DecathlonBaseHandler {
    public DecathlonPickFirstSearchedProduct(DecathlonBot decathlonBot) {
        super(decathlonBot);
    }

    @Override
    public void executeNext() {
        decathlonBot.clickByXpath("/html/body/div[2]/main/div[2]/section[2]/section/div[1]/div[2]/div[3]");
        decathlonBot.pause(Duration.ofSeconds(3).toMillis());

        super.executeNext();
    }
}
