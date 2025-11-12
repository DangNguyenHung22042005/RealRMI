package client;

import common.SyncService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập IP Server (ví dụ: 192.168.1.217): ");
        String serverIP = sc.nextLine();

        System.out.print("Nhập tên đăng nhập: ");
        String username = sc.nextLine();

        Registry registry;

        try {
            int port = 2204;

            registry = LocateRegistry.getRegistry(serverIP, port);

            String Url = "all";
            SyncService remoteService = (SyncService) registry.lookup(Url);
            remoteService.lockUser(username);
            remoteService.CallAllOther(username);

        } catch (Exception e) {
            System.out.println("Lỗi kết nối: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
