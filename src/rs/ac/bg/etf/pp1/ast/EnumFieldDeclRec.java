// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class EnumFieldDeclRec implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumFieldDecl EnumFieldDecl;
    private EnumFieldDeclMore EnumFieldDeclMore;

    public EnumFieldDeclRec (EnumFieldDecl EnumFieldDecl, EnumFieldDeclMore EnumFieldDeclMore) {
        this.EnumFieldDecl=EnumFieldDecl;
        if(EnumFieldDecl!=null) EnumFieldDecl.setParent(this);
        this.EnumFieldDeclMore=EnumFieldDeclMore;
        if(EnumFieldDeclMore!=null) EnumFieldDeclMore.setParent(this);
    }

    public EnumFieldDecl getEnumFieldDecl() {
        return EnumFieldDecl;
    }

    public void setEnumFieldDecl(EnumFieldDecl EnumFieldDecl) {
        this.EnumFieldDecl=EnumFieldDecl;
    }

    public EnumFieldDeclMore getEnumFieldDeclMore() {
        return EnumFieldDeclMore;
    }

    public void setEnumFieldDeclMore(EnumFieldDeclMore EnumFieldDeclMore) {
        this.EnumFieldDeclMore=EnumFieldDeclMore;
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
        if(EnumFieldDecl!=null) EnumFieldDecl.accept(visitor);
        if(EnumFieldDeclMore!=null) EnumFieldDeclMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumFieldDecl!=null) EnumFieldDecl.traverseTopDown(visitor);
        if(EnumFieldDeclMore!=null) EnumFieldDeclMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumFieldDecl!=null) EnumFieldDecl.traverseBottomUp(visitor);
        if(EnumFieldDeclMore!=null) EnumFieldDeclMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumFieldDeclRec(\n");

        if(EnumFieldDecl!=null)
            buffer.append(EnumFieldDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumFieldDeclMore!=null)
            buffer.append(EnumFieldDeclMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumFieldDeclRec]");
        return buffer.toString();
    }
}
