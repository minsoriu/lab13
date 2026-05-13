public class Main {
    public static void main(String[] args) {
        Apple apple = new Apple("Яблоко", 100, 4.9);
        Pear pear = new Pear("Груша", 152, 4.9);
        Banana banana = new Banana("Банан", 267, 4.9);
        Product[] p = {apple, pear, banana};
        for (Product pr : p) {
            pr.name();
            pr.price();
            pr.rating();
        }
        Teacher t = new Teacher("Светлана Ивановна", 40, "учитель", "ru_langANDliter", "1234");
        Student s = new Student("я", 18, "студент", "min", "dGF_yEs_12a");
        Employee[] emp = {t, s};
        for (int i = 0; i < emp.length; i++) {
            System.out.println(emp[i].getLogin() + " " + emp[i].getPassword());
        }
        Info info = new Info("Ольга Андреева", 17, "студент", "yabloki911po", "ol2000vbananas",
                banana.name, banana.price, banana.rating);
        info.info();
    }
}

interface Product {
    void name();
    void price();
    void rating();
}

class Apple implements Product {
    String name;
    int price;
    double rating;
    Apple(String name, int price, double rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }
    public void name() {
        System.out.println(this.name);
    }
    public void price() {
        System.out.println(this.price);
    }
    public void rating() {
        System.out.println(this.rating);
    }
}

class Pear extends Apple {
    Pear(String Name, int Price, double Rating) {
        super(Name, Price, Rating);
    }
}

class Banana extends Apple {
    Banana(String Name, int Price, double Rating) {
        super(Name, Price, Rating);
    }
}

interface User {
    void setLogin(String login);
    String getLogin();
    String getPassword();
    void setPassword(String password);
}

class Employee implements User {
    String name;
    int age;
    String job;

    private String login;
    private String password;

    Employee(String name, int age, String job, String login, String password){
        this.name = name;
        this.age = age;
        this.job = job;
        this.login = login;
        this.password = password;
    }

    public String getLogin(){ return this.login;}
    public void setLogin(String login) { this.login = login;}
    public String getPassword() {return this.password;}
    public void setPassword(String password) {this.password = password;}
}

class Teacher extends Employee {
    Teacher(String name, int age, String job, String login, String password){
        super(name, age, job, login, password);
    }
}

class Student extends Employee {
    Student(String name, int age, String job, String login, String password){
        super(name, age, job, login, password);
    }
}

class Info implements Product, User {
    String name;
    int age;
    String job;

    private String login;
    private String password;

    String nameProd;
    int price;
    double rating;
    Info(String name, int age, String job, String login, String password,
         String NameProd, int Price, double Rating) {
        this.name = name;
        this.age = age;
        this.job = job;
        this.login = login;
        this.password = password;
        this.nameProd = NameProd;
        this.price = Price;
        this.rating = Rating;
    }

    public void name() {
        System.out.println(this.name);
    }
    public void price() {
        System.out.println(this.price);
    }
    public void rating() {
        System.out.println(this.rating);
    }
    public String getLogin(){ return this.login;}
    public void setLogin(String login) { this.login = login;}
    public String getPassword() {return this.password;}
    public void setPassword(String password) {this.password = password;}

    void info(){
        System.out.println(name + " купил(-а) " + nameProd);
    }
}