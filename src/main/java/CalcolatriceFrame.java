import javax.swing.*;
import java.awt.*;


public class CalcolatriceFrame extends JFrame
{
    //Componenti (variabili di istanza)
    private JTextField campoA;
    private JTextField campoB;
    private JLabel labelRisultato;
    private JButton btnSomma;
    private JButton btnSottrai;
    private JButton btnMoltiplica;
    private JButton btnDividi;

    public CalcolatriceFrame()
    {
        super("Calcolatrice Swing");

        costruisciGUI();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // dice cosa fare quando l'utente chiude la finestra con la X
        //Il valore usato fa terminare il programma. Le possibili operazioni sono:
        //EXIT_ON_CLOSE --> chiude il programma completamente
        //DISPOSE_ON_CLOSE --> distrugge solo quella finestra
        //HIDE_ON_CLOSE --> nasconde la finestra ma il programma continua a girare
        //DO_NOTHING_ON_CLOSE --> ignora il click sulla X

        setSize(400, 180); //dimensiona automaticamente la finestra
        setLocationRelativeTo(null); //centra sullo schermo
        setVisible(true);
    }

    //Creazione dell'interfaccia
    private void costruisciGUI()
    {
        //Usiamo BorderLayout (default di JFrame) con tre zone:
        // NORTH --> riga di input
        // CENTER --> riga dei bottoni
        // SOUTH --> riga del risultato

        //NORTH: i due campi di input
        JPanel panelInput = new JPanel(new FlowLayout());
        campoA = new JTextField(8); //Il parametro 8 indica la larghezza visiva del campo di testo, espressa in numero di caratteri.
        campoB = new JTextField(8);
        panelInput.add(new JLabel("Numero A: "));
        panelInput.add(campoA);
        panelInput.add(new JLabel("Numero B: "));
        panelInput.add(campoB);

        //CENTER: i quattro bottoni
        JPanel panelBottoni = new JPanel(new GridLayout(1, 4, 5, 5));
        btnSomma = new JButton("+");
        btnDividi = new JButton("/");
        btnMoltiplica = new JButton("x");
        btnSottrai = new JButton("-");
        panelBottoni.add(btnSomma);
        panelBottoni.add(btnMoltiplica);
        panelBottoni.add(btnSottrai);
        panelBottoni.add(btnDividi);

        //SOUTH: riga del risultato
        JPanel panelRisultato = new JPanel(new FlowLayout());
        labelRisultato = new JLabel("Risultato: -");
        labelRisultato.setFont(new Font("Arial", Font.BOLD, 16));
        panelRisultato.add(labelRisultato);

        //Aggiungo i pannelli al ContentPane (BorderLayout)
        Container cp = getContentPane();
        cp.add(panelInput,     BorderLayout.NORTH);
        cp.add(panelBottoni,   BorderLayout.CENTER);
        cp.add(panelRisultato, BorderLayout.SOUTH);

        //Collego i listener ai bottoni (lambda = ActionListener)
        btnSomma.addActionListener(e -> eseguiOperazione('+'));
        btnSottrai.addActionListener(e -> eseguiOperazione('-'));
        btnMoltiplica.addActionListener(e -> eseguiOperazione('x'));
        btnDividi.addActionListener(e -> eseguiOperazione('/'));
    }

    //Logica dell'operazione
    private void eseguiOperazione(char evento)
    {
        try {
            double a = Double.parseDouble(campoA.getText().trim());
            double b = Double.parseDouble(campoB.getText().trim());

            double risultato = switch (evento)
            {
                case '+' -> a + b;
                case '-' -> a - b;
                case 'x' -> a * b;
                case '/' -> {
                    if(b == 0) throw new ArithmeticException("Divisione per zero");
                    yield a / b;
                }
                default -> throw new IllegalArgumentException("Operazione non supportata");
            };

            //Mostra intero se non ci sono decimali, altrimenti 2 cifre
            if(risultato == (long) risultato){
                labelRisultato.setText("Risultato: " + (long) risultato);
            }
            else
            {
                labelRisultato.setText(String.format("Risultato: %2f", risultato));
            }
        }
        catch (NumberFormatException ex)
        {
            labelRisultato.setText("Inserisci numeri validi");
        }
        catch (ArithmeticException ex)
        {
            labelRisultato.setText("# " + ex.getMessage());
        }
    }
}
