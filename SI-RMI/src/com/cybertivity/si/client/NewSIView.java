/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: NewSIView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.ActionFactory;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.PanelDialogView;
import com.cybertivity.si.util.TextLib;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public class NewSIView extends PanelDialogView {

	private ActionFactory.DefaultAction okAction = null;
	private ActionFactory.DefaultAction cancelAction = null;

	private JTextField textMiddleName = new JTextField(20);
	private JTextField textFirstName = new JTextField(20);


	public NewSIView(MainView parent, boolean modal) {
		super(parent.getJFrame(), modal);
		content.setTitle("Create New SI Personality");

		createActions();
		createWindow();

		content.pack();
		this.moveToCenter();
		content.setResizable(false);

	}


	public String getFirstName() {
		//fix caps
		return TextLib.getTitleCase(textFirstName.getText(), true);
	}


	public String getMiddleName() {
		//fix caps
		return TextLib.getTitleCase(textMiddleName.getText(), true);
	}


	protected void cleanUp() {

	}


	protected void handleModelEvent(ModelEvent event) {

	}


	private void createActions() {
		ActionFactory factory =
				new ActionFactory("/com/cybertivity/si/client/images");

		okAction = factory.createAction("ok");
		cancelAction = factory.createAction("cancel");

		okAction.toolButtonFactory(buttonPanel);
		cancelAction.toolButtonFactory(buttonPanel);

		okAction.addActionListener(actionListener);
		cancelAction.addActionListener(actionListener);
	}


	private void createWindow() {
		BoxLayout layout = new BoxLayout(panel, BoxLayout.Y_AXIS);
		panel.setLayout(layout);

		panel.add(createSubpanel(textFirstName, "First Name:"));
		panel.add(createSubpanel(textMiddleName, "Middle Name:"));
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
}
