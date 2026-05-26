import java.util.*;

public class InMemoryDatabase {
    private final Map<String, String> dataStore;
    private final Map<String, Integer> valueCounts;

    private final Stack<List<StateChange>> transactionStack;

    public InMemoryDatabase() {
        this.dataStore = new HashMap<>();
        this.valueCounts = new HashMap<>();
        this.transactionStack = new Stack<>();
    }

    public void set(String key, String value) {
        String oldValue = dataStore.get(key);

        if (value.equals(oldValue)) return;

        if (!transactionStack.isEmpty()) {
            transactionStack.peek().add(new StateChange(key, oldValue));
        }

        if (oldValue != null) {
            decrementCount(oldValue);
        }
        incrementCount(value);

        dataStore.put(key, value);
    }

    public String get(String key) {
        return dataStore.getOrDefault(key, "NULL");
    }

    public void unset(String key) {
        String oldValue = dataStore.get(key);
        if (oldValue == null) return; // Key doesn't exist

        if (!transactionStack.isEmpty()) {
            transactionStack.peek().add(new StateChange(key, oldValue));
        }

        decrementCount(oldValue);
        dataStore.remove(key);
    }

    public int count(String value) {
        return valueCounts.getOrDefault(value, 0);
    }

    public void begin() {
        transactionStack.push(new ArrayList<>());
    }

    public void rollback() {
        if (transactionStack.isEmpty()) {
            System.out.println("NO TRANSACTION");
            return;
        }

        List<StateChange> currentTransactionChanges = transactionStack.pop();

        for (int i = currentTransactionChanges.size() - 1; i >= 0; i--) {
            StateChange change = currentTransactionChanges.get(i);
            restoreState(change.getKey(), change.getPreviousValue());
        }
    }

    public void commit() {
        if (transactionStack.isEmpty()) {
            System.out.println("NO TRANSACTION");
            return;
        }
        transactionStack.clear();
    }

    private void restoreState(String key, String previousValue) {
        String currentValue = dataStore.get(key);

        if (currentValue != null) {
            decrementCount(currentValue);
        }

        if (previousValue == null) {
            dataStore.remove(key);
        } else {
            dataStore.put(key, previousValue);
            incrementCount(previousValue);
        }
    }

    private void incrementCount(String value) {
        valueCounts.put(value, valueCounts.getOrDefault(value, 0) + 1);
    }

    private void decrementCount(String value) {
        int count = valueCounts.get(value) - 1;
        if (count == 0) {
            valueCounts.remove(value);
        } else {
            valueCounts.put(value, count);
        }
    }
}
