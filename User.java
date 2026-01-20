package Miniproject;

abstract class User {
    protected int id;
    protected int age;
    protected String name;

    public User(int id, int age, String name) {
        this.id = id;
        this.age = age;
        this.name = name;
    }
}
