import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GridLayoutKalkulator extends JFrame {

    // Deklaracja komponentów 
    private JTextField txtLiczba1;
    private JTextField txtLiczba2;
    private JLabel lblWynik;
    private JButton btnDodaj;
    private JButton btnOdejmij;
    private JButton btnPomnoz;
    private JButton btnPodziel;

    public GridLayoutKalkulator() {
        // Ustawienia okna
        setTitle("Kalkulator (GridLayout)");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // === Panel z formularzem – GridLayout 3 wiersze, 2 kolumny === 
        JPanel panelFormularza = new JPanel();
        panelFormularza.setLayout(new GridLayout(3, 2, 10, 10));
        panelFormularza.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Wiersz 1: etykieta + pole dla pierwszej liczby 
        panelFormularza.add(new JLabel("Pierwsza liczba:"));
        txtLiczba1 = new JTextField();
        panelFormularza.add(txtLiczba1);

        // Wiersz 2: etykieta + pole dla drugiej liczby 
        panelFormularza.add(new JLabel("Druga liczba:"));
        txtLiczba2 = new JTextField();
        panelFormularza.add(txtLiczba2);

        // Wiersz 3: etykieta "Wynik" + etykieta z wynikiem 
        panelFormularza.add(new JLabel("Wynik:"));
        lblWynik = new JLabel("---");
        lblWynik.setFont(new Font("Arial", Font.BOLD, 14));
        panelFormularza.add(lblWynik);

        add(panelFormularza, BorderLayout.CENTER);

        // === Panel z przyciskami operacji – GridLayout 1 wiersz, 4 kolumny === 
        JPanel panelPrzyciskow = new JPanel();
        panelPrzyciskow.setLayout(new GridLayout(1, 4, 5, 5));
        panelPrzyciskow.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        btnDodaj = new JButton("+");
        btnOdejmij = new JButton("-");
        btnPomnoz = new JButton("×");
        btnPodziel = new JButton("÷");

        panelPrzyciskow.add(btnDodaj);
        panelPrzyciskow.add(btnOdejmij);
        panelPrzyciskow.add(btnPomnoz);
        panelPrzyciskow.add(btnPodziel);

        add(panelPrzyciskow, BorderLayout.SOUTH);

        // === Obsługa zdarzeń – wspólna metoda obliczająca === 
        ActionListener sluchaczObliczen = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double liczba1 = Double.parseDouble(txtLiczba1.getText().trim());
                    double liczba2 = Double.parseDouble(txtLiczba2.getText().trim());
                    double wynik = 0;
                    String operacja = ((JButton) e.getSource()).getText();

                    // Rozpoznajemy operację na podstawie tekstu przycisku 
                    switch (operacja) {
                        case "+":
                            wynik = liczba1 + liczba2;
                            break;
                        case "-":
                            wynik = liczba1 - liczba2;
                            break;
                        case "×":
                            wynik = liczba1 * liczba2;
                            break;
                        case "÷":
                            if (liczba2 == 0) {
                                lblWynik.setText("Błąd: dzielenie przez 0!");
                                return;
                            }
                            wynik = liczba1 / liczba2;
                            break;
                    }
                    lblWynik.setText(String.format("%.2f", wynik));
                } catch (NumberFormatException ex) {
                    lblWynik.setText("Błąd: podaj liczby!");
                }
            }
        };

        // Przypisujemy tego samego słuchacza do wszystkich 4 przycisków 
        btnDodaj.addActionListener(sluchaczObliczen);
        btnOdejmij.addActionListener(sluchaczObliczen);
        btnPomnoz.addActionListener(sluchaczObliczen);
        btnPodziel.addActionListener(sluchaczObliczen);

        setVisible(true);
    }

    public static void main(String[] args) {
        new GridLayoutKalkulator();
    }
}