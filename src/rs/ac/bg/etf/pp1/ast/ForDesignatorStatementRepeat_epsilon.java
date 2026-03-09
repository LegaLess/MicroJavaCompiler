// generated with ast extension for cup
// version 0.8
// 9/2/2026 5:56:37


package rs.ac.bg.etf.pp1.ast;

public class ForDesignatorStatementRepeat_epsilon extends ForDesignatorStatementRepeat {

    public ForDesignatorStatementRepeat_epsilon () {
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ForDesignatorStatementRepeat_epsilon(\n");

        buffer.append(tab);
        buffer.append(") [ForDesignatorStatementRepeat_epsilon]");
        return buffer.toString();
    }
}
