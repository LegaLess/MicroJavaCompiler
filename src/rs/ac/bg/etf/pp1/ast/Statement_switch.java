// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class Statement_switch extends Statement {

    private SwitchEnter SwitchEnter;
    private Expr Expr;
    private CaseDeclRec CaseDeclRec;

    public Statement_switch (SwitchEnter SwitchEnter, Expr Expr, CaseDeclRec CaseDeclRec) {
        this.SwitchEnter=SwitchEnter;
        if(SwitchEnter!=null) SwitchEnter.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.CaseDeclRec=CaseDeclRec;
        if(CaseDeclRec!=null) CaseDeclRec.setParent(this);
    }

    public SwitchEnter getSwitchEnter() {
        return SwitchEnter;
    }

    public void setSwitchEnter(SwitchEnter SwitchEnter) {
        this.SwitchEnter=SwitchEnter;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public CaseDeclRec getCaseDeclRec() {
        return CaseDeclRec;
    }

    public void setCaseDeclRec(CaseDeclRec CaseDeclRec) {
        this.CaseDeclRec=CaseDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(SwitchEnter!=null) SwitchEnter.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(SwitchEnter!=null) SwitchEnter.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(SwitchEnter!=null) SwitchEnter.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_switch(\n");

        if(SwitchEnter!=null)
            buffer.append(SwitchEnter.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseDeclRec!=null)
            buffer.append(CaseDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_switch]");
        return buffer.toString();
    }
}
