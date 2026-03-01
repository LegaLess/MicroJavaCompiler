// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class DeclsRec_var extends DeclsRec {

    private DeclsRec DeclsRec;
    private VarDeclRec VarDeclRec;

    public DeclsRec_var (DeclsRec DeclsRec, VarDeclRec VarDeclRec) {
        this.DeclsRec=DeclsRec;
        if(DeclsRec!=null) DeclsRec.setParent(this);
        this.VarDeclRec=VarDeclRec;
        if(VarDeclRec!=null) VarDeclRec.setParent(this);
    }

    public DeclsRec getDeclsRec() {
        return DeclsRec;
    }

    public void setDeclsRec(DeclsRec DeclsRec) {
        this.DeclsRec=DeclsRec;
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
        if(DeclsRec!=null) DeclsRec.accept(visitor);
        if(VarDeclRec!=null) VarDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DeclsRec!=null) DeclsRec.traverseTopDown(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.traverseBottomUp(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DeclsRec_var(\n");

        if(DeclsRec!=null)
            buffer.append(DeclsRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclRec!=null)
            buffer.append(VarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DeclsRec_var]");
        return buffer.toString();
    }
}
