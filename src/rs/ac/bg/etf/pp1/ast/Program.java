// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class Program implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private DeclsRec DeclsRec;
    private MethodDeclRec MethodDeclRec;

    public Program (String I1, DeclsRec DeclsRec, MethodDeclRec MethodDeclRec) {
        this.I1=I1;
        this.DeclsRec=DeclsRec;
        if(DeclsRec!=null) DeclsRec.setParent(this);
        this.MethodDeclRec=MethodDeclRec;
        if(MethodDeclRec!=null) MethodDeclRec.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public DeclsRec getDeclsRec() {
        return DeclsRec;
    }

    public void setDeclsRec(DeclsRec DeclsRec) {
        this.DeclsRec=DeclsRec;
    }

    public MethodDeclRec getMethodDeclRec() {
        return MethodDeclRec;
    }

    public void setMethodDeclRec(MethodDeclRec MethodDeclRec) {
        this.MethodDeclRec=MethodDeclRec;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.accept(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DeclsRec!=null) DeclsRec.traverseTopDown(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DeclsRec!=null) DeclsRec.traverseBottomUp(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Program(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(DeclsRec!=null)
            buffer.append(DeclsRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MethodDeclRec!=null)
            buffer.append(MethodDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Program]");
        return buffer.toString();
    }
}
