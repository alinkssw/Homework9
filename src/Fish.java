public class Fish extends Pet{
    protected Fish() {
        super("Блуп-Блуп");
        super.setPawsCount(0);
    }

    @Override
    public void giveVoice(){
        System.out.println(getVoice());
    };
}