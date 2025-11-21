package com.example.td1.servers;

import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {

    public ObjectFactory() {
    }

    public CreateServerRequest createCreateServerRequest() {
        return new CreateServerRequest();
    }

    public CreateServerResponse createCreateServerResponse() {
        return new CreateServerResponse();
    }

    public Server createServer() {
        return new Server();
    }

    public ListServersRequest createListServersRequest() {
        return new ListServersRequest();
    }

    public ListServersResponse createListServersResponse() {
        return new ListServersResponse();
    }

    public GetServerRequest createGetServerRequest() {
        return new GetServerRequest();
    }

    public GetServerResponse createGetServerResponse() {
        return new GetServerResponse();
    }

    public RenameServerRequest createRenameServerRequest() {
        return new RenameServerRequest();
    }

    public RenameServerResponse createRenameServerResponse() {
        return new RenameServerResponse();
    }

    public StartServerRequest createStartServerRequest() {
        return new StartServerRequest();
    }

    public StartServerResponse createStartServerResponse() {
        return new StartServerResponse();
    }

    public StopServerRequest createStopServerRequest() {
        return new StopServerRequest();
    }

    public StopServerResponse createStopServerResponse() {
        return new StopServerResponse();
    }

    public DeleteServerRequest createDeleteServerRequest() {
        return new DeleteServerRequest();
    }

    public DeleteServerResponse createDeleteServerResponse() {
        return new DeleteServerResponse();
    }

}


