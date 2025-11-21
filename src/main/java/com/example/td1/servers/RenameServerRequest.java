package com.example.td1.servers;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "id",
    "newName"
})
@XmlRootElement(name = "RenameServerRequest")
public class RenameServerRequest {

    protected long id;
    @XmlElement(required = true)
    protected String newName;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String value) {
        this.newName = value;
    }

}


