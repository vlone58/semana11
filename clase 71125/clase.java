import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class clase extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new clase().setVisible(true);
        });
    }

    public clase() {
        initUI();
    }

    private void initUI() {
        setTitle("Formulario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);

        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel("Nombre:"), c);

        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        JTextField nombre = new JTextField(15);
        panel.add(nombre, c);

        c.gridx = 0; c.gridy = 1; c.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel("Email:"), c);

        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        JTextField email = new JTextField(15);
        panel.add(email, c);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        JButton enviar = new JButton("Enviar");
        enviar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Enviado:\nNombre: " + nombre.getText() + "\nEmail: " + email.getText());
        });
        panel.add(enviar, c);

        add(panel);
    }
}