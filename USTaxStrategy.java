//Concretes strategies

public class USTaxStrategy implements TaxStrategy {
    @Override
    public double calculateTax(double value){
        return value * 0.10;
    }
    
}
