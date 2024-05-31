package com.example.ordersmanagement.presentation;

import com.example.ordersmanagement.bll.ClientBLL;
import com.example.ordersmanagement.bll.OrderBLL;
import com.example.ordersmanagement.bll.ProductBLL;
import com.example.ordersmanagement.model.Client;
import com.example.ordersmanagement.model.Orders;
import com.example.ordersmanagement.model.Product;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 This is the main controller class for the application's user interface.
 It initializes the UI elements, handles user interactions, and manages the display of data in a table view.
 The controller supports adding, updating, and deleting clients, products, and orders, and dynamically adjusts the table view to show the relevant data based on the user's selection.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class MainController<T> implements Initializable {
    @FXML
    private Label welcomeText;
    @FXML
    private Label welcomeText1;

    @FXML
    private TableView<T> table;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        welcomeText.setVisible(true);
        welcomeText1.setVisible(false);
        table.setVisible(false);
    }

    private void initTable(Class<T> objClass, List<T> objects) {
        welcomeText.setVisible(false);
        welcomeText1.setVisible(true);
        table.setVisible(true);
        table.getColumns().clear();
        for (Field field : objClass.getDeclaredFields()) {
            TableColumn<T, Object> column = new TableColumn<>(field.getName());
            column.setCellValueFactory(cellData -> {
                try {
                    field.setAccessible(true);
                    return new SimpleObjectProperty<>(field.get(cellData.getValue()));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            });
            table.getColumns().add(column);
        }
        ObservableList<T> data = FXCollections.observableArrayList(objects);
        table.setItems(data);
    }

    @FXML
    protected void onClientClick(){
        List<Client> objects = ClientBLL.getData().findAll();
        initTable((Class<T>) Client.class, (List<T>) objects);
    }

    @FXML
    protected void onProductClick(){
        List<Product> objects = ProductBLL.getData().findAll();
        initTable((Class<T>) Product.class, (List<T>) objects);
    }

    @FXML
    protected void onOrderClick(){
        List<Orders> objects = OrderBLL.getData().findAll();
        initTable((Class<T>) Orders.class, (List<T>) objects);
    }

    @FXML
    protected void onAddClient() throws IOException, IllegalAccessException {
        openDialog(null,Client.class);
    }

    @FXML
    protected void onAddProduct() throws IOException, IllegalAccessException {
        openDialog(null,Product.class);
    }

    @FXML
    protected void onAddOrder() throws IOException, IllegalAccessException {
        openDialog(null,Orders.class);
    }
    private void openDialog(T t, Class c) throws IOException, IllegalAccessException {
        Dialog dialog = new Dialog<>();
        dialog.setTitle(c.getSimpleName() + " window");
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/ordersmanagement/dialog-view.fxml"));
        dialog.setDialogPane(fxmlLoader.load());
        dialog.show();
        DialogController dialogController = fxmlLoader.getController();
        dialogController.setObj(c);
        dialogController.setLabels();
        if(t != null) {
            dialogController.setFields(t);
            dialogController.setUpdating(true);
        }
        else
            dialogController.setUpdating(false);
        dialog.showingProperty().addListener((observable, wasShowing, isShowing) -> {
            if (!isShowing) {
                if(c.equals(Client.class))
                    onClientClick();
                else if (c.equals(Product.class)) {
                    onProductClick();
                }
                else onOrderClick();
            }
        });
    }
    @FXML
    public void clickMouse(MouseEvent event) throws IOException, IllegalAccessException {
        if (event.getClickCount() == 2) {
            T selected = table.getSelectionModel().getSelectedItem();
            if (selected != null && !selected.getClass().equals(Orders.class)) {
                openDialog(selected,selected.getClass());
            }
        }
    }
}