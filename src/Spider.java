public class Spider extends Pet{
    protected Spider() {
        super(" ");
        super.setPawsCount(8);
    }

    @Override
    public void giveVoice(){
        System.out.println(getVoice());
    };

}