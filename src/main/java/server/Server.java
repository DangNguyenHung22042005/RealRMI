package server;

import javax.swing.*;
import java.awt.*;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    private SyncServiceImpl service;

    public Server() {
        try {
            int port = 2204;
            Registry registry = LocateRegistry.createRegistry(port);

            service = new SyncServiceImpl();
            String url = "all";
            registry.rebind(url, service);

            SwingUtilities.invokeLater(() -> {
                createAndShowGUI();
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("BankServer Control");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLocationRelativeTo(null); // Căn giữa màn hình
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 30));

        JButton actionButton = new JButton("Thực hiện hành động");
        actionButton.setPreferredSize(new Dimension(200, 50));
        actionButton.setFont(new Font("Arial", Font.BOLD, 14));
        actionButton.addActionListener(e -> {
            try {
                service.setRegistryToCallOtherServer("192.168.1.49");
            } catch (RemoteException ex) {
                throw new RuntimeException(ex);
            }
        });

        panel.add(actionButton);
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        Server server = new Server();
    }
}