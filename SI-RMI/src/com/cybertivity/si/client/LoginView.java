/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: LoginView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.ActionFactory;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.PanelDialogView;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Insets;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

class LoginView extends PanelDialogView {

	private ActionFactory.DefaultAction okAction = null;
	private ActionFactory.DefaultAction cancelAction = null;
	private ActionFactory.DefaultAction createNewAction = null;

	private String okActionString = "ok";

	private JTextField textUserName = new JTextField(15);
	private JTextField textPassword = new JPasswordField(15);

	private JButton okButton = null;
	private JButton cancelButton = null;
	private JButton createNewButton = null;

	private boolean isEnabled = true;

	private static LoginView instance = null;


	/**
	 *  Constructor for the LoginView object
	 *
	 * @param  parent  Parent of this view
	 * @param  modal   Should it be modal?
	 */
	private LoginView(MainView parent, boolean modal) {
		super(parent.getJFrame(), modal);
		content.setTitle("SI User Login");

		createActions();
		createWindow();

		content.pack();
		this.moveToCenter();
		content.setResizable(false);
		content.getRootPane().setDefaultButton(okButton);
		textUserName.requestFocus();
		//make the enter key act like they clicked ok
		textPassword.addKeyListener(new KeyPressListener());
		textUserName.addKeyListener(new KeyPressListener());
	}


	public void setEnabled(boolean arg) {
		isEnabled = arg;
		textUserName.setEnabled(arg);
		textPassword.setEnabled(arg);
		okButton.setEnabled(arg);
		cancelButton.setEnabled(arg);
		createNewButton.setEnabled(arg);
	}


	public void setPassword(String newPassword) {
		textPassword.setText(newPassword);
	}


	public void setUserName(String arg) {
		textUserName.setText(arg);
	}


	/*
	 *  Overrides parent so that the password field is always emptied out before we
	 *  make it visible.
	 */
	public void setVisible(boolean arg) {
		super.setVisible(arg);
		setPassword("");
	}


	public String getUserName() {
		return textUserName.getText();
	}


	public String getPassword() {
		return textPassword.getText();
	}


	public boolean isEnabled() {
		return isEnabled;
	}


	public void requestFocusOnUserName() {
		textUserName.requestFocus();
	}


	public void requestFocusOnPassword() {
		textPassword.requestFocus();
	}


	protected void cleanUp() {
	}


	protected void handleModelEvent(ModelEvent event) {
	}


	private void createActions() {
		ActionFactory factory =
				new ActionFactory("/com/cybertivity/si/client/images");

		okAction = factory.createAction(okActionString);
		cancelAction = factory.createAction("cancel");
		createNewAction = factory.createAction("createNew");

		okButton = okAction.toolButtonFactory(buttonPanel);
		cancelButton = cancelAction.toolButtonFactory(buttonPanel);
		createNewButton = createNewAction.toolButtonFactory(buttonPanel);

		okAction.addActionListener(actionListener);
		cancelAction.addActionListener(actionListener);
		createNewAction.addActionListener(actionListener);
	}


	private void createWindow() {
		BorderLayout layout = new BorderLayout();
		panel.setLayout(layout);

		panel.add(createSubpanel(textUserName, "User Name:"), BorderLayout.NORTH);
		panel.add(createSubpanel(textPassword, "Password:"), BorderLayout.CENTER);
	}


	private JPanel createSubpanel(JTextField textbox, String labelText) {
		JPanel subpanel = new JPanel();
		BorderLayout layout = new BorderLayout();
		subpanel.setLayout(layout);
		JLabel label = new JLabel(labelText);
		subpanel.add(label, BorderLayout.WEST);
		subpanel.add(textbox, BorderLayout.EAST);
		return subpanel;
	}


	/**
	 *  Singleton
	 *
	 * @param  parent  Description of Parameter
	 * @param  modal   Description of Parameter
	 * @return         The Instance value
	 */
	public static LoginView getInstance(MainView parent, boolean modal) {
		if(instance == null) {
			instance = new LoginView(parent, modal);
		}
		return instance;
	}


	class KeyPressListener extends KeyAdapter implements KeyListener {
		public void keyPressed(KeyEvent event) {
			int keyCode = event.getKeyCode();

			if((event.getModifiers() & InputEvent.SHIFT_MASK) == 0) {
				if(keyCode == KeyEvent.VK_ENTER) {
					fireEvent(okActionString, "");
					event.consume();
				}
			}
		}
	}
}
