// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class Statement_print extends Statement {

    private Expr Expr;
    private PrintSecondParam PrintSecondParam;

    public Statement_print (Expr Expr, PrintSecondParam PrintSecondParam) {
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.PrintSecondParam=PrintSecondParam;
        if(PrintSecondParam!=null) PrintSecondParam.setParent(this);
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public PrintSecondParam getPrintSecondParam() {
        return PrintSecondParam;
    }

    public void setPrintSecondParam(PrintSecondParam PrintSecondParam) {
        this.PrintSecondParam=PrintSecondParam;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Expr!=null) Expr.accept(visitor);
        if(PrintSecondParam!=null) PrintSecondParam.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(PrintSecondParam!=null) PrintSecondParam.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(PrintSecondParam!=null) PrintSecondParam.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_print(\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(PrintSecondParam!=null)
            buffer.append(PrintSecondParam.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_print]");
        return buffer.toString();
    }
}
