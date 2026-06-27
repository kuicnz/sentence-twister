import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.ScrollPaneConstants;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class ReverseMe extends JFrame 
{

	/**
	 * By Tihhoo(Ken Chen, 27.07.18)
	 */
	private static final long serialVersionUID = -3954597244287739962L;
	private JPanel contentPane;
	private String mode;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReverseMe frame = new ReverseMe();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ReverseMe() 
	{
		mode = "";
		setTitle("Reverse me!");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 540);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelMain = new JPanel();
		contentPane.add(panelMain, BorderLayout.CENTER);
		panelMain.setLayout(null);
		
		JLabel lblMessage = new JLabel("Chose a mode! Enter a paragraph! Press Reverse!");
		lblMessage.setForeground(Color.BLUE);
		lblMessage.setBounds(6, 255, 323, 21);
		panelMain.add(lblMessage);
		
		JScrollPane enterSP = new JScrollPane();
		enterSP.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		enterSP.setBounds(6, 6, 428, 218);
		panelMain.add(enterSP);
		
		JTextArea enterTA = new JTextArea();
		enterTA.setLineWrap(true);
		enterTA.setWrapStyleWord(true);
		enterSP.setViewportView(enterTA);
		
		JScrollPane resultSP = new JScrollPane();
		resultSP.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		resultSP.setBounds(6, 284, 428, 218);
		panelMain.add(resultSP);
		
		JTextArea resultTA = new JTextArea();
		resultTA.setWrapStyleWord(true);
		resultTA.setLineWrap(true);
		resultTA.setEditable(false);
		resultSP.setViewportView(resultTA);
		
		resultTA.setBackground(this.getBackground());
		
		JRadioButton cnRB = new JRadioButton("中文");
		cnRB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mode = "cn";
				radioButtonHandler(lblMessage);
			}
		});
		cnRB.setBounds(6, 225, 58, 23);
		panelMain.add(cnRB);
		
		JRadioButton ensRB = new JRadioButton("English(sentence)");
		ensRB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mode = "ens";
				radioButtonHandler(lblMessage);
			}
		});
		ensRB.setBounds(66, 225, 142, 23);
		panelMain.add(ensRB);
		
		JRadioButton enwRB = new JRadioButton("English(word)");
		enwRB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mode = "enw";
				radioButtonHandler(lblMessage);
			}
		});
		enwRB.setBounds(211, 225, 117, 23);
		panelMain.add(enwRB);
		
		ButtonGroup radioGroup = new ButtonGroup();
		radioGroup.add(cnRB);
		radioGroup.add(ensRB);
		radioGroup.add(enwRB);
		
		JButton btnReverseMe = new JButton("Reverse Me!");
		btnReverseMe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(enterTA.getText().length() == 0){
					lblMessage.setText("Please enter something!");
					return;
				}
				
				String reversed = reverseHandler(enterTA.getText());
				if(reversed == null){
					lblMessage.setText("Please choose a mode!");
					return;
				}
				resultTA.setText(reversed);
			}
		});
		btnReverseMe.setForeground(Color.RED);
		btnReverseMe.setBounds(323, 224, 117, 29);
		panelMain.add(btnReverseMe);
		
		JButton btnReset = new JButton("Delete All!");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				enterTA.setText("");
				resultTA.setText("");
				radioGroup.clearSelection();
				lblMessage.setText("");
				mode = "";
			}
		});
		btnReset.setBounds(323, 252, 117, 29);
		panelMain.add(btnReset);
		
	}

	private String reverseHandler(String normaltxt) 
	{
		if(mode.equals("cn"))
			return reverseCN(normaltxt);
		else if(mode.equals("ens"))
			return reverseENS(normaltxt);
		else if(mode.equals("enw"))
			return reverseENW(normaltxt);
		else
			return null;
	}

	private String reverseCN(String normaltxt) 
	{
		String reversed = "";
		for(int i = normaltxt.length()-1; i >= 0; i--)
		{
			reversed+=normaltxt.charAt(i);
		}
		return reversed;
	}
	
	private String reverseENS(String normaltxt) 
	{
		String reversed = "";
		String[] words = normaltxt.split(" ");
		for(int i = words.length-1; i >= 0; i--)
		{
			String current = words[i];
			int currentSize = current.length();
			while(currentSize > 0 && !Character.isLetter(current.charAt(currentSize-1)))
			{
				char symbol = current.charAt(currentSize-1);
				current = symbol+current.substring(0, currentSize-1);
			}
			reversed+= current + " ";
			
		}
		return reversed;
	}
	
	private String reverseENW(String normaltxt) 
	{
		String reversed = "";
		String[] words = normaltxt.split(" ");
		for(int i = 0; i < words.length; i++)
		{
			String current = words[i];
			int currentSize = current.length();
			
			if(current.length() > 3)
			{
				int beginIndex = 0;
				char begin = current.charAt(beginIndex);
				String beginStr = ""+begin;
				
				while(begin < 'a' || begin > 'z' && beginIndex+1!=current.length())
				{
					beginIndex++;
					begin = current.charAt(beginIndex);
					beginStr = beginStr + begin;
				}
				if(beginIndex == current.length()-1)
				{
					reversed+= current+" ";
					continue;
				}
				
				int endIndex = currentSize-1;
				char end = current.charAt(currentSize-1);
				String endStr = end+"";
				while(end < 'a' || end > 'z' && endIndex-1>=0)
				{
					endIndex--;
					end = current.charAt(endIndex);
					endStr = end + endStr;
				}
				if(endIndex == 0)
				{
					reversed+= current+" ";
					continue;
				}
				
				current = current.substring(beginIndex+1, endIndex);
				if(current.length() < 1)
				{
					reversed+= beginStr+endStr+" ";
					continue;
				}
				
				//thank -> tanhk || hello -> hlleo
				//01234 -> 02314 || 01234 -> 02314 
				char pos1 = current.charAt(0);
				String assemble = ""+beginStr;
				for(int t = 0; t < current.length()-1; t++)
					assemble+=current.charAt(t+1);
				assemble = assemble+ pos1+endStr;
				current = assemble;
			}
			
			reversed+= current+" ";
		}
		
		return reversed;
	}

	private void radioButtonHandler(JLabel message)
	{
		if(mode.equals("cn"))
			message.setText("中文模式:在上方输入的句子将会被逐字颠倒！");
		
		else if(mode.equals("ens"))
			message.setText("Reverse the order of words entered!");
		
		else if(mode.equals("enw"))
			message.setText("Twists the characters of each word entered!");
		
		else
			message.setText("There is something wrong with your code!");
	}
}
