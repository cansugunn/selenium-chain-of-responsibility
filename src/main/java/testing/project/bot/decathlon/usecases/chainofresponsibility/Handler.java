package testing.project.bot.decathlon.usecases.chainofresponsibility;

public interface Handler {
    void setNext(Handler handler);
    void executeNext();
}
