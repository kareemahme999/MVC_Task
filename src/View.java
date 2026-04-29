import java.util.ArrayList;

public class View {
    public void View_post(String Name, String Text, int Count , ArrayList<Comment>Comments)
    {
        System.out.println(Name +" posted :"+ Text);
        System.out.println("Nember of Comments : "+Count);
        for (Comment c : Comments) {
            System.out.println(c.Get_Name() + " commented :" + c.Get_Text());
        }

    }
}
