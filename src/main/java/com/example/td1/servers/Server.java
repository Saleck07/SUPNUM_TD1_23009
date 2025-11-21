package com.example.td1.servers;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Server", propOrder = {
    "id",
    "name",
    "ipAddress",
    "status"
})
public class Server {

    protected long id;
    @XmlElement(required = true)
    protected String name;
    protected String ipAddress;
    protected boolean status;

    public long getId() {
        return id;
    }

    public void setId(long value) {
        this.id = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String value) {
        this.name = value;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String value) {
        this.ipAddress = value;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean value) {
        this.status = value;
    }

}


