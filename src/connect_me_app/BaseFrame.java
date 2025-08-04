package connect_me_app;

import javax.swing.*;

// 🟢 Inheritance: Common JFrame features
public abstract class BaseFrame extends JFrame {
    protected String userType;

    public BaseFrame(String userType) {
        this.userType = userType;
    }

    // 🟢 Common method to close and open frames
    protected void navigateTo(JFrame frame) {
        frame.setVisible(true);
        this.dispose();
    }
    
    // 🟢 Abstract method for loading data (Polymorphism)
    protected abstract void loadData();
}
