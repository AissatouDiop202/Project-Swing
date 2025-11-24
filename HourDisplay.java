import java.awt.Component;

public interface HourDisplay {
    Component getComponent();   // composant à afficher
    void oneSecondMore();       // mise à jour toutes les secondes
}
