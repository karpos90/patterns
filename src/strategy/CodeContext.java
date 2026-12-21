package strategy;

public class CodeContext {
    private CodeSender strategy;

    public CodeSender getStrategy() {
        return strategy;
    }

    public void setStrategy(CodeSender strategy) {
        this.strategy = strategy;
    }

    public void sendCode() {
        strategy.send();
    }
}