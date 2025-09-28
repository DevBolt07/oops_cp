import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.text.SimpleDateFormat;

// Main application class
public class FinanceManagerApp {
    private JFrame mainFrame;
    private User currentUser;
    private BudgetManager budgetManager;
    private List<Expense> expenses;
    private ExpenseClassifier expenseClassifier;
    private FinanceCoach financeCoach;
    private String clientType;
    
    // Category dropdown options
    private String[] generalCategories = {"Food", "Transportation", "Shopping", "Entertainment", "Utilities", "Healthcare"};
    private String[] studentCategories = {"Tuition", "Books", "Rent", "Travel", "Food", "Entertainment"};
    private String[] familyCategories = {"Groceries", "Childcare", "Education", "Housing", "Utilities", "Healthcare", "Entertainment", "Festivals"};
    private String[] businessCategories = {"Office Supplies", "Travel", "Marketing", "Equipment", "Utilities", "Employee Expenses", "Professional Services"};
    
    public FinanceManagerApp() {
        // Initialize with dummy data for demonstration
        initializeDummyData();
        prepareGUI();
    } 
    
    private void initializeDummyData() {
        // Show client type selection dialog
        selectClientType();
        
        // Create a sample user based on client type
        currentUser = new User("user123", "John Doe");
        
        // Initialize budget manager
        budgetManager = new BudgetManager();
        
        // Initialize AI classifier
        expenseClassifier = new ExpenseClassifier();
        
        // Initialize finance coach
        financeCoach = new FinanceCoach(clientType);
        
        // Train classifier with sample data
        trainClassifierWithSampleData();
        
        // Set some initial budgets based on client type
        setInitialBudgets();
        
        // Initialize expenses list
        expenses = new ArrayList<>();
        
        // Add some sample expenses based on client type
        addSampleExpenses();
    }
    
    private void selectClientType() {
        String[] options = {"Student", "Family", "Business"};
        clientType = (String) JOptionPane.showInputDialog(
            null,
            "Select your client type:",
            "Client Type Selection",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );
        
        if (clientType == null) {
            clientType = "Student"; // Default to Student
        }
    }
    
    private void setInitialBudgets() {
        try {
            switch (clientType) {
                case "Student":
                    currentUser.setBudget("Tuition", 2000.0);
                    currentUser.setBudget("Books", 300.0);
                    currentUser.setBudget("Rent", 800.0);
                    currentUser.setBudget("Food", 250.0);
                    currentUser.setBudget("Travel", 150.0);
                    currentUser.setBudget("Entertainment", 100.0);
                    break;
                case "Family":
                    currentUser.setBudget("Groceries", 600.0);
                    currentUser.setBudget("Childcare", 800.0);
                    currentUser.setBudget("Education", 300.0);
                    currentUser.setBudget("Housing", 1200.0);
                    currentUser.setBudget("Utilities", 350.0);
                    currentUser.setBudget("Healthcare", 400.0);
                    currentUser.setBudget("Entertainment", 200.0);
                    currentUser.setBudget("Festivals", 300.0);
                    break;
                case "Business":
                    currentUser.setBudget("Office Supplies", 500.0);
                    currentUser.setBudget("Travel", 1000.0);
                    currentUser.setBudget("Marketing", 1500.0);
                    currentUser.setBudget("Equipment", 2000.0);
                    currentUser.setBudget("Utilities", 800.0);
                    currentUser.setBudget("Employee Expenses", 3000.0);
                    currentUser.setBudget("Professional Services", 1000.0);
                    break;
            }
        } catch (Exception e) {
            // Handle exceptions
        }
    }
    
    private void addSampleExpenses() {
        switch (clientType) {
            case "Student":
                expenses.add(new Expense(1500.0, getDate(0), "Tuition payment", "Tuition"));
                expenses.add(new Expense(120.0, getDate(-5), "Textbooks", "Books"));
                expenses.add(new Expense(800.0, getDate(-10), "Monthly rent", "Rent"));
                expenses.add(new Expense(45.0, getDate(-1), "Groceries", "Food"));
                expenses.add(new Expense(60.0, getDate(-3), "Bus pass", "Travel"));
                break;
            case "Family":
                expenses.add(new Expense(550.0, getDate(-2), "Monthly groceries", "Groceries"));
                expenses.add(new Expense(750.0, getDate(-7), "Childcare", "Childcare"));
                expenses.add(new Expense(1200.0, getDate(-15), "Mortgage", "Housing"));
                expenses.add(new Expense(280.0, getDate(-20), "Electricity bill", "Utilities"));
                expenses.add(new Expense(150.0, getDate(-1), "Holiday decorations", "Festivals"));
                break;
            case "Business":
                expenses.add(new Expense(1200.0, getDate(-5), "Flight to conference", "Travel"));
                expenses.add(new Expense(450.0, getDate(-10), "Office printer", "Equipment"));
                expenses.add(new Expense(800.0, getDate(-15), "Online advertising", "Marketing"));
                expenses.add(new Expense(2500.0, getDate(-20), "Employee salaries", "Employee Expenses"));
                expenses.add(new Expense(300.0, getDate(-1), "Legal consultation", "Professional Services"));
                break;
        }
        
        // Add expenses to budget manager
        for (Expense expense : expenses) {
            budgetManager.addExpense(expense);
        }
    }
    
