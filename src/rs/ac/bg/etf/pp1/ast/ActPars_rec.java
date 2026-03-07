// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class ActPars_rec extends ActPars {

    private NewActParList NewActParList;
    private ExprRec ExprRec;

    public ActPars_rec (NewActParList NewActParList, ExprRec ExprRec) {
        this.NewActParList=NewActParList;
        if(NewActParList!=null) NewActParList.setParent(this);
        this.ExprRec=ExprRec;
        if(ExprRec!=null) ExprRec.setParent(this);
    }

    public NewActParList getNewActParList() {
        return NewActParList;
    }

    public void setNewActParList(NewActParList NewActParList) {
        this.NewActParList=NewActParList;
    }

    public ExprRec getExprRec() {
        return ExprRec;
    }

    public void setExprRec(ExprRec ExprRec) {
        this.ExprRec=ExprRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(NewActParList!=null) NewActParList.accept(visitor);
        if(ExprRec!=null) ExprRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(NewActParList!=null) NewActParList.traverseTopDown(visitor);
        if(ExprRec!=null) ExprRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(NewActParList!=null) NewActParList.traverseBottomUp(visitor);
        if(ExprRec!=null) ExprRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActPars_rec(\n");

        if(NewActParList!=null)
            buffer.append(NewActParList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ExprRec!=null)
            buffer.append(ExprRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActPars_rec]");
        return buffer.toString();
    }
}
