// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class Statement_rec extends Statement {

    private StatementRec StatementRec;

    public Statement_rec (StatementRec StatementRec) {
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public StatementRec getStatementRec() {
        return StatementRec;
    }

    public void setStatementRec(StatementRec StatementRec) {
        this.StatementRec=StatementRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(StatementRec!=null) StatementRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(StatementRec!=null) StatementRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(StatementRec!=null) StatementRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_rec(\n");

        if(StatementRec!=null)
            buffer.append(StatementRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_rec]");
        return buffer.toString();
    }
}
