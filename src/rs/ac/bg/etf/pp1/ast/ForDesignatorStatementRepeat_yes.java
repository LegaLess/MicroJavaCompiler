// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class ForDesignatorStatementRepeat_yes extends ForDesignatorStatementRepeat {

    private ForRepeatBegin ForRepeatBegin;
    private DesignatorStatement DesignatorStatement;

    public ForDesignatorStatementRepeat_yes (ForRepeatBegin ForRepeatBegin, DesignatorStatement DesignatorStatement) {
        this.ForRepeatBegin=ForRepeatBegin;
        if(ForRepeatBegin!=null) ForRepeatBegin.setParent(this);
        this.DesignatorStatement=DesignatorStatement;
        if(DesignatorStatement!=null) DesignatorStatement.setParent(this);
    }

    public ForRepeatBegin getForRepeatBegin() {
        return ForRepeatBegin;
    }

    public void setForRepeatBegin(ForRepeatBegin ForRepeatBegin) {
        this.ForRepeatBegin=ForRepeatBegin;
    }

    public DesignatorStatement getDesignatorStatement() {
        return DesignatorStatement;
    }

    public void setDesignatorStatement(DesignatorStatement DesignatorStatement) {
        this.DesignatorStatement=DesignatorStatement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForRepeatBegin!=null) ForRepeatBegin.accept(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForRepeatBegin!=null) ForRepeatBegin.traverseTopDown(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForRepeatBegin!=null) ForRepeatBegin.traverseBottomUp(visitor);
        if(DesignatorStatement!=null) DesignatorStatement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForDesignatorStatementRepeat_yes(\n");

        if(ForRepeatBegin!=null)
            buffer.append(ForRepeatBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatement!=null)
            buffer.append(DesignatorStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ForDesignatorStatementRepeat_yes]");
        return buffer.toString();
    }
}
