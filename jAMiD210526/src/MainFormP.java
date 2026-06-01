import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFormP {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Biblioteka");
        frame.setContentPane(new MainFormP().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    private JTable table1;
    private JPanel panel1;
    private JTextField txtfname;
    private JTextField txtfid;
    private JTextField txtfquantity;
    private JButton addbtn;
    private JLabel label1;
    private JTextField txtfprice;

    private ProductDAO dao = new ProductDAO();

    public MainFormP() {

        table1.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nazwa", "Ilość", "Cena"}
        ));

        addbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(txtfid.getText());
                String name = txtfname.getText();
                int quantity = Integer.parseInt(txtfquantity.getText());
                double price = Double.parseDouble(txtfprice.getText());

                Product product = new Product(id, name, quantity, price);

                dao.addProduct(product);

                refreshTable();

                label1.setText(
                        "Łączna wartość magazynu: "
                                + dao.getTotalValue()
                                + " zł"
                );
            }
        });
    }

    private void refreshTable() {

        DefaultTableModel model =
                (DefaultTableModel) table1.getModel();

        model.setRowCount(0);

        for(Product p : dao.getProducts()) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getQuantity(),
                    p.getPrice()
            });
        }
    }
}