    private Date getDate(int daysAgo) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, daysAgo);
        return cal.getTime();
    }
    
    private void trainClassifierWithSampleData() {
        // Train the classifier with some sample data
        expenseClassifier.trainModel("Lunch at McDonald's", "Food");
        expenseClassifier.trainModel("Dinner at Olive Garden", "Food");
        expenseClassifier.trainModel("Groceries from Walmart", "Shopping");
        expenseClassifier.trainModel("Clothes from Macy's", "Shopping");
        expenseClassifier.trainModel("Bus fare", "Transportation");
        expenseClassifier.trainModel("Train ticket", "Transportation");
        expenseClassifier.trainModel("Movie tickets", "Entertainment");
        expenseClassifier.trainModel("Concert tickets", "Entertainment");
        expenseClassifier.trainModel("Electricity bill", "Utilities");
        expenseClassifier.trainModel("Water bill", "Utilities");
        expenseClassifier.trainModel("Doctor visit", "Healthcare");
        expenseClassifier.trainModel("Medicine", "Healthcare");
        
        // Add client-specific training examples
        if ("Student".equals(clientType)) {
            expenseClassifier.trainModel("Tuition payment", "Tuition");
            expenseClassifier.trainModel("Textbooks", "Books");
            expenseClassifier.trainModel("Apartment rent", "Rent");
            expenseClassifier.trainModel("Campus meal plan", "Food");
        } else if ("Family".equals(clientType)) {
            expenseClassifier.trainModel("Daycare", "Childcare");
            expenseClassifier.trainModel("School supplies", "Education");
            expenseClassifier.trainModel("Mortgage", "Housing");
            expenseClassifier.trainModel("Christmas gifts", "Festivals");
        } else if ("Business".equals(clientType)) {
            expenseClassifier.trainModel("Printer paper", "Office Supplies");
            expenseClassifier.trainModel("Business trip", "Travel");
            expenseClassifier.trainModel("Facebook ads", "Marketing");
            expenseClassifier.trainModel("New computer", "Equipment");
        }
    }
    
    private void prepareGUI() {
        mainFrame = new JFrame("Personal Finance Manager - " + clientType);
        mainFrame.setSize(1000, 700);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLayout(new BorderLayout());
        
        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitMenuItem = new JMenuItem("Exit");
        exitMenuItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitMenuItem);
        
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem trainModelItem = new JMenuItem("Train AI Model");
        trainModelItem.addActionListener(e -> showTrainingDialog());
        toolsMenu.add(trainModelItem);
        
        JMenuItem forecastItem = new JMenuItem("Generate Forecast");
        forecastItem.addActionListener(e -> showForecastDialog());
        toolsMenu.add(forecastItem);
        
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        mainFrame.setJMenuBar(menuBar);
        
        // Create main panel with card layout for different views
        JPanel mainPanel = new JPanel(new CardLayout());
        
        // Create main menu panel
        JPanel menuPanel = createMenuPanel(mainPanel);
        mainPanel.add(menuPanel, "Menu");
        
        // Create add expense panel
        JPanel addExpensePanel = createAddExpensePanel(mainPanel);
        mainPanel.add(addExpensePanel, "AddExpense");
        
        // Create view expenses panel
        JPanel viewExpensesPanel = createViewExpensesPanel(mainPanel);
        mainPanel.add(viewExpensesPanel, "ViewExpenses");
        
        // Create budget alerts panel
        JPanel budgetAlertsPanel = createBudgetAlertsPanel(mainPanel);
        mainPanel.add(budgetAlertsPanel, "BudgetAlerts");
        
        // Create insights panel
        JPanel insightsPanel = createInsightsPanel(mainPanel);
        mainPanel.add(insightsPanel, "Insights");
        
        // Create coach panel
        JPanel coachPanel = createCoachPanel(mainPanel);
        mainPanel.add(coachPanel, "Coach");
        
        mainFrame.add(mainPanel);
        mainFrame.setLocationRelativeTo(null); // Center the window
        mainFrame.setVisible(true);
    }
    
    private JPanel createMenuPanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 245, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Personal Finance Manager", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(60, 90, 170));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        JLabel clientLabel = new JLabel("Client Type: " + clientType, JLabel.CENTER);
        clientLabel.setFont(new Font("Arial", Font.BOLD, 16));
        clientLabel.setForeground(new Color(80, 100, 160));
        gbc.gridy = 1;
        panel.add(clientLabel, gbc);
        
        JButton addExpenseBtn = createStyledButton("1. Add Expense", new Color(70, 130, 180));
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(addExpenseBtn, gbc);
        
        JButton viewExpensesBtn = createStyledButton("2. View Expenses", new Color(65, 105, 225));
        gbc.gridy = 3;
        panel.add(viewExpensesBtn, gbc);
        
        JButton viewAlertsBtn = createStyledButton("3. View Budget Alerts", new Color(220, 100, 80));
        gbc.gridy = 4;
        panel.add(viewAlertsBtn, gbc);
        
        JButton insightsBtn = createStyledButton("4. View Financial Insights", new Color(100, 180, 100));
        gbc.gridy = 5;
        panel.add(insightsBtn, gbc);
        
        JButton coachBtn = createStyledButton("5. Talk to Finance Coach", new Color(180, 100, 180));
        gbc.gridy = 6;
        panel.add(coachBtn, gbc);
        
        JButton exitBtn = createStyledButton("6. Exit", new Color(150, 150, 150));
        gbc.gridy = 7;
        panel.add(exitBtn, gbc);
        
        // Add action listeners
        addExpenseBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "AddExpense");
        });
        
        viewExpensesBtn.addActionListener(e -> {
            refreshExpensesTable((DefaultTableModel)((JTable)((JScrollPane)((JPanel)mainPanel.getComponent(2)).getComponent(1)).getViewport().getView()).getModel());
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "ViewExpenses");
        });
        
        viewAlertsBtn.addActionListener(e -> {
            checkBudgetAlerts((JTextArea)((JScrollPane)((JPanel)mainPanel.getComponent(3)).getComponent(1)).getViewport().getView());
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "BudgetAlerts");
        });
        
        insightsBtn.addActionListener(e -> {
            // Just show the panel - we'll handle the data loading inside the panel itself
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Insights");
        });
        
        coachBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Coach");
        });
        
        exitBtn.addActionListener(e -> System.exit(0));
        
        return panel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(300, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        return button;
    }
    
    private String[] getCategoriesForClientType() {
        switch (clientType) {
            case "Student": return studentCategories;
            case "Family": return familyCategories;
            case "Business": return businessCategories;
            default: return generalCategories;
        }
    }
    
    private JPanel createAddExpensePanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Add New Expense", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(60, 90, 170));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        JLabel amountLabel = new JLabel("Amount:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(amountLabel, gbc);
        
        JTextField amountField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(amountField, gbc);
        
        JLabel descLabel = new JLabel("Description:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(descLabel, gbc);
        
        JTextField descField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(descField, gbc);
        
        JLabel categoryLabel = new JLabel("Category:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(categoryLabel, gbc);
        
        String[] categories = getCategoriesForClientType();
        JComboBox<String> categoryDropdown = new JComboBox<>(categories);
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(categoryDropdown, gbc);
        
        JButton predictCategoryBtn = new JButton("Predict Category");
        predictCategoryBtn.setBackground(new Color(100, 150, 200));
        predictCategoryBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(predictCategoryBtn, gbc);
        
        JButton submitBtn = new JButton("Add Expense");
        submitBtn.setBackground(new Color(70, 130, 180));
        submitBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(submitBtn, gbc);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(backBtn, gbc);
        
        // Add action listeners
        predictCategoryBtn.addActionListener(e -> {
            String description = descField.getText().trim();
            if (!description.isEmpty()) {
                String predictedCategory = expenseClassifier.predictCategory(description);
                categoryDropdown.setSelectedItem(predictedCategory);
                JOptionPane.showMessageDialog(panel, 
                    "AI predicted category: " + predictedCategory,
                    "Category Prediction", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(panel, 
                    "Please enter a description first", 
                    "Input Error", 
                    JOptionPane.WARNING_MESSAGE);
            }
        });
        
        submitBtn.addActionListener(e -> {
            try {
                // Validate and add expense
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    throw new InvalidAmountException("Amount must be positive");
                }
                
                String category = (String) categoryDropdown.getSelectedItem();
                String description = descField.getText();
                
                if (description.trim().isEmpty()) {
                    throw new Exception("Description cannot be empty");
                }
                
                // Create expense object
                Expense expense = new Expense(amount, new Date(), description, category);
                
                // Add expense to list
                expenses.add(expense);
                
                // Train the AI model with this new example
                expenseClassifier.trainModel(description, category);
                
                // Update budget manager
                budgetManager.addExpense(expense);
                
                // Check for budget alerts
                Category cat = new Category(category, currentUser.getBudget(category));
                if (budgetManager.checkLimit(cat)) {
                    JOptionPane.showMessageDialog(panel, 
                        "Budget alert: You've exceeded your " + category + " budget!",
                        "Budget Alert", 
                        JOptionPane.WARNING_MESSAGE);
                }
                
                // Clear fields
                amountField.setText("");
                descField.setText("");
                
                JOptionPane.showMessageDialog(panel, "Expense added successfully!");
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, 
                    "Please enter a valid amount.", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (InvalidAmountException ex) {
                JOptionPane.showMessageDialog(panel, 
                    ex.getMessage(), 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (CategoryNotFoundException ex) {
                JOptionPane.showMessageDialog(panel, 
                    ex.getMessage(), 
                    "Category Error", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, 
                    "An error occurred: " + ex.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        backBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Menu");
        });
        
        return panel;
    }
    
    private JPanel createViewExpensesPanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 255));
        
        JLabel titleLabel = new JLabel("All Expenses", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(60, 90, 170));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Create table model for expenses
        String[] columnNames = {"Date", "Amount", "Category", "Description"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable expensesTable = new JTable(model);
        expensesTable.setFillsViewportHeight(true);
        expensesTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(expensesTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        panel.add(backBtn, BorderLayout.SOUTH);
        
        backBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Menu");
        });
        
        return panel;
    }
    
    private void refreshExpensesTable(DefaultTableModel model) {
        model.setRowCount(0); // Clear existing data
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy");
        
        for (Expense expense : expenses) {
            Object[] rowData = {
                dateFormat.format(expense.date),
                String.format("$%.2f", expense.amount),
                expense.category,
                expense.description
            };
            model.addRow(rowData);
        }
    }
    
    private JPanel createBudgetAlertsPanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 255));
        
        JLabel titleLabel = new JLabel("Budget Alerts", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(60, 90, 170));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JTextArea alertsArea = new JTextArea();
        alertsArea.setEditable(false);
        alertsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        alertsArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(alertsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        panel.add(backBtn, BorderLayout.SOUTH);
        
        backBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Menu");
        });
        
        return panel;
    }
    
    private void checkBudgetAlerts(JTextArea alertsArea) {
        alertsArea.setText(""); // Clear previous alerts
        
        String[] categories = getCategoriesForClientType();
        
        // Check each category for budget limits
        for (String category : categories) {
            double budget = currentUser.getBudget(category);
            double spent = budgetManager.getTotalSpent(category);
            
            if (spent > budget) {
                alertsArea.append("❌ ALERT: You've exceeded your " + category + " budget!\n");
                alertsArea.append("   Budget: $" + String.format("%.2f", budget) + "\n");
                alertsArea.append("   Spent: $" + String.format("%.2f", spent) + "\n");
                alertsArea.append("   Over by: $" + String.format("%.2f", (spent - budget)) + "\n\n");
            } else if (spent > budget * 0.8) {
                alertsArea.append("⚠ Warning: You're approaching your " + category + " budget limit\n");
                alertsArea.append("   Budget: $" + String.format("%.2f", budget) + "\n");
                alertsArea.append("   Spent: $" + String.format("%.2f", spent) + "\n");
                alertsArea.append("   Remaining: $" + String.format("%.2f", (budget - spent)) + "\n\n");
            }
        }
        
        if (alertsArea.getText().isEmpty()) {
            alertsArea.setText("✅ No budget alerts. All expenses are within budget limits.");
        }
    }
    
    private JPanel createInsightsPanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 255));
    
        JLabel titleLabel = new JLabel("Financial Insights & Analytics", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(60, 90, 170));
        panel.add(titleLabel, BorderLayout.NORTH);
    
        // Create split pane for text insights + pie chart
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.5); // 50-50 split
    
        // Left panel: Text insights
        JTextArea insightsArea = new JTextArea();
        insightsArea.setEditable(false);
        insightsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        insightsArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane textScrollPane = new JScrollPane(insightsArea);
    
        // Right panel: Pie chart (using simple text chart for now)
        JPanel chartPanel = createSimpleChartPanel();
        
        splitPane.setLeftComponent(textScrollPane);
        splitPane.setRightComponent(chartPanel);
        splitPane.setDividerLocation(400); // Initial divider position
        
        panel.add(splitPane, BorderLayout.CENTER);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        panel.add(backBtn, BorderLayout.SOUTH);
        
        backBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Menu");
        });
        
        // Generate insights when panel is shown
        insightsArea.setText(""); // Clear previous insights
        generateInsights(insightsArea);
        refreshTextChart(chartPanel);
    
        return panel;
    }

    // NEW METHOD: Create simple text-based chart panel
    private JPanel createSimpleChartPanel() {
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBackground(Color.WHITE);
        chartPanel.setBorder(BorderFactory.createTitledBorder("📊 Spending Distribution"));
        
        JTextArea chartArea = new JTextArea();
        chartArea.setEditable(false);
        chartArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        chartArea.setBackground(new Color(250, 250, 250));
        
        JScrollPane chartScrollPane = new JScrollPane(chartArea);
        chartPanel.add(chartScrollPane, BorderLayout.CENTER);
        
        // Store reference for updates
        chartPanel.putClientProperty("chartArea", chartArea);
        
        return chartPanel;
    }

    // NEW METHOD: Refresh text chart
    private void refreshTextChart(JPanel chartPanel) {
        JTextArea chartArea = (JTextArea) chartPanel.getClientProperty("chartArea");
        if (chartArea != null) {
            generateTextChart(chartArea);
        }
    }

    // NEW METHOD: Generate text-based chart
    private void generateTextChart(JTextArea chartArea) {
        StringBuilder chart = new StringBuilder();
        chart.append("SPENDING BREAKDOWN\n");
        chart.append("==================\n\n");
        
        String[] categories = getCategoriesForClientType();
        double totalSpent = 0;
        
        // Calculate total spending
        for (String category : categories) {
            double spent = budgetManager.getTotalSpent(category);
            totalSpent += spent;
        }
        
        if (totalSpent == 0) {
            chart.append("No spending data available.\nAdd some expenses to see the chart!");
            chartArea.setText(chart.toString());
            return;
        }
    
        // Create visual chart for each category
        for (String category : categories) {
            double spent = budgetManager.getTotalSpent(category);
            if (spent > 0) {
                double percentage = (spent / totalSpent) * 100;
                int bars = (int) (percentage / 3); // Each bar = 3%
                
                chart.append(String.format("%-12s", category));
                chart.append("|");
                
                // Add colored bars
                for (int i = 0; i < bars; i++) {
                    chart.append("█");
                }
                
                chart.append(String.format(" %5.1f%%", percentage));
                chart.append(String.format(" ($%.2f)", spent));
                chart.append("\n");
            }
        }
        
        chart.append("\nTOTAL SPENT: $").append(String.format("%.2f", totalSpent));
        
        chartArea.setText(chart.toString());
    }
    
    private void generateInsights(JTextArea insightsArea) {
        insightsArea.setText(""); // Clear previous insights
        
        String[] categories = getCategoriesForClientType();
        
        // Generate spending insights
        insightsArea.append("📊 " + clientType + " FINANCIAL INSIGHTS\n");
        insightsArea.append("==========================================\n\n");
        
        double totalSpent = 0;
        for (String category : categories) {
            double spent = budgetManager.getTotalSpent(category);
            totalSpent += spent;
        }
        
        insightsArea.append("Total spent: $" + String.format("%.2f", totalSpent) + "\n\n");
        
        for (String category : categories) {
            double budget = currentUser.getBudget(category);
            double spent = budgetManager.getTotalSpent(category);
            double percentage = totalSpent > 0 ? (spent / totalSpent) * 100 : 0;
            
            insightsArea.append(category + ":\n");
            insightsArea.append("  Spent: $" + String.format("%.2f", spent) + " of $" + String.format("%.2f", budget) + "\n");
            insightsArea.append("  " + String.format("%.1f", percentage) + "% of total spending\n");
            
            if (spent > budget) {
                insightsArea.append("  ❌ Over budget by $" + String.format("%.2f", (spent - budget)) + "\n");
            } else {
                insightsArea.append("  ✅ Under budget by $" + String.format("%.2f", (budget - spent)) + "\n");
            }
            insightsArea.append("\n");
        }
        
        // Add client-specific insights
        insightsArea.append("\n🎯 " + clientType + "-SPECIFIC INSIGHTS\n");
        insightsArea.append("==========================================\n");
        
        if ("Student".equals(clientType)) {
            insightsArea.append(financeCoach.generateStudentInsights(budgetManager, currentUser));
        } else if ("Family".equals(clientType)) {
            insightsArea.append(financeCoach.generateFamilyInsights(budgetManager, currentUser));
        } else if ("Business".equals(clientType)) {
            insightsArea.append(financeCoach.generateBusinessInsights(budgetManager, currentUser));
        }
        
        // Add AI model information
        insightsArea.append("\n🤖 AI MODEL INFORMATION\n");
        insightsArea.append("======================\n");
        insightsArea.append("Training examples: " + expenseClassifier.getTrainingExamplesCount() + "\n");
        insightsArea.append("Prediction accuracy: " + String.format("%.1f", expenseClassifier.getAccuracy() * 100) + "%\n");


    }
    
    private JPanel createCoachPanel(JPanel mainPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 255));
        
        JLabel titleLabel = new JLabel("AI Finance Coach", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(60, 90, 170));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JTextArea coachArea = new JTextArea();
        coachArea.setEditable(false);
        coachArea.setFont(new Font("Arial", Font.PLAIN, 14));
        coachArea.setMargin(new Insets(10, 10, 10, 10));
        coachArea.setText("Hello! I'm your AI Finance Coach. How can I help you today?\n\n" +
                         "1. Type 'advice' for personalized saving tips\n" +
                         "2. Type 'forecast' for future spending predictions\n" +
                         "3. Type 'analyze' for expense analysis\n" +
                         "4. Type 'help' for more options");
        
        JScrollPane scrollPane = new JScrollPane(coachArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel inputPanel = new JPanel(new BorderLayout());
        JTextField inputField = new JTextField();
        JButton sendButton = new JButton("Send");
        
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        panel.add(inputPanel, BorderLayout.SOUTH);
        
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        panel.add(backBtn, BorderLayout.SOUTH);
        
        sendButton.addActionListener(e -> {
            String input = inputField.getText().toLowerCase();
            String response = financeCoach.getResponse(input, budgetManager, currentUser);
            coachArea.append("\n\nYou: " + inputField.getText() + "\nCoach: " + response);
            inputField.setText("");
        });
        
        backBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout)(mainPanel.getLayout());
            cl.show(mainPanel, "Menu");
        });
        
        return panel;
    }
    
    private void showTrainingDialog() {
        JDialog trainingDialog = new JDialog(mainFrame, "Train AI Model", true);
        trainingDialog.setSize(400, 300);
        trainingDialog.setLayout(new BorderLayout());
        
        JTextArea trainingArea = new JTextArea();
        trainingArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(trainingArea);
        trainingDialog.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel();
        JButton addExampleBtn = new JButton("Add Training Example");
        JButton closeBtn = new JButton("Close");
        
        buttonPanel.add(addExampleBtn);
        buttonPanel.add(closeBtn);
        trainingDialog.add(buttonPanel, BorderLayout.SOUTH);
        
        // Display current training examples
        trainingArea.setText(expenseClassifier.getTrainingExamples());
        
        addExampleBtn.addActionListener(e -> {
            String example = JOptionPane.showInputDialog(trainingDialog, 
                "Enter description to categorize:");
            if (example != null && !example.trim().isEmpty()) {
                String[] categories = getCategoriesForClientType();
                String category = (String) JOptionPane.showInputDialog(trainingDialog,
                    "Select category for: " + example,
                    "Category Selection",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    categories,
                    categories[0]);
                
                if (category != null) {
                    expenseClassifier.trainModel(example, category);
                    trainingArea.setText(expenseClassifier.getTrainingExamples());
                }
            }
        });
        
        closeBtn.addActionListener(e -> trainingDialog.dispose());
        
        trainingDialog.setLocationRelativeTo(mainFrame);
        trainingDialog.setVisible(true);
    }
    
    private void showForecastDialog() {
        String forecast = financeCoach.generateForecast(budgetManager, currentUser, clientType);
        
        JDialog forecastDialog = new JDialog(mainFrame, "Financial Forecast", true);
        forecastDialog.setSize(500, 400);
        forecastDialog.setLayout(new BorderLayout());
        
        JTextArea forecastArea = new JTextArea(forecast);
        forecastArea.setEditable(false);
        forecastArea.setMargin(new Insets(10, 10, 10, 10));
        forecastArea.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(forecastArea);
        forecastDialog.add(scrollPane, BorderLayout.CENTER);
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> forecastDialog.dispose());
        forecastDialog.add(closeBtn, BorderLayout.SOUTH);
        
        forecastDialog.setLocationRelativeTo(mainFrame);
        forecastDialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        // Use the event dispatch thread for Swing components
        SwingUtilities.invokeLater(() -> new FinanceManagerApp());
    }
}

