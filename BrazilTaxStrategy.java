//Concretes strategies

public class BrazilTaxStrategy implements TaxStrategy {
    @Override
    public double calculateTax(double value){
        return value * 0.08;
    }
    
}
