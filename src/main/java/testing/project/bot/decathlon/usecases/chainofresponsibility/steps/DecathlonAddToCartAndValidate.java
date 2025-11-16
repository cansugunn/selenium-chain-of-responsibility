package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonAddToCartAndValidate extends DecathlonBaseHandler {
    public DecathlonAddToCartAndValidate(DecathlonBot decathlonBot) {
        super(decathlonBot);
    }

    @Override
    public void executeNext() {
        decathlonBot.scrollToBottom();
        decathlonBot.clickByXpath("/html/body/div[2]/main/article/div[2]/section/div[6]/div/div/button");
        decathlonBot.pause(Duration.ofSeconds(3).toMillis());

        decathlonBot.goBack();
        decathlonBot.pause(Duration.ofSeconds(1).toMillis());
        decathlonBot.goBack();

        decathlonBot.clickByXpath("/html/body/div[2]/header/div[1]/nav[1]/div[4]/div[5]/a");
        decathlonBot.pause(Duration.ofSeconds(3).toMillis());

        super.executeNext();
    }


}
