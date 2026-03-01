// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class MethodDeclRec_rec extends MethodDeclRec {

    private MethodDeclRec MethodDeclRec;
    private MethodDecl MethodDecl;

    public MethodDeclRec_rec (MethodDeclRec MethodDeclRec, MethodDecl MethodDecl) {
        this.MethodDeclRec=MethodDeclRec;
        if(MethodDeclRec!=null) MethodDeclRec.setParent(this);
        this.MethodDecl=MethodDecl;
        if(MethodDecl!=null) MethodDecl.setParent(this);
    }

    public MethodDeclRec getMethodDeclRec() {
        return MethodDeclRec;
    }

    public void setMethodDeclRec(MethodDeclRec MethodDeclRec) {
        this.MethodDeclRec=MethodDeclRec;
    }

    public MethodDecl getMethodDecl() {
        return MethodDecl;
    }

    public void setMethodDecl(MethodDecl MethodDecl) {
        this.MethodDecl=MethodDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(MethodDeclRec!=null) MethodDeclRec.accept(visitor);
        if(MethodDecl!=null) MethodDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.traverseTopDown(visitor);
        if(MethodDecl!=null) MethodDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MethodDeclRec!=null) MethodDeclRec.traverseBottomUp(visitor);
        if(MethodDecl!=null) MethodDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MethodDeclRec_rec(\n");

        if(MethodDeclRec!=null)
            buffer.append(MethodDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MethodDecl!=null)
            buffer.append(MethodDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MethodDeclRec_rec]");
        return buffer.toString();
    }
}
