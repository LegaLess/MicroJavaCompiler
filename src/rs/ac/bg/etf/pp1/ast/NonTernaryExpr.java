// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class NonTernaryExpr implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    public rs.etf.pp1.symboltable.concepts.Struct struct = null;

    private AddopRec AddopRec;

    public NonTernaryExpr (AddopRec AddopRec) {
        this.AddopRec=AddopRec;
        if(AddopRec!=null) AddopRec.setParent(this);
    }

    public AddopRec getAddopRec() {
        return AddopRec;
    }

    public void setAddopRec(AddopRec AddopRec) {
        this.AddopRec=AddopRec;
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
        if(AddopRec!=null) AddopRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AddopRec!=null) AddopRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AddopRec!=null) AddopRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("NonTernaryExpr(\n");

        if(AddopRec!=null)
            buffer.append(AddopRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [NonTernaryExpr]");
        return buffer.toString();
    }
}
