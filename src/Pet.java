

public abstract class Pet {
    private String voice;
    private int pawsCount;
    public void sleep(){
        System.out.println("Сплю");
    }
    public void play(){
        System.out.println("Играю");
    }
    public abstract void giveVoice();
    protected Pet(String voice){
        this.voice = voice;
    }

    public int getPawsCount() {
        return pawsCount;
    }

    public String getVoice() {
        return voice;
    }

    public void setPawsCount(int pawsCount) {
        this.pawsCount = pawsCount;
    }
}