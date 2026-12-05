public class DispatchDemo {
    static class Notifier {
        String channel() {
            return "default";
        }
    }

    static final class ConsoleNotifier extends Notifier {
        @Override
        String channel() {
            return "console";
        }

        String prefix() {
            return "[console]";
        }
    }

    static String describe(Notifier notifier) {
        return "Notifier overload -> " + notifier.channel();
    }

    static String describe(ConsoleNotifier notifier) {
        return "ConsoleNotifier overload -> " + notifier.channel();
    }

    public static void main(String[] args) {
        ConsoleNotifier concrete = new ConsoleNotifier();
        Notifier notifier = concrete;

        System.out.println(describe(notifier));
        System.out.println(describe(concrete));

        if (notifier instanceof ConsoleNotifier console) {
            System.out.println(console.prefix());
        }
    }
}
