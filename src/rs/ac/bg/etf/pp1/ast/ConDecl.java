// generated with ast extension for cup
// version 0.8
// 23/1/2026 2:10:43


package src.rs.ac.bg.etf.pp1.ast;

public class ConDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private TypeConstant typeConstant;

    public ConDecl (String I1, TypeConstant typeConstant) {
        this.I1=I1;
        this.typeConstant=typeConstant;
        if(typeConstant!=null) typeConstant.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public TypeConstant getTypeConstant() {
        return typeConstant;
    }

    public void setTypeConstant(TypeConstant typeConstant) {
        this.typeConstant=typeConstant;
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
        if(typeConstant!=null) typeConstant.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(typeConstant!=null) typeConstant.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(typeConstant!=null) typeConstant.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConDecl(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(typeConstant!=null)
            buffer.append(typeConstant.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConDecl]");
        return buffer.toString();
    }
}
