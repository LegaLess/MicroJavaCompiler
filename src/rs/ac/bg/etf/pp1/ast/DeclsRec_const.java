// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class DeclsRec_const extends DeclsRec {

    private DeclsRec DeclsRec;
    private ConstDeclRec ConstDeclRec;

    public DeclsRec_const (DeclsRec DeclsRec, ConstDeclRec ConstDeclRec) {
        this.DeclsRec=DeclsRec;
        if(DeclsRec!=null) DeclsRec.setParent(this);
        this.ConstDeclRec=ConstDeclRec;
        if(ConstDeclRec!=null) ConstDeclRec.setParent(this);
    }

    public DeclsRec getDeclsRec() {
        return DeclsRec;
    }

    public void setDeclsRec(DeclsRec DeclsRec) {
        this.DeclsRec=DeclsRec;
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
        if(DeclsRec!=null) DeclsRec.accept(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DeclsRec!=null) DeclsRec.traverseTopDown(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.traverseBottomUp(visitor);
        if(ConstDeclRec!=null) ConstDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DeclsRec_const(\n");

        if(DeclsRec!=null)
            buffer.append(DeclsRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstDeclRec!=null)
            buffer.append(ConstDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DeclsRec_const]");
        return buffer.toString();
    }
}
