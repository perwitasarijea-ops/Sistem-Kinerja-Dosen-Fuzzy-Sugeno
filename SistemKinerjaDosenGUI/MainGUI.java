import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class MainGUI extends JFrame {

    private final JTextField txtKehadiran = new JTextField();
    private final JTextField txtEvaluasi = new JTextField();
    private final JTextField txtPenelitian = new JTextField();
    private final JTextField txtPengabdian = new JTextField();

    private final JLabel lblNilaiAkhir = new JLabel("-");
    private final JLabel lblKategori = new JLabel("Belum dihitung");
    private final JProgressBar progressHasil = new JProgressBar(0, 100);
    private final JTextArea txtDetail = new JTextArea();

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"No", "Rule", "α", "z", "α × z"}, 0
    );
    private final JTable tableRule = new JTable(tableModel);

    private final Color bg = new Color(245, 247, 251);
    private final Color primary = new Color(57, 91, 196);
    private final Color secondary = new Color(99, 102, 241);
    private final Color card = Color.WHITE;
    private final Color text = new Color(35, 39, 47);

    public MainGUI() {
        setTitle("Sistem Penentuan Kinerja Dosen - Fuzzy Sugeno");
        setSize(1100, 720);
        setMinimumSize(new Dimension(980, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bg);

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);

        resetTampilanAwal();
    }

    private JPanel createHeader() {
        JPanel header = new GradientPanel(primary, secondary);
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(22, 28, 22, 28));

        JLabel title = new JLabel("Sistem Penentuan Kinerja Dosen");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Metode Fuzzy Sugeno");
        subtitle.setForeground(new Color(230, 236, 255));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);

        JLabel badge = new JLabel("Kelompok 5", SwingConstants.CENTER);
        badge.setOpaque(true);
        badge.setBackground(new Color(255, 255, 255, 50));
        badge.setForeground(Color.WHITE);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 13));
        badge.setBorder(new EmptyBorder(10, 18, 10, 18));

        header.add(textPanel, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel wrapper = new JPanel(new BorderLayout(18, 18));
        wrapper.setBackground(bg);
        wrapper.setBorder(new EmptyBorder(18, 18, 18, 18));

        wrapper.add(createInputCard(), BorderLayout.WEST);
        wrapper.add(createOutputArea(), BorderLayout.CENTER);

        return wrapper;
    }

    private JPanel createInputCard() {
        JPanel cardPanel = createCard(new BorderLayout(12, 12));
        cardPanel.setPreferredSize(new Dimension(330, 0));

        JLabel title = sectionTitle("Input Data Dosen");

        JLabel desc = new JLabel("Masukkan nilai sesuai domain, lalu tekan tombol hitung.");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        desc.setForeground(new Color(95, 103, 117));

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setOpaque(false);
        top.add(title);
        top.add(desc);

        JPanel form = new JPanel(new GridLayout(4, 1, 0, 14));
        form.setOpaque(false);
        form.add(inputGroup("Kehadiran Mengajar", "0 - 100", txtKehadiran));
        form.add(inputGroup("Evaluasi Mahasiswa", "0 - 100", txtEvaluasi));
        form.add(inputGroup("Jumlah Penelitian", "0 - 5", txtPenelitian));
        form.add(inputGroup("Pengabdian Masyarakat", "0 - 4", txtPengabdian));

        JButton btnRun = new JButton(" Hitung Kinerja");
        btnRun.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRun.setForeground(Color.BLUE);
        btnRun.setBackground(primary);
        btnRun.setFocusPainted(false);
        btnRun.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRun.setBorder(new EmptyBorder(12, 18, 12, 18));
        btnRun.addActionListener(e -> prosesHitung());

        JButton btnReset = new JButton("Reset");
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnReset.setForeground(primary);
        btnReset.setBackground(new Color(232, 237, 255));
        btnReset.setFocusPainted(false);
        btnReset.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReset.setBorder(new EmptyBorder(10, 18, 10, 18));
        btnReset.addActionListener(e -> resetInput());

        JPanel buttons = new JPanel(new GridLayout(2, 1, 0, 8));
        buttons.setOpaque(false);
        buttons.add(btnRun);
        buttons.add(btnReset);

        JPanel tips = new JPanel(new BorderLayout());
        tips.setBackground(new Color(245, 248, 255));
        tips.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel tipsText = new JLabel("<html><b>Info:</b> Hasil dihitung dari nilai keanggotaan, rule base, dan defuzzifikasi Sugeno.</html>");
        tipsText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tipsText.setForeground(new Color(78, 87, 103));
        tips.add(tipsText);

        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setOpaque(false);
        bottom.add(buttons, BorderLayout.NORTH);
        bottom.add(tips, BorderLayout.CENTER);

        cardPanel.add(top, BorderLayout.NORTH);
        cardPanel.add(form, BorderLayout.CENTER);
        cardPanel.add(bottom, BorderLayout.SOUTH);

        return cardPanel;
    }

    private JPanel createOutputArea() {
        JPanel output = new JPanel(new BorderLayout(16, 16));
        output.setOpaque(false);
        output.add(createSummaryCards(), BorderLayout.NORTH);
        output.add(createTabs(), BorderLayout.CENTER);
        return output;
    }

    private JPanel createSummaryCards() {
        JPanel summary = new JPanel(new GridLayout(1, 3, 14, 0));
        summary.setOpaque(false);

        summary.add(metricCard("Nilai Akhir", lblNilaiAkhir, "Skor defuzzifikasi Sugeno"));
        summary.add(metricCard("Kategori", lblKategori, "Kurang / Baik / Sangat Baik"));

        JPanel progressCard = createCard(new BorderLayout(8, 8));
        progressCard.add(sectionTitle("Visual Nilai"), BorderLayout.NORTH);

        progressHasil.setStringPainted(true);
        progressHasil.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressHasil.setForeground(primary);
        progressHasil.setBackground(new Color(230, 234, 245));

        progressCard.add(progressHasil, BorderLayout.CENTER);

        JLabel legend = new JLabel("<html>0-59 Kurang • 60-79 Baik • 80-100 Sangat Baik</html>");
        legend.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        legend.setForeground(new Color(95, 103, 117));
        progressCard.add(legend, BorderLayout.SOUTH);

        summary.add(progressCard);

        return summary;
    }

    private JTabbedPane createTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        txtDetail.setEditable(false);
        txtDetail.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtDetail.setForeground(text);
        txtDetail.setBackground(Color.WHITE);
        txtDetail.setBorder(new EmptyBorder(12, 12, 12, 12));

        JScrollPane detailScroll = new JScrollPane(txtDetail);
        detailScroll.setBorder(BorderFactory.createEmptyBorder());

        tableRule.setRowHeight(30);
        tableRule.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tableRule.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tableRule.getTableHeader().setBackground(new Color(235, 239, 255));
        tableRule.getTableHeader().setForeground(text);
        tableRule.setGridColor(new Color(230, 233, 240));
        tableRule.setShowVerticalLines(false);

        tableRule.getColumnModel().getColumn(0).setPreferredWidth(40);
        tableRule.getColumnModel().getColumn(1).setPreferredWidth(480);
        tableRule.getColumnModel().getColumn(2).setPreferredWidth(70);
        tableRule.getColumnModel().getColumn(3).setPreferredWidth(70);
        tableRule.getColumnModel().getColumn(4).setPreferredWidth(90);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        tableRule.getColumnModel().getColumn(0).setCellRenderer(center);
        tableRule.getColumnModel().getColumn(2).setCellRenderer(center);
        tableRule.getColumnModel().getColumn(3).setCellRenderer(center);
        tableRule.getColumnModel().getColumn(4).setCellRenderer(center);

        JScrollPane tableScroll = new JScrollPane(tableRule);
        tableScroll.setBorder(BorderFactory.createEmptyBorder());

        tabs.addTab("Detail Perhitungan", wrapCard(detailScroll));
        tabs.addTab("Tabel Rule", wrapCard(tableScroll));

        return tabs;
    }

    private JPanel metricCard(String title, JLabel valueLabel, String subtitle) {
        JPanel panel = createCard(new BorderLayout(6, 6));

        JLabel titleLabel = sectionTitle(title);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(primary);

        JLabel sub = new JLabel(subtitle);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(new Color(95, 103, 117));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);
        panel.add(sub, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel inputGroup(String label, String range, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);

        JLabel lbl = new JLabel(label + "  (" + range + ")");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(text);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(text);
        field.setBackground(new Color(248, 250, 252));
        field.setCaretColor(primary);
        field.setMargin(new Insets(2, 8, 2, 8));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(216, 222, 235)),
                new EmptyBorder(6, 12, 6, 12)
        ));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(primary, 2),
                        new EmptyBorder(5, 11, 5, 11)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(216, 222, 235)),
                        new EmptyBorder(6, 12, 6, 12)
                ));
            }
        });

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(card);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 233, 242)),
                new EmptyBorder(16, 16, 16, 16)
        ));
        return panel;
    }

    private JPanel wrapCard(Component component) {
        JPanel panel = createCard(new BorderLayout());
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }

    private JLabel sectionTitle(String textValue) {
        JLabel label = new JLabel(textValue);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(text);
        return label;
    }

    private void resetInput() {
        txtKehadiran.setText("");
        txtEvaluasi.setText("");
        txtPenelitian.setText("");
        txtPengabdian.setText("");
        resetTampilanAwal();
    }

    private void resetTampilanAwal() {
        lblNilaiAkhir.setText("-");
        lblKategori.setText("Belum dihitung");
        lblKategori.setForeground(primary);

        progressHasil.setValue(0);
        progressHasil.setString("0 / 100");
        progressHasil.setForeground(primary);

        txtDetail.setText(
                "Silakan masukkan data dosen terlebih dahulu, lalu tekan tombol Hitung Kinerja.\n\n" +
                        "Domain input:\n" +
                        "• Kehadiran Mengajar    : 0 - 100\n" +
                        "• Evaluasi Mahasiswa    : 0 - 100\n" +
                        "• Jumlah Penelitian     : 0 - 5\n" +
                        "• Pengabdian Masyarakat : 0 - 4"
        );

        tableModel.setRowCount(0);
    }

    private void prosesHitung() {
        try {
            if (txtKehadiran.getText().trim().isEmpty() ||
                    txtEvaluasi.getText().trim().isEmpty() ||
                    txtPenelitian.getText().trim().isEmpty() ||
                    txtPengabdian.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Semua input harus diisi terlebih dahulu.",
                        "Input Kosong",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            double kehadiran = Double.parseDouble(txtKehadiran.getText().trim());
            double evaluasi = Double.parseDouble(txtEvaluasi.getText().trim());
            double penelitian = Double.parseDouble(txtPenelitian.getText().trim());
            double pengabdian = Double.parseDouble(txtPengabdian.getText().trim());

            if (kehadiran < 0 || kehadiran > 100 ||
                    evaluasi < 0 || evaluasi > 100 ||
                    penelitian < 0 || penelitian > 5 ||
                    pengabdian < 0 || pengabdian > 4) {

                JOptionPane.showMessageDialog(this,
                        "Input tidak sesuai domain.\n\n" +
                                "Kehadiran/Evaluasi : 0 - 100\n" +
                                "Penelitian         : 0 - 5\n" +
                                "Pengabdian         : 0 - 4",
                        "Validasi Input",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            SugenoResult result = SugenoCalculator.hitung(
                    kehadiran,
                    evaluasi,
                    penelitian,
                    pengabdian
            );

            tampilkanOutput(result);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Input harus berupa angka. Gunakan titik untuk desimal, contoh: 2.5",
                    "Kesalahan Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tampilkanOutput(SugenoResult r) {
        lblNilaiAkhir.setText(String.format("%.2f", r.hasil));
        lblKategori.setText(r.kategori);

        progressHasil.setValue((int) Math.round(r.hasil));
        progressHasil.setString(String.format("%.2f / 100", r.hasil));

        if (r.hasil < 60) {
            lblKategori.setForeground(new Color(220, 53, 69));
            progressHasil.setForeground(new Color(220, 53, 69));
        } else if (r.hasil < 80) {
            lblKategori.setForeground(new Color(230, 145, 56));
            progressHasil.setForeground(new Color(230, 145, 56));
        } else {
            lblKategori.setForeground(new Color(25, 135, 84));
            progressHasil.setForeground(new Color(25, 135, 84));
        }

        double totalAlpha = 0;
        double totalAlphaZ = 0;

        tableModel.setRowCount(0);

        for (int i = 0; i < r.rules.length; i++) {
            RuleResult rule = r.rules[i];

            totalAlpha += rule.getAlpha();
            totalAlphaZ += rule.getAlphaZ();

            tableModel.addRow(new Object[]{
                    i + 1,
                    rule.getNamaRule(),
                    String.format("%.2f", rule.getAlpha()),
                    String.format("%.2f", rule.getZ()),
                    String.format("%.2f", rule.getAlphaZ())
            });
        }

        StringBuilder sb = new StringBuilder();

        sb.append("╔════════════════════════════════════════════════════════════╗\n");
        sb.append("║                  NILAI KEANGGOTAAN FUZZY                   ║\n");
        sb.append("╚════════════════════════════════════════════════════════════╝\n\n");

        sb.append(String.format("Kehadiran  : Rendah = %.2f | Sedang = %.2f | Tinggi = %.2f\n", r.kR, r.kS, r.kT));
        sb.append(String.format("Evaluasi   : Rendah = %.2f | Sedang = %.2f | Tinggi = %.2f\n", r.eR, r.eS, r.eT));
        sb.append(String.format("Penelitian : Rendah = %.2f | Sedang = %.2f | Tinggi = %.2f\n", r.pR, r.pS, r.pT));
        sb.append(String.format("Pengabdian : Rendah = %.2f | Sedang = %.2f | Tinggi = %.2f\n", r.pmR, r.pmS, r.pmT));

        sb.append("\n╔════════════════════════════════════════════════════════════╗\n");
        sb.append("║                       DEFUZZIFIKASI                        ║\n");
        sb.append("╚════════════════════════════════════════════════════════════╝\n\n");

        sb.append("Rumus Sugeno: Z = Σ(α × z) / Σα\n");
        sb.append(String.format("Σ(α × z)  = %.2f\n", totalAlphaZ));
        sb.append(String.format("Σα        = %.2f\n", totalAlpha));
        sb.append(String.format("Nilai Z   = %.2f\n", r.hasil));
        sb.append(String.format("Kategori  = %s\n", r.kategori));

        sb.append("\nKeterangan kategori:\n");
        sb.append("• Nilai < 60       = Kurang\n");
        sb.append("• Nilai 60 - 79.99 = Baik\n");
        sb.append("• Nilai ≥ 80       = Sangat Baik\n");

        txtDetail.setText(sb.toString());
        txtDetail.setCaretPosition(0);
    }

    static class GradientPanel extends JPanel {
        private final Color c1;
        private final Color c2;

        GradientPanel(Color c1, Color c2) {
            this.c1 = c1;
            this.c2 = c2;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            GradientPaint gp = new GradientPaint(
                    0, 0, c1,
                    getWidth(), getHeight(), c2
            );

            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}