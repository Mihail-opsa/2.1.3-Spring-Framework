package app.model;

import org.springframework.stereotype.Component;

@Component("dog")
public  class Dog  extends Animal {
    @Override
    public String animalPresentation() { // перепименовал для понимания что делает метод(пердставляется im a dog )
        return "Im a Dog";
    }
}
