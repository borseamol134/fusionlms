package com.fusionlms.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

  
    private String fullName;

    //@Email(message = "Invalid email format")
    @Column(unique = true, nullable = false)
    private String email;

    //@NotBlank(message = "Password is required")
    private String password;

    private String gender;
    private String phone;
    private String address;

    //@NotNull(message = "Joining date is required")
    private LocalDate joindate;

    private boolean active = true;
    

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id")
    private Role role;

    public Employee() {}

    public Employee(String fullName, String email, String password, String gender, String phone, String address, LocalDate joindate, Role role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.joindate = joindate;
        this.role = role;
    }

    // getters and setters
    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }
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
    public LocalDate getJoinDate() { return joindate; }
    public void setJoinDate(LocalDate joindate) { this.joindate = joindate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", fullName='" + fullName + " " +
                ", email='" + email + " " +
                ", role=" + (role != null ? role.getName() : null) +
                '}';
    }
}
