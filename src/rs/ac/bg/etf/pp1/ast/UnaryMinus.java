// generated with ast extension for cup
// version 0.8
// 4/2/2026 0:13:49


package rs.ac.bg.etf.pp1.ast;

public class UnaryMinus implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    public UnaryMinus () {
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
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("UnaryMinus(\n");

        buffer.append(tab);
        buffer.append(") [UnaryMinus]");
        return buffer.toString();
    }
}
