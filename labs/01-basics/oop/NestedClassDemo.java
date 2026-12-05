public class NestedClassDemo {
    static final class TaskBoard {
        private final String name;
        private int completedCount;

        TaskBoard(String name) {
            this.name = name;
        }

        void completeTask() {
            completedCount++;
        }

        // 每个 Progress 都绑定到创建它的任务板，读取其实时状态。
        final class Progress {
            String describe() {
                return TaskBoard.this.name + ": " + completedCount + " complete";
            }
        }

        // 格式化只依赖传入的数量，无需绑定任务板实例。
        static final class SummaryFormatter {
            String format(int total) {
                return "Total complete: " + total;
            }
        }
    }

    public static void main(String[] args) {
        TaskBoard board = new TaskBoard("Workshop");
        TaskBoard.Progress progress = board.new Progress();
        TaskBoard.SummaryFormatter formatter = new TaskBoard.SummaryFormatter();

        System.out.println(progress.describe());

        // 匿名类捕获未被重新赋值的 board 引用，并通过它修改任务板。
        Runnable completion = new Runnable() {
            @Override
            public void run() {
                board.completeTask();
            }
        };
        completion.run();

        System.out.println(progress.describe());
        System.out.println(formatter.format(board.completedCount));
    }
}
