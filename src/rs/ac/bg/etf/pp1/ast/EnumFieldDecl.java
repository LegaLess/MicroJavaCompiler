// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class EnumFieldDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private EnumFieldAss EnumFieldAss;

    public EnumFieldDecl (String I1, EnumFieldAss EnumFieldAss) {
        this.I1=I1;
        this.EnumFieldAss=EnumFieldAss;
        if(EnumFieldAss!=null) EnumFieldAss.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public EnumFieldAss getEnumFieldAss() {
        return EnumFieldAss;
    }

    public void setEnumFieldAss(EnumFieldAss EnumFieldAss) {
        this.EnumFieldAss=EnumFieldAss;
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
        if(EnumFieldAss!=null) EnumFieldAss.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumFieldAss!=null) EnumFieldAss.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumFieldAss!=null) EnumFieldAss.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumFieldDecl(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(EnumFieldAss!=null)
            buffer.append(EnumFieldAss.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumFieldDecl]");
        return buffer.toString();
    }
}
