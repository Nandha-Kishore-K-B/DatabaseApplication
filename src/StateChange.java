public class StateChange {
    private final String key;
    private final String previousValue;

    public StateChange(String key, String previousValue) {
        this.key = key;
        this.previousValue = previousValue;
    }

    public String getKey() { return key; }
    public String getPreviousValue() { return previousValue; }
}
