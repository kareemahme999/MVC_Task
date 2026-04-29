public class Controller {
    private Post Post;
    private View View;
    public Controller(Post post,View view){
        this.Post=post;
        this.View=view;
    }
    public void addComment(String name, String text) {
        Comment newComment = new Comment(name, text);
        Post.addComment(newComment);
    }
    public void update(){
        View.View_post(Post.Get_Name(), Post.Get_Text(), Post.get_Size(), Post.Get_Comment());
    }

}
