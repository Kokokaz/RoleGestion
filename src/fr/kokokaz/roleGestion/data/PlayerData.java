package fr.kokokaz.roleGestion.data;

import java.util.ArrayList;

public class PlayerData {
	private ArrayList<String> rolesName;
	
	public void setRoles(ArrayList<String> rolesName) {
		this.rolesName = rolesName;
	}
	
	public void addRole(String roleName) {
		if(!rolesName.contains(roleName))
			rolesName.add(roleName);
	}
	
	public void removeRole(String roleName) {
		if(rolesName.contains(roleName))
			rolesName.remove(rolesName.indexOf(roleName));
	}
	
	public ArrayList<String> getRoles() {
		return rolesName;
	}
	
	public int getNbOfRoles() {
		return rolesName.size();
	}
	
	public PlayerData(ArrayList<String> rolesName) {
		this.rolesName = rolesName;
	}
}
