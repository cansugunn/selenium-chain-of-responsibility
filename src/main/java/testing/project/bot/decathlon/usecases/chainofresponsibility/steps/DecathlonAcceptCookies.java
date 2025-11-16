package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonAcceptCookies extends DecathlonBaseHandler {
    public DecathlonAcceptCookies(DecathlonBot decathlonBot) {
        super(decathlonBot);
    }

    @Override
    public void executeNext() {
        decathlonBot.clickById("didomi-notice-agree-button");
        decathlonBot.pause(Duration.ofSeconds(1).toMillis());
        super.executeNext();
    }
}
