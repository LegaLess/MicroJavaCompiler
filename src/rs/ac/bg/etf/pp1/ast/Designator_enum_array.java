// generated with ast extension for cup
// version 0.8
// 4/2/2026 0:13:49


package rs.ac.bg.etf.pp1.ast;

public class Designator_enum_array extends Designator {

    private DesignatorName DesignatorName;
    private Expr Expr;
    private DesignatorArrayMore DesignatorArrayMore;

    public Designator_enum_array (DesignatorName DesignatorName, Expr Expr, DesignatorArrayMore DesignatorArrayMore) {
        this.DesignatorName=DesignatorName;
        if(DesignatorName!=null) DesignatorName.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.DesignatorArrayMore=DesignatorArrayMore;
        if(DesignatorArrayMore!=null) DesignatorArrayMore.setParent(this);
    }

    public DesignatorName getDesignatorName() {
        return DesignatorName;
    }

    public void setDesignatorName(DesignatorName DesignatorName) {
        this.DesignatorName=DesignatorName;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public DesignatorArrayMore getDesignatorArrayMore() {
        return DesignatorArrayMore;
    }

    public void setDesignatorArrayMore(DesignatorArrayMore DesignatorArrayMore) {
        this.DesignatorArrayMore=DesignatorArrayMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
        if(DesignatorArrayMore!=null) DesignatorArrayMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorName!=null) DesignatorName.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(DesignatorArrayMore!=null) DesignatorArrayMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(DesignatorArrayMore!=null) DesignatorArrayMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_enum_array(\n");

        if(DesignatorName!=null)
            buffer.append(DesignatorName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorArrayMore!=null)
            buffer.append(DesignatorArrayMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_enum_array]");
        return buffer.toString();
    }
}
