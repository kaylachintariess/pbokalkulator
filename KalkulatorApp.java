package pbokalkulator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KalkulatorApp extends JFrame implements ActionListener {
    private final KalkulatorScientific calc = new KalkulatorScientific();
    private final JTextField txtLayar;

    private double angkaPertama = 0;
    private String operator = "";
    private boolean mulaiBaru = true;

    // Palet warna Light Teal Modern
    private final Color BG_UTAMA   = new Color(242, 246, 250);
    private final Color BG_LAYAR   = Color.WHITE;
    private final Color TEKS_GELAP = new Color(30, 41, 59);
    private final Color TEKS_MUTED = new Color(100, 116, 139);

    public KalkulatorApp() {
        setTitle("Kalkulator Scientific");
        setSize(400, 590);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(BG_UTAMA);
        root.setBorder(BorderFactory.createEmptyBorder(18, 16, 18, 16));

        // Header label mode
        JLabel lblMode = new JLabel(calc.getInfoMode());
        lblMode.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMode.setForeground(TEKS_MUTED);
        lblMode.setHorizontalAlignment(SwingConstants.LEFT);

        // Panel layar dengan sudut membulat
        JPanel panelLayar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_LAYAR);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
                g2.setColor(new Color(220, 228, 238));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.dispose();
            }
        };
        panelLayar.setOpaque(false);
        panelLayar.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 18));

        txtLayar = new JTextField("0");
        txtLayar.setFont(new Font("SansSerif", Font.BOLD, 38));
        txtLayar.setHorizontalAlignment(SwingConstants.RIGHT);
        txtLayar.setEditable(false);
        txtLayar.setOpaque(false);
        txtLayar.setForeground(TEKS_GELAP);
        txtLayar.setBorder(null);

        panelLayar.add(txtLayar, BorderLayout.CENTER);

        JPanel bagianAtas = new JPanel(new BorderLayout(6, 10));
        bagianAtas.setBackground(BG_UTAMA);
        bagianAtas.add(lblMode, BorderLayout.NORTH);
        bagianAtas.add(panelLayar, BorderLayout.CENTER);

        // Susunan tombol (7 baris x 4 kolom)
        String[] tombol = {
            "sin", "cos", "tan", "C",
            "log", "ln",  "√",   "⌫",
            "x²",  "x^y", "n!",  "/",
            "7",   "8",   "9",   "*",
            "4",   "5",   "6",   "-",
            "1",   "2",   "3",   "+",
            "%",   "0",   ".",   "="
        };

        JPanel panelTombol = new JPanel(new GridLayout(7, 4, 10, 10));
        panelTombol.setBackground(BG_UTAMA);

        for (String t : tombol) {
            panelTombol.add(buatTombol(t));
        }

        root.add(bagianAtas, BorderLayout.NORTH);
        root.add(panelTombol, BorderLayout.CENTER);
        add(root);
    }

    private JButton buatTombol(String teks) {
        Color warnaBg;
        Color warnaHover;
        Color warnaTeks;

        if (teks.equals("=")) {
            warnaBg = new Color(13, 148, 136);      // Teal solid
            warnaHover = new Color(15, 118, 110);
            warnaTeks = Color.WHITE;
        } else if (teks.equals("C") || teks.equals("⌫")) {
            warnaBg = new Color(254, 226, 226);     // Coral lembut
            warnaHover = new Color(252, 165, 165);
            warnaTeks = new Color(190, 18, 60);
        } else if (teks.matches("[+\\-*/]")) {
            warnaBg = new Color(204, 251, 241);     // Mint lembut
            warnaHover = new Color(153, 246, 228);
            warnaTeks = new Color(15, 118, 110);
        } else if (teks.matches("[0-9.]|%")) {
            warnaBg = Color.WHITE;                  // Putih bersih
            warnaHover = new Color(226, 232, 240);
            warnaTeks = TEKS_GELAP;
        } else {
            warnaBg = new Color(226, 235, 245);     // Biru abu lembut
            warnaHover = new Color(203, 217, 235);
            warnaTeks = new Color(51, 78, 104);
        }

        JButton btn = new JButton(teks) {
            private boolean sedangHover = false;

            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        sedangHover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        sedangHover = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(warnaHover.darker());
                } else if (sedangHover) {
                    g2.setColor(warnaHover);
                } else {
                    g2.setColor(warnaBg);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setForeground(warnaTeks);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if (cmd.matches("[0-9]")) {
                if (mulaiBaru || txtLayar.getText().equals("0")) {
                    txtLayar.setText(cmd);
                    mulaiBaru = false;
                } else {
                    txtLayar.setText(txtLayar.getText() + cmd);
                }
            } else if (cmd.equals(".")) {
                if (mulaiBaru) {
                    txtLayar.setText("0.");
                    mulaiBaru = false;
                } else if (!txtLayar.getText().contains(".")) {
                    txtLayar.setText(txtLayar.getText() + ".");
                }
            } else if (cmd.equals("C")) {
                txtLayar.setText("0");
                angkaPertama = 0;
                operator = "";
                mulaiBaru = true;
            } else if (cmd.equals("⌫")) {
                String teks = txtLayar.getText();
                if (teks.length() > 1 && !mulaiBaru) {
                    txtLayar.setText(teks.substring(0, teks.length() - 1));
                } else {
                    txtLayar.setText("0");
                    mulaiBaru = true;
                }
            } else if (cmd.matches("[+\\-*/]") || cmd.equals("x^y")) {
                angkaPertama = Double.parseDouble(txtLayar.getText());
                operator = cmd.equals("x^y") ? "^" : cmd;
                mulaiBaru = true;
            } else if (cmd.equals("=")) {
                if (!operator.isEmpty()) {
                    double angkaKedua = Double.parseDouble(txtLayar.getText());
                    double hasil = 0;

                    switch (operator) {
                        case "+": hasil = calc.tambah(angkaPertama, angkaKedua); break;
                        case "-": hasil = calc.kurang(angkaPertama, angkaKedua); break;
                        case "*": hasil = calc.kali(angkaPertama, angkaKedua); break;
                        case "/": hasil = calc.bagi(angkaPertama, angkaKedua); break;
                        case "^": hasil = calc.pangkat(angkaPertama, angkaKedua); break;
                    }

                    txtLayar.setText(formatAngka(hasil));
                    operator = "";
                    mulaiBaru = true;
                }
            } else {
                double val = Double.parseDouble(txtLayar.getText());
                double hasil = 0;

                switch (cmd) {
                    case "%":   hasil = calc.persen(val); break;
                    case "x²":  hasil = calc.kuadrat(val); break;
                    case "√":   hasil = calc.akarKuadrat(val); break;
                    case "sin": hasil = calc.sin(val); break;
                    case "cos": hasil = calc.cos(val); break;
                    case "tan": hasil = calc.tan(val); break;
                    case "log": hasil = calc.logaritma(val); break;
                    case "ln":  hasil = calc.ln(val); break;
                    case "n!":
                        if (val != Math.floor(val)) {
                            throw new IllegalArgumentException("Input faktorial harus bilangan bulat");
                        }
                        hasil = calc.faktorial((int) val);
                        break;
                }

                txtLayar.setText(formatAngka(hasil));
                mulaiBaru = true;
            }
        } catch (ArithmeticException | IllegalArgumentException ex) {
            txtLayar.setText("Error");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            operator = "";
            mulaiBaru = true;
        }
    }

    private String formatAngka(double nilai) {
        if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
            throw new ArithmeticException("Hasil tidak terdefinisi");
        }
        if (Math.abs(nilai) < 1e-10) {
            return "0";
        }
        if (nilai == (long) nilai) {
            return String.format("%d", (long) nilai);
        }
        return String.format("%.6f", nilai).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}