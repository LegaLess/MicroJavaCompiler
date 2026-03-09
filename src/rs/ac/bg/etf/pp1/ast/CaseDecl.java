// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class CaseDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private CaseNum CaseNum;
    private CaseStatements CaseStatements;

    public CaseDecl (CaseNum CaseNum, CaseStatements CaseStatements) {
        this.CaseNum=CaseNum;
        if(CaseNum!=null) CaseNum.setParent(this);
        this.CaseStatements=CaseStatements;
        if(CaseStatements!=null) CaseStatements.setParent(this);
    }

    public CaseNum getCaseNum() {
        return CaseNum;
    }

    public void setCaseNum(CaseNum CaseNum) {
        this.CaseNum=CaseNum;
    }

    public CaseStatements getCaseStatements() {
        return CaseStatements;
    }

    public void setCaseStatements(CaseStatements CaseStatements) {
        this.CaseStatements=CaseStatements;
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
        if(CaseNum!=null) CaseNum.accept(visitor);
        if(CaseStatements!=null) CaseStatements.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseNum!=null) CaseNum.traverseTopDown(visitor);
        if(CaseStatements!=null) CaseStatements.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseNum!=null) CaseNum.traverseBottomUp(visitor);
        if(CaseStatements!=null) CaseStatements.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseDecl(\n");

        if(CaseNum!=null)
            buffer.append(CaseNum.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseStatements!=null)
            buffer.append(CaseStatements.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseDecl]");
        return buffer.toString();
    }
}
