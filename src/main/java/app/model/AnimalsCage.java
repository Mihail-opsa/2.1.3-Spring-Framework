package app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalsCage {



    @Autowired // ишет бин но у нас 2 бина cat-dog если мы не укажем какой именно то NoUniqueBeanDefinitionException
    @Qualifier("dog") // а тут мы явно говорим какой именно бин
    private Animal animal;

    public Animal getAnimal() { // не обязателен но для читаемости и дальнейшего использования
        return animal;
    }

    @Autowired
    private Timer timer;

    public Timer getTimer() {
        return timer;
    }

    public void whatAnimalSay() {
        System.out.println("Say:");
        System.out.println(animal.toString());
        System.out.println("At:");
        System.out.println(timer.getTime());
        System.out.println("________________________");
    }
}
