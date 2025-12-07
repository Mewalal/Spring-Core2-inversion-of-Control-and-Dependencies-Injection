
package com.ApnaCampus.SpringCore2;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Student {
	
	private String name;
	private int age;
	private Address address;
	private List<String> addresses;
	private Set <String> addresses2;
	private Map<String, String> map;
	private Properties properties;
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", address=" + address + ", addresses=" + addresses
				+ ", addresses2=" + addresses2 + ", map=" + map + ", properties=" + properties + "]";
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public List<String> getAddresses() {
		return addresses;
	}
	public void setAddresses(List<String> addresses) {
		this.addresses = addresses;
	}
	public Set<String> getAddresses2() {
		return addresses2;
	}
	public void setAddresses2(Set<String> addresses2) {
		this.addresses2 = addresses2;
	}
	public Map<String, String> getMap() {
		return map;
	}
	public void setMap(Map<String, String> map) {
		this.map = map;
	}
	public Properties getProperties() {
		return properties;
	}
	public void setProperties(Properties properties) {
		this.properties = properties;
	}
}