/*
 * Title:     Similated Intelligence
 * Copyright: Copyright (c) 2001 Cybertivity
 * Company:   <A HREF="http://www.cybertivity.com">Cybertivity</A>
 * @author    <A HREF="mailto:chris.arrowood@cybertivity.com">Chris Arrowood</A>
 * @version   $Id: VectorTableModel.java,v 1.1 2003/04/18 12:28:00 chris Exp $
 */
package com.cybertivity.powerjournal.framework;
import java.util.Vector;
import javax.swing.event.TableModelListener;


import javax.swing.table.AbstractTableModel;

/**
 *  Description of the Class
 *
 * @author     arrowood
 * @created    July 17, 2001
 */
public class VectorTableModel extends AbstractTableModel {
	protected Vector names = null;
	protected Vector widths = null;
	protected Vector rows = null;


	/**
	 *  Constructor for the VectorTableModel object
	 */
	public VectorTableModel() {
		names = new Vector();
		widths = new Vector();
		rows = new Vector();
	}


	/**
	 *  Sets the ValueAt attribute of the VectorTableModel object
	 *
	 * @param  aValue       The new value
	 * @param  rowIndex     The row index value
	 * @param  columnIndex  The column index value
	 */
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
	}


	/**
	 *  Gets the ColumnClass attribute of the VectorTableModel object
	 *
	 * @param  columnIndex  The column index value
	 * @return              The Column Class value
	 */
	public Class getColumnClass(int columnIndex) {
		return String.class;
	}


	/**
	 *  Gets the ColumnCount attribute of the VectorTableModel object
	 *
	 * @return    The total number of columns
	 */
	public int getColumnCount() {
		return names.size();
	}


	/**
	 *  Gets the ColumnName attribute of the VectorTableModel object
	 *
	 * @param  columnIndex  The column index value
	 * @return              The Column Name
	 */
	public String getColumnName(int columnIndex) {
		return (String) names.get(columnIndex);
	}


	/**
	 *  Gets the ColumnWidth attribute of the VectorTableModel object
	 *
	 * @param  columnIndex  The column index value
	 * @return              The Column width value
	 */
	public int getColumnWidth(int columnIndex) {
		return ((Integer) widths.get(columnIndex)).intValue();
	}


	/**
	 *  Gets the TitleWidth attribute of the VectorTableModel object
	 *
	 * @param  columnIndex  The column index value
	 * @return              The Title Width value
	 */
	public int getTitleWidth(int columnIndex) {
		return ((String) names.get(columnIndex)).length();
	}


	/**
	 *  Gets the RowCount attribute of the VectorTableModel object
	 *
	 * @return    The RowCount value
	 */
	public int getRowCount() {
		return rows.size();
	}


	/**
	 *  Gets the ValueAt attribute of the VectorTableModel object
	 *
	 * @param  rowIndex     The row index value
	 * @param  columnIndex  The column index value
	 * @return              The value at the specified row and column
	 */
	public Object getValueAt(int rowIndex, int columnIndex) {
		return ((Vector) rows.get(rowIndex)).get(columnIndex);
	}


	/**
	 *  Gets the CellEditable attribute of the VectorTableModel object
	 *
	 * @param  rowIndex     The row index value
	 * @param  columnIndex  The column index value
	 * @return              The CellEditable value
	 */
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return false;
	}


	/**
	 *  Adds a feature to the Name attribute of the VectorTableModel object
	 *
	 * @param  name   The feature to be added to the Name attribute
	 * @param  width  The feature to be added to the Name attribute
	 */
	public void addName(String name, int width) {
		names.add(name);
		widths.add(new Integer(width));
	}


	/**
	 *  Adds a feature to the Row attribute of the VectorTableModel object
	 *
	 * @return    Description of the Returned Value
	 */
	public Vector addRow() {
		Vector row = new Vector();
		rows.add(row);

		return row;
	}


	/**
	 *  Description of the Method
	 */
	public void clear() {
		names.clear();
		widths.clear();
		rows.clear();
		fireTableDataChanged();
	}
}
