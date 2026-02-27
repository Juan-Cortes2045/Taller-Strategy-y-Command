//Concrete Command
public class ExportCommand implements TaxCommand{
     private TaxContext context;
     private double value;
     private double lastTax;

     public ExportCommand(TaxContext context, double value){
        this.context = context;
        this.value = value;
        this.lastTax = 0;
    }

    @Override
    public void execute(){
        lastTax = context.execute(value);
        System.out.println("Valor: " + value);
        System.out.println("Impuesto: " + lastTax);
        System.out.println("Total: " + (value + lastTax));
    }

    @Override
    public void undo(){
        System.out.println("Se deshizo el calculo del impuesto: " + lastTax );
        lastTax = 0;
    }
}
