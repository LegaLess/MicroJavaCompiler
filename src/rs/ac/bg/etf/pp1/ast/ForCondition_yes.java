// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class ForCondition_yes extends ForCondition {

    private ForConditionBegin ForConditionBegin;
    private Condition Condition;

    public ForCondition_yes (ForConditionBegin ForConditionBegin, Condition Condition) {
        this.ForConditionBegin=ForConditionBegin;
        if(ForConditionBegin!=null) ForConditionBegin.setParent(this);
        this.Condition=Condition;
        if(Condition!=null) Condition.setParent(this);
    }

    public ForConditionBegin getForConditionBegin() {
        return ForConditionBegin;
    }

    public void setForConditionBegin(ForConditionBegin ForConditionBegin) {
        this.ForConditionBegin=ForConditionBegin;
    }

    public Condition getCondition() {
        return Condition;
    }

    public void setCondition(Condition Condition) {
        this.Condition=Condition;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForConditionBegin!=null) ForConditionBegin.accept(visitor);
        if(Condition!=null) Condition.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForConditionBegin!=null) ForConditionBegin.traverseTopDown(visitor);
        if(Condition!=null) Condition.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForConditionBegin!=null) ForConditionBegin.traverseBottomUp(visitor);
        if(Condition!=null) Condition.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForCondition_yes(\n");

        if(ForConditionBegin!=null)
            buffer.append(ForConditionBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Condition!=null)
            buffer.append(Condition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ForCondition_yes]");
        return buffer.toString();
    }
}
