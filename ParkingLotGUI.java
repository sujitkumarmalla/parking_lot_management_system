import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class ParkingLotGUI extends Frame {
    private TextArea inventoryArea, notificationArea;
    private Map<String, Integer> inventory = new HashMap<>();
    private Panel itemPanel;

    public ParkingLotGUI() {
        setTitle("Simple Inventory Management");
        setSize(500, 600);
        setLayout(new FlowLayout());
        setBackground(new Color(240, 248, 255)); // Light blue background

        
        Panel labelPanel = new Panel(new GridLayout(1, 2, 5, 5));
        labelPanel.setBackground(new Color(224, 255, 255)); // Light cyan for the label panel
        labelPanel.add(new Label("Item Name", Label.CENTER)); // Add "Item Name" label
        labelPanel.add(new Label("Quantity", Label.CENTER));  // Add "Quantity" label
        add(labelPanel);

       
        itemPanel = new Panel(new GridLayout(0, 2, 5, 5));
        itemPanel.setBackground(new Color(224, 255, 255)); // Light cyan for input panel
        add(itemPanel);

        
        Button addInputRowButton = createColoredButton("Add Item Row", Color.WHITE, new Color(60, 179, 113));
        addInputRowButton.addActionListener(e -> addInputRow());
        add(addInputRowButton);

       
        Button removeInputRowButton = createColoredButton("Remove Last Row", Color.WHITE, new Color(255, 99, 71));
        removeInputRowButton.addActionListener(e -> removeInputRow());
        add(removeInputRowButton);

     
        Button addItemButton = createColoredButton("Add/Update Items", Color.WHITE, new Color(100, 149, 237));
        addItemButton.addActionListener(e -> addMultipleItems());
        add(addItemButton);

       
        Button checkStockButton = createColoredButton("Check Stock", Color.WHITE, new Color(255, 215, 0));
        checkStockButton.addActionListener(e -> checkLowStock());
        add(checkStockButton);

   
        Button supplyItemButton = createColoredButton("Supply Item", Color.WHITE, new Color(123, 104, 238));
        supplyItemButton.addActionListener(e -> supplyItem());
        add(supplyItemButton);

        
        inventoryArea = new TextArea("Inventory:\n", 10, 50, TextArea.SCROLLBARS_VERTICAL_ONLY);
        inventoryArea.setEditable(false);
        inventoryArea.setBackground(new Color(245, 245, 220)); // Beige background for inventory
        inventoryArea.setForeground(Color.BLACK); // Black text for better contrast
        add(inventoryArea);

     
        notificationArea = new TextArea("Notifications:\n", 5, 50, TextArea.SCROLLBARS_VERTICAL_ONLY);
        notificationArea.setEditable(false);
        notificationArea.setBackground(new Color(255, 239, 213)); // Peach puff background for notifications
        notificationArea.setForeground(Color.DARK_GRAY); // Dark gray text
        add(notificationArea);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        addInputRow(); 
        setVisible(true);
    }

    private Button createColoredButton(String label, Color textColor, Color bgColor) {
        Button button = new Button(label);
        button.setForeground(textColor); 
        button.setBackground(bgColor);  
        return button;
    }

    private void addInputRow() {
        TextField itemNameField = new TextField(20);
        TextField quantityField = new TextField(10);

       
        itemNameField.setBackground(new Color(240, 255, 240)); // Honeydew
        quantityField.setBackground(new Color(240, 255, 240));
        itemNameField.setForeground(Color.DARK_GRAY);
        quantityField.setForeground(Color.DARK_GRAY);

        itemPanel.add(itemNameField);
        itemPanel.add(quantityField);
        itemPanel.revalidate();
        itemPanel.repaint();
    }

    private void removeInputRow() {
        if (itemPanel.getComponentCount() > 2) {
            itemPanel.remove(itemPanel.getComponentCount() - 1); // Remove last quantity field
            itemPanel.remove(itemPanel.getComponentCount() - 1); // Remove last item name field
            itemPanel.revalidate();
            itemPanel.repaint();
        } else {
            showNotification("Cannot remove the last row!");
        }
    }

    private void addMultipleItems() {
        Component[] components = itemPanel.getComponents();
        StringBuilder notificationBuilder = new StringBuilder();

        for (int i = 0; i < components.length; i += 2) {
            TextField itemNameField = (TextField) components[i];
            TextField quantityField = (TextField) components[i + 1];

            String itemName = itemNameField.getText().trim();
            String quantityText = quantityField.getText().trim();

            if (itemName.isEmpty() || quantityText.isEmpty()) {
                notificationBuilder.append("Row ").append((i / 2) + 1).append(": Missing item name or quantity.\n");
                continue;
            }

            try {
                int quantity = Integer.parseInt(quantityText);
                if (quantity <= 0) {
                    notificationBuilder.append("Row ").append((i / 2) + 1).append(": Quantity must be greater than zero.\n");
                    continue;
                }

                inventory.put(itemName, inventory.getOrDefault(itemName, 0) + quantity);
                notificationBuilder.append("Row ").append((i / 2) + 1).append(": ").append(itemName).append(" added/updated successfully.\n");

            } catch (NumberFormatException e) {
                notificationBuilder.append("Row ").append((i / 2) + 1).append(": Quantity must be a valid number.\n");
            }

          
            itemNameField.setText("");
            quantityField.setText("");
        }

        updateInventoryDisplay();
        showNotification(notificationBuilder.toString());
    }

    private void checkLowStock() {
        StringBuilder notifications = new StringBuilder("Low Stock Items:\n");
        boolean found = false;

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            if (entry.getValue() < 10) {
                notifications.append(entry.getKey()).append(" (").append(entry.getValue()).append(" units)\n");
                found = true;
            }
        }

        if (!found) {
            notifications.append("All items are sufficiently stocked.");
        }

        notificationArea.setText(notifications.toString());
    }

    private void supplyItem() {
        String itemName = "";
        String quantityText = "";

        Component[] components = itemPanel.getComponents();
        if (components.length >= 2) {
            itemName = ((TextField) components[0]).getText().trim();
            quantityText = ((TextField) components[1]).getText().trim();
        }

        if (itemName.isEmpty() || quantityText.isEmpty()) {
            showNotification("Please fill in the first row to supply an item!");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityText);
            if (quantity <= 0) {
                showNotification("Quantity must be greater than zero!");
                return;
            }

            
            if (inventory.containsKey(itemName)) {
                int currentStock = inventory.get(itemName);
                if (currentStock >= quantity) {
                    inventory.put(itemName, currentStock - quantity);
                    updateInventoryDisplay();
                    showNotification("Item supplied successfully! Remaining stock: " + (currentStock - quantity));
                } else {
                    showNotification("Not enough stock to supply! Available: " + currentStock);
                }
            } else {
                showNotification("Item does not exist in inventory!");
            }

            
            ((TextField) components[0]).setText("");
            ((TextField) components[1]).setText("");

        } catch (NumberFormatException e) {
            showNotification("Quantity must be a valid number!");
        }
    }

    private void updateInventoryDisplay() {
        StringBuilder inventoryText = new StringBuilder("Inventory:\n");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            inventoryText.append(entry.getKey()).append(": ").append(entry.getValue()).append(" units\n");
        }
        inventoryArea.setText(inventoryText.toString());
    }

    private void showNotification(String message) {
        notificationArea.setText("Notifications:\n" + message);
    }

    public static void main(String[] args) {
        new ParkingLotGUI();
    }
}