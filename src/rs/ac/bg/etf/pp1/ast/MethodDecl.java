// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class MethodDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private MethodReturn MethodReturn;
    private MethodName MethodName;
    private FormPars FormPars;
    private VarDeclRecMethod VarDeclRecMethod;
    private StatementRec StatementRec;

    public MethodDecl (MethodReturn MethodReturn, MethodName MethodName, FormPars FormPars, VarDeclRecMethod VarDeclRecMethod, StatementRec StatementRec) {
        this.MethodReturn=MethodReturn;
        if(MethodReturn!=null) MethodReturn.setParent(this);
        this.MethodName=MethodName;
        if(MethodName!=null) MethodName.setParent(this);
        this.FormPars=FormPars;
        if(FormPars!=null) FormPars.setParent(this);
        this.VarDeclRecMethod=VarDeclRecMethod;
        if(VarDeclRecMethod!=null) VarDeclRecMethod.setParent(this);
        this.StatementRec=StatementRec;
        if(StatementRec!=null) StatementRec.setParent(this);
    }

    public MethodReturn getMethodReturn() {
        return MethodReturn;
    }

    public void setMethodReturn(MethodReturn MethodReturn) {
        this.MethodReturn=MethodReturn;
    }

    public MethodName getMethodName() {
        return MethodName;
    }

    public void setMethodName(MethodName MethodName) {
        this.MethodName=MethodName;
    }

    public FormPars getFormPars() {
        return FormPars;
    }

    public void setFormPars(FormPars FormPars) {
        this.FormPars=FormPars;
    }

    public VarDeclRecMethod getVarDeclRecMethod() {
        return VarDeclRecMethod;
    }

    public void setVarDeclRecMethod(VarDeclRecMethod VarDeclRecMethod) {
        this.VarDeclRecMethod=VarDeclRecMethod;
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
        if(MethodName!=null) MethodName.accept(visitor);
        if(FormPars!=null) FormPars.accept(visitor);
        if(VarDeclRecMethod!=null) VarDeclRecMethod.accept(visitor);
        if(StatementRec!=null) StatementRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MethodReturn!=null) MethodReturn.traverseTopDown(visitor);
        if(MethodName!=null) MethodName.traverseTopDown(visitor);
        if(FormPars!=null) FormPars.traverseTopDown(visitor);
        if(VarDeclRecMethod!=null) VarDeclRecMethod.traverseTopDown(visitor);
        if(StatementRec!=null) StatementRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MethodReturn!=null) MethodReturn.traverseBottomUp(visitor);
        if(MethodName!=null) MethodName.traverseBottomUp(visitor);
        if(FormPars!=null) FormPars.traverseBottomUp(visitor);
        if(VarDeclRecMethod!=null) VarDeclRecMethod.traverseBottomUp(visitor);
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

        if(MethodName!=null)
            buffer.append(MethodName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormPars!=null)
            buffer.append(FormPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclRecMethod!=null)
            buffer.append(VarDeclRecMethod.toString("  "+tab));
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
