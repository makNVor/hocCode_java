package hocngay28_4;

import java.util.ArrayList;

public class CuaHang {
    private Arraylist<Listener> Listeners = new Arraylist<>();

    public void addListener(Listener 1){
        Listeners.add(1);
    }

    public void removeListener(Listener 1){
        Listeners.remove(1);
    }

    public void notifyAllVip(String string) {
       for(Listener 1 : Listeners){
        1.receive(message);
       }
    }

}
