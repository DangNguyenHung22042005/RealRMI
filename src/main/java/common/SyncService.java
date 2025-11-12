package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SyncService extends Remote {
    void CallAllOther(String username) throws RemoteException;
    void lockUser(String username) throws RemoteException;
    void setRegistryToCallOtherServer(String ipAddress) throws RemoteException;
    void receiverSuccefull() throws RemoteException;
}
