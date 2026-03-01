// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class CaseDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private Integer N1;
    private StatementRec StatementRec;

    public CaseDecl (Integer N1, StatementRec StatementRec) {
        this.N1=N1;
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public Integer getN1() {
        return N1;
    }

    public void setN1(Integer N1) {
        this.N1=N1;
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
        buffer.append("CaseDecl(\n");

        buffer.append(" "+tab+N1);
        buffer.append("\n");

        if(StatementRec!=null)
            buffer.append(StatementRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseDecl]");
        return buffer.toString();
    }
}
