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

        final class Progress {
            String describe() {
                return TaskBoard.this.name + ": " + completedCount + " complete";
            }
        }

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
