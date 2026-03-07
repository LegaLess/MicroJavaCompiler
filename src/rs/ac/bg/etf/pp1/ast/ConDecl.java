// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class ConDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private TypeConstant TypeConstant;

    public ConDecl (String I1, TypeConstant TypeConstant) {
        this.I1=I1;
        this.TypeConstant=TypeConstant;
        if(TypeConstant!=null) TypeConstant.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public TypeConstant getTypeConstant() {
        return TypeConstant;
    }

    public void setTypeConstant(TypeConstant TypeConstant) {
        this.TypeConstant=TypeConstant;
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
        if(TypeConstant!=null) TypeConstant.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(TypeConstant!=null) TypeConstant.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(TypeConstant!=null) TypeConstant.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConDecl(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(TypeConstant!=null)
            buffer.append(TypeConstant.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConDecl]");
        return buffer.toString();
    }
}
