package pcworld;

import mx.com.gm.pcworld.*;

public class PCWorld {

    public static void main(String[] args) {
        Monitor simpleMonitor = new Monitor("Samsung Edge Monitor HD", 30);
        Keyboard simpleKeyboard = new Keyboard("USB", "PERFECT CHOICE KBP 10");
        Mouse simpleMouse = new Mouse("USB", "HP M 3000");
        Computer simpleComputer = new Computer("HP Home Basic PC", simpleMonitor, simpleKeyboard, simpleMouse);
        
        Monitor specialMonitor = new Monitor("Samsung Edge Monitor HD - S", 30);
        Keyboard specialKeyboard = new Keyboard("USB", "PERFECT CHOICE KBP 10 - S");
        Mouse specialMouse = new Mouse("USB", "HP M 3000 - S");
        Computer specialComputer = new Computer("HP Desktop Pro PC", specialMonitor, specialKeyboard, specialMouse);
        
        Monitor gamerMonitor = new Monitor("Samsung Edge Monitor HD - G", 30);
        Keyboard gamerKeyboard = new Keyboard("USB", "PERFECT CHOICE KBP 10 - G");
        Mouse gamerMouse = new Mouse("USB", "HP M 3000 - G");
        Computer gamerComputer = new Computer("HP Gamer Super PC", gamerMonitor, gamerKeyboard, gamerMouse);
        
        Order firstOrder = new Order();
        firstOrder.addComputer(simpleComputer);
        firstOrder.addComputer(specialComputer);
        firstOrder.addComputer(gamerComputer);
        firstOrder.showOrder();
        
        Order secondOrder = new Order();
        secondOrder.addComputer(simpleComputer);
        secondOrder.addComputer(specialComputer);
        secondOrder.addComputer(gamerComputer);
        secondOrder.addComputer(simpleComputer);
        secondOrder.addComputer(specialComputer);
        secondOrder.addComputer(gamerComputer);
        secondOrder.addComputer(simpleComputer);
        secondOrder.addComputer(specialComputer);
        secondOrder.addComputer(gamerComputer);
        secondOrder.addComputer(simpleComputer);
        secondOrder.addComputer(specialComputer);
        secondOrder.addComputer(gamerComputer);
        secondOrder.showOrder();
    }
}
