# 面向对象

| 示例 | 验证的问题 |
| --- | --- |
| [TaskOopDemo.java](TaskOopDemo.java) | 任务对象怎样限制状态流转？服务怎样通过同一个接口切换通知实现？ |
| [DispatchDemo.java](DispatchDemo.java) | 当两个变量指向同一个对象时，为什么会选中不同的重载，却执行同一个重写方法？ |
| [NotifierContractDemo.java](NotifierContractDemo.java) | 接口如何提供默认行为？抽象类如何共享构造状态和实现？ |
| [NestedClassDemo.java](NestedClassDemo.java) | 成员内部类怎样访问所属任务板？静态嵌套类和匿名类分别需要什么上下文？ |

## 运行

从仓库根目录运行。示例已用 JDK 17 验证。

```sh
build_dir=$(mktemp -d)
javac -d "$build_dir" labs/01-basics/oop/*.java
java -cp "$build_dir" TaskOopDemo
java -cp "$build_dir" DispatchDemo
java -cp "$build_dir" NotifierContractDemo
java -cp "$build_dir" NestedClassDemo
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

接口实验也输出 `Console: Read Java` 和 `Audit: Read Java`。两种实现共用接口的默认方法。控制台实现复用抽象父类的前缀，并把 `render` 的返回类型从 `CharSequence` 细化到 `String`。

内部类实验中，`Progress` 始终读取所属任务板的当前状态，匿名回调完成一条任务，静态嵌套的格式化器只使用传入的数字。

```text
Workshop: 0 complete
Workshop: 1 complete
Total complete: 1
```

## 自测

- 去掉 `TaskOopDemo` 中的 `task.claim()`。预测异常类型，并检查异常之前是否打印了通知。
- 在 `DispatchDemo` 中让 `Notifier notifier = new Notifier()`。预测哪几行输出会改变，再运行核对。
- 在一个类里声明两个同名、同参数的 `describe`，只改变返回类型，运行 `javac` 看编译结果。
- 在匿名回调声明后给 `board` 重新赋值，观察编译器为什么拒绝捕获这个局部变量。
