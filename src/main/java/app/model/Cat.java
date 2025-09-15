package app.model;

import org.springframework.stereotype.Component;

@Component
public class Cat extends Animal {

    @Override
    public String animalPresentation () {// перепименовал для понимания что делает метод(пердставляется im a cat )
        return "Im a Cat";
    }
}
