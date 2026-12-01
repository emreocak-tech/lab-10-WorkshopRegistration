import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WorkshopRegistration extends JFrame {

    // Form Elemanları
    private JTextField txtName;
    private JComboBox<String> cmbWorkshop;
    private JRadioButton rbMorning, rbAfternoon;
    private ButtonGroup sessionGroup;
    private JCheckBox chkMaterials;
    private JLabel lblTotalFee;
    private JLabel lblWarning;
    private JButton btnConfirm, btnClear;
    private JTextArea txtSummary;

    // Ücret Sabitleri
    private final int PRICE_ROBOTICS = 150;
    private final int PRICE_DESIGN = 100;
    private final int PRICE_CODING = 120;
    private final int PRICE_MATERIALS = 30;

    public WorkshopRegistration() {
        // Pencere Ayarları
        setTitle("Workshop Registration");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Ana Panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- SOL PANEL (Form) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Workshop Registration", TitledBorder.LEFT, TitledBorder.TOP));

        // 1. Katılımcı Adı
        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        namePanel.add(new JLabel("Participant name:"));
        txtName = new JTextField(15);
        namePanel.add(txtName);
        leftPanel.add(namePanel);

        // 2. Atölye Seçimi
        JPanel workshopPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        workshopPanel.add(new JLabel("Workshop:"));
        String[] workshops = {"", "Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        cmbWorkshop = new JComboBox<>(workshops);
        workshopPanel.add(cmbWorkshop);
        leftPanel.add(workshopPanel);

        // 3. Oturum Seçimi
        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sessionPanel.add(new JLabel("Session:"));
        rbMorning = new JRadioButton("Morning");
        rbAfternoon = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(rbMorning);
        sessionGroup.add(rbAfternoon);
        sessionPanel.add(rbMorning);
        sessionPanel.add(rbAfternoon);
        leftPanel.add(sessionPanel);

        // 4. Ekstra Materyaller
        JPanel materialsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        chkMaterials = new JCheckBox("Materials kit (+30 TL)");
        materialsPanel.add(chkMaterials);
        leftPanel.add(materialsPanel);

        // 5. Toplam Ücret
        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        feePanel.add(new JLabel("Total fee:"));
        lblTotalFee = new JLabel("0 TL");
        lblTotalFee.setFont(new Font("Arial", Font.BOLD, 14));
        feePanel.add(lblTotalFee);
        leftPanel.add(feePanel);

        // 6. Butonlar
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnConfirm = new JButton("Confirm");
        btnClear = new JButton("Clear");
        buttonPanel.add(btnConfirm);
        buttonPanel.add(btnClear);
        leftPanel.add(buttonPanel);

        // 7. Uyarı Mesajı
        lblWarning = new JLabel(" ");
        lblWarning.setForeground(Color.RED);
        leftPanel.add(lblWarning);

        // --- SAĞ PANEL (Özet) ---
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Registration summary", TitledBorder.LEFT, TitledBorder.TOP));

        txtSummary = new JTextArea();
        txtSummary.setEditable(false);
        txtSummary.setMargin(new Insets(5, 5, 5, 5));
        rightPanel.add(new JScrollPane(txtSummary), BorderLayout.CENTER);

        // Panelleri ana panele ekle
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        add(mainPanel, BorderLayout.CENTER);

        // --- OLAY DİNLEYİCİLERİ (Event Listeners) ---

        // Ücret güncelleme dinleyicileri
        ActionListener updateFeeListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTotalFee();
            }
        };
        cmbWorkshop.addActionListener(updateFeeListener);
        chkMaterials.addActionListener(updateFeeListener);

        // Confirm Butonu
        btnConfirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleConfirm();
            }
        });

        // Clear Butonu
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleClear();
            }
        });
    }

    // Toplam ücreti hesaplayan ve güncelleyen metot
    private void updateTotalFee() {
        int total = 0;
        int selectedIndex = cmbWorkshop.getSelectedIndex();

        // Atölye ücreti
        if (selectedIndex == 1) total += PRICE_ROBOTICS;
        else if (selectedIndex == 2) total += PRICE_DESIGN;
        else if (selectedIndex == 3) total += PRICE_CODING;

        // Materyal ücreti
        if (chkMaterials.isSelected()) {
            total += PRICE_MATERIALS;
        }

        lblTotalFee.setText(total + " TL");
    }

    // Confirm butonuna basıldığında çalışan metot
    private void handleConfirm() {
        // 1. Doğrulama (Validation)
        String name = txtName.getText().trim();

        if (name.isEmpty()) {
            lblWarning.setText("Warning: Enter a participant name.");
            return;
        }

        if (cmbWorkshop.getSelectedIndex() == 0) {
            lblWarning.setText("Warning: Select a workshop.");
            return;
        }

        if (!rbMorning.isSelected() && !rbAfternoon.isSelected()) {
            lblWarning.setText("Warning: Select a session.");
            return;
        }

        // Eğer hata yoksa uyarıyı temizle
        lblWarning.setText(" ");

        // 2. Özeti (Summary) Hazırlama
        String workshop = (String) cmbWorkshop.getSelectedItem();
        // "Robotics - 150 TL" yazısından sadece "Robotics" kısmını almak için split kullanıyoruz
        String workshopName = workshop.split(" - ")[0];

        String session = rbMorning.isSelected() ? "Morning" : "Afternoon";
        String materials = chkMaterials.isSelected() ? "Yes" : "No";
        String totalFee = lblTotalFee.getText();

        // 3. Özeti Ekrana Yazdırma
        StringBuilder summary = new StringBuilder();
        summary.append("Name: ").append(name).append("\n");
        summary.append("Workshop: ").append(workshopName).append("\n");
        summary.append("Session: ").append(session).append("\n");
        summary.append("Materials kit: ").append(materials).append("\n");
        summary.append("Total fee: ").append(totalFee);

        txtSummary.setText(summary.toString());
    }

    // Clear butonuna basıldığında çalışan metot
    private void handleClear() {
        // Girişleri temizle
        txtName.setText("");
        cmbWorkshop.setSelectedIndex(0);
        sessionGroup.clearSelection();
        chkMaterials.setSelected(false);

        // Uyarı ve Özeti temizle
        lblWarning.setText(" ");
        txtSummary.setText("");

        // Ücreti sıfırla
        lblTotalFee.setText("0 TL");
    }

    public static void main(String[] args) {
        // Arayüzü başlat
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new WorkshopRegistration().setVisible(true);
            }
        });
    }
}