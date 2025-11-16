package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonApplyRandomCriteria extends DecathlonBaseHandler {
    public DecathlonApplyRandomCriteria(DecathlonBot decathlonBot) {
        super(decathlonBot);
    }

    @Override
    public void executeNext() {
        decathlonBot.clickByXpath("/html/body/div[2]/main/div[2]/section[1]/div/div/article[2]/div/div/div/div/a[1]");
        decathlonBot.pause(Duration.ofSeconds(1).toMillis());

        super.executeNext();
    }
}
