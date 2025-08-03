package co.duvan.ejercicio.app.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "actividades")
public class ActividadesDocument {

    //* Vars
    @Id
    private String id;
    private String description;

    //* Constructor
    public ActividadesDocument() {
    }

    public ActividadesDocument(String description) {
        this.description = description;
    }

    //* Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("|%-15s | %-10s|", id, description);
    }
}
