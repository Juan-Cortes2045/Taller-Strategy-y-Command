//Receiver
//Context
public class TaxContext {
    private TaxStrategy strategy;

    public void setStrategy(TaxStrategy strategy){
        this.strategy = strategy;
    }

    public double execute(double value){
        if (strategy == null) {
            throw new IllegalStateException("No se ha configurado una estrategia de impuesto");
        }
        return strategy.calculateTax(value);
    }
}
