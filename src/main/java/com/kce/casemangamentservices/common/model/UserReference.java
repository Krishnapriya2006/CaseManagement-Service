package com.kce.casemangamentservices.common.model;
import com.kce.casemangamentservices.common.enums.Role;
public class UserReference {
     private String email;
    private String name;
    private Role role;

    public UserReference() {}

    public UserReference(String email, String name, Role role) {
        this.email = email;
        this.name = name;
        this.role = role;
    }

    public String getEmail() { return email; }
    public String getName() { return name; }
    public Role getRole() { return role; }

    public void setEmail(String email) { this.email = email; }
    public void setName(String name) { this.name = name; }
    public void setRole(Role role) { this.role = role; }
}
