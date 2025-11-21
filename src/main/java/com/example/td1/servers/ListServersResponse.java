package com.example.td1.servers;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "servers"
})
@XmlRootElement(name = "ListServersResponse")
public class ListServersResponse {

    protected List<Server> servers;

    public List<Server> getServers() {
        if (servers == null) {
            servers = new ArrayList<Server>();
        }
        return this.servers;
    }

}


