import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

public class DashboardPanel extends JPanel implements ActionListener {
    private final JPanel p1;
    private final JButton b1, b2, b3, b4, b5, b6, logoutBtn;
    private final MainFrame mf;

    public DashboardPanel(MainFrame m) {
        this.mf = m;
        setLayout(new BorderLayout());

        p1 = new JPanel(new GridLayout(0, 1, 0, 10));

        b1 = new JButton("ADD EMPLOYEE");
        b2 = new JButton("VIEW EMPLOYEES");
        b3 = new JButton("SEARCH EMPLOYEE");
        b4 = new JButton("UPDATE EMPLOYEES");
        b5 = new JButton("MANAGE DEPARTMENTS");
        b6 = new JButton("DELETE EMPLOYEE");
        logoutBtn = new JButton("LOGOUT");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        logoutBtn.addActionListener(this);

        p1.add(b1);
        p1.add(b2);
        p1.add(b3);
        p1.add(b4);
        p1.add(b5);
        p1.add(b6);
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
        } else if (src == b6) {
            mf.showCard(MainFrame.CARD_DELETE_EMPLOYEE);
        } else if (src == logoutBtn) {
            mf.logout();
        }
    }
}
