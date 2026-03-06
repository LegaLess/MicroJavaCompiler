// generated with ast extension for cup
// version 0.8
// 6/2/2026 3:56:17


package rs.ac.bg.etf.pp1.ast;

public class ExprRec_rec extends ExprRec {

    private ExprRec ExprRec;
    private Expr Expr;

    public ExprRec_rec (ExprRec ExprRec, Expr Expr) {
        this.ExprRec=ExprRec;
        if(ExprRec!=null) ExprRec.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
    }

    public ExprRec getExprRec() {
        return ExprRec;
    }

    public void setExprRec(ExprRec ExprRec) {
        this.ExprRec=ExprRec;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprRec!=null) ExprRec.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprRec!=null) ExprRec.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprRec!=null) ExprRec.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ExprRec_rec(\n");

        if(ExprRec!=null)
            buffer.append(ExprRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ExprRec_rec]");
        return buffer.toString();
    }
}
