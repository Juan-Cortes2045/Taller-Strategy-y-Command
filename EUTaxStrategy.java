//Concretes strategies

public class EUTaxStrategy implements TaxStrategy {
    @Override
    public double calculateTax(double value){
        return value*0.12;
    }
}
