package DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.product.Checkbox;

public interface GUIFactory {

    Button createButton();

    Checkbox createCheckbox();
}
