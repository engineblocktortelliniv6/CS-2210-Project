import java.time.LocalDate;

/**
 * @author Xavier Cheney
 * Created on December 2, 2026
 */
public class AddOrderGUI extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddOrderGUI.class.getName());

    private OrderCatalogue orderCatalogue;
    private PersonCatalogue personCatalogue;
    private Warehouse warehouse;
    private Staff signInStaff;
    private ProductCatalogue productsToOrder;
    private String isUpdateMenuOrAddMenu;
    private Order updateMenuOrder;
    
    /**
     * Creates new form AddOrderGUI
     */
    public AddOrderGUI() {
        initComponents();
    }
    
    public AddOrderGUI(OrderCatalogue orderCatalogue, PersonCatalogue personCatalogue, Warehouse warehouse, Staff signInStaff, Order updateMenuOrder) {
        this();
        this.orderCatalogue = orderCatalogue;
        this.personCatalogue = personCatalogue;
        this.warehouse = warehouse;
        this.signInStaff = signInStaff;
        this.updateMenuOrder = updateMenuOrder;
        if (this.updateMenuOrder == null) {
            this.isUpdateMenuOrAddMenu = "add";
        } else {
            this.isUpdateMenuOrAddMenu = "update";
        }
        setID();
        setDate();
        populateNameOfOrdererDropdown();
        populateProductToOrderDropdown();
        setTitle();
    }
    
    /**
     * Updates the title to be whatever this menu instance is.
     */
    private void setTitle() {
        if (isUpdateMenuOrAddMenu.equals("add")) {
            titleLbl.setText("Add Order Menu");
        } else {
            titleLbl.setText("Update Order Menu");
        }
    }
    
    /**
     * Fills the id field so that the user doesn't have to
     * with a value that they're likely to use.
     */
    private void setID() {
        if (isUpdateMenuOrAddMenu.equals("add")) {
            orderIDTextField.setEditable(true);
            int largest = orderCatalogue.get(0).getOrderID();
            for (int i = 0; i < orderCatalogue.getCatalogue().size(); i++ ) {
                if (orderCatalogue.get(i).getOrderID() > largest) {
                    largest = orderCatalogue.get(i).getOrderID();
                }
            }
            largest ++;
            orderIDTextField.setText(String.valueOf(largest));
        } else {
            orderIDTextField.setEditable(false);
            orderIDTextField.setText(String.valueOf(updateMenuOrder.getOrderID()));
        }
    }
    
    /**
     * Fills the date field so that the user doesn't have to
     * with the current day.
     * That's the day that I personally think is the most likely the user is going to use.
     */
    private void setDate() {
        String date = LocalDate.now().toString();
        dateTextField.setText(date);
    }
    
    /**
     * Fills the name of orderer drop-down menu with the list of all suppliers.
     */
    private void populateNameOfOrdererDropdown() {
        nameOfOrdererDropdownMenu.removeAllItems();
        for (int i = 0; i < personCatalogue.size(); i++ ) {
            Person p = personCatalogue.get(i);
            if (p instanceof Supplier) {
                nameOfOrdererDropdownMenu.addItem(p.getName());
            }
        }
    }
    
    /**
     * Finds the selected supplier from the person catalogues,
     * then fills the product to order drop-down menu with
     * the products that you can order from them.
     */
    private void populateProductToOrderDropdown() {
        productToOrderDropdownMenu.removeAllItems();
        for (int i = 0; i < personCatalogue.size(); i++ ) {
            Person p = personCatalogue.get(i);
            if (p instanceof Supplier) {
                Supplier s = (Supplier) p;
                System.out.println("personCatalogue.get(i).getName(): " + s.getName());
                String nameOfOrderer = (String) nameOfOrdererDropdownMenu.getSelectedItem();
                System.out.println("nameOfOrderer: " + nameOfOrderer);
                if (s.getName().equals(nameOfOrderer)) {
                    productsToOrder = s.getProducts();
                    for (int j = 0; j < productsToOrder.size(); j++ ) {
                        productToOrderDropdownMenu.addItem(productsToOrder.get(j).getName());
                        System.out.println("productsToOrder.get(j).getName(): " + productsToOrder.get(j).getName());
                    }
                }
            }
        }
    }

    /**
     * Take the information in this object and adds it to the orderCatalogue.
     */
    public void addOrder() {
        int ID = Integer.parseInt(orderIDTextField.getText());

        String personName = (String) nameOfOrdererDropdownMenu.getSelectedItem();
        Person orderer = personCatalogue.searchForPersonByName(personName);
        if (orderer == null) {
            System.out.println("Person not found in catalogue. Add order operation aborted.");
            return;
        }

        String prodName = (String) productToOrderDropdownMenu.getSelectedItem();
        Product product = warehouse.searchForProductByName(prodName);
        if (product == null) {
            System.out.println("Product not found in warehouse inventory. Add order operation aborted.");
            return;
        }
        ProductCatalogue catalogue = new ProductCatalogue();
        catalogue.addProduct(product);

        String date = dateTextField.getText();

        // construct order from the given information
        Order newOrder = new Order(ID, catalogue, orderer, signInStaff, date);
        // delete the old order if all we are doing is updating
        if (isUpdateMenuOrAddMenu.equals("update")) {
            int IDtoDelete = updateMenuOrder.getOrderID();
            orderCatalogue.removeOrderByID(IDtoDelete);
        }
        // add the new order with the changed/new information
        orderCatalogue.addOrder(newOrder);
        System.out.println("Order " + ID + " has been placed successfully.");
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jToggleButton1 = new javax.swing.JToggleButton();
        titleLbl = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        orderIDTextField = new javax.swing.JTextField();
        orderIDLable = new javax.swing.JLabel();
        nameOfOrdererDropdownMenu = new javax.swing.JComboBox<>();
        nameOfOrdererLable = new javax.swing.JLabel();
        productToOrderDropdownMenu = new javax.swing.JComboBox<>();
        productToOrderLable = new javax.swing.JLabel();
        dateLable = new javax.swing.JLabel();
        dateTextField = new javax.swing.JTextField();
        submitButton = new javax.swing.JButton();
        errorMessageLabel = new javax.swing.JLabel();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        jToggleButton1.setText("jToggleButton1");

        titleLbl.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        titleLbl.setText("Add/Update Order");

        orderIDLable.setText("order ID");

        nameOfOrdererDropdownMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 9234" }));
        nameOfOrdererDropdownMenu.addActionListener(this::nameOfOrdererDropdownMenuActionPerformed);

        nameOfOrdererLable.setText("name of orderer");

        productToOrderDropdownMenu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        productToOrderLable.setText("product to order");

        dateLable.setText("date");

        dateTextField.addActionListener(this::dateTextFieldActionPerformed);

        submitButton.setText("submit");
        submitButton.addActionListener(this::submitButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(titleLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(productToOrderDropdownMenu, 0, 107, Short.MAX_VALUE)
                                    .addComponent(nameOfOrdererDropdownMenu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(orderIDTextField)
                                    .addComponent(dateTextField))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nameOfOrdererLable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(orderIDLable, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(productToOrderLable, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(dateLable, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(submitButton)
                                    .addComponent(errorMessageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap(93, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(orderIDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(orderIDLable))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameOfOrdererDropdownMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nameOfOrdererLable))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(productToOrderDropdownMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(productToOrderLable))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dateLable)
                    .addComponent(dateTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(submitButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(errorMessageLabel)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dateTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateTextFieldActionPerformed

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        addOrder();
        this.setVisible(false);
    }//GEN-LAST:event_submitButtonActionPerformed

    private void nameOfOrdererDropdownMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameOfOrdererDropdownMenuActionPerformed
        populateProductToOrderDropdown();
    }//GEN-LAST:event_nameOfOrdererDropdownMenuActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AddOrderGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel dateLable;
    private javax.swing.JTextField dateTextField;
    private javax.swing.JLabel errorMessageLabel;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JComboBox<String> nameOfOrdererDropdownMenu;
    private javax.swing.JLabel nameOfOrdererLable;
    private javax.swing.JLabel orderIDLable;
    private javax.swing.JTextField orderIDTextField;
    private javax.swing.JComboBox<String> productToOrderDropdownMenu;
    private javax.swing.JLabel productToOrderLable;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLbl;
    // End of variables declaration//GEN-END:variables
}
