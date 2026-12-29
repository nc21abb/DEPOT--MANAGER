/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND = new Color (23, 43, 58);
    

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {

        this.controller = controller;

        setTitle("Depot Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);

        //control panel 
        ControlPanel controlPanel = new ControlPanel(controller, processingPanel);

        //arrange the panels
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(BACKGROUND);
        ((JPanel) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );
        
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        topPanel.setBackground(BACKGROUND);

        
        topPanel.add(parcelListPanel);
        topPanel.add(customerQueuePanel);
        
        add(topPanel, BorderLayout.CENTER);
        add(processingPanel, BorderLayout.EAST);
        add(controlPanel, BorderLayout.SOUTH);

        controller.addListener(this);

        //display intial data 
        onDepotUpdated();

        //display the window
        setVisible(true);
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list and customer queue panels from the controller's model.
     */
    @Override
    public void onDepotUpdated() {
        
        parcelListPanel.refresh(controller.getParcelMap());

        customerQueuePanel.refresh(controller.getCustomerQueue());
    }
}
