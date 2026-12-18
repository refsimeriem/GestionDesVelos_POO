
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import model.SystemeVelos;
import model.GestionFichiers;

public class FenetrePrincipale extends JFrame {

    private SystemeVelos systeme;

    private JLabel lblUtilisateurs;
    private JLabel lblVelos;
    private JLabel lblStations;

    // SAGE & CREAM COLOR PALETTE
    private final Color BACKGROUND = new Color(247, 248, 243);
    private final Color LIGHT_SAGE = new Color(231, 235, 221);
    private final Color LAVENDER = new Color(195, 206, 181);
    private final Color SAGE = new Color(117, 134, 107);
    private final Color DARK_SAGE = new Color(57, 72, 59);
    private final Color WHITE = Color.WHITE;

    private final Color BUTTON_COLOR = new Color(117, 134, 107);
    private final Color BUTTON_TEXT = Color.WHITE;
    private final Color BUTTON_HOVER = new Color(57, 72, 59);

    public FenetrePrincipale(SystemeVelos systeme) {

        this.systeme = systeme;

        setTitle(" Bike Sharing");
        setSize(950, 650);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        // HEADER
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BACKGROUND);

        

        JLabel titre = new JLabel("Gestion de vélos");
        titre.setFont(new Font("SansSerif", Font.BOLD, 34));
        titre.setForeground(DARK_SAGE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Bike Sharing Management System");
        sousTitre.setFont(new Font("SansSerif", Font.PLAIN, 16));
        sousTitre.setForeground(SAGE);
        sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        header.add(Box.createVerticalStrut(10));
        header.add(titre);
        header.add(Box.createVerticalStrut(5));
        header.add(sousTitre);

        mainPanel.add(header, BorderLayout.NORTH);

        // CENTER CONTENT
        JPanel center = new JPanel(new BorderLayout(15, 20));
        center.setBackground(BACKGROUND);

        // DASHBOARD CARDS
        JPanel dashboard = new JPanel(new GridLayout(1, 3, 15, 0));
        dashboard.setBackground(BACKGROUND);

        lblUtilisateurs = new JLabel("0", SwingConstants.CENTER);
        lblVelos = new JLabel("0", SwingConstants.CENTER);
        lblStations = new JLabel("0", SwingConstants.CENTER);

        dashboard.add(
            creerCarte("USERS", "Utilisateurs", lblUtilisateurs, LIGHT_SAGE)
        );

        dashboard.add(
            creerCarte("BIKES", "Vélos", lblVelos, LAVENDER)
        );

        dashboard.add(
            creerCarte("STATIONS", "Stations", lblStations, new Color(238, 241, 231))
        );

        center.add(dashboard, BorderLayout.NORTH);

        // MANAGEMENT BUTTONS
        JPanel boutons = new JPanel(new GridLayout(2, 2, 18, 18));
        boutons.setBackground(BACKGROUND);
        boutons.setBorder(new EmptyBorder(15, 25, 15, 25));

        JButton btnUtilisateurs = creerBouton("Gestion des utilisateurs");
        btnUtilisateurs.addActionListener(e -> {
            GestionUtilisateurs fenetre = new GestionUtilisateurs(systeme);
            ouvrirFenetre(fenetre);
        });

        JButton btnVelos = creerBouton("Gestion des vélos");
        btnVelos.addActionListener(e -> {
            GestionVelos fenetre = new GestionVelos(systeme);
            ouvrirFenetre(fenetre);
        });

        JButton btnStations = creerBouton("Gestion des stations");
        btnStations.addActionListener(e -> {
            GestionStations fenetre = new GestionStations(systeme);
            ouvrirFenetre(fenetre);
        });

        JButton btnLocations = creerBouton("Gestion des locations");
        btnLocations.addActionListener(e -> {
            GestionLocations fenetre = new GestionLocations(systeme);
            ouvrirFenetre(fenetre);
        });

        boutons.add(btnUtilisateurs);
        boutons.add(btnVelos);
        boutons.add(btnStations);
        boutons.add(btnLocations);

        center.add(boutons, BorderLayout.CENTER);

        mainPanel.add(center, BorderLayout.CENTER);

        // FOOTER
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        footer.setBackground(BACKGROUND);

        JButton btnActualiser = creerPetitBouton("Actualiser");
        btnActualiser.addActionListener(e -> actualiserStatistiques());

        JButton btnQuitter = creerPetitBouton("Quitter");
        btnQuitter.addActionListener(e -> fermerApplication());

        footer.add(btnActualiser);
        footer.add(btnQuitter);

        mainPanel.add(footer, BorderLayout.SOUTH);

        // SAVE WHEN WINDOW CLOSES
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                fermerApplication();
            }
        });

        add(mainPanel);

        actualiserStatistiques();

        setVisible(true);
    }

    // CREATE DASHBOARD CARD
    private JPanel creerCarte(String categorie, String nom,
                              JLabel valeur, Color couleur) {

        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(couleur);

        carte.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(WHITE, 3, true),
            new EmptyBorder(18, 10, 18, 10)
        ));

        JLabel icone = new JLabel(categorie);
        icone.setFont(new Font("SansSerif", Font.BOLD, 12));
        icone.setForeground(SAGE);
        icone.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titre = new JLabel(nom);
        titre.setFont(new Font("SansSerif", Font.BOLD, 15));
        titre.setForeground(DARK_SAGE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        valeur.setFont(new Font("SansSerif", Font.BOLD, 29));
        valeur.setForeground(DARK_SAGE);
        valeur.setAlignmentX(Component.CENTER_ALIGNMENT);

        carte.add(icone);
        carte.add(Box.createVerticalStrut(8));
        carte.add(titre);
        carte.add(Box.createVerticalStrut(8));
        carte.add(valeur);

        return carte;
    }

    // CREATE MAIN BUTTONS
    private JButton creerBouton(String texte) {

        JButton bouton = new JButton(texte);

        bouton.setFont(new Font("SansSerif", Font.BOLD, 16));
        bouton.setForeground(BUTTON_TEXT);
        bouton.setBackground(BUTTON_COLOR);
        bouton.setFocusPainted(false);
        bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bouton.setBorder(new LineBorder(BUTTON_COLOR, 2, true));
        bouton.setPreferredSize(new Dimension(250, 75));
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

    // CREATE SMALL FOOTER BUTTONS
    private JButton creerPetitBouton(String texte) {

        JButton bouton = new JButton(texte);

        bouton.setFont(new Font("SansSerif", Font.BOLD, 13));
        bouton.setForeground(WHITE);
        bouton.setBackground(SAGE);
        bouton.setFocusPainted(false);
        bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bouton.setBorder(new EmptyBorder(10, 20, 10, 20));
        bouton.setOpaque(true);

        bouton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                bouton.setBackground(DARK_SAGE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                bouton.setBackground(SAGE);
            }
        });

        return bouton;
    }

    // REFRESH DASHBOARD WHEN A MANAGEMENT WINDOW CLOSES
    private void ouvrirFenetre(JFrame fenetre) {

        fenetre.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                actualiserStatistiques();
            }
        });
    }

    // UPDATE DASHBOARD STATISTICS
    private void actualiserStatistiques() {

        lblUtilisateurs.setText(
            String.valueOf(systeme.getListeUtilisateurs().size())
        );

        lblVelos.setText(
            String.valueOf(systeme.getListeVelos().size())
        );

        lblStations.setText(
            String.valueOf(systeme.getListeStations().size())
        );
    }

    // SAVE DATA AND CLOSE APPLICATION
    private void fermerApplication() {

        GestionFichiers.sauvegarder(systeme);

        dispose();

        System.exit(0);
    }
}
