package entities;

public class Cours {

    private  String code;
    private  String intitule;
    private int credit;


    public Cours ( String code , String intitule ,int credit){
        this.code = code;
        this.intitule = intitule;
        this.credit = credit;
    }

    public String getCode() {
        return this.code;
    }

    public String getIntitule() {
        return this.intitule;
    }

    public int getCredit() {
        return this.credit;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    @Override
    public String toString() {
        return "Cours{" +
                "code='" + code + '\'' +
                ", intitule='" + intitule + '\'' +
                ", credit=" + credit +
                '}';
    }
}
