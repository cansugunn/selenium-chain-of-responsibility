//package testing.project.bot.decathlon.usecases;
//
//import testing.project.bot.decathlon.ConnectionInformation;
//import testing.project.bot.decathlon.DecathlonBot;
//
//import java.time.Duration;
//
//public class DecathlonLoginBot extends DecathlonBot {
//    @Override
//    public void continueTest() {
//        clickByXpath("/html/body/div[2]/header/div[1]/nav[1]/div[4]/div[4]/a");
//        pause(Duration.ofSeconds(2).toMillis());
//        writeTextById("input-email", ConnectionInformation.EMAIL);
//        pause(Duration.ofSeconds(2).toMillis());
//        clickById("lookup-btn");
//        pause(Duration.ofSeconds(2).toMillis());
//        writeTextByXpath("/html/body/div[1]/div/div[1]/div/div/div[2]/div/div[1]/form/div[2]/div/input",
//                ConnectionInformation.PASSWORD);
//        pause(Duration.ofSeconds(2).toMillis());
//        clickById("signin-button");
//        pause(Duration.ofSeconds(3).toMillis());
//    }
//}
