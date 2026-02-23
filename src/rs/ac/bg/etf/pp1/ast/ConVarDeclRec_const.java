// generated with ast extension for cup
// version 0.8
// 23/1/2026 2:10:43


package src.rs.ac.bg.etf.pp1.ast;

public class ConVarDeclRec_const extends ConVarDeclRec {

    private ConVarDeclRec ConVarDeclRec;
    private ConstDeclRec ConstDeclRec;

    public ConVarDeclRec_const (ConVarDeclRec ConVarDeclRec, ConstDeclRec ConstDeclRec) {
        this.ConVarDeclRec=ConVarDeclRec;
        if(ConVarDeclRec!=null) ConVarDeclRec.setParent(this);
        this.ConstDeclRec=ConstDeclRec;
        if(ConstDeclRec!=null) ConstDeclRec.setParent(this);
    }

    public ConVarDeclRec getConVarDeclRec() {
        return ConVarDeclRec;
    }

    public void setConVarDeclRec(ConVarDeclRec ConVarDeclRec) {
        this.ConVarDeclRec=ConVarDeclRec;
    }

    public ConstDeclRec getConstDeclRec() {
        return ConstDeclRec;
    }

    public void setConstDeclRec(ConstDeclRec ConstDeclRec) {
        this.ConstDeclRec=ConstDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarDeclRec!=null) ConVarDeclRec.accept(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseTopDown(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseBottomUp(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarDeclRec_const(\n");

        if(ConVarDeclRec!=null)
            buffer.append(ConVarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstDeclRec!=null)
            buffer.append(ConstDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarDeclRec_const]");
        return buffer.toString();
    }
}
