public class Tea extends Beverage{
    @Override
    protected void brew() {
        System.out.println("Завариваем чай");
    }

    @Override
    protected void addExtras() {
        System.out.println("Добавить лимон");
    }
}
