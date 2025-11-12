package server;

import common.SyncService;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class SyncServiceImpl extends UnicastRemoteObject implements SyncService {
    private Registry otherServerRegistry;
    private SyncService syncService;

    public SyncServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public void CallAllOther(String username) throws RemoteException {
        syncService.lockUser(username);
    }

    @Override
    public void lockUser(String username) throws RemoteException {
        System.err.println("Đã lock khứa " + username);
        try (var writer = new java.io.PrintWriter(new java.io.FileWriter("server.log", true))) {
            writer.println("LOCK: " + username);
        } catch (Exception e) {}
    }


    @Override
    public void setRegistryToCallOtherServer(String ipAddress) throws RemoteException {
        otherServerRegistry = LocateRegistry.getRegistry(ipAddress, 2204);
        try {
            syncService = (SyncService) otherServerRegistry.lookup("all");
            syncService.receiverSuccefull();
        } catch (NotBoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void receiverSuccefull() throws RemoteException {
        System.out.println("Đã nhận kết nối rồi nghe!");
    }
}