// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class Statement_return extends Statement {

    private ExprRet ExprRet;

    public Statement_return (ExprRet ExprRet) {
        this.ExprRet=ExprRet;
        if(ExprRet!=null) ExprRet.setParent(this);
    }

    public ExprRet getExprRet() {
        return ExprRet;
    }

    public void setExprRet(ExprRet ExprRet) {
        this.ExprRet=ExprRet;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprRet!=null) ExprRet.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprRet!=null) ExprRet.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprRet!=null) ExprRet.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_return(\n");

        if(ExprRet!=null)
            buffer.append(ExprRet.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_return]");
        return buffer.toString();
    }
}
