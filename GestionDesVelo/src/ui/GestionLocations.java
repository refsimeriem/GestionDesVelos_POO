
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.*;
import exceptions.*;

public class GestionLocations extends JFrame {

    private SystemeVelos systeme;

    private JTextField txtIdAbonne;
    private JTextField txtIdVelo;
    private JTextField txtDuree;

    private JTextArea zoneAffichage;

    // SAGE & CREAM COLOR PALETTE
    private final Color BACKGROUND = new Color(247, 248, 243);
    private final Color PINK = new Color(231, 235, 221);
    private final Color LAVENDER = new Color(195, 206, 181);
    private final Color PURPLE = new Color(117, 134, 107);
    private final Color DARK_PURPLE = new Color(57, 72, 59);
    private final Color WHITE = Color.WHITE;

    // BUTTON COLORS
    private final Color BUTTON_COLOR = new Color(117, 134, 107);
    private final Color BUTTON_TEXT = Color.WHITE;
    private final Color BUTTON_HOVER = new Color(57, 72, 59);

    public GestionLocations(SystemeVelos systeme) {

        this.systeme = systeme;

        setTitle(" Gestion des locations");
        setSize(850, 680);
        setMinimumSize(new Dimension(750, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        JPanel principal = new JPanel(new BorderLayout(15, 15));
        principal.setBackground(BACKGROUND);
        principal.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BACKGROUND);

      

        JLabel titre = new JLabel("Gestion des locations");
        titre.setFont(new Font("SansSerif", Font.BOLD, 27));
        titre.setForeground(DARK_PURPLE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Bicycle rental management");
        sousTitre.setFont(new Font("SansSerif", Font.ITALIC, 14));
        sousTitre.setForeground(PURPLE);
        sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        header.add(Box.createVerticalStrut(5));
        header.add(titre);
        header.add(Box.createVerticalStrut(4));
        header.add(sousTitre);

        principal.add(header, BorderLayout.NORTH);

        // CENTER CONTENT
        JPanel contenu = new JPanel(new BorderLayout(12, 12));
        contenu.setBackground(BACKGROUND);

        // FORM
        JPanel formulaire = new JPanel(new GridLayout(3, 2, 12, 12));
        formulaire.setBackground(WHITE);
        formulaire.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PINK, 2, true),
            new EmptyBorder(18, 20, 18, 20)
        ));

        txtIdAbonne = creerChamp();
        txtIdVelo = creerChamp();
        txtDuree = creerChamp();

        ajouterLigne(formulaire, "ID abonné", txtIdAbonne);
        ajouterLigne(formulaire, "ID vélo", txtIdVelo);
        ajouterLigne(formulaire, "Durée (heures)", txtDuree);

        contenu.add(formulaire, BorderLayout.NORTH);

        // BUTTONS
        JPanel boutons = new JPanel(new GridLayout(2, 2, 12, 12));
        boutons.setBackground(BACKGROUND);
        boutons.setBorder(new EmptyBorder(10, 5, 10, 5));

        JButton btnLouer = creerBouton("Louer un vélo");
        JButton btnRetourner = creerBouton("Retourner un vélo");
        JButton btnVerifier = creerBouton("Vérifier location");
        JButton btnEffacer = creerBouton("Effacer");

        boutons.add(btnLouer);
        boutons.add(btnRetourner);
        boutons.add(btnVerifier);
        boutons.add(btnEffacer);

        // DISPLAY AREA
        JPanel panneauAffichage = new JPanel(new BorderLayout(5, 8));
        panneauAffichage.setBackground(BACKGROUND);

        JLabel titreAffichage = new JLabel("  Détails de la location");
        titreAffichage.setFont(new Font("SansSerif", Font.BOLD, 16));
        titreAffichage.setForeground(DARK_PURPLE);

        zoneAffichage = new JTextArea(10, 40);
        zoneAffichage.setEditable(false);
        zoneAffichage.setFont(new Font("Monospaced", Font.PLAIN, 13));
        zoneAffichage.setForeground(DARK_PURPLE);
        zoneAffichage.setBackground(WHITE);
        zoneAffichage.setCaretColor(PURPLE);
        zoneAffichage.setBorder(new EmptyBorder(12, 12, 12, 12));
        zoneAffichage.setLineWrap(true);
        zoneAffichage.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(zoneAffichage);
        scroll.setBorder(new LineBorder(LAVENDER, 2, true));

        panneauAffichage.add(titreAffichage, BorderLayout.NORTH);
        panneauAffichage.add(scroll, BorderLayout.CENTER);

        contenu.add(panneauAffichage, BorderLayout.CENTER);
        contenu.add(boutons, BorderLayout.SOUTH);

        principal.add(contenu, BorderLayout.CENTER);

        // BUTTON ACTIONS
        btnLouer.addActionListener(e -> louerVelo());
        btnRetourner.addActionListener(e -> retournerVelo());
        btnVerifier.addActionListener(e -> verifierLocation());
        btnEffacer.addActionListener(e -> viderChamps());

        add(principal);

