// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class VarDeclRecMethod_yes extends VarDeclRecMethod {

    private VarDeclRecMethod VarDeclRecMethod;
    private VarDeclRec VarDeclRec;

    public VarDeclRecMethod_yes (VarDeclRecMethod VarDeclRecMethod, VarDeclRec VarDeclRec) {
        this.VarDeclRecMethod=VarDeclRecMethod;
        if(VarDeclRecMethod!=null) VarDeclRecMethod.setParent(this);
        this.VarDeclRec=VarDeclRec;
        if(VarDeclRec!=null) VarDeclRec.setParent(this);
    }

    public VarDeclRecMethod getVarDeclRecMethod() {
        return VarDeclRecMethod;
    }

    public void setVarDeclRecMethod(VarDeclRecMethod VarDeclRecMethod) {
        this.VarDeclRecMethod=VarDeclRecMethod;
    }

    public VarDeclRec getVarDeclRec() {
        return VarDeclRec;
    }

    public void setVarDeclRec(VarDeclRec VarDeclRec) {
        this.VarDeclRec=VarDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclRecMethod!=null) VarDeclRecMethod.accept(visitor);
        if(VarDeclRec!=null) VarDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclRecMethod!=null) VarDeclRecMethod.traverseTopDown(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclRecMethod!=null) VarDeclRecMethod.traverseBottomUp(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclRecMethod_yes(\n");

        if(VarDeclRecMethod!=null)
            buffer.append(VarDeclRecMethod.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclRec!=null)
            buffer.append(VarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclRecMethod_yes]");
        return buffer.toString();
    }
}
