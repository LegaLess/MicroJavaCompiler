// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class CondFactRec_rec extends CondFactRec {

    private CondFactRec CondFactRec;
    private CondFact CondFact;

    public CondFactRec_rec (CondFactRec CondFactRec, CondFact CondFact) {
        this.CondFactRec=CondFactRec;
        if(CondFactRec!=null) CondFactRec.setParent(this);
        this.CondFact=CondFact;
        if(CondFact!=null) CondFact.setParent(this);
    }

    public CondFactRec getCondFactRec() {
        return CondFactRec;
    }

    public void setCondFactRec(CondFactRec CondFactRec) {
        this.CondFactRec=CondFactRec;
    }

    public CondFact getCondFact() {
        return CondFact;
    }

    public void setCondFact(CondFact CondFact) {
        this.CondFact=CondFact;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CondFactRec!=null) CondFactRec.accept(visitor);
        if(CondFact!=null) CondFact.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CondFactRec!=null) CondFactRec.traverseTopDown(visitor);
        if(CondFact!=null) CondFact.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CondFactRec!=null) CondFactRec.traverseBottomUp(visitor);
        if(CondFact!=null) CondFact.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondFactRec_rec(\n");

        if(CondFactRec!=null)
            buffer.append(CondFactRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondFact!=null)
            buffer.append(CondFact.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondFactRec_rec]");
        return buffer.toString();
    }
}
