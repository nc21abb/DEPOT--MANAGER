/*
 *  complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;
import model.ProcessingResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Holds the buttons the user interacts with to drive the simulation. */
public class ControlPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    public static final Color BACKGROUND = new Color(23, 43, 58);
    public static final Color ACCENT = new Color(48, 145, 128);
    public static final Color TEXT = new Color(235, 242, 246);


    private final JButton processNextButton = new JButton("Process Next Customer");
    private final JButton endDayButton = new JButton("End Day");

    /**
     * Creates the panel of buttons that drive the simulation. It must
     * contain at least a "Process Next Customer" button, which asks the
     * controller to process the next customer and shows the result in the
     * processing panel, and an "End Day" button, which asks the controller to
     * write the end-of-day report and log file and tells the user (with a
     * dialog) whether this succeeded. Use anonymous ActionListener classes,
     * not lambdas.
     *
     * @param controller      the controller that performs the actions
     * @param processingPanel the panel in which to show each processing result
     */
    public ControlPanel(DepotController controller, ProcessingPanel processingPanel) {

        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        setBackground(BACKGROUND);

        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        processNextButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        processNextButton.setBackground(ACCENT);
        processNextButton.setForeground(Color.WHITE);
        processNextButton.setFocusPainted(false);
        processNextButton.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        processNextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        endDayButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        endDayButton.setBackground(new Color(41, 66, 83));
        endDayButton.setForeground(TEXT);
        endDayButton.setFocusPainted(false);
        endDayButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT, 1),
            BorderFactory.createEmptyBorder(9, 17, 9, 17)
        ));

        endDayButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // customer button
        processNextButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                ProcessingResult result = controller.processNextCustomer();

                processingPanel.showResult(result);
            }
        });

        add(processNextButton);

        // end day button
        endDayButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    controller.endDay("end_of_day_report.txt", "depot_log.txt");

                    JOptionPane.showMessageDialog(
                        ControlPanel.this,
                        "End-of-day report and log saved successfully.",
                        "End Day",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                } catch (java.io.IOException ex) {

                    JOptionPane.showMessageDialog(
                        ControlPanel.this,
                        "Could not save the end-of-day files:\n" + ex.getMessage(),
                        "End Day Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
        
        add(endDayButton);
    }
}