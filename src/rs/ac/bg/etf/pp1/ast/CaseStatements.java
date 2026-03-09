// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class CaseStatements implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private StatementRec StatementRec;

    public CaseStatements (StatementRec StatementRec) {
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public StatementRec getStatementRec() {
        return StatementRec;
    }

    public void setStatementRec(StatementRec StatementRec) {
        this.StatementRec=StatementRec;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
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
        buffer.append("CaseStatements(\n");

        if(StatementRec!=null)
            buffer.append(StatementRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseStatements]");
        return buffer.toString();
    }
}
