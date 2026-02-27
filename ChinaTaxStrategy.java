//Concretes strategies

public class ChinaTaxStrategy implements TaxStrategy{
    @Override
    public double calculateTax(double value){
        return value*0.15;
    }
}
