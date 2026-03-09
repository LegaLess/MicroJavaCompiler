// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class Statement_for extends Statement {

    private ForEnter ForEnter;
    private ForDesignatorStatementOnce ForDesignatorStatementOnce;
    private ForCondition ForCondition;
    private ForDesignatorStatementRepeat ForDesignatorStatementRepeat;
    private ForStatementsRepeatBegin ForStatementsRepeatBegin;
    private Statement Statement;

    public Statement_for (ForEnter ForEnter, ForDesignatorStatementOnce ForDesignatorStatementOnce, ForCondition ForCondition, ForDesignatorStatementRepeat ForDesignatorStatementRepeat, ForStatementsRepeatBegin ForStatementsRepeatBegin, Statement Statement) {
        this.ForEnter=ForEnter;
        if(ForEnter!=null) ForEnter.setParent(this);
        this.ForDesignatorStatementOnce=ForDesignatorStatementOnce;
        if(ForDesignatorStatementOnce!=null) ForDesignatorStatementOnce.setParent(this);
        this.ForCondition=ForCondition;
        if(ForCondition!=null) ForCondition.setParent(this);
        this.ForDesignatorStatementRepeat=ForDesignatorStatementRepeat;
        if(ForDesignatorStatementRepeat!=null) ForDesignatorStatementRepeat.setParent(this);
        this.ForStatementsRepeatBegin=ForStatementsRepeatBegin;
        if(ForStatementsRepeatBegin!=null) ForStatementsRepeatBegin.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForEnter getForEnter() {
        return ForEnter;
    }

    public void setForEnter(ForEnter ForEnter) {
        this.ForEnter=ForEnter;
    }

    public ForDesignatorStatementOnce getForDesignatorStatementOnce() {
        return ForDesignatorStatementOnce;
    }

    public void setForDesignatorStatementOnce(ForDesignatorStatementOnce ForDesignatorStatementOnce) {
        this.ForDesignatorStatementOnce=ForDesignatorStatementOnce;
    }

    public ForCondition getForCondition() {
        return ForCondition;
    }

    public void setForCondition(ForCondition ForCondition) {
        this.ForCondition=ForCondition;
    }

    public ForDesignatorStatementRepeat getForDesignatorStatementRepeat() {
        return ForDesignatorStatementRepeat;
    }

    public void setForDesignatorStatementRepeat(ForDesignatorStatementRepeat ForDesignatorStatementRepeat) {
        this.ForDesignatorStatementRepeat=ForDesignatorStatementRepeat;
    }

    public ForStatementsRepeatBegin getForStatementsRepeatBegin() {
        return ForStatementsRepeatBegin;
    }

    public void setForStatementsRepeatBegin(ForStatementsRepeatBegin ForStatementsRepeatBegin) {
        this.ForStatementsRepeatBegin=ForStatementsRepeatBegin;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForEnter!=null) ForEnter.accept(visitor);
        if(ForDesignatorStatementOnce!=null) ForDesignatorStatementOnce.accept(visitor);
        if(ForCondition!=null) ForCondition.accept(visitor);
        if(ForDesignatorStatementRepeat!=null) ForDesignatorStatementRepeat.accept(visitor);
        if(ForStatementsRepeatBegin!=null) ForStatementsRepeatBegin.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForEnter!=null) ForEnter.traverseTopDown(visitor);
        if(ForDesignatorStatementOnce!=null) ForDesignatorStatementOnce.traverseTopDown(visitor);
        if(ForCondition!=null) ForCondition.traverseTopDown(visitor);
        if(ForDesignatorStatementRepeat!=null) ForDesignatorStatementRepeat.traverseTopDown(visitor);
        if(ForStatementsRepeatBegin!=null) ForStatementsRepeatBegin.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForEnter!=null) ForEnter.traverseBottomUp(visitor);
        if(ForDesignatorStatementOnce!=null) ForDesignatorStatementOnce.traverseBottomUp(visitor);
        if(ForCondition!=null) ForCondition.traverseBottomUp(visitor);
        if(ForDesignatorStatementRepeat!=null) ForDesignatorStatementRepeat.traverseBottomUp(visitor);
        if(ForStatementsRepeatBegin!=null) ForStatementsRepeatBegin.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_for(\n");

        if(ForEnter!=null)
            buffer.append(ForEnter.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesignatorStatementOnce!=null)
            buffer.append(ForDesignatorStatementOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForCondition!=null)
            buffer.append(ForCondition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForDesignatorStatementRepeat!=null)
            buffer.append(ForDesignatorStatementRepeat.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForStatementsRepeatBegin!=null)
            buffer.append(ForStatementsRepeatBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_for]");
        return buffer.toString();
    }
}
