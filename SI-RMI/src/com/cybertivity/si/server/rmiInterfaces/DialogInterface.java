package com.cybertivity.si.server.rmiInterfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DialogInterface extends Remote {


	public Integer getId() throws RemoteException;

	public Integer getSpeakerId() throws RemoteException;

	public String getContents()  throws RemoteException;

	public Integer getConversationID()  throws RemoteException;

	public long getTimeSpoken()  throws RemoteException;

	public String getSpeakersName() throws RemoteException;
}