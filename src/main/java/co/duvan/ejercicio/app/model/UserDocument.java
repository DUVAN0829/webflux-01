package co.duvan.ejercicio.app.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Document(collection = "users")
public class UserDocument {

    //* Vars
    @Id
    private String id;
    private String name;
    private Date createAt;
    private List<ActividadesDocument> actividades;

    //* Constructor
    public UserDocument() {
    }

    public UserDocument(String name) {
        this.name = name;
        this.actividades = new ArrayList<>();
        this.createAt = new Date();
    }

    //* Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }

    public List<ActividadesDocument> getActividades() {
        return actividades;
    }

    public void setActividades(List<ActividadesDocument> actividades) {
        this.actividades = actividades;
    }

    @Override
    public String toString() {
        return "UserDocument{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", createAt=" + createAt +
                ", actividades=" + actividades +
                '}';
    }
}
