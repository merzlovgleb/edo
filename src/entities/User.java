package entities;

public class User {
    private int id;

    private String fullName;
    private String username;
    private String password;

    private String position;

    private int age;

    public User(int id, String fullName, String username, String password, String position, int age) {
        this.id = id;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.position = position;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) throw new IllegalArgumentException("Айди должно быть положительным");

        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 18) throw new IllegalArgumentException("Малыш, иди подрасти, ты еще маленький");

        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false; // if (o == null || ! (o instanceof User)))
        User user = (User) o;
        return id == user.id &&
                age == user.age &&
                fullName.equals(user.fullName) &&
                username.equals(user.username) &&
                password.equals(user.password) &&
                position.equals(user.position);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", position='" + position + '\'' +
                ", age=" + age +
                '}';
    }
}
