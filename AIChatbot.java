import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    // Frequently asked questions (training data)
    private final Map<String, String> knowledgeBase =
            new LinkedHashMap<>();

    public AIChatbot() {

        setTitle("AI Chatbot Assistant");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize chatbot knowledge
        trainChatbot();

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 244, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel("AI Chatbot Assistant", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(40, 70, 130));

        JLabel subtitle = new JLabel(
                "Ask me anything! I'm here to help.",
                SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(240, 244, 250));
        header.add(heading);
        header.add(subtitle);

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setBackground(Color.WHITE);
        chatArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(40, 100, 200));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);

        clearButton = new JButton("Clear Chat");

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.add(inputField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        inputPanel.add(buttonPanel, BorderLayout.EAST);

        // Add components
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Welcome message
        addBotMessage(
                "Hello! Welcome to AI Chatbot Assistant.\n" +
                "You can ask me about Java, Python, AI, programming, " +
                "or general questions."
        );

        // Send button action
        sendButton.addActionListener(e -> sendMessage());

        // Press Enter to send
        inputField.addActionListener(e -> sendMessage());

        // Clear chat action
        clearButton.addActionListener(e -> {
            chatArea.setText("");
            addBotMessage("Chat cleared! How can I help you?");
        });
    }

    // Train chatbot using frequently asked questions
    private void trainChatbot() {

        knowledgeBase.put("hello",
                "Hello! How can I help you today?");

        knowledgeBase.put("hi",
                "Hi there! Nice to meet you.");

        knowledgeBase.put("how are you",
                "I'm doing great! Thanks for asking.");

        knowledgeBase.put("your name",
                "I'm AI Chatbot Assistant, created using Java.");

        knowledgeBase.put("java",
                "Java is an object-oriented programming language " +
                "used to build desktop, web and mobile applications.");

        knowledgeBase.put("python",
                "Python is a beginner-friendly programming language " +
                "used in AI, machine learning, automation and web development.");

        knowledgeBase.put("artificial intelligence",
                "Artificial Intelligence enables machines to perform " +
                "tasks that normally require human intelligence.");

        knowledgeBase.put("machine learning",
                "Machine Learning is a branch of AI that allows computers " +
                "to learn patterns from data.");

        knowledgeBase.put("what is nlp",
                "NLP stands for Natural Language Processing. " +
                "It helps computers understand human language.");

        knowledgeBase.put("project",
                "A project is a practical application of programming " +
                "knowledge to solve a real-world problem.");

        knowledgeBase.put("programming",
                "Programming means writing instructions for computers " +
                "using programming languages.");

        knowledgeBase.put("college",
                "College is a place where students learn and develop " +
                "their knowledge and skills.");

        knowledgeBase.put("thank you",
                "You're welcome! Happy to help.");

        knowledgeBase.put("bye",
                "Goodbye! Have a wonderful day.");

        knowledgeBase.put("help",
                "You can ask me about Java, Python, AI, NLP, " +
                "Machine Learning, programming and projects.");
    }

    // Process user message
    private void sendMessage() {

        String userMessage = inputField.getText().trim();

        if (userMessage.isEmpty()) {
            return;
        }

        addUserMessage(userMessage);

        String response = generateResponse(userMessage);

        addBotMessage(response);

        inputField.setText("");
    }

    // NLP preprocessing
    private String preprocess(String text) {

        text = text.toLowerCase();

        // Remove punctuation and special characters
        text = text.replaceAll("[^a-z0-9\\s]", " ");

        // Remove extra spaces
        text = text.replaceAll("\\s+", " ").trim();

        return text;
    }

    // Generate chatbot response using rule-based matching
    private String generateResponse(String userMessage) {

        String processedMessage = preprocess(userMessage);

        if (processedMessage.isEmpty()) {
            return "Please enter a valid message.";
        }

        // Check exact matches first
        if (knowledgeBase.containsKey(processedMessage)) {
            return knowledgeBase.get(processedMessage);
        }

        // Match user words with stored questions
        String bestAnswer = null;
        int highestScore = 0;

        String[] userWords = processedMessage.split("\\s+");

        for (Map.Entry<String, String> entry :
                knowledgeBase.entrySet()) {

            String[] keywords = entry.getKey().split("\\s+");

            int score = 0;

            for (String word : userWords) {

                for (String keyword : keywords) {

                    if (word.equals(keyword)) {
                        score++;
                    }
                }
            }

            if (score > highestScore) {
                highestScore = score;
                bestAnswer = entry.getValue();
            }
        }

        // Return best matching answer
        if (highestScore > 0) {
            return bestAnswer;
        }

        return "Sorry, I don't understand that question yet.\n" +
                "Try asking about Java, Python, AI, NLP or programming.";
    }

    // Display user message
    private void addUserMessage(String message) {

        chatArea.append("\nYou: " + message + "\n");
    }

    // Display chatbot response
    private void addBotMessage(String message) {

        chatArea.append("\nAI Bot: " + message + "\n");
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AIChatbot chatbot = new AIChatbot();

            chatbot.setVisible(true);
        });
    }
}