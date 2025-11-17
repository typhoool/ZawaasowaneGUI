import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManagerApp extends JFrame {

    private JTable table;
    private TaskTableModel model;

    public TaskManagerApp() {
        setTitle("Menedżer Zadań");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<Task> initial = new ArrayList<>();
        initial.add(new Task("Nauka Swing", false, "Wysoki"));
        initial.add(new Task("Zrobić zakupy", false, "Średni"));

        model = new TaskTableModel(initial);
        table = new JTable(model);

        table.getColumnModel().getColumn(1).setCellRenderer(new StatusRendererEditor());
        table.getColumnModel().getColumn(1).setCellEditor(new StatusRendererEditor());

        table.getColumnModel().getColumn(2).setCellRenderer(new PriorityRenderer());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(2, 1, 10, 10));

        JButton addBtn = new JButton("Dodaj Zadanie");
        JButton removeBtn = new JButton("Usuń Wybrane");

        leftPanel.add(addBtn);
        leftPanel.add(removeBtn);

        addBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Nazwa zadania:");
            if (name == null || name.isEmpty()) return;

            String[] opts = {"Niski", "Średni", "Wysoki"};
            String priorytet = (String) JOptionPane.showInputDialog(
                    this, "Priorytet:", "Wybierz",
                    JOptionPane.PLAIN_MESSAGE, null, opts, "Średni");

            model.tasks.add(new Task(name, false, priorytet));
            model.fireTableDataChanged();
        });

        removeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.tasks.remove(row);
                model.fireTableDataChanged();
            }
        });

        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                leftPanel,
                new JScrollPane(table)
        );

        split.setDividerLocation(150);
        add(split);

        setVisible(true);
    }

    public static void main(String[] args) {
        new TaskManagerApp();
    }
}
