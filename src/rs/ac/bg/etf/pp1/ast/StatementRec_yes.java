// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class StatementRec_yes extends StatementRec {

    private Statement Statement;
    private StatementRec StatementRec;

    public StatementRec_yes (Statement Statement, StatementRec StatementRec) {
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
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
        if(Statement!=null) Statement.accept(visitor);
        if(StatementRec!=null) StatementRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
        if(StatementRec!=null) StatementRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        if(StatementRec!=null) StatementRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementRec_yes(\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementRec!=null)
            buffer.append(StatementRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementRec_yes]");
        return buffer.toString();
    }
}