// AI Finance Coach class
class FinanceCoach {
    private String clientType;
    
    public FinanceCoach(String clientType) {
        this.clientType = clientType;
    }
    
    public String getResponse(String input, BudgetManager budgetManager, User user) {
        if (input.contains("advice") || input.contains("tip")) {
            return getSavingAdvice(budgetManager, user);
        } else if (input.contains("forecast") || input.contains("predict")) {
            return generateForecast(budgetManager, user, clientType);
        } else if (input.contains("analyze") || input.contains("analysis")) {
            return getExpenseAnalysis(budgetManager, user);
        } else if (input.contains("help")) {
            return "I can help you with:\n- Saving advice (type 'advice')\n- Financial forecasts (type 'forecast')\n- Expense analysis (type 'analyze')\n- Budget planning tips";
        } else {
            return "I'm not sure I understand. Type 'help' to see what I can assist you with.";
        }
    }
    
    public String getSavingAdvice(BudgetManager budgetManager, User user) {
        StringBuilder advice = new StringBuilder();
        advice.append("Based on your spending patterns, here are my recommendations:\n\n");
        
        if ("Student".equals(clientType)) {
            advice.append("🎓 STUDENT SAVING TIPS:\n");
            advice.append("• Consider buying used textbooks or renting them\n");
            advice.append("• Look for student discounts on software and services\n");
            advice.append("• Prepare meals at home instead of eating out\n");
            advice.append("• Use public transportation or bike instead of owning a car\n");
        } else if ("Family".equals(clientType)) {
            advice.append("👪 FAMILY SAVING TIPS:\n");
            advice.append("• Plan meals weekly to reduce grocery waste\n");
            advice.append("• Buy seasonal produce to save on groceries\n");
            advice.append("• Consider generic brands for everyday items\n");
            advice.append("• Set aside money each month for holiday spending\n");
        } else if ("Business".equals(clientType)) {
            advice.append("💼 BUSINESS SAVING TIPS:\n");
            advice.append("• Negotiate with suppliers for better rates\n");
            advice.append("• Consider remote work to reduce office costs\n");
            advice.append("• Take advantage of tax deductions for business expenses\n");
            advice.append("• Invest in energy-efficient equipment to save on utilities\n");
        }
        
        return advice.toString();
    }
    
