// 4_TodoListApp.java
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TodoListApp extends JFrame {
    private DefaultListModel<String> todos;
    private JList<String> list;
    private JTextField input;
    
    public TodoListApp() {
        setTitle("✅ Todo List Manager");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        todos = new DefaultListModel<>();
        loadTodos();
        
        setLayout(new BorderLayout());
        
        // Input
        JPanel inputPanel = new JPanel();
        input = new JTextField(20);
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> addTodo());
        
        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(input);
        inputPanel.add(addBtn);
        add(inputPanel, BorderLayout.NORTH);
        
        // List
        list = new JList<>(todos);
        list.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) toggleTodo();
            }
        });
        add(new JScrollPane(list), BorderLayout.CENTER);
        
        // Buttons
        JPanel buttons = new JPanel();
        JButton deleteBtn = new JButton("Delete");
        JButton completeAll = new JButton("Complete All");
        deleteBtn.addActionListener(e -> deleteTodo());
        completeAll.addActionListener(e -> completeAllTodos());
        
        buttons.add(deleteBtn);
        buttons.add(completeAll);
        add(buttons, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void loadTodos() {
        todos.addElement("☐ Finish Java Project");
        todos.addElement("☐ Prepare Presentation");
        todos.addElement("☐ Study Algorithms");
    }
    
    private void addTodo() {
        String task = input.getText().trim();
        if (!task.isEmpty()) {
            todos.addElement("☐ " + task);
            input.setText("");
        }
    }
    
    private void toggleTodo() {
        int idx = list.getSelectedIndex();
        if (idx >= 0) {
            String todo = todos.get(idx);
            if (todo.startsWith("☐")) {
                todos.set(idx, "✅ " + todo.substring(2));
            } else {
                todos.set(idx, "☐ " + todo.substring(2));
            }
        }
    }
    
    private void deleteTodo() {
        int idx = list.getSelectedIndex();
        if (idx >= 0) todos.remove(idx);
    }
    
    private void completeAllTodos() {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).startsWith("☐")) {
                todos.set(i, "✅ " + todos.get(i).substring(2));
            }
        }
    }
    
    public static void main(String[] args) { new TodoListApp(); }
}