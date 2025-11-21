package com.example.td1.endpoint;

import com.example.td1.servers.*;
import com.example.td1.models.ServerModel;
import com.example.td1.services.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class ServerEndpoint {
    
    private static final String NAMESPACE_URI = "http://example.com/td1/servers";
    
    @Autowired
    private ServerService serverService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        ServerModel serverModel = serverService.createServer(request.getName());
        
        CreateServerResponse response = new CreateServerResponse();
        response.setServer(mapToSoapServer(serverModel));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        List<ServerModel> servers = serverService.listServers();
        
        ListServersResponse response = new ListServersResponse();
        servers.forEach(server -> response.getServers().add(mapToSoapServer(server)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetServerRequest")
    @ResponsePayload
    public GetServerResponse getServer(@RequestPayload GetServerRequest request) {
        ServerModel serverModel = serverService.getServerStatus(request.getId());
        
        GetServerResponse response = new GetServerResponse();
        response.setServer(mapToSoapServer(serverModel));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RenameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        ServerModel serverModel = serverService.renameServer(request.getId(), request.getNewName());
        
        RenameServerResponse response = new RenameServerResponse();
        response.setServer(mapToSoapServer(serverModel));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StartServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        ServerModel serverModel = serverService.startServer(request.getId());
        
        StartServerResponse response = new StartServerResponse();
        response.setServer(mapToSoapServer(serverModel));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        ServerModel serverModel = serverService.stopServer(request.getId());
        
        StopServerResponse response = new StopServerResponse();
        response.setServer(mapToSoapServer(serverModel));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        serverService.deleteServer(request.getId());
        
        DeleteServerResponse response = new DeleteServerResponse();
        response.setSuccess(true);
        return response;
    }

    private Server mapToSoapServer(ServerModel serverModel) {
        Server server = new Server();
        server.setId(serverModel.getId());
        server.setName(serverModel.getName());
        server.setIpAddress(serverModel.getIpAddress());
        server.setStatus(serverModel.isStatus());
        return server;
    }
}
