import javax.swing.*;
import java.awt.*;

public class TextClock implements HourDisplay {

    private JLabel label;

    public TextClock() {
        label = new JLabel();
        label.setFont(new Font("Monospaced", Font.BOLD, 20));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        updateText();
    }

    private void updateText() {
        int h = Horloge.getHour();
        int m = Horloge.getMinute();
        int s = Horloge.getSecond();

        label.setText(String.format("%02d:%02d:%02d", h, m, s));
    }

    @Override
    public Component getComponent() {
        return label;
    }

    @Override
    public void oneSecondMore() {
        updateText();
    }
}
