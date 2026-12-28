package day14;

interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class car implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS navigation started");
    }
    public void playMusic(){
        System.out.println("Music started");

    }
}
public class Main4 {
    public static void main(String[] args) {
        car c = new car();
        c.navigate();
        c.playMusic();
    }
    
}
