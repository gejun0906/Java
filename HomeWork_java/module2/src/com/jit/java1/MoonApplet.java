package com.jit.java1;
import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MoonApplet extends Applet implements MouseListener {
    private int moonX, moonY;

    public void init() {
        addMouseListener(this);
        setBackground(Color.WHITE);
    }

    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.drawString("The Moon", 10, 20);

        g.setColor(Color.YELLOW);
        if (moonX != 0 && moonY != 0) {
            g.fillArc(moonX, moonY, 100, 100, 0, 180);
        }
    }

    public void mouseClicked(MouseEvent e) {
        moonX = e.getX() - 50; // 调整新月中心位置
        moonY = e.getY() - 50;
        repaint(); // 重绘Applet以显示新位置的新月
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}