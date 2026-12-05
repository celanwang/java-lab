public class TaskOopDemo {
    enum Status { TODO, CLAIMED, DONE }

    static final class Task {
        private final String title;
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
        private final Notifier notifier;

        TaskService(Notifier notifier) {
            this.notifier = java.util.Objects.requireNonNull(notifier);
        }

        void finish(Task task) {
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
