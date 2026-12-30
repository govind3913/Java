package designpatterns;

abstract class Plan{
    protected double rate;
    abstract Double getRate();

    public void calculateBill(int units){
        System.out.println(units*rate);
    }
}
class DemesticPlan extends Plan{

    public Double getRate(){
        rate = 3.5;
        return  rate;
    }
}

class CommercialPlan extends Plan{

    public Double getRate(){
        rate = 7.5;
        return rate;
    }
}

class InstitutionalPlan extends Plan{

    public Double getRate(){
        rate = 5.5;
        return rate;
    }
}

class PlanFactory {

    public Plan getPlan(String planType) {
        if (planType.equalsIgnoreCase("DOMESTICPLAN")) {
            return new DemesticPlan();
        } else if (planType.equalsIgnoreCase("COMMERCIALPLAN")) {
            return new CommercialPlan();
        } else if (planType.equalsIgnoreCase("INSTITUTIONALPLAN")) {
            return new InstitutionalPlan();
        }
        return null;
    }
}

public class GenerateBill {
    public static void main() {
        PlanFactory planFactory = new PlanFactory();
        Plan p = planFactory.getPlan("DOMESTICPLAN");
        p.getRate();
        p.calculateBill(10);
    }
}

