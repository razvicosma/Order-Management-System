package com.example.ordersmanagement.presentation;

import com.example.ordersmanagement.bll.BillBLL;
import com.example.ordersmanagement.bll.ClientBLL;
import com.example.ordersmanagement.bll.OrderBLL;
import com.example.ordersmanagement.bll.ProductBLL;
import com.example.ordersmanagement.model.Bill;
import com.example.ordersmanagement.model.Client;
import com.example.ordersmanagement.model.Orders;
import com.example.ordersmanagement.model.Product;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.lang.reflect.Field;
import java.util.List;

/**
 The DialogController class is a controller for a dialog box that allows the user to create, update, or delete objects of type T.
 The dialog box has three labels and three corresponding input fields.
 The labels are set dynamically based on the type of object. The input fields are text fields or choice boxes, depending on the type of object.
 The dialog box also has a confirm button, a delete button, and a close button.
 The confirm button saves the object, the delete button deletes the object, and the close button closes the dialog box.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class DialogController<T> {
    @FXML
    private Label l1,l2,l3;
    @FXML
    private TextField f1,f2,f3;
    @FXML
    private ChoiceBox<Client> b2;
    @FXML
    private ChoiceBox<Product> b3;
    @FXML
    private Button delete1;
    private Class<T> obj;
    @FXML
    private DialogPane dialog;
    private boolean updating = false;
    private int id;
    Stage stage;

    public boolean isUpdating() {
        return updating;
    }

    public void setUpdating(boolean updating) {
        this.updating = updating;
        delete1.setVisible(updating);
    }

    public Class<T> getObj() {
        return obj;
    }

    public void setObj(Class<T> obj) {
        this.obj = obj;
    }
    public void setLabels() {
        int labelIndex = 0;
        if(obj.equals(Orders.class)){
            f2.setVisible(false);
            f3.setVisible(false);
            b2.setVisible(true);
            b3.setVisible(true);
            List<Client> clients = ClientBLL.getData().findAll();
            List<Product> products = ProductBLL.getData().findAll();
            b2.getItems().addAll(clients);
            b3.getItems().addAll(products);
        }
        for (Field field : obj.getDeclaredFields()) {
                field.setAccessible(true);
                if(labelIndex == 0) {
                    labelIndex++;
                    continue;
                }
                if (labelIndex == 1) {
                    l1.setText(field.getName());
                } else if (labelIndex == 2) {
                    l2.setText(field.getName());
                } else if (labelIndex == 3) {
                    l3.setText(field.getName());
                }
                labelIndex++;
            if (labelIndex >= 4) break;
        }
    }
    public void setFields(T t) throws IllegalAccessException {
        int fieldIndex = 0;
        for (Field field : t.getClass().getDeclaredFields()) {
            if (field.getName().equals("id")) {
                field.setAccessible(true);
                id=Integer.parseInt(field.get(t).toString());
                continue;
            }
            field.setAccessible(true);
            switch (fieldIndex) {
                case 0:
                    f1.setText(field.get(t).toString());
                    break;
                case 1:
                    f2.setText(field.get(t).toString());
                    break;
                case 2:
                    f3.setText(field.get(t).toString());
                    break;
                default:
                    break;
            }
            fieldIndex++;
        }
    }
    @FXML
    protected void onConfirmClick(){
        if (!validateFields()){ showAlert("Invalid fields"); return;}
        if (obj.equals(Client.class)) {
            Client client = new Client(f1.getText(), f2.getText(), f3.getText());
            if (updating) {
                client.setId(id);
                ClientBLL.getData().update(client);
            } else ClientBLL.getData().insert(client);
        } else if (obj.equals(Product.class)) {
            Product product = new Product(f1.getText(), Integer.parseInt(f2.getText()), Integer.parseInt(f3.getText()));
            if (updating) {
                product.setId(id);
                ProductBLL.getData().update(product);
            } else ProductBLL.getData().insert(product);
        } else if (obj.equals(Orders.class)) {
            Orders orders = new Orders(Integer.parseInt(f1.getText()), b2.getValue().getId(), b3.getValue().getId());
            if (updating) {
                orders.setId(id);
                OrderBLL.getData().update(orders);
            } else {
                Product product = b3.getValue();
                if (product.getStock()-orders.getQuantity()<0){
                    showAlert("Order quantity exceeds product stock.");
                    return;}
                OrderBLL.getData().insert(orders);
                BillBLL.getData().insert(new Bill(OrderBLL.getData().findAll().getLast().getId(),orders.getQuantity()*product.getPrice()));
                product.setStock(product.getStock()-orders.getQuantity());
                ProductBLL.getData().update(product);
            }
        } else System.out.println("ERROR");
        onCloseClick();}

    @FXML
    protected void onDeleteClick(){
        if(obj.equals(Client.class)) {
            Client client = new Client();
            client.setId(id);
            ClientBLL.getData().delete(client);
        } else if (obj.equals(Product.class)) {
            Product product = new Product();
            product.setId(id);
            ProductBLL.getData().delete(product);
        } else if (obj.equals(Orders.class)) {
            Orders orders = new Orders();
            orders.setId(id);
            OrderBLL.getData().delete(orders);
        } else System.out.println("ERROR");
        onCloseClick();
    }
    @FXML
    protected void onCloseClick(){
        stage = (Stage) dialog.getScene().getWindow();
        stage.close();
    }
    private boolean validateFields() {
        return !f1.getText().isBlank() && ((!f2.getText().isBlank() && !f3.getText().isBlank()) ||
                (!b2.getSelectionModel().isEmpty() && !b3.getSelectionModel().isEmpty()));
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.show();
    }
}
