package DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Checkbox;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.MacButton;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.MacCheckbox;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
