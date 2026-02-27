//invoker
import java.util.Stack;

public class TaxManager {
    private Stack<TaxCommand> history=new Stack<>();

    public void executeCommand(TaxCommand command){
        command.execute();
        history.push(command);
    }

    public void undoLastCommand(){
        if(!history.isEmpty()){
            history.pop().undo();

        } else{
            System.out.println("No hay comandos para deshacer");
        }
    }
}