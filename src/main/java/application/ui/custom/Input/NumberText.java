package application.ui.custom.Input;

import application.model.Space;
import application.services.EventEnum;
import application.services.EventListener;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class NumberText extends JTextField implements EventListener {
    private final Space space;
    public NumberText(final Space space) {
        this.space = space;
        var dimension = new Dimension(50,50);
        setSize(dimension);
        setPreferredSize(dimension);
        setVisible(true);
        setFont(new Font("Arial", Font.PLAIN, 20));
        this.setHorizontalAlignment(CENTER);
        setDocument(new NumberTextLimit());
        setEnabled(!space.isFixed());

        if (space.isFixed()) {
            setText(space.getActual().toString());
        }

        getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                changeSpace();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                changeSpace();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                changeSpace();
            }

            private void changeSpace(){
                if (getText().isEmpty()){
                    space.clearSpace();
                    return;
                }
                space.setActual(Integer.parseInt(getText()));
            }
        });
    }

    @Override
    public void update(EventEnum eventType) {
        if (eventType == EventEnum.CLEAR_SPACE
            && isEnabled()) {
            setText("");
        }
    }
}
