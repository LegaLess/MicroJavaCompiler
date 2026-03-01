// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class EnumFieldDeclMore_epsRelopilon extends EnumFieldDeclMore {

    public EnumFieldDeclMore_epsRelopilon () {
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
        buffer.append("EnumFieldDeclMore_epsRelopilon(\n");

        buffer.append(tab);
        buffer.append(") [EnumFieldDeclMore_epsRelopilon]");
        return buffer.toString();
    }
}
