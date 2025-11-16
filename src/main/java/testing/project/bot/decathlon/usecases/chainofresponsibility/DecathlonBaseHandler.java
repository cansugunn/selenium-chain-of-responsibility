package testing.project.bot.decathlon.usecases.chainofresponsibility;

import testing.project.bot.decathlon.DecathlonBot;

public class DecathlonBaseHandler implements Handler {
    protected final DecathlonBot decathlonBot;
    private Handler next;

    public DecathlonBaseHandler(DecathlonBot decathlonBot) {
        this.decathlonBot = decathlonBot;
    }

    @Override
    public void setNext(Handler next){
        this.next = next;
    }

    @Override
    public void executeNext() {
        if(next != null){
            next.executeNext();
        }
    }
}
