// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class CaseDeclRec_yes extends CaseDeclRec {

    private CaseDecl CaseDecl;
    private CaseDeclRec CaseDeclRec;

    public CaseDeclRec_yes (CaseDecl CaseDecl, CaseDeclRec CaseDeclRec) {
        this.CaseDecl=CaseDecl;
        if(CaseDecl!=null) CaseDecl.setParent(this);
        this.CaseDeclRec=CaseDeclRec;
        if(CaseDeclRec!=null) CaseDeclRec.setParent(this);
    }

    public CaseDecl getCaseDecl() {
        return CaseDecl;
    }

    public void setCaseDecl(CaseDecl CaseDecl) {
        this.CaseDecl=CaseDecl;
    }

    public CaseDeclRec getCaseDeclRec() {
        return CaseDeclRec;
    }

    public void setCaseDeclRec(CaseDeclRec CaseDeclRec) {
        this.CaseDeclRec=CaseDeclRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseDecl!=null) CaseDecl.accept(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseDecl!=null) CaseDecl.traverseTopDown(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseDecl!=null) CaseDecl.traverseBottomUp(visitor);
        if(CaseDeclRec!=null) CaseDeclRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseDeclRec_yes(\n");

        if(CaseDecl!=null)
            buffer.append(CaseDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseDeclRec!=null)
            buffer.append(CaseDeclRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseDeclRec_yes]");
        return buffer.toString();
    }
}
