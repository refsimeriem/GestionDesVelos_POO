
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

public class GestionVelos extends JFrame {

    private SystemeVelos systeme;

    private JTextField txtId;
    private JTextField txtMarque;
    private JTextField txtTarif;
    private JTextField txtCaracteristique;

    private JComboBox<String> comboCategorie;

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

    public GestionVelos(SystemeVelos systeme) {

        this.systeme = systeme;

        setTitle(" Gestion des vélos");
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

        

        JLabel titre = new JLabel("Gestion des vélos");
        titre.setFont(new Font("SansSerif", Font.BOLD, 27));
        titre.setForeground(DARK_PURPLE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Bicycle inventory management");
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
        txtMarque = creerChamp();
        txtTarif = creerChamp();
        txtCaracteristique = creerChamp();

        comboCategorie = new JComboBox<>(new String[] {
            "Classique",
            "Electrique",
            "Tout Terrain"
        });

        comboCategorie.setFont(new Font("SansSerif", Font.PLAIN, 14));
        comboCategorie.setForeground(DARK_PURPLE);
        comboCategorie.setBackground(WHITE);
        comboCategorie.setBorder(new LineBorder(LAVENDER, 1, true));

        ajouterLigne(formulaire, "ID du vélo", txtId);
        ajouterLigne(formulaire, "Marque", txtMarque);
        ajouterLigne(formulaire, "Tarif horaire (DA)", txtTarif);
        ajouterLigne(formulaire, "Catégorie", comboCategorie);
        ajouterLigne(formulaire, "Caractéristique", txtCaracteristique);

        contenu.add(formulaire, BorderLayout.NORTH);

        // CATEGORY INFORMATION
        JLabel aide = new JLabel(
            "  Classique : type de frein | Électrique : autonomie (km) | Tout Terrain : taille de roue"
        );
        aide.setFont(new Font("SansSerif", Font.ITALIC, 11));
        aide.setForeground(PURPLE);

        JPanel panneauAide = new JPanel(new BorderLayout());
        panneauAide.setBackground(BACKGROUND);
        panneauAide.add(aide, BorderLayout.CENTER);

        // BUTTONS
        JPanel boutons = new JPanel(new GridLayout(2, 2, 12, 10));
        boutons.setBackground(BACKGROUND);
        boutons.setBorder(new EmptyBorder(5, 5, 5, 5));

        JButton btnAjouter = creerBouton("Ajouter vélo");
        JButton btnAfficher = creerBouton("Afficher vélos");
        JButton btnRechercher = creerBouton("Rechercher");
        JButton btnSupprimer = creerBouton("Supprimer");

        boutons.add(btnAjouter);
        boutons.add(btnAfficher);
        boutons.add(btnRechercher);
        boutons.add(btnSupprimer);

        JPanel panneauActions = new JPanel(new BorderLayout(5, 5));
        panneauActions.setBackground(BACKGROUND);
        panneauActions.add(panneauAide, BorderLayout.NORTH);
        panneauActions.add(boutons, BorderLayout.CENTER);

        // DISPLAY AREA
        JPanel panneauAffichage = new JPanel(new BorderLayout(5, 8));
        panneauAffichage.setBackground(BACKGROUND);

        JLabel titreAffichage = new JLabel("  Informations des vélos");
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
        contenu.add(panneauActions, BorderLayout.SOUTH);

        principal.add(contenu, BorderLayout.CENTER);

        // BUTTON ACTIONS
        btnAjouter.addActionListener(e -> ajouterVelo());
        btnAfficher.addActionListener(e -> afficherVelos());
        btnRechercher.addActionListener(e -> rechercherVelo());
        btnSupprimer.addActionListener(e -> supprimerVelo());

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
    private void ajouterLigne(JPanel panel, String texte, JComponent champ) {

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

    // ADD A BICYCLE
    private void ajouterVelo() {

        try {

            String id = txtId.getText().trim();
            String marque = txtMarque.getText().trim();
            String tarifTexte = txtTarif.getText().trim();
            String caracteristique = txtCaracteristique.getText().trim();

            String categorie = (String) comboCategorie.getSelectedItem();

            if (id.isEmpty() || marque.isEmpty() ||
                tarifTexte.isEmpty() || caracteristique.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Veuillez remplir tous les champs !",
                    "Champs manquants",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            double tarif = Double.parseDouble(tarifTexte);

            if (!Double.isFinite(tarif) || tarif <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Le tarif doit etre un nombre positif et valide !");
                return;
            }

            Velo v;

            if ("Classique".equals(categorie)) {

                v = new VeloClassique(
                    id, marque, tarif, caracteristique
                );

            } else if ("Electrique".equals(categorie)) {

                double autonomie = Double.parseDouble(caracteristique);

                v = new VeloElectrique(
                    id, marque, tarif, autonomie
                );

            } else {

                double tailleRoue = Double.parseDouble(caracteristique);

                v = new VeloToutTerrain(
                    id, marque, tarif, tailleRoue
                );
            }

            systeme.ajouterVelo(v);

            zoneAffichage.setText(
                "========== VELO AJOUTE AVEC SUCCES ==========\n\n" +
                "ID            : " + v.getIdVelo() + "\n" +
                "Marque        : " + v.getMarque() + "\n" +
                "Categorie     : " + v.getCategorie() + "\n" +
                "Tarif         : " + v.getTarifHoraire() + " DA/heure\n" +
                "Disponibilite : Disponible\n" +
                "\n---------------------------------------------"
            );

            JOptionPane.showMessageDialog(this,
                "Velo ajoute avec succes !");

            viderChamps();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Le tarif, l'autonomie et la taille de roue doivent etre numeriques !",
                "Erreur de saisie",
                JOptionPane.ERROR_MESSAGE);

        } catch (VeloDejaExistantException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Velo deja existant",
                JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // DISPLAY ALL BICYCLES
    private void afficherVelos() {

        zoneAffichage.setText("");

        List<Velo> liste = systeme.getListeVelos();

        if (liste.isEmpty()) {
            zoneAffichage.setText("Aucun velo enregistre !");
            return;
        }

        zoneAffichage.append("========== LISTE DES VELOS ==========\n\n");

        for (Velo v : liste) {

            zoneAffichage.append("ID          : " + v.getIdVelo() + "\n");
            zoneAffichage.append("Marque      : " + v.getMarque() + "\n");
            zoneAffichage.append("Categorie   : " + v.getCategorie() + "\n");
            zoneAffichage.append("Tarif       : " + v.getTarifHoraire() + " DA/heure\n");

            String disponibilite = v.getDisponible() ? "Disponible" : "Loue";

            zoneAffichage.append("Disponibilite : " + disponibilite + "\n");

            zoneAffichage.append("Caracteristique : ");

            if (v instanceof VeloClassique) {
                zoneAffichage.append("Velo classique\n");

            } else if (v instanceof VeloElectrique) {
                zoneAffichage.append("Autonomie : " +
                    ((VeloElectrique) v).getAutonomie() + " km\n");

            } else if (v instanceof VeloToutTerrain) {
                zoneAffichage.append("Taille roue : " +
                    ((VeloToutTerrain) v).getTailleRoue() + "\n");
            }

            zoneAffichage.append("\n-------------------------------------\n\n");
        }
    }

    // SEARCH A BICYCLE
    private void rechercherVelo() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID du velo !");
            return;
        }

        try {

            Velo v = systeme.rechercherVelo(id);

            if (v == null) {
                zoneAffichage.setText("Velo introuvable !");
                return;
            }

            zoneAffichage.setText("");

            zoneAffichage.append("========== VELO TROUVE ==========\n\n");
            zoneAffichage.append("ID            : " + v.getIdVelo() + "\n");
            zoneAffichage.append("Marque        : " + v.getMarque() + "\n");
            zoneAffichage.append("Categorie     : " + v.getCategorie() + "\n");
            zoneAffichage.append("Tarif         : " + v.getTarifHoraire() + " DA/heure\n");
            zoneAffichage.append("Disponibilite : " +
                (v.getDisponible() ? "Disponible" : "Loue") + "\n");

            if (v instanceof VeloClassique) {
                zoneAffichage.append("Caracteristique : Velo classique\n");

            } else if (v instanceof VeloElectrique) {
                zoneAffichage.append("Autonomie     : " +
                    ((VeloElectrique) v).getAutonomie() + " km\n");

            } else if (v instanceof VeloToutTerrain) {
                zoneAffichage.append("Taille roue   : " +
                    ((VeloToutTerrain) v).getTailleRoue() + "\n");
            }

            zoneAffichage.append("\n---------------------------------\n");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erreur de recherche",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // DELETE A BICYCLE
    private void supprimerVelo() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez saisir l'ID du velo !");
            return;
        }

        try {

            Velo v = systeme.rechercherVelo(id);

            if (v == null) {
                JOptionPane.showMessageDialog(this,
                    "Velo introuvable !");
                return;
            }

            systeme.supprimerVelo(id);

            JOptionPane.showMessageDialog(this,
                "Velo supprime avec succes !");

            zoneAffichage.setText(
                "========== SUPPRESSION REUSSIE ==========\n\n" +
                "Le velo avec ID : " + id +
                "\na ete supprime avec succes !\n" +
                "\n-----------------------------------------"
            );

        } catch (VeloIntrouvableException ex) {

            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Velo introuvable",
                JOptionPane.ERROR_MESSAGE);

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
        txtMarque.setText("");
        txtTarif.setText("");
        txtCaracteristique.setText("");
    }
}
