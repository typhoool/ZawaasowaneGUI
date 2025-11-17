import javax.swing.*;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class StatusRendererEditor extends AbstractCellEditor
        implements TableCellRenderer, TableCellEditor {

    private JCheckBox check = new JCheckBox();

    @Override
    public Object getCellEditorValue() {
        return check.isSelected();
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

        check.setSelected((boolean) value);
        check.setHorizontalAlignment(SwingConstants.CENTER);
        return check;
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value, boolean isSelected, int row, int column) {

        check.setSelected((boolean) value);
        check.setHorizontalAlignment(SwingConstants.CENTER);
        return check;
    }
}
