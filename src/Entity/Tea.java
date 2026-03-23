package Entity;

public class Tea {
    private int Tid;// 表示用户编号
    private String Tname;// 表示用户名称   Tid,Tname,Tformula,Tcup,Tmoney
    private String Tformula;
    private String Tcup;
    private String Tmoney;

    public int getTid() {
        return Tid;
    }

    public void setTid(int tid) {
        this.Tid = tid;
    }

    public String getTname() {
        return Tname;
    }

    public void setTname(String tname) {
        this.Tname = tname;
    }

    public String getTformula() {
        return Tformula;
    }

    public void setTformula(String tformula) {
        this.Tformula = tformula;
    }

    public String getTcup() {
        return Tcup;
    }

    public void setTcup(String tcup) {
        this.Tcup = tcup;
    }

    public String getTmoney() {
        return Tmoney;
    }

    public void setTmoney(String tmoney) {
        this.Tmoney = tmoney;
    }
}