/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: MainView.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.si.client;
import com.cybertivity.si.client.framework.Dialogs;
import com.cybertivity.si.client.framework.FrameView;
import com.cybertivity.si.client.framework.ModelEvent;
import com.cybertivity.si.client.framework.ActionFactory;
import com.cybertivity.si.server.rmi.*;
import com.cybertivity.si.server.rmiInterfaces.UserInterface;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.rmi.RemoteException;
import java.rmi.RemoteException;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Image;
import java.awt.Toolkit;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    June 2, 2001
 */
public class MainView extends FrameView implements ActionListener, ChangeListener {

	private JScrollPane listPanel = null;
	private ChatParticipantListModel chatParticipantListModel = null;
	private Container contentPane = null;
	private UserInterface currentUser = null;

	private ActionFactory.DefaultAction quitAction = null;
	private ActionFactory.DefaultAction newSIAction = null;
	private ActionFactory.DefaultAction logoffAction = null;
	public final static String IMAGE_PATH = "/com/cybertivity/si/client/resources/images";
	private final static String SI_FRAME_ICON_NAME = "/si_tran_32x32.gif";


	/**
	 *  Constructor for the MainView object
	 */
	public MainView() {
		this.setLookAndFeel();
		contentPane = content.getContentPane();
		content.addWindowListener(new DeadlyWindowListener());

		content.setTitle("SI - Users Available");
		setFrameIcon();
		createActions();
		createMenu();
		createWindow();
		content.pack();
		moveToTopRight();
		content.setResizable(true);
		contentPane.setVisible(false);
	}

	private void setFrameIcon() {
		Image SI_FRAME_ICON = Toolkit.getDefaultToolkit().getImage(this.getClass().getResource(IMAGE_PATH + SI_FRAME_ICON_NAME));
		content.setIconImage(SI_FRAME_ICON);
	}

	public void setVisible(boolean arg) {
		content.setVisible(arg);
	}


	/**
	 *  Sets the LookAndFeel attribute of the object
	 */
	public void setLookAndFeel() {
		try {
			String lookAndFeel = "com.sun.java.swing.plaf.windows.WindowsLookAndFeel";
			UIManager.setLookAndFeel(lookAndFeel);
			SwingUtilities.updateComponentTreeUI(contentPane);
		} catch(Exception e) {
		}
	}


	public void setCurrentUser(UserInterface currentUserArg) {
		currentUser = currentUserArg;
		reloadSIList();
	}


	public UserInterface getCurrentUser() {
		return this.currentUser;
	}


	public void actionPerformed(ActionEvent event) {

	}


	public void stateChanged(ChangeEvent event) {
	}


	public void pack() {
		content.pack();
		contentPane.setVisible(true);//container
		//content.setVisible(true);       //jframe
	}


	/*
	 *  Reloads the list of SI bjects that htis currentUser has access to.
	 *  The Jlist is refreshed.
	 */
	public void reloadSIList() {
		try {
			chatParticipantListModel = new ChatParticipantListModel(currentUser);
			createWindow();
			content.pack();
			moveToTopRight();
		} catch(RemoteException e) {
			//do nothing; the list will simply be blank;
			System.err.println("MainView: RemoteException: " + e.getMessage());
		}
	}


	protected JFrame getJFrame() {
		return content;
	}


	protected void cleanUp() {
	}


	protected void handleModelEvent(ModelEvent event) {
	}


	private void createMenu() {
		JMenuBar menuBar = new JMenuBar();
		JMenu menuFile = new JMenu("SI");

		newSIAction.menuItemFactory(menuFile);
		logoffAction.menuItemFactory(menuFile);
		quitAction.menuItemFactory(menuFile);

		menuBar.add(menuFile);

		content.setJMenuBar(menuBar);

	}


	private void createActions() {
		MainActionFactory factory =
				new MainActionFactory("/com/cybertivity/si/images");
		quitAction = factory.createAction("quit");
		newSIAction = factory.createAction("newSI");
		logoffAction = factory.createAction("logoff");

		quitAction.addActionListener(actionListener);
		newSIAction.addActionListener(actionListener);
		logoffAction.addActionListener(actionListener);
	}


	private void createWindow() {
		contentPane.removeAll();
		BorderLayout layout = new BorderLayout();
		contentPane.setLayout(layout);
		listPanel = buildList();
		contentPane.add(listPanel);
	}


	private JScrollPane buildList() {
		JList list = null;
		if(currentUser != null) {
			final JList innerList = new JList(chatParticipantListModel);

			innerList.addMouseListener(
				new MouseAdapter() {
					public void mouseClicked(MouseEvent e) {
						if(e.getClickCount() == 2) {
							int index = innerList.locationToIndex(e.getPoint());
							try {
								ChatParticipantListModel model = (ChatParticipantListModel) innerList.getModel();
								fireEvent("NewChatWindow", model.getByIndex(index));
								//unselect all for aesthetic reasons
								innerList.clearSelection();
							} catch(RemoteException ex) {
								Dialogs.showError("Error", "An error occurred while trying to open a new chat window.");
								System.err.println("Mainview: RemoteException encountered: " + ex.getMessage());
							}
						}
					}
				});
			list = innerList;
		} else {
			list = new JList();
		}
		JScrollPane scroll = new JScrollPane(list);
		return scroll;
	}


	/*
	 *  MainView has one instance of this. It listens out for window
	 *  closing events and notifies the controller.
	 */
	private class DeadlyWindowListener extends WindowAdapter {
		public void windowClosing(WindowEvent evt) {
			fireEvent("quit");
		}
	}
}
