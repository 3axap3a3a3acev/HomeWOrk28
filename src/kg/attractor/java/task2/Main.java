package kg.attractor.java.task2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        var cats = new ArrayList<ActiveCat>();
        cats.add(new ActiveCat(ActiveCat::jump));
        cats.add(new ActiveCat(ActiveCat::sleep));
        cats.add(new ActiveCat(ActiveCat::eat));

        cats.add(new ActiveCat(() -> "Я бегаю!" ));
        cats.add(new ActiveCat(() -> "Я играю!"));
        cats.add(new ActiveCat(() -> "Я мяукаю!"));
        // добавьте ещё два-три кота, с совершенно другими действиями

        cats.forEach(ActiveCat::doAction);
    }

}
