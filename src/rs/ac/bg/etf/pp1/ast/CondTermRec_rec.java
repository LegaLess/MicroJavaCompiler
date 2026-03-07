// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class CondTermRec_rec extends CondTermRec {

    private CondTermRec CondTermRec;
    private CondTerm CondTerm;

    public CondTermRec_rec (CondTermRec CondTermRec, CondTerm CondTerm) {
        this.CondTermRec=CondTermRec;
        if(CondTermRec!=null) CondTermRec.setParent(this);
        this.CondTerm=CondTerm;
        if(CondTerm!=null) CondTerm.setParent(this);
    }

    public CondTermRec getCondTermRec() {
        return CondTermRec;
    }

    public void setCondTermRec(CondTermRec CondTermRec) {
        this.CondTermRec=CondTermRec;
    }

    public CondTerm getCondTerm() {
        return CondTerm;
    }

    public void setCondTerm(CondTerm CondTerm) {
        this.CondTerm=CondTerm;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CondTermRec!=null) CondTermRec.accept(visitor);
        if(CondTerm!=null) CondTerm.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondTermRec!=null) CondTermRec.traverseTopDown(visitor);
        if(CondTerm!=null) CondTerm.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondTermRec!=null) CondTermRec.traverseBottomUp(visitor);
        if(CondTerm!=null) CondTerm.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondTermRec_rec(\n");

        if(CondTermRec!=null)
            buffer.append(CondTermRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondTerm!=null)
            buffer.append(CondTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondTermRec_rec]");
        return buffer.toString();
    }
}
