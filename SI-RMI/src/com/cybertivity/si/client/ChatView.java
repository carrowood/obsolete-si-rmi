/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: ChatView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.PanelDialogView;
import com.cybertivity.si.server.rmiInterfaces.ChatParticipantInterface;
import com.cybertivity.si.server.rmiInterfaces.DialogInterface;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Keymap;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

/**
 *  The Gui for a chat window
 *
 * @author     carrowood
 * @created    June 14, 2001
 */
//JTextPane code learned at http://manning.spindoczine.com/sbe/files/uts2/Chapter11html/Chapter11.htm
public class ChatView extends PanelDialogView {

	private JTextArea textInputArea = null;
	private JTextPane textHistoryArea = null;
	private StyledDocument doc = null;
	private ChatParticipantInterface myChatParticipant = null;
	private MainView mainView = null;
	private static SimpleAttributeSet LOCAL_USER_ATTRIBUTE_SET = new SimpleAttributeSet();
	private static SimpleAttributeSet REMOTE_USER_ATTRIBUTE_SET = new SimpleAttributeSet();
	private static SimpleAttributeSet LOCAL_USER_DATE_ATTRIBUTE_SET = new SimpleAttributeSet();
	private static SimpleAttributeSet REMOTE_USER_DATE_ATTRIBUTE_SET = new SimpleAttributeSet();
	private static SimpleAttributeSet STATEMENT_ATTRIBUTE_SET = new SimpleAttributeSet();
	private static HashMap chatViews = new HashMap();
	private final static SimpleDateFormat dateFormat = new SimpleDateFormat("(h:mm:ss a)");
	private final static String fontName = "Times New Roman";



	/**
	 *  Constructor for the ChatView object
	 *
	 * @param  parent  Description of Parameter
	 * @param  modal   Description of Parameter
	 */
	private ChatView(MainView parent, boolean modal) {
		super(parent.getJFrame(), modal);
		mainView = parent;
		content.setTitle("SI Chat Mode");

		createActions();
		createWindow();

		content.pack();
		content.setSize(300, 400);
		this.moveToCenter();
		content.setResizable(true);
	}


	public void setTitle(String title) {
		content.setTitle("Chat: " + title);
	}


	public String getEnteredText() {
		return textInputArea.getText().trim();
	}


	public ChatParticipantInterface getChatParticipant() {
		return this.myChatParticipant;
	}


	public void clearTextEntry() {
		textInputArea.setText(null);
	}


	public void closeDialog() {
		chatViews.remove(myChatParticipant);
		super.closeDialog();
	}


	protected void cleanUp() {
	}



	protected void handleModelEvent(ModelEvent event) {
		String action = event.getField();
		if(action.equals("statementAdded")) {
			DialogInterface statement = (DialogInterface) event.getValue();
			parseStatement(statement);
		} else if(action.equals("Disconnected")) {
			fireEvent("Disconnected", null);
		}
	}


	private void parseStatement(DialogInterface d) {
		try {
			SimpleAttributeSet attribSet = null;
			SimpleAttributeSet dateAttribSet = null;
			if(d.getSpeakerId().intValue() == mainView.getCurrentUser().getId().intValue()) {
				attribSet = LOCAL_USER_ATTRIBUTE_SET;
				dateAttribSet = LOCAL_USER_DATE_ATTRIBUTE_SET;
			} else {
				attribSet = REMOTE_USER_ATTRIBUTE_SET;
				dateAttribSet = REMOTE_USER_DATE_ATTRIBUTE_SET;
			}
			Date timeSpoken = new Date(d.getTimeSpoken());
			appendDialog(d.getSpeakersName(), attribSet);
			appendDialog(" " + dateFormat.format(timeSpoken), dateAttribSet);
			appendDialog(": " + d.getContents() + "\n", STATEMENT_ATTRIBUTE_SET);
		} catch(RemoteException ex) {
			fireEvent("Disconnected", null);
		}
	}


	private void appendDialog(String text, AttributeSet set) {
		//http://manning.spindoczine.com/sbe/files/uts2/Chapter11html/Chapter11.htm
		try {
			doc.insertString(doc.getLength(), text, set);
		} catch(BadLocationException ex) {
			System.err.println("ChatView: BadLocationException: " + ex.getMessage());
		}
	}


	private void createActions() {

	}


	private void createWindow() {
		BorderLayout layout = new BorderLayout();
		panel.setLayout(layout);

		JSplitPane imagePanel = new JSplitPane(SwingConstants.HORIZONTAL, createDialogPanel(), createTextEntryPanel());
		imagePanel.setDividerLocation(200);//just a guess

		panel.add(imagePanel, BorderLayout.CENTER);
	}


	private JPanel createDialogPanel() {
		JPanel panel = new JPanel();
//		Border etched = BorderFactory.createEtchedBorder();
//		panel.setBorder(BorderFactory.createTitledBorder(etched, "Dialog"));

		doc = new DefaultStyledDocument();
		textHistoryArea = new JTextPane(doc);
		textHistoryArea.setEditable(false);
		JScrollPane textScroller = new JScrollPane(textHistoryArea);
		panel.setLayout(new BorderLayout());
		panel.add(textScroller, BorderLayout.CENTER);

		return panel;
	}