    public String generateForecast(BudgetManager budgetManager, User user, String clientType) {
        StringBuilder forecast = new StringBuilder();
        forecast.append("📈 FINANCIAL FORECAST FOR THE NEXT 6 MONTHS\n");
        forecast.append("============================================\n\n");
        
        if ("Student".equals(clientType)) {
            forecast.append("Based on your current spending patterns:\n\n");
            forecast.append("• Tuition costs may increase by 5-7% next semester\n");
            forecast.append("• Summer break could reduce your food expenses by 30%\n");
            forecast.append("• Consider saving $200/month for next semester's books\n");
            forecast.append("• Look for summer internship opportunities to boost income\n");
        } else if ("Family".equals(clientType)) {
            forecast.append("Based on your current spending patterns:\n\n");
            forecast.append("• Holiday season may increase spending by 25% in December\n");
            forecast.append("• Back-to-school season will increase expenses in August\n");
            forecast.append("• Summer vacation planning should start 3 months in advance\n");
            forecast.append("• Consider setting aside $150/month for unexpected expenses\n");
        } else if ("Business".equals(clientType)) {
            forecast.append("Based on your current spending patterns:\n\n");
            forecast.append("• Q4 typically sees 20% higher marketing expenses\n");
            forecast.append("• Equipment maintenance costs may increase by 10% annually\n");
            forecast.append("• Consider budgeting 15% more for employee expenses next year\n");
            forecast.append("• Tax season may require additional professional services\n");
        }
        
        forecast.append("\nRECOMMENDATION: Review your budget monthly and adjust based on these forecasts.");
        
        return forecast.toString();
    }
    
