interface GPS{
    void navigate();
}
interface MusicPlayer{
    void PlayMusic();
}
class Car implements GPS,MusicPlayer{

    // Implementing GPS method
    public void navigate(){
        System.out.println("GPS Navigation Started");
    }

    // Implementing MusicPlayer method
    public void PlayMusic(){
        System.out.println("Music Started");
    }
}
public class Object{
    public static void main(String[] args) {
        Car c = new Car();
        c.navigate();
        c.PlayMusic();
    }
}