public abstract class Beverage {



    // Сам шаблонный метод
    public final void prepare(){
        boilWater();
        pourInCup();
        brew();
        addExtras();
    }

    private void boilWater(){
        System.out.println("Кипятим воду");
    }

    private void pourInCup(){
        System.out.println("Наливаем в чашку");
    }

    protected abstract void brew();

    protected abstract void addExtras();
}
