// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class ActPars_yes extends ActPars {

    private Expr Expr;
    private ExprRec ExprRec;

    public ActPars_yes (Expr Expr, ExprRec ExprRec) {
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.ExprRec=ExprRec;
        if(ExprRec!=null) ExprRec.setParent(this);
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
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
        if(Expr!=null) Expr.accept(visitor);
        if(ExprRec!=null) ExprRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(ExprRec!=null) ExprRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(ExprRec!=null) ExprRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActPars_yes(\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ExprRec!=null)
            buffer.append(ExprRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActPars_yes]");
        return buffer.toString();
    }
}
