package org.example;

public class Member {
    private int memberId;
    private String name;
    private String email; // optional if you use it

    // ✅ Add this constructor
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    // Existing 3-arg constructor (if you already have it)
    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }

    // Default constructor
    public Member() {}

    // Getters and setters
    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
