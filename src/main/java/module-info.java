module com.notetaking {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    requires org.mongodb.driver.sync.client;
    requires org.mongodb.driver.core;
    requires org.mongodb.bson;

    opens com.notetaking to javafx.fxml;
    opens com.notetaking.controller to javafx.fxml;
    opens com.notetaking.model to javafx.fxml;
    opens com.notetaking.dao to javafx.fxml;
    opens com.notetaking.util to javafx.fxml;

    exports com.notetaking;
    exports com.notetaking.controller;
    exports com.notetaking.dao;
    exports com.notetaking.model;
    exports com.notetaking.util;
}