import java.util.Stack;
public class q17 {
    public static void main(String[]args){
        
        Stack<String> stack = new Stack<String>();

        //System.out.println(stack.empty()); //ผลออกมา เป็น True or False

        stack.push("Minecraft");
        stack.push("Game");
        stack.push("VideoGame");
        stack.push("Arif");

        String myGame = stack.pop();
        System.out.println(stack.peek()); // เห็นตัวหลังสุด
        System.out.println(stack.search("Videogame"));
        //System.out.println(myGame);

    }
}
