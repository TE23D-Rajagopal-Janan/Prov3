public class BrandSoldat extends Personal {

    private int fysikBetyg;
    private int antalUtryckningar;

    public BrandSoldat(String namn, int månadslön, int fysikBetyg){
        super(namn, månadslön);
        this.fysikBetyg=fysikBetyg=5;
        this.antalUtryckningar=0;
    }

    public void registreraUtryckning(){
        System.out.println(this.namn + " har " + this.fysikBetyg +
                " och har åkt på " + this.antalUtryckningar + "st utryckningar");
    }

}
