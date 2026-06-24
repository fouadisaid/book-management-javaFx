module isi.diti3.bookmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires static lombok;
    requires org.hibernate.orm.core;
    requires org.postgresql.jdbc;


    opens isi.diti3.bookmanagement to javafx.fxml;
    exports isi.diti3.bookmanagement;
    exports isi.diti3.bookmanagement.controllers;
    opens isi.diti3.bookmanagement.controllers to javafx.fxml;//rendre disponible les classes
    exports isi.diti3.bookmanagement.entities;
    opens isi.diti3.bookmanagement.entities to org.hibernate.orm.core;//rendre disponible les classes



}