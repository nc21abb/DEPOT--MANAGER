/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.ProcessingResult;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import java.awt.*;

/** Displays details of the parcel most recently processed by the worker. */
public class ProcessingPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND = new Color(23, 43, 58);
    private static final Color ACCENT = new Color(48, 145, 128);
    private static final Color TEXT = new Color(235, 242, 246);


    private final JTextArea detailsArea = new JTextArea(6, 24);

    /**
     * Creates the panel that shows the outcome of the most recent
     * processing of a customer.
     */
    public ProcessingPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        TitledBorder titledBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT, 1), 
            "Processing Results",
            TitledBorder.LEFT, 
            TitledBorder.TOP, 
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT
        );

        setBorder(BorderFactory.createCompoundBorder
            (titledBorder,
            BorderFactory.createEmptyBorder(8, 10, 10, 10)
     ));


       detailsArea.setBackground(BACKGROUND);
       detailsArea.setForeground(TEXT);
       detailsArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
       detailsArea.setEditable(false);
       detailsArea.setLineWrap(true);
       detailsArea.setWrapStyleWord(true);
       detailsArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
       
       
       JScrollPane scrollPane = new JScrollPane(detailsArea);
       scrollPane.setBorder(BorderFactory.createLineBorder(new Color(58, 79, 94)));

       scrollPane.getViewport().setBackground(BACKGROUND); 

       add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Shows the given result: for a successful result, the customer's name,
     * the parcel ID and the fee; for a failed result, the failure message.
     * A null result clears the display.
     *
     * @param result the result to show (may be null)
     */
    public void showResult(ProcessingResult result) {
        
        if (result == null) {
            detailsArea.setText("");
            return;
        }

        if (result.isSuccess()) {
            detailsArea.setText(
                "COLLECTION SUCCESSFUL\n\n"
                + "Customer: " + result.getCustomer().getName() + "\n"
                + "Parcel ID: " + result.getParcel().getId() + "\n"
                + String.format("Fee: £%.2f", result.getFee())

            );

        } else {
            detailsArea.setText(
                "COLLECTION FAILED\n\n"
                + result.getMessage()
            );
        }
    }

}