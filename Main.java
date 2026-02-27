
//Client
public class Main {
    public static void main(String[] args) {
        TaxContext context = new TaxContext();
        TaxManager manager = new TaxManager();

        double value = 10000000.0;

        
        context.setStrategy(new USTaxStrategy());
        manager.executeCommand(new ExportCommand(context, value));

        
        context.setStrategy(new EUTaxStrategy());
        manager.executeCommand(new ExportCommand(context, value));

        
        context.setStrategy(new BrazilTaxStrategy());
        manager.executeCommand(new ExportCommand(context, value));

       
        context.setStrategy(new ChinaTaxStrategy());
        manager.executeCommand(new ExportCommand(context, value));

       
        System.out.println("Deshacer ultimo cálculo ");
        manager.undoLastCommand();
    }
}
