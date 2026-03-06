// generated with ast extension for cup
// version 0.8
// 6/2/2026 3:56:17


package rs.ac.bg.etf.pp1.ast;

public class ActPars_rec extends ActPars {

    private ExprRec ExprRec;

    public ActPars_rec (ExprRec ExprRec) {
        this.ExprRec=ExprRec;
        if(ExprRec!=null) ExprRec.setParent(this);
    }

    public ExprRec getExprRec() {
        return ExprRec;
    }

    public void setExprRec(ExprRec ExprRec) {
        this.ExprRec=ExprRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprRec!=null) ExprRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprRec!=null) ExprRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprRec!=null) ExprRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActPars_rec(\n");

        if(ExprRec!=null)
            buffer.append(ExprRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActPars_rec]");
        return buffer.toString();
    }
}
