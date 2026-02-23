// generated with ast extension for cup
// version 0.8
// 23/1/2026 2:10:43


package src.rs.ac.bg.etf.pp1.ast;

public class Program implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private ConVarDeclRec ConVarDeclRec;
    private MethodDeclRec MethodDeclRec;

    public Program (String I1, ConVarDeclRec ConVarDeclRec, MethodDeclRec MethodDeclRec) {
        this.I1=I1;
        this.ConVarDeclRec=ConVarDeclRec;
        if(ConVarDeclRec!=null) ConVarDeclRec.setParent(this);
        this.MethodDeclRec=MethodDeclRec;
        if(MethodDeclRec!=null) MethodDeclRec.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public ConVarDeclRec getConVarDeclRec() {
        return ConVarDeclRec;
    }

    public void setConVarDeclRec(ConVarDeclRec ConVarDeclRec) {
        this.ConVarDeclRec=ConVarDeclRec;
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
        if(ConVarDeclRec!=null) ConVarDeclRec.accept(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseTopDown(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarDeclRec!=null) ConVarDeclRec.traverseBottomUp(visitor);
        if(MethodDeclRec!=null) MethodDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Program(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(ConVarDeclRec!=null)
            buffer.append(ConVarDeclRec.toString("  "+tab));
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
