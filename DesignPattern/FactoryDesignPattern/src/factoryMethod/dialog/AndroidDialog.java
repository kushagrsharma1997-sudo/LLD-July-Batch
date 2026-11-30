package DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog;

import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.AndroidButton;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.Button;

public class AndroidDialog extends Dialog {

    @Override
    public Button createButton() {
        return new AndroidButton();
    }
}
