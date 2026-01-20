public class LarmOperator extends Personal{

    private String språkKunskap;
    private int mottagnaLarm;

    public LarmOperator(String namn, int månadslön, String svenska){
        super(namn, månadslön);
        this.språkKunskap=svenska;
        this.mottagnaLarm=0;
    }

    public void registreraLarm(){
        this.mottagnaLarm++;
    }

    public void arbeta(){
        System.out.println(this.namn + " talar " + this.språkKunskap + " och har tagit emot "
        + this.mottagnaLarm + " larm");
    }

}
