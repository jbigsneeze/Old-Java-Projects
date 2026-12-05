package solver;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Insets;
import java.awt.KeyboardFocusManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.plaf.basic.BasicHTML;
import javax.swing.text.View;


public final class UI
{
    public static final int UI_COMPONENT_GAP = 4;

    private JButton startButton;
    private JPanel buttonPanel;
    private JPanel speedPanel;
    private JLabel messagelabel = new JLabel("");
    private JPanel messagePanel;
    private JFrame frame;
    
    void setMessage(String msg)
    {
        // This takes care of resizing UI elements when the messageLabel changes in size
        SwingUtilities.invokeLater(() ->
        {
            int width = frame.getContentPane().getWidth();
            Insets insets = messagelabel.getInsets();
            int textWidth = width - insets.left - insets.right;

            messagelabel.setText("<html>" + msg + "</html>");

            // Give the HTML view the wrap width, then ask for the resulting height
            View view = (View) messagelabel.getClientProperty(BasicHTML.propertyKey);
            view.setSize(textWidth, 0);
            int textHeight = (int) Math.ceil(view.getPreferredSpan(View.Y_AXIS));

            messagelabel.setPreferredSize(
                    new Dimension(width, textHeight + insets.top + insets.bottom));

            frame.pack();
        });
    }
    
    void setButtonEnabled(boolean enabled)
    {
        startButton.setEnabled(enabled);
    }
    
    private ActionListener createActionListener(Bot bot)
    {
        return new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                //must be done in separate thread, otherwise AWT/Swing threads must wait,
                //resulting in the JLabel not updating until later
                new Thread(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        try
                        {
                            bot.start(UI.this);
                        }
                        catch(ScreenNotMaximizedException | UnexpectedImageSizeException e)
                        {
                            setMessage(e.getMessage());
                            bot.cleanUpForRestart(UI.this);
                            return;
                        }
                        catch(IOException e)
                        {
                            setMessage("Can't find resources folder!");
                            bot.cleanUpForRestart(UI.this);
                            return;
                        }
                    }
                }).start();
            }
        };
    }

    public UI(Bot bot)
    {
        startButton = new JButton("Start Solving");
        startButton.addActionListener(createActionListener(bot));
        
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(startButton);
        buttonPanel.add(new JLabel("<html>Move mouse to stop</html>"));
        
        JLabel speedLabel = new JLabel(
                "<html>Use +/- to adjust speed. Delay is: " + bot.getClickDelay() + " ms</html>");
        speedLabel.setBorder(BorderFactory.createEmptyBorder(
            UI_COMPONENT_GAP, UI_COMPONENT_GAP, UI_COMPONENT_GAP, UI_COMPONENT_GAP));
        // BorderLayout is required for the JLabel to wrap text properly
        speedPanel = new JPanel(new BorderLayout());
        speedPanel.add(speedLabel);
//        speedPanel.setBackground(Color.RED);
        
        // BorderLayout is required for the JLabel to wrap text properly
        messagePanel = new JPanel(new BorderLayout());
        messagelabel.setBorder(BorderFactory.createEmptyBorder(
            UI_COMPONENT_GAP, UI_COMPONENT_GAP, UI_COMPONENT_GAP, UI_COMPONENT_GAP));
        messagePanel.add(messagelabel);
//        messagePanel.setBackground(Color.MAGENTA);

        frame = new JFrame("Bot");
        frame.setLayout(new BorderLayout());
        frame.add(buttonPanel, BorderLayout.NORTH);
        frame.add(speedPanel, BorderLayout.CENTER);
        frame.add(messagePanel, BorderLayout.SOUTH);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocation(1658, 652);
        frame.setAlwaysOnTop(true);
        frame.setVisible(true);

        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e ->
        {
            if(e.getID() != KeyEvent.KEY_PRESSED)
            {
                return false;
            }
            int code = e.getKeyCode();
            if(code == KeyEvent.VK_MINUS || code == KeyEvent.VK_SUBTRACT)
            {
                bot.decreaseClickDelay();
            }
            else if(code == KeyEvent.VK_PLUS || code == KeyEvent.VK_EQUALS || code == KeyEvent.VK_ADD)
            {
                bot.increaseClickDelay();
            }
            else
            {
                return false;
            }
            speedLabel.setText(
                    "<html>Use +/- to adjust speed. Delay is: " + bot.getClickDelay() + " ms</html>");
            return true;
        });
    }
}