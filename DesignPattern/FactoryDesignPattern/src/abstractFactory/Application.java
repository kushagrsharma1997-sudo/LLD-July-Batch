package DesignPatterns.FactoryDesignPattern.src.abstractFactory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory.GUIFactory;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Checkbox;

public class Application {

    private final Button button;
    private final Checkbox checkbox;

    public Application(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.render();
    }
}
