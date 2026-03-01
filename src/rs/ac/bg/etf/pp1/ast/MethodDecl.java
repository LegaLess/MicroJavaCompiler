// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class MethodDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private MethodReturn MethodReturn;
    private String I2;
    private FormPars FormPars;
    private VarDeclRec VarDeclRec;
    private StatementRec StatementRec;

    public MethodDecl (MethodReturn MethodReturn, String I2, FormPars FormPars, VarDeclRec VarDeclRec, StatementRec StatementRec) {
        this.MethodReturn=MethodReturn;
        if(MethodReturn!=null) MethodReturn.setParent(this);
        this.I2=I2;
        this.FormPars=FormPars;
        if(FormPars!=null) FormPars.setParent(this);
        this.VarDeclRec=VarDeclRec;
        if(VarDeclRec!=null) VarDeclRec.setParent(this);
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public MethodReturn getMethodReturn() {
        return MethodReturn;
    }

    public void setMethodReturn(MethodReturn MethodReturn) {
        this.MethodReturn=MethodReturn;
    }

    public String getI2() {
        return I2;
    }

    public void setI2(String I2) {
        this.I2=I2;
    }

    public FormPars getFormPars() {
        return FormPars;
    }

    public void setFormPars(FormPars FormPars) {
        this.FormPars=FormPars;
    }

    public VarDeclRec getVarDeclRec() {
        return VarDeclRec;
    }

    public void setVarDeclRec(VarDeclRec VarDeclRec) {
        this.VarDeclRec=VarDeclRec;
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
        if(MethodReturn!=null) MethodReturn.accept(visitor);
        if(FormPars!=null) FormPars.accept(visitor);
        if(VarDeclRec!=null) VarDeclRec.accept(visitor);
        if(StatementRec!=null) StatementRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MethodReturn!=null) MethodReturn.traverseTopDown(visitor);
        if(FormPars!=null) FormPars.traverseTopDown(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseTopDown(visitor);
        if(StatementRec!=null) StatementRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MethodReturn!=null) MethodReturn.traverseBottomUp(visitor);
        if(FormPars!=null) FormPars.traverseBottomUp(visitor);
        if(VarDeclRec!=null) VarDeclRec.traverseBottomUp(visitor);
        if(StatementRec!=null) StatementRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MethodDecl(\n");

        if(MethodReturn!=null)
            buffer.append(MethodReturn.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(" "+tab+I2);
        buffer.append("\n");

        if(FormPars!=null)
            buffer.append(FormPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclRec!=null)
            buffer.append(VarDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementRec!=null)
            buffer.append(StatementRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MethodDecl]");
        return buffer.toString();
    }
}
