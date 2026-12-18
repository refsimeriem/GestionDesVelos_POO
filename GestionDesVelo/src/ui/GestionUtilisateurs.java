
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

public class GestionUtilisateurs extends JFrame {

    private SystemeVelos systeme;

    private JTextField txtId;
    private JTextField txtNom;
    private JTextField txtAge;
    private JTextField txtTypeAbonnement;
    private JTextField txtSolde;

    private JTextArea zoneAffichage;

    // SAGE & CREAM COLOR PALETTE

    private final Color BACKGROUND = new Color(247, 248, 243);
    private final Color PINK = new Color(231, 235, 221);
    private final Color LAVENDER = new Color(195, 206, 181);

    private final Color PURPLE = new Color(117, 134, 107);
    private final Color DARK_PURPLE = new Color(57, 72, 59);

    private final Color WHITE = Color.WHITE;

    // Button colors
    private final Color BUTTON_COLOR = new Color(117, 134, 107);
    private final Color BUTTON_TEXT = Color.WHITE;
    private final Color BUTTON_HOVER = new Color(57, 72, 59);

    public GestionUtilisateurs(SystemeVelos systeme) {

        this.systeme = systeme;

        setTitle(" Gestion des utilisateurs");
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

        
        

        JLabel titre = new JLabel("Gestion des utilisateurs");
        titre.setFont(new Font("SansSerif", Font.BOLD, 27));
        titre.setForeground(DARK_PURPLE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Manage your cycling community");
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
        txtAge = creerChamp();
        txtTypeAbonnement = creerChamp();
        txtSolde = creerChamp();

        ajouterLigne(formulaire, "ID utilisateur", txtId);
        ajouterLigne(formulaire, "Nom complet", txtNom);
        ajouterLigne(formulaire, "Âge", txtAge);
        ajouterLigne(formulaire, "Type d'abonnement", txtTypeAbonnement);
        ajouterLigne(formulaire, "Solde (DA)", txtSolde);

        contenu.add(formulaire, BorderLayout.NORTH);

        // ACTION BUTTONS
        JPanel boutons = new JPanel(new GridLayout(2, 2, 12, 12));
        boutons.setBackground(BACKGROUND);

        JButton btnAjouter = creerBouton("Ajouter abonné");
        JButton btnAfficher = creerBouton("Afficher utilisateurs");
        JButton btnRechercher = creerBouton("Rechercher");
        JButton btnSupprimer = creerBouton("Supprimer");

        boutons.add(btnAjouter);
        boutons.add(btnAfficher);
        boutons.add(btnRechercher);
        boutons.add(btnSupprimer);

        // DISPLAY AREA
        JPanel panneauAffichage = new JPanel(new BorderLayout(5, 8));
        panneauAffichage.setBackground(BACKGROUND);

        JLabel titreAffichage = new JLabel("  Informations des utilisateurs");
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

        contenu.add(panneauAffichage, BorderLayout.CENTER);
        contenu.add(boutons, BorderLayout.SOUTH);

        principal.add(contenu, BorderLayout.CENTER);

        // BUTTON ACTIONS
        btnAjouter.addActionListener(e -> ajouterAbonne());
        btnAfficher.addActionListener(e -> afficherUtilisateurs());
        btnRechercher.addActionListener(e -> rechercherUtilisateur());
        btnSupprimer.addActionListener(e -> supprimerUtilisateur());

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
        bouton.setPreferredSize(new Dimension(180, 43));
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

    // ADD SUBSCRIBER
    private void ajouterAbonne() {

        try {

            String id = txtId.getText().trim();
            String nom = txtNom.getText().trim();
            String type = txtTypeAbonnement.getText().trim();

            if (id.isEmpty() || nom.isEmpty() ||
                txtAge.getText().trim().isEmpty() ||
                type.isEmpty() || txtSolde.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Veuillez remplir tous les champs !",
                    "Champs manquants",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            int age = Integer.parseInt(txtAge.getText().trim());
            double solde = Double.parseDouble(txtSolde.getText().trim());

            if (!Double.isFinite(solde) || solde < 0) {
                JOptionPane.showMessageDialog(this,
                    "Le solde doit etre un nombre positif ou nul !");
                return;
            }

            Abonne a = new Abonne(id, nom, age, type, solde);

            systeme.ajouterUtilisateur(a);

            zoneAffichage.setText(
                "----------- ABONNE AJOUTE AVEC SUCCES ----------\n\n" +
                "ID          : " + a.getId() + "\n" +
                "Nom         : " + a.getNom() + "\n" +
                "Age         : " + a.getAge() + "\n" +
                "Abonnement  : " + a.getTypeAbonnement() + "\n" +
                "Solde       : " + a.getSolde() + " DA\n" +
                "\n----------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Abonne ajoute avec succes !");

            viderChamps();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Age et solde doivent etre des nombres valides !");

        } catch (AgeInvalideException | UtilisateurDejaExistantException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // DISPLAY ALL USERS
    private void afficherUtilisateurs() {

        zoneAffichage.setText("");

        List<Utilisateur> liste = systeme.getListeUtilisateurs();

        if (liste.isEmpty()) {
            zoneAffichage.setText("Aucun utilisateur enregistre !");
            return;
        }

        zoneAffichage.append("------------- LISTE DES UTILISATEURS ------------\n\n");

        for (Utilisateur u : liste) {

            zoneAffichage.append("ID          : " + u.getId() + "\n");
            zoneAffichage.append("Nom         : " + u.getNom() + "\n");
            zoneAffichage.append("Age         : " + u.getAge() + "\n");
            zoneAffichage.append("Type        : " + u.getType() + "\n");

            if (u instanceof Abonne) {
                Abonne a = (Abonne) u;

                zoneAffichage.append("Abonnement  : " + a.getTypeAbonnement() + "\n");
                zoneAffichage.append("Solde       : " + a.getSolde() + " DA\n");
            }

            zoneAffichage.append("\n--------------------------------------------\n\n");
        }
    }

    // SEARCH USER
    private void rechercherUtilisateur() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir un ID !");
            return;
        }

        try {

            Utilisateur u = systeme.rechercherUtilisateur(id);

            if (u == null) {
                zoneAffichage.setText("Utilisateur introuvable !");
                return;
            }

            zoneAffichage.setText("");

            zoneAffichage.append("---------- UTILISATEUR TROUVE -----------\n\n");
            zoneAffichage.append("ID          : " + u.getId() + "\n");
            zoneAffichage.append("Nom         : " + u.getNom() + "\n");
            zoneAffichage.append("Age         : " + u.getAge() + "\n");
            zoneAffichage.append("Type        : " + u.getType() + "\n");

            if (u instanceof Abonne) {
                Abonne a = (Abonne) u;
                zoneAffichage.append("Abonnement  : " + a.getTypeAbonnement() + "\n");
                zoneAffichage.append("Solde       : " + a.getSolde() + " DA\n");
            }

            zoneAffichage.append("\n----------------------------------------\n");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de recherche",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // DELETE USER
    private void supprimerUtilisateur() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID de l'utilisateur !");
            return;
        }

        try {

            Utilisateur u = systeme.rechercherUtilisateur(id);

            if (u == null) {
                JOptionPane.showMessageDialog(this,
                    "Utilisateur introuvable !");
                return;
            }

            systeme.supprimerUtilisateur(id);

            JOptionPane.showMessageDialog(this,
                "Utilisateur supprime avec succes !");

            zoneAffichage.setText(
                "------------ SUPPRESSION REUSSIE -------------\n\n" +
                "L'utilisateur avec ID : " + id +
                "\na ete supprime avec succes !\n" +
                "\n-----------------------------------------"
            );

        } catch (IllegalArgumentException | IllegalStateException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Suppression impossible",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    // CLEAR FORM
    private void viderChamps() {

        txtId.setText("");
        txtNom.setText("");
        txtAge.setText("");
        txtTypeAbonnement.setText("");
        txtSolde.setText("");
    }
}
