public class Cat extends Pet{
    protected Cat() {
        super("Мяу-Мяу");
        super.setPawsCount(4);
    }

    @Override
    public void giveVoice(){
        System.out.println(getVoice());
    };
    public void catchMouse(){
        System.out.println("Поймала мышку!");
    }
}