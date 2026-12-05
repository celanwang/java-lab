import java.util.List;

public class NotifierContractDemo {
    @FunctionalInterface
    interface Notifier {
        CharSequence render(String taskTitle);

        // 默认方法复用通知流程，具体文案由 render 决定。
        default void notifyCompletion(String taskTitle) {
            System.out.println(render(taskTitle));
        }
    }

    // 需要前缀的实现可以共享前缀状态和格式化逻辑。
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

        // 接口约定返回 CharSequence，重写方法可返回它的子类型 String。
        @Override
        public String render(String taskTitle) {
            return format(taskTitle);
        }
    }

    public static void main(String[] args) {
        Notifier console = new ConsoleNotifier();
        // Lambda 只需实现唯一的抽象方法 render。
        Notifier audit = taskTitle -> "Audit: " + taskTitle;

        for (Notifier notifier : List.of(console, audit)) {
            notifier.notifyCompletion("Read Java");
        }
    }
}
