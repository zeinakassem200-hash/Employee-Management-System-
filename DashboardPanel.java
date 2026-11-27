import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class DashboardPanel extends JPanel implements ActionListener {
    private final JPanel p1;
    private final JButton b1;
    private final JButton b2;
    private final JButton b3;
    private final JButton b4;
    private final JButton b5;
    private final JButton logoutBtn;
    private final MainFrame mf;

    public DashboardPanel(MainFrame m) {
        this.mf = m;
        setLayout(new BorderLayout());

        p1 = new JPanel(new GridLayout(0, 1, 0, 10));

        b1 = new JButton("ADD EMPLOYEE");
        b1.addActionListener(this);

        b2 = new JButton("VIEW EMPLOYEES");
        b2.addActionListener(this);

        b3 = new JButton("SEARCH EMPLOYEE");
        b3.addActionListener(this);

        b4 = new JButton("UPDATE EMPLOYEES");
        b4.addActionListener(this);

        b5 = new JButton("MANAGE DEPARTMENTS");
        b5.addActionListener(this);

        logoutBtn = new JButton("LOGOUT");
        logoutBtn.addActionListener(this);

        p1.add(b1);
        p1.add(b2);
        p1.add(b3);
        p1.add(b4);
        p1.add(b5);
        p1.add(logoutBtn);

        add(p1, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == b1) {
            mf.showCard(MainFrame.CARD_ADD_EMPLOYEE);
        } else if (src == b2) {
            mf.showCard(MainFrame.CARD_VIEW_EMPLOYEES);
        } else if (src == b3) {
            mf.showCard(MainFrame.CARD_SEARCH_EMPLOYEE);
        } else if (src == b4) {
            mf.showCard(MainFrame.CARD_UPDATE_EMPLOYEE);
        } else if (src == b5) {
            mf.showCard(MainFrame.CARD_MANAGE_DEPARTMENTS);
        } else if (src == logoutBtn) {
            mf.logout();
        }
    }
}