        setVisible(true);
    }

    // CREATE INPUT FIELD
    private JTextField creerChamp() {

        JTextField champ = new JTextField();

        champ.setFont(new Font("SansSerif", Font.PLAIN, 14));
        champ.setForeground(DARK_PURPLE);
        champ.setBackground(WHITE);
        champ.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(LAVENDER, 1, true),
            new EmptyBorder(7, 10, 7, 10)
        ));

        return champ;
    }

    // ADD FORM LABEL AND FIELD
    private void ajouterLigne(JPanel panel, String texte, JTextField champ) {

        JLabel label = new JLabel(texte + " :");
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(DARK_PURPLE);

        panel.add(label);
        panel.add(champ);
    }

    // CREATE BUTTON
    private JButton creerBouton(String texte) {

        JButton bouton = new JButton(texte);

        bouton.setFont(new Font("SansSerif", Font.BOLD, 13));
        bouton.setForeground(BUTTON_TEXT);
        bouton.setBackground(BUTTON_COLOR);
        bouton.setFocusPainted(false);
        bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bouton.setBorder(new LineBorder(BUTTON_COLOR, 2, true));
        bouton.setPreferredSize(new Dimension(180, 45));
        bouton.setOpaque(true);

        bouton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                bouton.setBackground(BUTTON_HOVER);
                bouton.setBorder(new LineBorder(BUTTON_HOVER, 2, true));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                bouton.setBackground(BUTTON_COLOR);
                bouton.setBorder(new LineBorder(BUTTON_COLOR, 2, true));
            }
        });

        return bouton;
    }

    // 1. RENT A BICYCLE
    private void louerVelo() {

        String idAbonne = txtIdAbonne.getText().trim();
        String idVelo = txtIdVelo.getText().trim();
        String dureeText = txtDuree.getText().trim();

        if (idAbonne.isEmpty() || idVelo.isEmpty() || dureeText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez remplir tous les champs !");
            return;
        }

        try {

            double duree = Double.parseDouble(dureeText);

            if (!Double.isFinite(duree) || duree <= 0) {
                JOptionPane.showMessageDialog(this,
                    "La duree doit etre un nombre fini superieur a zero !");
                return;
            }

            Velo v = systeme.rechercherVelo(idVelo);
            Utilisateur u = systeme.rechercherUtilisateur(idAbonne);

            if (v == null) {
                throw new VeloIntrouvableException("Velo introuvable !");
            }

            if (!(u instanceof Abonne)) {
                JOptionPane.showMessageDialog(this,
                    "Abonne introuvable !");
                return;
            }

            double cout = v.getTarifHoraire() * duree;

            systeme.louerVelo(idAbonne, idVelo, duree);

            Abonne a = (Abonne) systeme.rechercherUtilisateur(idAbonne);

            zoneAffichage.setText(
                "========== LOCATION EFFECTUEE AVEC SUCCES ==========\n\n" +
                "INFORMATIONS DE L'ABONNE\n" +
                "ID abonne       : " + a.getId() + "\n" +
                "Nom             : " + a.getNom() + "\n" +
                "Nouveau solde   : " + a.getSolde() + " DA\n\n" +
                "INFORMATIONS DU VELO\n" +
                "ID velo         : " + v.getIdVelo() + "\n" +
                "Marque          : " + v.getMarque() + "\n" +
                "Categorie       : " + v.getCategorie() + "\n" +
                "Tarif horaire   : " + v.getTarifHoraire() + " DA\n\n" +
                "INFORMATIONS DE LA LOCATION\n" +
                "Duree           : " + duree + " heures\n" +
                "Cout total      : " + cout + " DA\n" +
                "Disponibilite   : Loue\n\n" +
                "-----------------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Location effectuee avec succes !");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "La duree doit etre un nombre valide !");

        } catch (VeloIntrouvableException |
                 VeloIndisponibleException |
                 SoldeInsuffisantException |
                 IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // 2. RETURN A BICYCLE
    private void retournerVelo() {

        String idVelo = txtIdVelo.getText().trim();

        if (idVelo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID du velo !");
            return;
        }

        try {

            Velo v = systeme.rechercherVelo(idVelo);

            if (v == null) {
                throw new VeloIntrouvableException("Velo introuvable !");
            }

            String marque = v.getMarque();
            String categorie = v.getCategorie();

            systeme.retournerVelo(idVelo);

            zoneAffichage.setText(
                "========== RETOUR EFFECTUE AVEC SUCCES ==========\n\n" +
                "ID velo         : " + idVelo + "\n" +
                "Marque          : " + marque + "\n" +
                "Categorie       : " + categorie + "\n" +
                "Disponibilite   : Disponible\n\n" +
                "--------------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Velo retourne avec succes !");

        } catch (VeloIntrouvableException | IllegalStateException ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // 3. VERIFY A RENTAL
    private void verifierLocation() {

        String idVelo = txtIdVelo.getText().trim();

        if (idVelo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID du velo !");
            return;
        }

        try {

            Velo v = systeme.rechercherVelo(idVelo);

            if (v == null) {
                zoneAffichage.setText("Velo introuvable !");
                return;
            }

            String disponibilite = v.getDisponible() ? "Disponible" : "Loue";

            zoneAffichage.setText(
                "========== INFORMATIONS DE LOCATION ==========\n\n" +
                "ID velo         : " + v.getIdVelo() + "\n" +
                "Marque          : " + v.getMarque() + "\n" +
                "Categorie       : " + v.getCategorie() + "\n" +
                "Tarif horaire   : " + v.getTarifHoraire() + " DA\n" +
                "Disponibilite   : " + disponibilite + "\n" +
                "Abonne actuel   : " +
                (v.getIdAbonne() == null ? "Aucun" : v.getIdAbonne()) +
                "\n\n-----------------------------------------------"
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de recherche",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // 4. CLEAR FIELDS
    private void viderChamps() {

        txtIdAbonne.setText("");
        txtIdVelo.setText("");
        txtDuree.setText("");

        zoneAffichage.setText("");
    }
}
