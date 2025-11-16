package testing.project.bot.decathlon;

import testing.project.bot.Bot;

public class DecathlonBot extends Bot {
    public DecathlonBot() {
        super(ConnectionInformation.URL, ConnectionInformation.TIMEOUT);
    }
}
