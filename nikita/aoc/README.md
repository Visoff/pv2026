Ссылка на advent of code 2026: https://adventofcode.com/2026/
Код для приватного leaderboard: 3547275-d757080c
Ссылка для присоединения к приватной leaderboard: https://adventofcode.com/2026/leaderboard/private

Нужно решить задания из дней aoc26 на Java

1. Можно читать входные данные из стандартного входа
```java
void main() {
    Scanner scanner = new Scanner(System.in);
    while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        // ...
    }
}
```
2. Надо читать данные из файла
```java
void main() {
    Scanner scanner = new Scanner(Path.of("./input.txt"));
    // ...
}
```
3. Надо читать данные из файла, путь к которому передаётся при запуске программы
```java
void main(String[] args) {
    if (args.length < 2) {
        System.out.println("Expected filepath as an argument");
        return;
    }

    String filepath = args[2];
}
```
4-12: TODO

Все задания *крайне* рекомендуется решать на 2 звезды, причём решения лучше писать так, что бы можно было посмотреть решение задачи 1 даже после решения задачи 2(например в 2 разных методах `solve1`, `solve2` или вообще разных классах)
