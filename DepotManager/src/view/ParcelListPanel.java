/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Parcel;
import model.ParcelMap;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.util.List;

/** Displays the list of parcels still awaiting collection. */
public class ParcelListPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND = new Color(23, 43, 58);
    private static final Color ROW_DARK = new Color(35, 57, 73);
    private static final Color ROW_LIGHT = new Color(41, 66, 83);
    private static final Color ACCENT = new Color(48, 145, 125);
    private static final Color TEXT = new Color(235, 242, 246); 


    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> parcelList = new JList<>(listModel);

    /**
     * Creates the panel that lists the parcels awaiting collection.
     */
    public ParcelListPanel() {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        TitledBorder titledBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT, 1),
            "Parcels Awaiting colletion",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT
        );

        setBorder(BorderFactory.createCompoundBorder
            (titledBorder,
            BorderFactory.createEmptyBorder(8 ,10, 10, 10)
       ));


        parcelList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        parcelList.setBackground(BACKGROUND);
        parcelList.setForeground(TEXT);
        parcelList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        parcelList.setFixedCellHeight(38);
        parcelList.setSelectionBackground(ACCENT);
        parcelList.setSelectionForeground(Color.WHITE);
        parcelList.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        parcelList.setCellRenderer(new ParcelListRenderer());

        JScrollPane scrollPane = new JScrollPane(parcelList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(58, 79, 94)));

        scrollPane.getViewport().setBackground(BACKGROUND);

        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Redisplays the uncollected parcels in the given ParcelMap, longest
     * waiting first (see ParcelMap.getUncollectedSortedByDaysInDepot).
     *
     * @param parcelMap the parcels to display
     */
    public void refresh(ParcelMap parcelMap) {
        listModel.clear();

        if (parcelMap == null) {
            return;
        }

        List<Parcel> parcels = parcelMap.getUncollectedSortedByDaysInDepot();

        for (Parcel parcel : parcels) {
            String parcelDetails = String.format(
                "%S| %.2f kg | %.2f x %.2f | %d days waiting ",
                parcel.getId(),
                parcel.getWeight(),
                parcel.getLength(),
                parcel.getHeight(),
                parcel.getDaysInDepot()
            );
            listModel.addElement(parcelDetails);
        }
    }

    private class ParcelListRenderer extends DefaultListCellRenderer {

        private static final long serialVersionUID = 1L; 

        @Override

        public Component getListCellRendererComponent(
            JList<?> list, 
            Object value, 
            int index, 
            boolean isSelected, 
            boolean cellHasFocus) {

        super.getListCellRendererComponent(
            list, value, index, isSelected, cellHasFocus);

            if (!isSelected) {
                setBackground(index % 2 == 0 ? ROW_DARK : ROW_LIGHT);
                setForeground(TEXT);
            }
            setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color (55, 77, 92)),
            BorderFactory.createEmptyBorder(0, 10, 0, 8)));

            setFont(new Font("Segoe UI", Font.PLAIN, 13));

            return this;

        }
    }
}

 