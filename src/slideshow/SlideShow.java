package slideshow;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Image;

public class SlideShow extends JFrame {

    // Declare Variables
    private JPanel slidePane;
    private JPanel textPane;
    private JPanel buttonPane;
    private CardLayout card;
    private CardLayout cardText;
    private JButton btnPrev;
    private JButton btnNext;
    private JLabel lblSlide;
    private JLabel lblTextArea;

    public SlideShow() throws HeadlessException {
        initComponent();
    }

    private void initComponent() {
        card = new CardLayout();
        cardText = new CardLayout();
        slidePane = new JPanel();
        textPane = new JPanel();
        textPane.setBackground(Color.BLACK);
        textPane.setBounds(5, 470, 790, 50);
        textPane.setVisible(true);
        buttonPane = new JPanel();
        btnPrev = new JButton();
        btnNext = new JButton();
        lblSlide = new JLabel();
        lblTextArea = new JLabel();

        setSize(800, 600);
        setLocationRelativeTo(null);
        setTitle("Top 5 Destinations SlideShow");
        getContentPane().setLayout(new BorderLayout(10, 50));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        slidePane.setLayout(card);
        textPane.setLayout(cardText);

        for (int i = 1; i <= 5; i++) {
            lblSlide = new JLabel();
            lblTextArea = new JLabel();
            lblSlide.setIcon(getResizeIcon(i));
            lblTextArea.setText(getTextDescription(i));
            slidePane.add(lblSlide, "card" + i);
            textPane.add(lblTextArea, "cardText" + i);
        }

        getContentPane().add(slidePane, BorderLayout.CENTER);
        getContentPane().add(textPane, BorderLayout.SOUTH);

        buttonPane.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        btnPrev.setText("Previous");
        btnPrev.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                goPrevious();
            }
        });
        buttonPane.add(btnPrev);

        btnNext.setText("Next");
        btnNext.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                goNext();
            }
        });
        buttonPane.add(btnNext);

        getContentPane().add(buttonPane, BorderLayout.SOUTH);
    }

    private void goPrevious() {
        card.previous(slidePane);
        cardText.previous(textPane);
    }

    private void goNext() {
        card.next(slidePane);
        cardText.next(textPane);
    }

    private ImageIcon getResizeIcon(int i) {
        ImageIcon image = null;
        if (i == 1) {
            image = new ImageIcon(getClass().getResource("/SHA-Wellness-Clinic.jpg"));
        } else if (i == 2) {
            image = new ImageIcon(getClass().getResource("/Ananda.jpg"));
        } else if (i == 3) {
            image = new ImageIcon(getClass().getResource("/Thailand_Spa.jpg"));
        } else if (i == 4) {
            image = new ImageIcon(getClass().getResource("/Miraval.jpg"));
        } else if (i == 5) {
            image = new ImageIcon(getClass().getResource("/YO1.jpg"));
        }

        if (image != null) {
            Image originalImage = image.getImage();
            Image scaledImage = originalImage.getScaledInstance(800, 500, Image.SCALE_SMOOTH);
            image = new ImageIcon(scaledImage);
        }

        return image;
    }

    private String getTextDescription(int i) {
        String text = "";
        if (i == 1) {
            text = "<html><body><font size='5' color='white'>#1 The SHA Wellnes Clinic.</font> <br><font color='white'>Spectacular views of the Mediterranean, near Alicante, in Southern Spain.</font></body></html>";
        } else if (i == 2) {
            text = "<html><body><font size='5' color='white'>#2 Ananda In The Himalayas.</font> <br><font color='white'>Located in Northern, India on a former Maharaja's palace estate in the Himalayan foothills near Rishikesh.</font></body></html>";
        } else if (i == 3) {
            text = "<html><body><font size='5' color='white'>#3 Chiva Som Health Resort.</font> <br><font color='white'>An award-winning holistic wellness resort in Hua Hin, Thailand.</font></body></html>";
        } else if (i == 4) {
            text = "<html><body><font size='5' color='white'>#4 Miraval Arizona Resort and Spa.</font> <br><font color='white'>A luxury wellness resort located on 400 acres in the Sonoran Desert near Tucson, Arizona.</font></body></html>";
        } else if (i == 5) {
            text = "<html><body><font size='5' color='white'>#5 YO1 Longevity and Health Resort.</font> <br><font color='white'>A wellness retreat in the Catskill Mountains, New York, offering programs focused on holistic healing.</font></body></html>";
        }
        return text;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {

            @Override
            public void run() {
                SlideShow ss = new SlideShow();
                ss.setVisible(true);
            }
        });
    }
}
