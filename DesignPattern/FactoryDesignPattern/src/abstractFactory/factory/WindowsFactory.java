package DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Checkbox;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.WindowsButton;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
