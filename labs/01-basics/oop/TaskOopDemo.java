public class TaskOopDemo {
    enum Status { TODO, CLAIMED, DONE }

    static final class Task {
        private final String title;
        // 通过领取和完成操作改变状态，状态字段由 Task 自己维护。
        private Status status = Status.TODO;

        Task(String title) {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("title is required");
            }
            this.title = title;
        }

        String title() {
            return title;
        }

        void claim() {
            transition(Status.TODO, Status.CLAIMED);
        }

        void complete() {
            transition(Status.CLAIMED, Status.DONE);
        }

        private void transition(Status expected, Status next) {
            // 当前状态不符合预期时直接拒绝，保留原状态。
            if (status != expected) {
                throw new IllegalStateException("Current status: " + status);
            }
            status = next;
        }
    }

    interface Notifier {
        void completed(String title);
    }

    static final class ConsoleNotifier implements Notifier {
        @Override
        public void completed(String title) {
            System.out.println("Console: " + title);
        }
    }

    static final class AuditNotifier implements Notifier {
        @Override
        public void completed(String title) {
            System.out.println("Audit: " + title);
        }
    }

    static final class TaskService {
        // 服务依赖通知接口，调用方可替换具体实现。
        private final Notifier notifier;

        TaskService(Notifier notifier) {
            this.notifier = java.util.Objects.requireNonNull(notifier);
        }

        void finish(Task task) {
            // 完成失败会先抛出异常，因此不会发送通知。
            task.complete();
            notifier.completed(task.title());
        }
    }

    public static void main(String[] args) {
        for (Notifier notifier : java.util.List.of(new ConsoleNotifier(), new AuditNotifier())) {
            Task task = new Task("Read Java");
            task.claim();
            new TaskService(notifier).finish(task);
        }
    }
}
