# 面向对象

| 示例 | 验证的问题 |
| --- | --- |
| [TaskOopDemo.java](TaskOopDemo.java) | 任务对象怎样限制状态流转？服务怎样通过同一个接口切换通知实现？ |
| [DispatchDemo.java](DispatchDemo.java) | 当两个变量指向同一个对象时，为什么会选中不同的重载，却执行同一个重写方法？ |

## 运行

从仓库根目录运行。示例已用 JDK 17 验证。

```sh
build_dir=$(mktemp -d)
javac -d "$build_dir" labs/01-basics/oop/*.java
java -cp "$build_dir" TaskOopDemo
java -cp "$build_dir" DispatchDemo
```

任务清单示例会依次调用控制台和审计通知。两次调用各使用一条新任务。

```text
Console: Read Java
Audit: Read Java
```

分派示例里，两个变量的静态类型决定选哪个 `describe` 重载。两个变量都指向同一个 `ConsoleNotifier`，所以重载内部的 `channel()` 都返回 `console`。最后一行通过 `instanceof` 模式匹配访问子类方法。

```text
Notifier overload -> console
ConsoleNotifier overload -> console
[console]
```

## 自测

- 去掉 `TaskOopDemo` 中的 `task.claim()`。预测异常类型，并检查异常之前是否打印了通知。
- 在 `DispatchDemo` 中让 `Notifier notifier = new Notifier()`。预测哪几行输出会改变，再运行核对。
