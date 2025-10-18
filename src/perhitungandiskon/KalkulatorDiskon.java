package perhitungandiskon;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;
import java.util.Locale;

public class KalkulatorDiskon extends JFrame {

    private JTextField hargaAsliField;
    private JComboBox<String> diskonComboBox;
    private JButton hitungButton;
    private JLabel hasilLabel;
    private JLabel hematLabel;

    public KalkulatorDiskon() {
        // Pengaturan dasar JFrame
        setTitle("Kalkulator Diskon");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Membuat panel utama
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 2. Inisialisasi Komponen
        JLabel hargaLabel = new JLabel("Masukkan Harga Asli (Rp):");
        hargaAsliField = new JTextField();

        JLabel diskonLabel = new JLabel("Pilih Persentase Diskon:");
        // Membuat daftar opsi untuk JComboBox
        String[] pilihanDiskon = {"5%", "10%", "15%", "20%", "25%", "30%", "40%", "50%", "60%", "70%"};
        diskonComboBox = new JComboBox<>(pilihanDiskon);

        hitungButton = new JButton("Hitung");

        hasilLabel = new JLabel("Harga Akhir: -");
        hematLabel = new JLabel("Anda Hemat: -");

        Font fontBold = new Font("Arial", Font.BOLD, 14);
        hasilLabel.setFont(fontBold);
        hematLabel.setFont(fontBold);

        panel.add(hargaLabel);
        panel.add(hargaAsliField);
        panel.add(diskonLabel);
        panel.add(diskonComboBox);
        panel.add(hitungButton);
        panel.add(new JLabel()); 
        panel.add(hasilLabel);
        panel.add(hematLabel);

        add(panel);

        hitungButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hitungDiskon();
            }
        });
    }

    private void hitungDiskon() {

        try {
            String hargaText = hargaAsliField.getText();
            double hargaAsli = Double.parseDouble(hargaText);

            String diskonStr = (String) diskonComboBox.getSelectedItem(); // Contoh: "15%"

            double diskonPersen = Double.parseDouble(diskonStr.replace("%", "")) / 100.0;

            double jumlahHemat = hargaAsli * diskonPersen;
            double hargaAkhir = hargaAsli - jumlahHemat;

            NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            String hargaAkhirFormatted = formatter.format(hargaAkhir);
            String jumlahHematFormatted = formatter.format(jumlahHemat);

            hasilLabel.setText("Harga Akhir: " + hargaAkhirFormatted);
            hematLabel.setText("Anda Hemat: " + jumlahHematFormatted);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Masukkan harga asli dengan format angka yang benar!",
                    "Error Input",
                    JOptionPane.ERROR_MESSAGE);
            hasilLabel.setText("Harga Akhir: -");
            hematLabel.setText("Anda Hemat: -");
        }
    }

    public static void main(String[] args) {
 
        SwingUtilities.invokeLater(() -> {
            new KalkulatorDiskon().setVisible(true);
        });
    }
}