    public String generateStudentInsights(BudgetManager budgetManager, User user) {
        StringBuilder insights = new StringBuilder();
        double tuitionSpent = budgetManager.getTotalSpent("Tuition");
        double booksSpent = budgetManager.getTotalSpent("Books");
        double rentSpent = budgetManager.getTotalSpent("Rent");
        
        insights.append("📚 STUDENT-SPECIFIC INSIGHTS:\n");
        insights.append("• Tuition: $" + String.format("%.2f", tuitionSpent) + "\n");
        insights.append("• Books: $" + String.format("%.2f", booksSpent) + "\n");
        insights.append("• Rent: $" + String.format("%.2f", rentSpent) + "\n\n");
        
        if (tuitionSpent > user.getBudget("Tuition") * 0.5) {
            insights.append("💡 Consider applying for scholarships for next semester\n");
        }
        
        if (booksSpent > user.getBudget("Books") * 0.8) {
            insights.append("💡 Look for used book options or book rental services\n");
        }
        
        return insights.toString();
    }
    
    public String generateFamilyInsights(BudgetManager budgetManager, User user) {
        StringBuilder insights = new StringBuilder();
        double groceriesSpent = budgetManager.getTotalSpent("Groceries");
        double childcareSpent = budgetManager.getTotalSpent("Childcare");
        double festivalsSpent = budgetManager.getTotalSpent("Festivals");
        
        insights.append("👪 FAMILY-SPECIFIC INSIGHTS:\n");
        insights.append("• Groceries: $" + String.format("%.2f", groceriesSpent) + "\n");
        insights.append("• Childcare: $" + String.format("%.2f", childcareSpent) + "\n");
        insights.append("• Festivals/Holidays: $" + String.format("%.2f", festivalsSpent) + "\n\n");
        
        // Detect seasonal patterns
        insights.append("🎄 SEASONAL PATTERNS:\n");
        insights.append("• Holiday spending typically increases in November/December\n");
        insights.append("• Back-to-school expenses peak in August\n");
        insights.append("• Summer activities may increase entertainment costs\n");
        
        return insights.toString();
    }
    
