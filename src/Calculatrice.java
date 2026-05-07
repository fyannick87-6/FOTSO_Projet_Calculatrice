import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculatrice extends JFrame implements ActionListener {

    // Composants pour l'affichage en 3 parties
    private JLabel labelStandard;
    private JLabel ecranHistorique;
    private JTextField ecran;

    // Déclaration des attributs
    private double operande1;
    private String operation;
    private boolean nouvelleSaisie;
    private double dernierOperande2;
    private String derniereOperation;

    public Calculatrice() {
        // TODO 1: Initialisation de l'état de départ
        this.operande1 = 0;
        this.operation = "";
        this.nouvelleSaisie = true;
        this.dernierOperande2 = 0;
        this.derniereOperation = "";

        // Configuration de la fenêtre (JFrame)
        setTitle("Calculatrice");
        setSize(380, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Panneau principal avec des bordures pour que rien ne soit collé à la fenêtre
        JPanel panneauPrincipal = new JPanel(new BorderLayout(0, 10)); // Espacement de 10px entre l'écran et les boutons
        panneauPrincipal.setBackground(new Color(243, 243, 243));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Les marges autour de la fenêtre
        setContentPane(panneauPrincipal);

        // Configuration de l'écran divisé en trois
        JPanel panneauEcran = new JPanel(new GridLayout(3, 1));
        panneauEcran.setBackground(new Color(243, 243, 243));

        // Partie 1: Le mot "Standard"
        labelStandard = new JLabel("Standard", SwingConstants.LEFT);
        labelStandard.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panneauEcran.add(labelStandard);

        // Partie 2: L'historique de l'opération
        ecranHistorique = new JLabel(" ", SwingConstants.RIGHT);
        ecranHistorique.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ecranHistorique.setForeground(Color.GRAY);
        panneauEcran.add(ecranHistorique);

        // Partie 3: L'écran principal
        ecran = new JTextField("0");
        ecran.setFont(new Font("Segoe UI", Font.BOLD, 33));
        ecran.setHorizontalAlignment(JTextField.RIGHT);
        ecran.setEditable(false);
        ecran.setBackground(new Color(243, 243, 243));
        ecran.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        panneauEcran.add(ecran);

        panneauPrincipal.add(panneauEcran, BorderLayout.NORTH);

        // Configuration du panneau des boutons
        JPanel panneauBoutons = new JPanel();
        panneauBoutons.setLayout(new GridLayout(6, 4, 2, 2));
        panneauBoutons.setBackground(new Color(243, 243, 243));

        String[] boutons = {
                "%", "CE", "C", "\u2190",
                "1/x", "x²", "√x", "\u00F7",
                "7", "8", "9", "x",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String texteBouton : boutons) {
            JButton bouton = new JButton(texteBouton);
            bouton.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            bouton.setFocusPainted(false);
            bouton.setBorder(BorderFactory.createEmptyBorder());

            // TODO 2: Assignation des bonnes couleurs aux boutons selon leur type
            if (texteBouton.matches("[0-9]") || texteBouton.equals(".")) {
                bouton.setBackground(Color.WHITE); // Chiffres en blanc
            } else if (texteBouton.equals("=")) {
                bouton.setBackground(new Color(0, 103, 192)); // Bouton égal
                bouton.setForeground(Color.WHITE);
            } else {
                bouton.setBackground(new Color(210, 210, 210)); // Opérateurs en gris très clair
            }

            bouton.addActionListener(this);
            panneauBoutons.add(bouton);
        }

        panneauPrincipal.add(panneauBoutons, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String commande = e.getActionCommand();

        // Gestion de l'affichage "Erreur"
        if (ecran.getText().equals("Erreur") && !commande.equals("C")) {
            return; // Bloque tout sauf le bouton 'C' si une erreur est affichée
        }

        try {
            if (commande.matches("[0-9]")) {
                gererChiffre(commande);
            } else if (commande.equals(".")) {
                gererDecimal();
            } else if (commande.equals("C")) {
                gererEffacerTout();
            } else if (commande.equals("CE")) {
                gererEffacerEntree();
            } else if (commande.equals("\u2190")) {
                gererRetourArriere();
            } else if (commande.equals("=")) {
                gererEgal();
            } else if (commande.equals("+") || commande.equals("-") || commande.equals("x") || commande.equals("\u00F7")) {
                gererOperateur(commande);
            } else {
                gererFonctionsSpeciales(commande);
            }
        } catch (Exception ex) {
            ecran.setText("Erreur");
            nouvelleSaisie = true;
        }
    }

    // TODO 3: Gestion de l'ajout d'un chiffre sans dépasser 15 caractères
    private void gererChiffre(String chiffre) {
        if (nouvelleSaisie || ecran.getText().equals("0")) {
            ecran.setText(chiffre);
            nouvelleSaisie = false;
        } else {
            if (ecran.getText().length() < 15) {
                ecran.setText(ecran.getText() + chiffre);
            }
        }
    }

    // TODO 4: Gestion de l'ajout d'un point décimal
    private void gererDecimal() {
        if (nouvelleSaisie) {
            ecran.setText("0.");
            nouvelleSaisie = false;
        } else if (!ecran.getText().contains(".")) {
            ecran.setText(ecran.getText() + ".");
        }
    }

    // TODO 5: Bouton "C" - tout remettre à zéro
    private void gererEffacerTout() {
        operande1 = 0;
        operation = "";
        derniereOperation = "";
        dernierOperande2 = 0;
        nouvelleSaisie = true;
        ecran.setText("0");
        ecranHistorique.setText(" "); // Effacer aussi l'historique
    }

    // TODO 6: Bouton "CE" - effacer seulement la saisie en cours
    private void gererEffacerEntree() {
        ecran.setText("0");
        nouvelleSaisie = true;
    }

    // TODO 7: Bouton retour arrière - effacer le dernier caractère
    private void gererRetourArriere() {
        if (!nouvelleSaisie && ecran.getText().length() > 0) {
            String texteActuel = ecran.getText();
            if (texteActuel.length() == 1 || (texteActuel.length() == 2 && texteActuel.startsWith("-"))) {
                ecran.setText("0");
                nouvelleSaisie = true;
            } else {
                ecran.setText(texteActuel.substring(0, texteActuel.length() - 1));
            }
        }
    }

    // TODO 9: Mémoriser le premier nombre et l'opération (+, -, x, /)
    private void gererOperateur(String op) {
        try {
            if (!operation.isEmpty() && !nouvelleSaisie) {
                gererEgal(); // Calculer en chaîne
            }
            operande1 = Double.parseDouble(ecran.getText());
            operation = op;
            ecranHistorique.setText(formaterNombre(operande1) + " " + operation); // Met à jour l'écran du milieu
            nouvelleSaisie = true;
        } catch (NumberFormatException e) {
            ecran.setText("Erreur");
        }
    }

    // TODO 10-13: Fonctions spécialisées
    private void gererFonctionsSpeciales(String op) {
        try {
            double valeurActuelle = Double.parseDouble(ecran.getText());
            double resultat = 0;
            String opString = ""; // Pour afficher dans l'historique

            switch (op) {
                case "±":
                    resultat = valeurActuelle * -1;
                    opString = "negate(" + formaterNombre(valeurActuelle) + ")";
                    break;
                case "%":
                    resultat = valeurActuelle / 100;
                    opString = formaterNombre(valeurActuelle) + " %";
                    break;
                case "√x":
                    if (valeurActuelle < 0) throw new ArithmeticException();
                    resultat = Math.sqrt(valeurActuelle);
                    opString = "√(" + formaterNombre(valeurActuelle) + ")";
                    break;
                case "x²":
                    resultat = Math.pow(valeurActuelle, 2);
                    opString = "sqr(" + formaterNombre(valeurActuelle) + ")";
                    break;
                case "1/x":
                    if (valeurActuelle == 0) throw new ArithmeticException();
                    resultat = 1 / valeurActuelle;
                    opString = "1/(" + formaterNombre(valeurActuelle) + ")";
                    break;
            }
            ecranHistorique.setText(opString + " =");
            afficherResultat(resultat);
            nouvelleSaisie = true;
        } catch (Exception e) {
            ecran.setText("Erreur");
            nouvelleSaisie = true;
        }
    }

    // TODO 8: Déclencher le calcul et afficher le résultat
    private void gererEgal() {
        try {
            if (operation.isEmpty()) {
                if (derniereOperation != null && !derniereOperation.isEmpty()) {
                    // Continuité du calcul: on répète la dernière opération avec le dernier opérande 2
                    operande1 = Double.parseDouble(ecran.getText());
                    ecranHistorique.setText(formaterNombre(operande1) + " " + derniereOperation + " " + formaterNombre(dernierOperande2) + " =");
                    double resultat = calculer(operande1, dernierOperande2, derniereOperation);
                    afficherResultat(resultat);
                    nouvelleSaisie = true;
                } else {
                    // Comportement: si l'utilisateur saisit juste un chiffre et clique sur "="
                    operande1 = Double.parseDouble(ecran.getText());
                    ecranHistorique.setText(formaterNombre(operande1) + " =");
                    afficherResultat(operande1);
                    nouvelleSaisie = true;
                }
                return;
            }

            // Calcul normal: mémorisation des valeurs pour une potentielle continuité future
            double operande2 = Double.parseDouble(ecran.getText());
            dernierOperande2 = operande2;
            derniereOperation = operation;

            ecranHistorique.setText(formaterNombre(operande1) + " " + operation + " " + formaterNombre(operande2) + " =");
            double resultat = calculer(operande1, operande2, operation);
            afficherResultat(resultat);

            operation = ""; // On vide l'opération courante pour préparer une potentielle continuité
            nouvelleSaisie = true;
        } catch (ArithmeticException e) {
            ecran.setText("Erreur");
            nouvelleSaisie = true;
        } catch (Exception e) {
            ecran.setText("Erreur");
            nouvelleSaisie = true;
        }
    }

    // TODO 14: Le cœur mathématique avec gestion de la division par zéro
    private double calculer(double op1, double op2, String operateur) throws ArithmeticException {
        switch (operateur) {
            case "+": return op1 + op2;
            case "-": return op1 - op2;
            case "x": return op1 * op2;
            case "\u00F7":
                if (op2 == 0) throw new ArithmeticException("Division par zéro");
                return op1 / op2;
            default: return op2;
        }
    }

    // TODO 15: Formater l'affichage
    private void afficherResultat(double resultat) {
        if (Double.isNaN(resultat) || Double.isInfinite(resultat)) {
            ecran.setText("Erreur");
        } else {
            String resStr = formaterNombre(resultat);
            // Affichage avec un maximum de caractères
            if (resStr.length() > 15) {
                ecran.setText(resStr.substring(0, 15));
            } else {
                ecran.setText(resStr);
            }
        }
    }

    // Méthode utilitaire pour éviter d'afficher ".0" pour les nombres entiers (utile pour l'historique et le résultat)
    private String formaterNombre(double nombre) {
        if (nombre == (long) nombre) {
            return String.format("%d", (long) nombre);
        } else {
            return String.valueOf(nombre);
        }
    }

    // Lancement de l'application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculatrice calc = new Calculatrice();
            calc.setVisible(true);
        });
    }
}