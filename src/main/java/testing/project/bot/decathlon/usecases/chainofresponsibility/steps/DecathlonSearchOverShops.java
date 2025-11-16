package testing.project.bot.decathlon.usecases.chainofresponsibility.steps;

import testing.project.bot.decathlon.DecathlonBot;
import testing.project.bot.decathlon.usecases.chainofresponsibility.DecathlonBaseHandler;

import java.time.Duration;

public class DecathlonSearchOverShops extends DecathlonBaseHandler {
    private String city;

    public DecathlonSearchOverShops(DecathlonBot decathlonBot) {
        super(decathlonBot);
    }

    @Override
    public void executeNext() {
        decathlonBot.scrollToBottom();
        decathlonBot.clickByXpath("/html/body/div[2]/main/article/div[2]/section/div[5]/button");
        decathlonBot.writeTextByXpath("/html/body/aside/section/div/section/div/div[1]/form/div/div/div/input", city);
        decathlonBot.pause(Duration.ofSeconds(1).toMillis());
        decathlonBot.overKeyboardPickAvailableOptionByXpath("/html/body/aside/section/div/section/div/div[1]/form/div/div/div/input", 1);
        decathlonBot.pause(Duration.ofSeconds(3).toMillis());

        super.executeNext();
    }
}
