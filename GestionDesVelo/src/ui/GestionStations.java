
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import model.*;
import exceptions.*;

public class GestionStations extends JFrame {

    private SystemeVelos systeme;

    private JTextField txtId;
    private JTextField txtNom;
    private JTextField txtAdresse;
    private JTextField txtCapacite;
    private JTextField txtIdVelo;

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

    public GestionStations(SystemeVelos systeme) {

        this.systeme = systeme;

        setTitle(" Gestion des stations");
        setSize(900, 750);
        setMinimumSize(new Dimension(780, 650));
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

        

        JLabel titre = new JLabel("Gestion des stations");
        titre.setFont(new Font("SansSerif", Font.BOLD, 27));
        titre.setForeground(DARK_PURPLE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Bicycle station management");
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
        JPanel formulaire = new JPanel(new GridLayout(5, 2, 12, 10));
        formulaire.setBackground(WHITE);
        formulaire.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PINK, 2, true),
            new EmptyBorder(15, 20, 15, 20)
        ));

        txtId = creerChamp();
        txtNom = creerChamp();
        txtAdresse = creerChamp();
        txtCapacite = creerChamp();
        txtIdVelo = creerChamp();

        ajouterLigne(formulaire, "ID station", txtId);
        ajouterLigne(formulaire, "Nom", txtNom);
        ajouterLigne(formulaire, "Adresse", txtAdresse);
        ajouterLigne(formulaire, "Capacité", txtCapacite);
        ajouterLigne(formulaire, "ID vélo", txtIdVelo);

        contenu.add(formulaire, BorderLayout.NORTH);

        // BUTTONS
        JPanel boutons = new JPanel(new GridLayout(3, 2, 12, 12));
        boutons.setBackground(BACKGROUND);
        boutons.setBorder(new EmptyBorder(5, 5, 5, 5));

        JButton btnAjouter = creerBouton("Ajouter station");
        JButton btnAfficher = creerBouton("Afficher stations");
        JButton btnRechercher = creerBouton("Rechercher station");
        JButton btnSupprimer = creerBouton("Supprimer station");
        JButton btnAjouterVelo = creerBouton("Ajouter vélo à station");
        JButton btnRetirerVelo = creerBouton("Retirer vélo de station");

        boutons.add(btnAjouter);
        boutons.add(btnAfficher);
        boutons.add(btnRechercher);
        boutons.add(btnSupprimer);
        boutons.add(btnAjouterVelo);
        boutons.add(btnRetirerVelo);

        // SMALL INSTRUCTION
        JLabel aide = new JLabel(
            "  Pour associer un vélo : remplissez ID station et ID vélo."
        );
        aide.setFont(new Font("SansSerif", Font.ITALIC, 12));
        aide.setForeground(PURPLE);

        JPanel panneauAide = new JPanel(new BorderLayout());
        panneauAide.setBackground(BACKGROUND);
        panneauAide.add(aide, BorderLayout.CENTER);

        // DISPLAY AREA
        JPanel panneauAffichage = new JPanel(new BorderLayout(5, 8));
        panneauAffichage.setBackground(BACKGROUND);

        JLabel titreAffichage = new JLabel("  Informations des stations");
        titreAffichage.setFont(new Font("SansSerif", Font.BOLD, 16));
        titreAffichage.setForeground(DARK_PURPLE);

        zoneAffichage = new JTextArea(6, 40);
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

        // HELP AND DISPLAY AREA
        JPanel bas = new JPanel(new BorderLayout(5, 8));
        bas.setBackground(BACKGROUND);
        bas.add(panneauAide, BorderLayout.NORTH);
        bas.add(panneauAffichage, BorderLayout.CENTER);

        contenu.add(bas, BorderLayout.CENTER);
        contenu.add(boutons, BorderLayout.SOUTH);

        principal.add(contenu, BorderLayout.CENTER);

        // BUTTON ACTIONS
        btnAjouter.addActionListener(e -> ajouterStation());
        btnAfficher.addActionListener(e -> afficherStations());
        btnRechercher.addActionListener(e -> rechercherStation());
        btnSupprimer.addActionListener(e -> supprimerStation());
        btnAjouterVelo.addActionListener(e -> ajouterVeloStation());
        btnRetirerVelo.addActionListener(e -> retirerVeloStation());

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
        bouton.setPreferredSize(new Dimension(200, 45));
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

    // 1. ADD A STATION
    private void ajouterStation() {

        try {

            String id = txtId.getText().trim();
            String nom = txtNom.getText().trim();
            String adresse = txtAdresse.getText().trim();
            String capaciteTexte = txtCapacite.getText().trim();

            if (id.isEmpty() || nom.isEmpty() ||
                adresse.isEmpty() || capaciteTexte.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Veuillez remplir tous les champs !",
                    "Champs manquants",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            int capacite = Integer.parseInt(capaciteTexte);

            if (capacite <= 0) {
                JOptionPane.showMessageDialog(this,
                    "La capacite doit etre strictement positive !");
                return;
            }

            Station s = new Station(id, nom, adresse, capacite);

            systeme.ajouterStation(s);

            zoneAffichage.setText(
                "========== STATION AJOUTEE AVEC SUCCES ==========\n\n" +
                "ID          : " + s.getIdStation() + "\n" +
                "Nom         : " + s.getNom() + "\n" +
                "Adresse     : " + s.getAdresse() + "\n" +
                "Capacite    : " + s.getCapacite() + "\n" +
                "Nombre de velos : 0\n\n" +
                "-------------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Station ajoutee avec succes !");

            viderChamps();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "La capacite doit etre un nombre entier valide !",
                "Erreur de saisie",
                JOptionPane.ERROR_MESSAGE);

        } catch (StationDejaExistanteException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Station deja existante",
                JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // 2. DISPLAY ALL STATIONS
    private void afficherStations() {

        zoneAffichage.setText("");

        List<Station> liste = systeme.getListeStations();

        if (liste.isEmpty()) {
            zoneAffichage.setText("Aucune station enregistree !");
            return;
        }

        zoneAffichage.append("---------- LISTE DES STATIONS ------------\n\n");

        for (Station s : liste) {

            zoneAffichage.append("ID          : " + s.getIdStation() + "\n");
            zoneAffichage.append("Nom         : " + s.getNom() + "\n");
            zoneAffichage.append("Adresse     : " + s.getAdresse() + "\n");
            zoneAffichage.append("Capacite    : " + s.getCapacite() + "\n");
            zoneAffichage.append("Nombre de velos : " + s.getVelos().size() + "\n");

            zoneAffichage.append("\nVelos dans cette station :\n");

            if (s.getVelos().isEmpty()) {
                zoneAffichage.append("  Aucun velo\n");
            } else {
                for (Velo v : s.getVelos()) {
                    zoneAffichage.append("  - ID : " + v.getIdVelo()
                        + " | Marque : " + v.getMarque()
                        + " | Categorie : " + v.getCategorie() + "\n");
                }
            }

            zoneAffichage.append("\n----------------------------------------\n\n");
        }
    }

    // 3. SEARCH A STATION
    private void rechercherStation() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID de la station !",
                "Champ manquant",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            Station s = systeme.rechercherStation(id);

            if (s == null) {
                zoneAffichage.setText("Station introuvable !");
                return;
            }

            zoneAffichage.setText("");

            zoneAffichage.append("----------- STATION TROUVEE -------------\n\n");
            zoneAffichage.append("ID          : " + s.getIdStation() + "\n");
            zoneAffichage.append("Nom         : " + s.getNom() + "\n");
            zoneAffichage.append("Adresse     : " + s.getAdresse() + "\n");
            zoneAffichage.append("Capacite    : " + s.getCapacite() + "\n");
            zoneAffichage.append("Nombre de velos : " + s.getVelos().size() + "\n\n");

            zoneAffichage.append("Velos dans cette station :\n");

            if (s.getVelos().isEmpty()) {
                zoneAffichage.append("Aucun velo\n");
            } else {
                for (Velo v : s.getVelos()) {
                    zoneAffichage.append(
                        "- " + v.getIdVelo() +
                        " | " + v.getMarque() +
                        " | " + v.getCategorie() + "\n"
                    );
                }
            }

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de recherche",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // 4. DELETE A STATION
    private void supprimerStation() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID de la station !",
                "Champ manquant",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            Station s = systeme.rechercherStation(id);

            if (s == null) {
                JOptionPane.showMessageDialog(this,
                    "Station introuvable !");
                return;
            }

            systeme.supprimerStation(id);

            zoneAffichage.setText(
                "========== SUPPRESSION REUSSIE ==========\n\n" +
                "La station avec ID : " + id +
                "\na ete supprimee avec succes !\n\n" +
                "------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Station supprimee avec succes !");

        } catch (StationIntrouvableException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Station introuvable",
                JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException | IllegalStateException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Suppression impossible",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // 5. ADD A BICYCLE TO A STATION
    private void ajouterVeloStation() {

        String idStation = txtId.getText().trim();
        String idVelo = txtIdVelo.getText().trim();

        if (idStation.isEmpty() || idVelo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID de la station et du velo !",
                "Champs manquants",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            systeme.ajouterVeloAStation(idStation, idVelo);

            Station s = systeme.rechercherStation(idStation);
            Velo v = systeme.rechercherVelo(idVelo);

            zoneAffichage.setText(
                "========== VELO AJOUTE A LA STATION ==========\n\n" +
                "Station      : " + s.getNom() + "\n" +
                "ID station   : " + s.getIdStation() + "\n\n" +
                "ID velo      : " + v.getIdVelo() + "\n" +
                "Marque       : " + v.getMarque() + "\n" +
                "Categorie    : " + v.getCategorie() + "\n\n" +
                "-----------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Velo ajoute a la station avec succes !");

        } catch (StationIntrouvableException |
                 VeloIntrouvableException |
                 StationPleineException |
                 IllegalStateException |
                 IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Impossible d'ajouter le velo",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // 6. REMOVE A BICYCLE FROM A STATION
    private void retirerVeloStation() {

        String idStation = txtId.getText().trim();
        String idVelo = txtIdVelo.getText().trim();

        if (idStation.isEmpty() || idVelo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID de la station et du velo !",
                "Champs manquants",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            Station s = systeme.rechercherStation(idStation);

            if (s == null) {
                JOptionPane.showMessageDialog(this,
                    "Station introuvable !");
                return;
            }

            Velo v = null;

            for (Velo velo : s.getVelos()) {
                if (velo.getIdVelo().equals(idVelo)) {
                    v = velo;
                    break;
                }
            }

            if (v == null) {
                JOptionPane.showMessageDialog(this,
                    "Ce velo n'existe pas dans cette station !");
                return;
            }

            s.retirerVelo(idVelo);

            zoneAffichage.setText(
                "========== VELO RETIRE AVEC SUCCES ==========\n\n" +
                "ID station  : " + s.getIdStation() + "\n" +
                "Nom station : " + s.getNom() + "\n\n" +
                "ID velo     : " + v.getIdVelo() + "\n" +
                "Marque      : " + v.getMarque() + "\n" +
                "Categorie   : " + v.getCategorie() + "\n\n" +
                "----------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Velo retire de la station avec succes !");

        } catch (VeloIntrouvableException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Velo introuvable",
                JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // CLEAR FORM
    private void viderChamps() {

        txtId.setText("");
        txtNom.setText("");
        txtAdresse.setText("");
        txtCapacite.setText("");
        txtIdVelo.setText("");
    }
}
