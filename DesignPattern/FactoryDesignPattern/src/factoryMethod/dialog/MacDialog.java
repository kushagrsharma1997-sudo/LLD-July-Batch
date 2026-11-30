package DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog;

import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.Button;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.MacButton;

public class MacDialog extends Dialog {

    @Override
    public Button createButton() {
        return new MacButton();
    }
}
