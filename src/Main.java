import entities.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User firstUser = new User(1, "Михаил Терентьев", "materentev", "qwerty", "rab it centre", 21);
        User secondUser = new User(1, "Михаил Терентьев", "materentev", "qwerty", "rab it centre", 21);
        User thirdUser = new User(2, "Алексей Киреев", "alexeykireev", "qwerty", "itpark, pivo, sex v popu, boss, Тайланд", 31);
        System.out.println("First toString: " + firstUser);
        System.out.println("Second toString: " + secondUser);
        System.out.println("Third toString: " + thirdUser);

        System.out.println("First equals second: " + firstUser.equals(secondUser));
        System.out.println("First equals third: " + firstUser.equals(thirdUser));

        User user2 = new User(1, "dsada", "dsadas", "dsaddas", "dsadas", 48);
        user2.setId(100);

        System.out.println(user2.getId());

        /*User user = new User("Мария Булакина", 48);

        System.out.println(user.hashCode());
        System.out.println(user2.hashCode());*/
//        452B3A41
    }
}