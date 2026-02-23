// generated with ast extension for cup
// version 0.8
// 23/1/2026 2:10:43


package src.rs.ac.bg.etf.pp1.ast;

public class ConDeclRec_comma extends ConDeclRec {

    private ConDecl ConDecl;
    private ConDeclRec ConDeclRec;

    public ConDeclRec_comma (ConDecl ConDecl, ConDeclRec ConDeclRec) {
        this.ConDecl=ConDecl;
        if(ConDecl!=null) ConDecl.setParent(this);
        this.ConDeclRec=ConDeclRec;
        if(ConDeclRec!=null) ConDeclRec.setParent(this);
    }

    public ConDecl getConDecl() {
        return ConDecl;
    }

    public void setConDecl(ConDecl ConDecl) {
        this.ConDecl=ConDecl;
    }

    public ConDeclRec getConDeclRec() {
        return ConDeclRec;
    }

    public void setConDeclRec(ConDeclRec ConDeclRec) {
        this.ConDeclRec=ConDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConDecl!=null) ConDecl.accept(visitor);
        if(ConDeclRec!=null) ConDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConDecl!=null) ConDecl.traverseTopDown(visitor);
        if(ConDeclRec!=null) ConDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConDecl!=null) ConDecl.traverseBottomUp(visitor);
        if(ConDeclRec!=null) ConDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConDeclRec_comma(\n");

        if(ConDecl!=null)
            buffer.append(ConDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConDeclRec!=null)
            buffer.append(ConDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConDeclRec_comma]");
        return buffer.toString();
    }
}
