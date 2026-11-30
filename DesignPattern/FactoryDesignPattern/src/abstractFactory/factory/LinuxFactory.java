package DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Checkbox;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.LinuxButton;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.LinuxCheckbox;

public class LinuxFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LinuxCheckbox();
    }
}
