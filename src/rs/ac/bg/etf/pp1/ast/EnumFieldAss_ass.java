// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class EnumFieldAss_ass extends EnumFieldAss {

    private EnumFieldValue EnumFieldValue;

    public EnumFieldAss_ass (EnumFieldValue EnumFieldValue) {
        this.EnumFieldValue=EnumFieldValue;
        if(EnumFieldValue!=null) EnumFieldValue.setParent(this);
    }

    public EnumFieldValue getEnumFieldValue() {
        return EnumFieldValue;
    }

    public void setEnumFieldValue(EnumFieldValue EnumFieldValue) {
        this.EnumFieldValue=EnumFieldValue;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumFieldValue!=null) EnumFieldValue.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumFieldValue!=null) EnumFieldValue.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumFieldValue!=null) EnumFieldValue.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumFieldAss_ass(\n");

        if(EnumFieldValue!=null)
            buffer.append(EnumFieldValue.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumFieldAss_ass]");
        return buffer.toString();
    }
}
