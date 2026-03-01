// generated with ast extension for cup
// version 0.8
// 1/2/2026 1:52:56


package src.rs.ac.bg.etf.pp1.ast;

public class FormParmDeclMore_comma extends FormParmDeclMore {

    private FormParmDecl FormParmDecl;
    private FormParmDeclMore FormParmDeclMore;

    public FormParmDeclMore_comma (FormParmDecl FormParmDecl, FormParmDeclMore FormParmDeclMore) {
        this.FormParmDecl=FormParmDecl;
        if(FormParmDecl!=null) FormParmDecl.setParent(this);
        this.FormParmDeclMore=FormParmDeclMore;
        if(FormParmDeclMore!=null) FormParmDeclMore.setParent(this);
    }

    public FormParmDecl getFormParmDecl() {
        return FormParmDecl;
    }

    public void setFormParmDecl(FormParmDecl FormParmDecl) {
        this.FormParmDecl=FormParmDecl;
    }

    public FormParmDeclMore getFormParmDeclMore() {
        return FormParmDeclMore;
    }

    public void setFormParmDeclMore(FormParmDeclMore FormParmDeclMore) {
        this.FormParmDeclMore=FormParmDeclMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(FormParmDecl!=null) FormParmDecl.accept(visitor);
        if(FormParmDeclMore!=null) FormParmDeclMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormParmDecl!=null) FormParmDecl.traverseTopDown(visitor);
        if(FormParmDeclMore!=null) FormParmDeclMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormParmDecl!=null) FormParmDecl.traverseBottomUp(visitor);
        if(FormParmDeclMore!=null) FormParmDeclMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormParmDeclMore_comma(\n");

        if(FormParmDecl!=null)
            buffer.append(FormParmDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormParmDeclMore!=null)
            buffer.append(FormParmDeclMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormParmDeclMore_comma]");
        return buffer.toString();
    }
}
