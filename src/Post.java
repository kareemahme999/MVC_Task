import java.util.ArrayList;

public class Post {
    String Name ;
    String Text;
    ArrayList<Comment> Comments;
    public Post(String Name,String Text ){
        this.Name=Name;
        this.Text=Text;
        this.Comments=new ArrayList<>();
    }
    public String Get_Name(){
        return Name;
    }
    public String Get_Text(){
        return Text;
    }
    public ArrayList<Comment> Get_Comment(){
        return Comments;
    }
    public int get_Size(){
        return Comments.size();
    }
    public void addComment(Comment comment) {
        this.Comments.add(comment);
    }
}
