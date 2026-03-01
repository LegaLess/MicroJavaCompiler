// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class EnumDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private EnumFieldDeclRec EnumFieldDeclRec;

    public EnumDecl (String I1, EnumFieldDeclRec EnumFieldDeclRec) {
        this.I1=I1;
        this.EnumFieldDeclRec=EnumFieldDeclRec;
        if(EnumFieldDeclRec!=null) EnumFieldDeclRec.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public EnumFieldDeclRec getEnumFieldDeclRec() {
        return EnumFieldDeclRec;
    }

    public void setEnumFieldDeclRec(EnumFieldDeclRec EnumFieldDeclRec) {
        this.EnumFieldDeclRec=EnumFieldDeclRec;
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
        if(EnumFieldDeclRec!=null) EnumFieldDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumFieldDeclRec!=null) EnumFieldDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumFieldDeclRec!=null) EnumFieldDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDecl(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(EnumFieldDeclRec!=null)
            buffer.append(EnumFieldDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDecl]");
        return buffer.toString();
    }
}
