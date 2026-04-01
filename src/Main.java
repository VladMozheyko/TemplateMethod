//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    /*
    Паттерн "Шаблонный метод"
    1) Создать абстрактный класс класс
    2) Определить методы, который будут общими и методы, которые будут меняться
    3) Определить шаблонный метод с цепочкой вызовов методов, сам метод сделать final, чтобы его
    нельзя было переопределить
    4) Создать конкретные реализации контракта для использования шаблона

    ДЗ
    1) Приумать своб предметную область и реализовать паттерн

     */
    public static void main(String[] args) {

        Beverage tea = new Tea();

        tea.prepare();

        Beverage coffee = new Coffee();

        coffee.prepare();
    }
}