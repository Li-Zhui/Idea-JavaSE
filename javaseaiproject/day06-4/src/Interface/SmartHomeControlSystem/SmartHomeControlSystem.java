package Interface.SmartHomeControlSystem;

public class SmartHomeControlSystem {
    public final static SmartHomeControlSystem shcs = new SmartHomeControlSystem();
    private SmartHomeControlSystem(){
    }

    public void control(JD jd)
    {
        jd.press();
    }

    public void showStatus(JD[] jds){
        int i = 1;
        for(JD jd: jds){
            System.out.println(i++ + "号家电:" + jd.getName() + "\t开关状态：" + jd.isStatus());
        }
    }

}
