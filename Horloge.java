import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Horloge extends JFrame implements ActionListener {

    private ArrayList<HourDisplay> displays;
    private Box box;

    public Horloge() {
        super("Horloge");
        this.displays = new ArrayList<>();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.box = new Box(BoxLayout.Y_AXIS);
        this.getContentPane().add(this.box, BorderLayout.CENTER);

        this.box.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
    }

    // ---- Méthodes heure/minute/seconde ----
    public static int getHour() {
        return LocalDateTime.now().getHour();
    }

    public static int getMinute() {
        return LocalDateTime.now().getMinute();
    }

    public static int getSecond() {
        return LocalDateTime.now().getSecond();
    }

    public void addHourDisplay(HourDisplay hd) {
        this.box.add(hd.getComponent());
        this.displays.add(hd);
        this.pack();
        this.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (HourDisplay hd : displays) {
            hd.oneSecondMore();
        }
    }

    // ---- Méthode main demandée dans l'exercice ----
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Horloge fen = new Horloge();

            // Ajout des deux affichages (textuel et analogique)
            fen.addHourDisplay(new TextClock());
            fen.addHourDisplay(new AnalogClock(200));

            fen.pack();
            fen.setLocationRelativeTo(null);
            fen.setVisible(true);

            // Timer toutes les 1000 ms
            Timer t = new Timer(1000, fen);
            t.start();
        });
    }
}
