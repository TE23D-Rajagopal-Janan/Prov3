public class Personal {

    protected String namn;
    protected int månadslön;

    public Personal(String namn, int månadslön){
        this.namn=namn;
        this.månadslön=månadslön;
    }

    public String getNamn(){
        return this.namn;
    }
    public int getMånadslön(){
        return this.månadslön;
    }

    public void setMånadslön(int månadslön){
        this.månadslön=månadslön;
    }

    public void arbeta(){
        System.out.println(this.namn + " arbetar");
    }

}