    public String generateBusinessInsights(BudgetManager budgetManager, User user) {
        StringBuilder insights = new StringBuilder();
        double travelSpent = budgetManager.getTotalSpent("Travel");
        double marketingSpent = budgetManager.getTotalSpent("Marketing");
        double equipmentSpent = budgetManager.getTotalSpent("Equipment");
        
        insights.append("💼 BUSINESS-SPECIFIC INSIGHTS:\n");
        insights.append("• Travel: $" + String.format("%.2f", travelSpent) + "\n");
        insights.append("• Marketing: $" + String.format("%.2f", marketingSpent) + "\n");
        insights.append("• Equipment: $" + String.format("%.2f", equipmentSpent) + "\n\n");
        
        insights.append("📊 BUSINESS FORECASTING:\n");
        insights.append("• Q4 typically has highest marketing expenses\n");
        insights.append("• Equipment upgrades often needed every 2-3 years\n");
        insights.append("• Travel expenses may be reduced with virtual meetings\n");
        
        return insights.toString();
    }
    
    public String getExpenseAnalysis(BudgetManager budgetManager, User user) {
        StringBuilder analysis = new StringBuilder();
        analysis.append("📊 EXPENSE ANALYSIS\n");
        analysis.append("===================\n\n");
        
        // Get all categories and spending
        Map<String, Double> categorySpending = new HashMap<>();
        double totalSpent = 0;
        
        // This would normally come from the budget manager
        // For now, we'll use dummy data
        if ("Student".equals(clientType)) {
            categorySpending.put("Tuition", budgetManager.getTotalSpent("Tuition"));
            categorySpending.put("Books", budgetManager.getTotalSpent("Books"));
            categorySpending.put("Rent", budgetManager.getTotalSpent("Rent"));
            categorySpending.put("Food", budgetManager.getTotalSpent("Food"));
            categorySpending.put("Travel", budgetManager.getTotalSpent("Travel"));
        } else if ("Family".equals(clientType)) {
            categorySpending.put("Groceries", budgetManager.getTotalSpent("Groceries"));
            categorySpending.put("Childcare", budgetManager.getTotalSpent("Childcare"));
            categorySpending.put("Housing", budgetManager.getTotalSpent("Housing"));
            categorySpending.put("Utilities", budgetManager.getTotalSpent("Utilities"));
            categorySpending.put("Healthcare", budgetManager.getTotalSpent("Healthcare"));
        } else if ("Business".equals(clientType)) {
            categorySpending.put("Travel", budgetManager.getTotalSpent("Travel"));
            categorySpending.put("Marketing", budgetManager.getTotalSpent("Marketing"));
            categorySpending.put("Equipment", budgetManager.getTotalSpent("Equipment"));
            categorySpending.put("Employee Expenses", budgetManager.getTotalSpent("Employee Expenses"));
            categorySpending.put("Professional Services", budgetManager.getTotalSpent("Professional Services"));
        }
        
        for (Double value : categorySpending.values()) {
            totalSpent += value;
        }
        
        // Find the category with highest spending
        String highestCategory = "";
        double highestAmount = 0;
        for (Map.Entry<String, Double> entry : categorySpending.entrySet()) {
            if (entry.getValue() > highestAmount) {
                highestAmount = entry.getValue();
                highestCategory = entry.getKey();
            }
            double percentage = totalSpent > 0 ? (entry.getValue() / totalSpent) * 100 : 0;
            analysis.append(entry.getKey() + ": $" + String.format("%.2f", entry.getValue()) + 
                           " (" + String.format("%.1f", percentage) + "% of total)\n");
        }
        
        analysis.append("\n💡 Highest spending category: " + highestCategory + 
                       " ($" + String.format("%.2f", highestAmount) + ")\n");
        
        // Add recommendations based on spending patterns
        if (highestAmount > totalSpent * 0.4) {
            analysis.append("⚠  Your spending in " + highestCategory + " is very high. Consider ways to reduce this expense.\n");
        }
        
        return analysis.toString();
    }
}

