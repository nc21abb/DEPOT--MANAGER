/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import model.Customer;
import model.CustomerQueue;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.util.List;

/** Displays the current queue of customers waiting to be served. */
public class CustomerQueuePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND = new Color(23, 43, 58);
    private static final Color ROW_DARK = new Color(35, 57, 73);
    private static final Color ROW_LIGHT = new Color(41, 66, 83);
    private static final Color ACCENT = new Color(48, 145, 128);
    private static final Color TEXT = new Color(235, 242, 246);

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> queueList = new JList<>(listModel);

    /**
     * Creates the panel that lists the customers waiting in the queue.
     */
    public CustomerQueuePanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        TitledBorder titledBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(ACCENT, 1),
            "Customer Queue",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 14),
            TEXT
        );

        setBorder(BorderFactory.createCompoundBorder(
            titledBorder,
            BorderFactory.createEmptyBorder(8, 10, 10, 10)
        ));

        queueList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        queueList.setBackground(BACKGROUND);
        queueList.setForeground(TEXT);
        queueList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        queueList.setFixedCellHeight(38);
        queueList.setSelectionBackground(ACCENT);
        queueList.setSelectionForeground(Color.WHITE);
        queueList.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        queueList.setCellRenderer(new CustomerListRenderer());

        JScrollPane  scrollPane = new JScrollPane(queueList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(58, 79, 94)));
        scrollPane.getViewport().setBackground(BACKGROUND);

        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Redisplays the queue so that it matches the current contents of the
     * given CustomerQueue, in queue order.
     *
     * @param customerQueue the queue to display
     */
    public void refresh(CustomerQueue customerQueue) {
        listModel.clear();

        if (customerQueue == null) {
            return;
        }

        List<Customer> customers =  customerQueue.getQueueSnapshot();

        for (Customer customer : customers) {
            String customerDetails = String.format(
                "Customer #%d | %S",
                customer.getSequenceNumber(),
                customer.getName()
            );

            listModel.addElement(customerDetails);
        }

        
    }

    private class CustomerListRenderer extends DefaultListCellRenderer {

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

            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(55, 76, 91)),
                BorderFactory.createEmptyBorder(0, 10, 0, 8)));

                setFont(new Font("Segoe UI", Font.PLAIN, 13));

                return this; 

            }
      
        }
    
    }
