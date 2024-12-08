/*
1) идет инициализация статичных полей
2) инициализация статичных методов

когда написал new DemoStatic
3) при первом вызове конструктора, перед ним отработает static блок
4) вызов конструктора
5) инициализация нестатичных полей
6) инициализация нестатичных методов
 */
public class DemoStatic {
    static int chislo = 5;
    int chisloObjecta = 10;

    static {
        chislo = 37;
        System.out.println("класс " + DemoStatic.class.getName());
    }

    public void changeChislo(int newValue) {
        chislo = newValue;
    }

   /* public static void changeChisloObjecta(int newValue) {
        chisloObjecta = newValue;
    }*/
}

class DemoStaticChild extends DemoStatic {

}

