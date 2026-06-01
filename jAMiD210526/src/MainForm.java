import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainForm {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Biblioteka");
        frame.setContentPane(new MainForm().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
    private JButton dodajTestowąKsiążkęButton;
    private JTable table1;
    private JPanel panel1;

    private BookDAO dao;

    public MainForm() {
        this.dao = new BookDAO();

        dodajTestowąKsiążkęButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Book testBook = new Book(1993, "Wiedźmin", "Andrzej Sapkowski");

                dao.addBook(testBook);

                refreshTable();
            }
        });
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        model.setRowCount(0);

        for (Book s : dao.getAll()) {
            model.addRow(new Object[]{s.getTitle(), s.getYear(), s.getAuthor()});
        }
    }
}
