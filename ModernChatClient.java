import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ModernChatClient extends JFrame {

    // UI Components
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    // Networking Components
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public ModernChatClient() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Chat Client");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(mainPanel);

        JLabel headerLabel = new JLabel("Client Chat Room", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 120, 120)); // Teal color
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(new Color(245, 245, 245));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        messageField = new JTextField();
        messageField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageField.addActionListener(e -> sendMessage());

        sendButton = new JButton("Send \u27A4");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setBackground(new Color(0, 150, 150));
        sendButton.setForeground(Color.WHITE);
        sendButton.addActionListener(e -> sendMessage());

        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);
    }

    private void sendMessage() {
        String message = messageField.getText();
        if (out != null && !message.isEmpty()) {
            String formattedMessage = "Client: " + message;
            out.println(formattedMessage);
            chatArea.append("You: " + message + "\n");
            messageField.setText("");
        }
    }

    public void startClient() {
        new Thread(() -> {
            try {
                String serverAddress = "127.0.0.1";
                int port = 12345;
                socket = new Socket(serverAddress, port);

                SwingUtilities.invokeLater(() -> chatArea.append("Connected to the server!\n"));

                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                String serverMessage;
                while ((serverMessage = in.readLine()) != null) {
                    final String msg = serverMessage;
                    SwingUtilities.invokeLater(() -> chatArea.append(msg + "\n"));
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> chatArea.append("Error: Could not connect to the server.\n"));
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("Failed to initialize LaF");
        }

        SwingUtilities.invokeLater(() -> {
            ModernChatClient client = new ModernChatClient();
            client.setVisible(true);
            client.startClient();
        });
    }
}