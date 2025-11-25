package Models;

import Gender.Gender;

import java.util.Objects;

public class Student {
    private long id;
    private String name;
    public String lastName;
    private String email;
    private String password;
    private Gender gender;

    public Student(long id, String name, String lastName, String email, String password, Gender gender) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        setEmail(email);
        setPassword(password);
        this.gender = gender;

    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(!email.contains("@")){
            throw new RuntimeException("Пароль или неправильная почта!"+ "\n Попробуйте еще раз!" );
        }
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if(password.length() < 7){
            throw new RuntimeException("Пароль должен состоять из 7 символов!" );
        }
        this.password = password;
    }



    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "\nStudent" +
                "\nid=" + id +
                "\nname='" + name +
                "\nlastName='" + lastName +
                "\nemail='" + email +
                "\npassword='" + password +
                "\ngender=" + gender;
    }
}