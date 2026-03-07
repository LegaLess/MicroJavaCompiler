// generated with ast extension for cup
// version 0.8
// 6/2/2026 21:56:49


package rs.ac.bg.etf.pp1.ast;

public class CaseDeclRec_yes extends CaseDeclRec {

    private CaseDeclRec CaseDeclRec;
    private CaseDecl CaseDecl;

    public CaseDeclRec_yes (CaseDeclRec CaseDeclRec, CaseDecl CaseDecl) {
        this.CaseDeclRec=CaseDeclRec;
        if(CaseDeclRec!=null) CaseDeclRec.setParent(this);
        this.CaseDecl=CaseDecl;
        if(CaseDecl!=null) CaseDecl.setParent(this);
    }

    public CaseDeclRec getCaseDeclRec() {
        return CaseDeclRec;
    }

    public void setCaseDeclRec(CaseDeclRec CaseDeclRec) {
        this.CaseDeclRec=CaseDeclRec;
    }

    public CaseDecl getCaseDecl() {
        return CaseDecl;
    }

    public void setCaseDecl(CaseDecl CaseDecl) {
        this.CaseDecl=CaseDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseDeclRec!=null) CaseDeclRec.accept(visitor);
        if(CaseDecl!=null) CaseDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.traverseTopDown(visitor);
        if(CaseDecl!=null) CaseDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseDeclRec!=null) CaseDeclRec.traverseBottomUp(visitor);
        if(CaseDecl!=null) CaseDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseDeclRec_yes(\n");

        if(CaseDeclRec!=null)
            buffer.append(CaseDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseDecl!=null)
            buffer.append(CaseDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseDeclRec_yes]");
        return buffer.toString();
    }
}
