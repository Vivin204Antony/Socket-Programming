import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ModernChatServer extends JFrame {

    // UI Components
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    // Networking Components
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;

    public ModernChatServer() {
        initComponents();
    }

    private void initComponents() {
        // --- Frame Setup ---
        setTitle("Chat Server");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Main Panel ---
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(mainPanel);

        // --- Header Panel ---
        JLabel headerLabel = new JLabel("Server Control Panel", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(60, 70, 80)); // Dark blue-gray
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // --- Chat Area ---
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(new Color(245, 245, 245)); // Light gray background
        JScrollPane scrollPane = new JScrollPane(chatArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // --- Input Panel ---
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        messageField = new JTextField();
        messageField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageField.addActionListener(e -> sendMessage()); // Lambda for sending message on Enter

        // Send button with a Unicode icon
        sendButton = new JButton("Send \u27A4");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setBackground(new Color(70, 130, 180));
        sendButton.setForeground(Color.WHITE);
        sendButton.addActionListener(e -> sendMessage());

        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);
    }

    private void sendMessage() {
        String message = messageField.getText();
        if (out != null && !message.isEmpty()) {
            String formattedMessage = "Server: " + message;
            out.println(formattedMessage);
            chatArea.append("You: " + message + "\n");
            messageField.setText("");
        }
    }

    public void startServer() {
        new Thread(() -> {
            try {
                int port = 12345;
                serverSocket = new ServerSocket(port);
                SwingUtilities.invokeLater(() -> chatArea.append("Server started on port " + port + ". Waiting for a client...\n"));

                clientSocket = serverSocket.accept();
                SwingUtilities.invokeLater(() -> chatArea.append("Client connected: " + clientSocket.getInetAddress().getHostAddress() + "\n"));

                in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                out = new PrintWriter(clientSocket.getOutputStream(), true);

                String clientMessage;
                while ((clientMessage = in.readLine()) != null) {
                    final String msg = clientMessage;
                    SwingUtilities.invokeLater(() -> chatArea.append(msg + "\n"));
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> chatArea.append("Error: Client disconnected or connection lost.\n"));
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        // Set the FlatLaf Look and Feel
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("Failed to initialize LaF");
        }

        // Run the UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ModernChatServer server = new ModernChatServer();
            server.setVisible(true);
            server.startServer();
        });
    }
}