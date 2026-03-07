// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class ActPars_newactparlist extends ActPars {

    private NewActParList NewActParList;

    public ActPars_newactparlist (NewActParList NewActParList) {
        this.NewActParList=NewActParList;
        if(NewActParList!=null) NewActParList.setParent(this);
    }

    public NewActParList getNewActParList() {
        return NewActParList;
    }

    public void setNewActParList(NewActParList NewActParList) {
        this.NewActParList=NewActParList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(NewActParList!=null) NewActParList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(NewActParList!=null) NewActParList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(NewActParList!=null) NewActParList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActPars_newactparlist(\n");

        if(NewActParList!=null)
            buffer.append(NewActParList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActPars_newactparlist]");
        return buffer.toString();
    }
}