// AI Classifier using Naive Bayes algorithm
class ExpenseClassifier {
    private Map<String, Map<String, Integer>> categoryWordCounts;
    private Map<String, Integer> categoryDocumentCounts;
    private Set<String> vocabulary;
    private int totalDocuments;
    private Map<String, List<String>> trainingExamples;
    
    public ExpenseClassifier() {
        categoryWordCounts = new HashMap<>();
        categoryDocumentCounts = new HashMap<>();
        vocabulary = new HashSet<>();
        trainingExamples = new HashMap<>();
        totalDocuments = 0;
        
        // Initialize for all categories
        for (String category : new String[]{"Food", "Transportation", "Shopping", "Entertainment", "Utilities", "Healthcare", 
                                           "Tuition", "Books", "Rent", "Travel", "Groceries", "Childcare", "Education", 
                                           "Housing", "Festivals", "Office Supplies", "Marketing", "Equipment", 
                                           "Employee Expenses", "Professional Services"}) {
            categoryWordCounts.put(category, new HashMap<>());
            categoryDocumentCounts.put(category, 0);
            trainingExamples.put(category, new ArrayList<>());
        }
    }
    
    public void trainModel(String description, String category) {
        // Preprocess the description
        String[] words = preprocessText(description);
        
        // Update word counts for this category
        Map<String, Integer> wordCounts = categoryWordCounts.get(category);
        for (String word : words) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
            vocabulary.add(word);
        }
        
