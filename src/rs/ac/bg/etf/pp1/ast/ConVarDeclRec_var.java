// generated with ast extension for cup
// version 0.8
// 23/1/2026 2:10:43


package src.rs.ac.bg.etf.pp1.ast;

public class ConVarDeclRec_var extends ConVarDeclRec {

    private ConVarDeclRec ConVarDeclRec;
    private VarDeclRec VarDeclRec;

    public ConVarDeclRec_var (ConVarDeclRec ConVarDeclRec, VarDeclRec VarDeclRec) {
        this.ConVarDeclRec=ConVarDeclRec;
        if(ConVarDeclRec!=null) ConVarDeclRec.setParent(this);
        this.VarDeclRec=VarDeclRec;
        if(VarDeclRec!=null) VarDeclRec.setParent(this);
    }

    public ConVarDeclRec getConVarDeclRec() {
        return ConVarDeclRec;
    }

    public void setConVarDeclRec(ConVarDeclRec ConVarDeclRec) {
        this.ConVarDeclRec=ConVarDeclRec;
    }

    public VarDeclRec getVarDeclRec() {
        return VarDeclRec;
    }

    public void setVarDeclRec(VarDeclRec VarDeclRec) {
        this.VarDeclRec=VarDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarDeclRec!=null) ConVarDeclRec.accept(visitor);
        if(VarDeclRec!=null) VarDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseTopDown(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseBottomUp(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarDeclRec_var(\n");

        if(ConVarDeclRec!=null)
            buffer.append(ConVarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclRec!=null)
            buffer.append(VarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarDeclRec_var]");
        return buffer.toString();
    }
}
