package edu.bbte.idde.snim2308.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Entity
@Getter
@Setter
@Table(name = "Jog")
public class Jog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String token;
    private String actionType;
    private String entityName;



    public Jog() {
    }

    public Jog(Long id, String tokenName, String actionType, String entityName) {
        this.id = id;
        this.token = tokenName;
        this.actionType = actionType;
        this.entityName = entityName;
    }
}


