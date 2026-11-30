package DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog;

import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.Button;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.product.WindowsButton;

public class WindowsDialog extends Dialog {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}
