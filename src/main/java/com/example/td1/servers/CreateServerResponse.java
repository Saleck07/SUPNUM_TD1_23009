package com.example.td1.servers;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "server"
})
@XmlRootElement(name = "CreateServerResponse")
public class CreateServerResponse {

    @XmlElement(required = true)
    protected Server server;

    public Server getServer() {
        return server;
    }

    public void setServer(Server value) {
        this.server = value;
    }

}


