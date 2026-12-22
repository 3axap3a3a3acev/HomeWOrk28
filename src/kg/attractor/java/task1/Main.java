package kg.attractor.java.task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        System.out.println("Исходный список:");
        Printer.print(cats);

        System.out.println("Сортировка по породе:");
        cats.sort(Cat::byBreed);
        Printer.print(cats);

        System.out.println("Сортировка по имени и возрасту:");
        cats.sort(Cat::byNameAndAge);
        Printer.print(cats);

        System.out.println("Удаление серых котов:");
        cats.removeIf(cat -> cat.getColor() == Cat.Color.GRAY);
        Printer.print(cats);

        System.out.println("Удаление котов с длиной имени 5:");
        cats.removeIf(cat -> cat.getName().length() == 5);
        Printer.print(cats);
    }

}