        // Update document count for this category
        categoryDocumentCounts.put(category, categoryDocumentCounts.get(category) + 1);
        totalDocuments++;
        
        // Store training example
        trainingExamples.get(category).add(description);
    }
    
    public String predictCategory(String description) {
        String[] words = preprocessText(description);
        String bestCategory = "Unknown";
        double bestScore = Double.NEGATIVE_INFINITY;
        
        // Calculate probability for each category
        for (String category : categoryDocumentCounts.keySet()) {
            double categoryProbability = (double) categoryDocumentCounts.get(category) / totalDocuments;
            double logProbability = Math.log(categoryProbability);
            
            // Calculate probability for each word in the description
            Map<String, Integer> wordCounts = categoryWordCounts.get(category);
            int totalWordsInCategory = wordCounts.values().stream().mapToInt(Integer::intValue).sum();
            
            for (String word : words) {
                int count = wordCounts.getOrDefault(word, 0);
                double wordProbability = (count + 1.0) / (totalWordsInCategory + vocabulary.size());
                logProbability += Math.log(wordProbability);
            }
            
            // Update best category
            if (logProbability > bestScore) {
                bestScore = logProbability;
                bestCategory = category;
            }
        }
        
        return bestCategory;
    }
    
    private String[] preprocessText(String text) {
        // Convert to lowercase and split into words
        return text.toLowerCase()
                  .replaceAll("[^a-z0-9\\s]", "") // Remove punctuation
                  .split("\\s+");
    }
    
    public int getTrainingExamplesCount() {
        return totalDocuments;
    }
    
    public double getAccuracy() {
        // For simplicity, return a fixed accuracy value
        // In a real application, you would calculate this based on test data
        return 0.85; // 85% accuracy
    }
    
    public String getTrainingExamples() {
        StringBuilder sb = new StringBuilder();
        sb.append("Training Examples:\n");
        sb.append("==================\n\n");
        
        for (String category : trainingExamples.keySet()) {
            if (trainingExamples.get(category).size() > 0) {
                sb.append(category).append(":\n");
                for (String example : trainingExamples.get(category)) {
                    sb.append("  - ").append(example).append("\n");
                }
                sb.append("\n");
            }
        }
        
        return sb.toString();
    }
}

// Dummy implementations of the backend classes for demonstration
// These would be replaced with the actual implementations from your team members

class User {
    private String userId;
    private String name;
    private Map<String, Double> budgetsPerCategory;
    
    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.budgetsPerCategory = new HashMap<>();
    }
    
    public void setBudget(String category, double amount) {
        budgetsPerCategory.put(category, amount);
    }
    
    public double getBudget(String category) {
        return budgetsPerCategory.getOrDefault(category, 0.0);
    }
    
    public void viewSummary() {
        // Implementation would go here
    }
}

class Expense {
    protected double amount;
    protected Date date;
    protected String description;
    protected String category;
    
    public Expense(double amount, Date date, String description, String category) {
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category = category;
    }
    
    public String getCategory() {
        return category;
    }
    
    @Override
    public String toString() {
        return String.format("%s: $%.2f on %s", getCategory(), amount, description);
    }
}

class Category {
    private String name;
    private double limit;
    private double totalSpent;
    
    public Category(String name, double limit) {
        this.name = name;
        this.limit = limit;
        this.totalSpent = 0;
    }
    
    // Getters and setters would go here
    public String getName() { return name; }
    public double getLimit() { return limit; }
    public double getTotalSpent() { return totalSpent; }
    public void setTotalSpent(double spent) { totalSpent = spent; }
}

class BudgetManager {
    private Map<String, List<Expense>> expensesByCategory;
    
    public BudgetManager() {
        expensesByCategory = new HashMap<>();
    }
    
    public void addExpense(Expense expense) {
        String category = expense.getCategory();
        expensesByCategory.putIfAbsent(category, new ArrayList<>());
        expensesByCategory.get(category).add(expense);
    }
    
    public boolean checkLimit(Category category) {
        double spent = getTotalSpent(category.getName());
        return spent > category.getLimit();
    }
    
    public double getTotalSpent(String category) {
        if (!expensesByCategory.containsKey(category)) {
            return 0.0;
        }
        
        double total = 0.0;
        for (Expense expense : expensesByCategory.get(category)) {
            total += expense.amount;
        }
        return total;
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class CategoryNotFoundException extends Exception {
    public CategoryNotFoundException(String message) {
        super(message);
    } 
}