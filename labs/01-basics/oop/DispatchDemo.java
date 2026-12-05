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

    // 两个重载中的 channel() 都按接收对象的实际类型分派。
    static String describe(Notifier notifier) {
        return "Notifier overload -> " + notifier.channel();
    }

    static String describe(ConsoleNotifier notifier) {
        return "ConsoleNotifier overload -> " + notifier.channel();
    }

    public static void main(String[] args) {
        ConsoleNotifier concrete = new ConsoleNotifier();
        Notifier notifier = concrete;

        // 编译器按实参的静态类型选择 describe 重载。
        System.out.println(describe(notifier));
        System.out.println(describe(concrete));

        // 匹配成功后，可以通过 console 访问子类的方法。
        if (notifier instanceof ConsoleNotifier console) {
            System.out.println(console.prefix());
        }
    }
}
