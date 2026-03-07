// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class VarDeclRecMethod_epsilon extends VarDeclRecMethod {

    public VarDeclRecMethod_epsilon () {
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
        buffer.append("VarDeclRecMethod_epsilon(\n");

        buffer.append(tab);
        buffer.append(") [VarDeclRecMethod_epsilon]");
        return buffer.toString();
    }
}
