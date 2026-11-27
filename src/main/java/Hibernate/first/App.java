package Hibernate.first;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
 
@Entity
 class App{
	@Id
public int uid;

public int getUid() {
	return uid;
}

public void setUid(int uid) {
	this.uid = uid;
}

public String getName() { 
	return name;
	
}

public void setName(String name) {
	this.name = name;
}

public String getProjects() {
	return projects;
}

public void setProjects(String projects) {
	this.projects = projects;
}
public String name;
public String projects;

@Override
public String toString() {
	return "App [uid=" + uid + ", name=" + name + ", projects=" + projects + "]";
}
}
 