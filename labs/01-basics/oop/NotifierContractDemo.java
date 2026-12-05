import java.util.List;

public class NotifierContractDemo {
    @FunctionalInterface
    interface Notifier {
        CharSequence render(String taskTitle);

        default void notifyCompletion(String taskTitle) {
            System.out.println(render(taskTitle));
        }
    }

    abstract static class PrefixedNotifier implements Notifier {
        private final String prefix;

        protected PrefixedNotifier(String prefix) {
            this.prefix = prefix;
        }

        protected final String format(String taskTitle) {
            return prefix + ": " + taskTitle;
        }
    }

    static final class ConsoleNotifier extends PrefixedNotifier {
        ConsoleNotifier() {
            super("Console");
        }

        @Override
        public String render(String taskTitle) {
            return format(taskTitle);
        }
    }

    public static void main(String[] args) {
        Notifier console = new ConsoleNotifier();
        Notifier audit = taskTitle -> "Audit: " + taskTitle;

        for (Notifier notifier : List.of(console, audit)) {
            notifier.notifyCompletion("Read Java");
        }
    }
}
