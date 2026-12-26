package io.github.alantcote.preferenceseditor;

import java.util.prefs.BackingStoreException;
import java.util.prefs.NodeChangeEvent;
import java.util.prefs.NodeChangeListener;
import java.util.prefs.Preferences;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;

public class PreferencesTreeItem extends TreeItem<Preferences> implements NodeChangeListener {
	protected ObservableList<TreeItem<Preferences>> children = super.getChildren();

	public PreferencesTreeItem(Preferences prefs) {
		super(prefs);

		if (prefs != null) {
			prefs.addNodeChangeListener(this);
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void childAdded(NodeChangeEvent evt) {
		Preferences addedPref = evt.getChild();

		try {
			children.add(createNode(addedPref));
		} catch (BackingStoreException e) {
			// ignore
		}
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void childRemoved(NodeChangeEvent evt) {
		Preferences removedPref = evt.getChild();
		PreferencesTreeItem removedItem = null;

		for (TreeItem<Preferences> childItem : children) {
			if (childItem instanceof PreferencesTreeItem) {
				if (removedPref.equals(childItem.getValue())) {
					removedItem = (PreferencesTreeItem) childItem;
				}
			}
		}

		if (removedItem != null) {
			children.remove(removedItem);
		}
	}

	@Override
	public ObservableList<TreeItem<Preferences>> getChildren() {
//		System.out.println("PreferencesTreeItem.getChildren(): pref = " + getValue());

		if (children.isEmpty()) {
			children.addAll(buildChildren(this));
		}

//		System.out.println("PreferencesTreeItem.getChildren(): children = " + children);

		return children;
	}

	@Override
	public boolean isLeaf() {
		boolean myLeaf = (0 == getChildren().size());

//		System.out.println("PreferencesTreeItem.isLeaf(): myLeaf = " + myLeaf);

		return myLeaf;
	}

	protected ObservableList<TreeItem<Preferences>> buildChildren(TreeItem<Preferences> treeItem) {
		ObservableList<TreeItem<Preferences>> children = FXCollections.observableArrayList();
		Preferences pref = treeItem.getValue();
		String[] childrenNames;

//		System.out.println("PreferencesTreeItem.buildChildren(): pref = " + pref);

		if (pref == null) {
			// special case: null represents the overall root
			// the root has 2 children, the system root and the user root
			// if the user doesn't have admin privileges, systemRoot is trouble.
			Preferences systemRoot = Preferences.systemRoot();
			Preferences userRoot = Preferences.userRoot();

			try {
				children.add(createNode(systemRoot));
			} catch (BackingStoreException e) {
				System.err.println("PreferencesTreeItem.buildChildren(): caught . . .");
				e.printStackTrace();
				System.err.println("PreferencesTreeItem.buildChildren(): " + e.getLocalizedMessage());
			}
			
			try {
				children.add(createNode(userRoot));
			} catch (BackingStoreException e) {
				// ignore
			}
		} else {
			try {
				childrenNames = pref.childrenNames();

				if (childrenNames.length > 0) {
					for (String childName : childrenNames) {
						Preferences childPref = pref.node(childName);

						children.add(createNode(childPref));
					}
				}
			} catch (BackingStoreException e) {
				System.err.println("PreferencesTreeItem.buildChildren(): caught . . .");
				e.printStackTrace();
				System.err.println("PreferencesTreeItem.buildChildren(): " + e.getLocalizedMessage());
				
				if (pref.isUserNode()) {
					System.err.println("PreferencesTreeItem.buildChildren(): Anomalies may ensue.");
				} else {
					System.err.println("Access to the \"System\" preferences requires elevated privileges,");
					System.err.println("so you may want to run this program as an admin or root.");
				}
			}
		}

//		System.out.println("PreferencesTreeItem.buildChildren(): children = " + children);

		return children;
	}

	protected TreeItem<Preferences> createNode(Preferences childPref) throws BackingStoreException {
		PreferencesTreeItem item = new PreferencesTreeItem(childPref);
		
		// if childPref is a system node, probe to make sure we have access
		if (!childPref.isUserNode()) {
			childPref.childrenNames();
		}
		
		return item;
	}
}
