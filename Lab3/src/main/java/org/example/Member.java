package org.example;

public class Member {
    private int member_id;
    private String name;
    private String age;


    public Member() {}


    public Member(String name, String age) {
        this.name = name;
        this.age = age;
    }


    public int getMemberId() {
        return member_id;
    }

    public void setMemberId(int memberId) {
        this.member_id = member_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }


    @Override
    public String toString() {
        return "Member{" +
                "memberId=" + member_id +
                ", name='" + name + '\'' +
                ", age='" + age + '\'' +
                '}';
    }
}
