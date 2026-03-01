// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class DeclsRec_enum extends DeclsRec {

    private DeclsRec DeclsRec;
    private EnumDecl EnumDecl;

    public DeclsRec_enum (DeclsRec DeclsRec, EnumDecl EnumDecl) {
        this.DeclsRec=DeclsRec;
        if(DeclsRec!=null) DeclsRec.setParent(this);
        this.EnumDecl=EnumDecl;
        if(EnumDecl!=null) EnumDecl.setParent(this);
    }

    public DeclsRec getDeclsRec() {
        return DeclsRec;
    }

    public void setDeclsRec(DeclsRec DeclsRec) {
        this.DeclsRec=DeclsRec;
    }

    public EnumDecl getEnumDecl() {
        return EnumDecl;
    }

    public void setEnumDecl(EnumDecl EnumDecl) {
        this.EnumDecl=EnumDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.accept(visitor);
        if(EnumDecl!=null) EnumDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DeclsRec!=null) DeclsRec.traverseTopDown(visitor);
        if(EnumDecl!=null) EnumDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.traverseBottomUp(visitor);
        if(EnumDecl!=null) EnumDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DeclsRec_enum(\n");

        if(DeclsRec!=null)
            buffer.append(DeclsRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDecl!=null)
            buffer.append(EnumDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DeclsRec_enum]");
        return buffer.toString();
    }
}
