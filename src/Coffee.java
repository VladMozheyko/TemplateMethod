public class Coffee extends Beverage{
    @Override
    protected void brew() {
        System.out.println("Завариваем кофе");
    }

    @Override
    protected void addExtras() {
        System.out.println("Добавить молоко");
    }
}