	private JPanel createTextEntryPanel() {
		JPanel textEntryPanel = new JPanel();
//		Border etched = BorderFactory.createEtchedBorder();
//		textEntryPanel.setBorder(BorderFactory.createTitledBorder(etched, "Text Entry"));

		textInputArea = new JTextArea("");
		textInputArea.setEditable(true);
		JScrollPane textScroller = new JScrollPane(textInputArea);
		textEntryPanel.setLayout(new BorderLayout());
		textEntryPanel.add(textScroller, BorderLayout.CENTER);
		textInputArea.setWrapStyleWord(true);
		textInputArea.addKeyListener(new KeyPressListener());

		return textEntryPanel;
	}


	/**
	 *  Makes sure that only one is created for each SI personality
	 *
	 * @param  parent  Description of Parameter
	 * @param  modal   Description of Parameter
	 * @param  cp      Description of Parameter
	 * @return         The ChatView value
	 */
	public static ChatView getChatView(MainView parent, boolean modal, ChatParticipantInterface cp) {
		if(chatViews.get(cp) != null) {
			return (ChatView) chatViews.get(cp);
		} else {
			ChatView newChatView = new ChatView(parent, modal);
			newChatView.myChatParticipant = cp;
			chatViews.put(cp, newChatView);
			try {
				newChatView.setTitle(cp.getMixedCaseName());
			} catch(Exception ex) {
				newChatView.setTitle("");
			}
			return newChatView;
		}
	}


	class KeyPressListener extends KeyAdapter implements KeyListener {
		public void keyPressed(KeyEvent event) {
			int keyCode = event.getKeyCode();

			if((event.getModifiers() & InputEvent.SHIFT_MASK) == 0) {
				if(keyCode == KeyEvent.VK_ENTER) {
					if (getEnteredText().trim().length()>0) {
						fireEvent("textEntered");
					}
					event.consume();
				}
			}
			if ((event.getModifiers() == (InputEvent.SHIFT_MASK + InputEvent.CTRL_MASK + InputEvent.ALT_MASK ))) {
				if(keyCode == KeyEvent.VK_ENTER) {
					fireEvent("easterEgg");
					event.consume();
				}
			}

		}


		public void keyReleased(KeyEvent event) {
		}


		public void keyTyped(KeyEvent event) {

		}
	}

	static {
		//code learned at http://manning.spindoczine.com/sbe/files/uts2/Chapter11html/Chapter11.htm

		//LOCAL_USER_ATTRIBUTE_SET
		StyleConstants.setForeground(LOCAL_USER_ATTRIBUTE_SET, Color.red);
		StyleConstants.setItalic(LOCAL_USER_ATTRIBUTE_SET, false);
		StyleConstants.setBold(LOCAL_USER_ATTRIBUTE_SET, true);
		StyleConstants.setFontFamily(LOCAL_USER_ATTRIBUTE_SET, fontName);
		StyleConstants.setFontSize(LOCAL_USER_ATTRIBUTE_SET, 15);

		//REMOTE_USER_ATTRIBUTE_SET
		StyleConstants.setForeground(REMOTE_USER_ATTRIBUTE_SET, Color.blue);
		StyleConstants.setItalic(REMOTE_USER_ATTRIBUTE_SET, false);
		StyleConstants.setBold(REMOTE_USER_ATTRIBUTE_SET, true);
		StyleConstants.setFontFamily(REMOTE_USER_ATTRIBUTE_SET, fontName);
		StyleConstants.setFontSize(REMOTE_USER_ATTRIBUTE_SET, 15);

		//STATEMENT_ATTRIBUTE_SET
		StyleConstants.setForeground(STATEMENT_ATTRIBUTE_SET, Color.black);
		StyleConstants.setItalic(STATEMENT_ATTRIBUTE_SET, false);
		StyleConstants.setBold(STATEMENT_ATTRIBUTE_SET, false);
		StyleConstants.setFontFamily(STATEMENT_ATTRIBUTE_SET, fontName);
		StyleConstants.setFontSize(STATEMENT_ATTRIBUTE_SET, 14);

		//REMOTE_USER_DATE_ATTRIBUTE_SET
		StyleConstants.setForeground(REMOTE_USER_DATE_ATTRIBUTE_SET, Color.blue);
		StyleConstants.setItalic(REMOTE_USER_DATE_ATTRIBUTE_SET, false);
		StyleConstants.setBold(REMOTE_USER_DATE_ATTRIBUTE_SET, true);
		StyleConstants.setFontFamily(REMOTE_USER_DATE_ATTRIBUTE_SET, fontName);
		StyleConstants.setFontSize(REMOTE_USER_DATE_ATTRIBUTE_SET, 11);

		//LOCAL_USER_DATE_ATTRIBUTE_SET
		StyleConstants.setForeground(LOCAL_USER_DATE_ATTRIBUTE_SET, Color.red);
		StyleConstants.setItalic(LOCAL_USER_DATE_ATTRIBUTE_SET, false);
		StyleConstants.setBold(LOCAL_USER_DATE_ATTRIBUTE_SET, true);
		StyleConstants.setFontFamily(LOCAL_USER_DATE_ATTRIBUTE_SET, fontName);
		StyleConstants.setFontSize(LOCAL_USER_DATE_ATTRIBUTE_SET, 11);
	}

}
