class CarLoan extends Loan {
    
    private String car_lien;

    
    public CarLoan() {
        super();        
        this.loan_id = 0;
        this.cust_name = "";
        this.loan_type = "Car Loan";
    }


    public void setLien(String lien) {
        this.car_lien = lien;
    }

    
    public String getLien() {
        return car_lien;
    }

   
    @Override
    public String getLoanType() {
        return loan_type;
    }
}