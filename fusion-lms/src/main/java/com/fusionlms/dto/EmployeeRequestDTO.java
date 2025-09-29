package com.fusionlms.dto;


import java.time.LocalDate;

public class EmployeeRequestDTO {

    
    private String fullName;
    
    private String email;
    
    private String password;
    private String gender;
    private String phone;
    private String address;
    
    private LocalDate joindate;
    
    private String roleName;

    // getters and setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public LocalDate getJoindate() { return joindate; }
    public void setJoindate(LocalDate joindate) { this.joindate = joindate; }
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
}
