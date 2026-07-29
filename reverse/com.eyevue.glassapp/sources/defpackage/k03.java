package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class k03 extends r5 implements vxa {
    public final j1g a;
    public final m1g b;
    public fw8 c;

    public k03(j1g j1gVar) {
        this.a = j1gVar;
        this.b = j1gVar.getWriter();
    }

    private void writeEndOfLine() {
        if (this.a.stripNewlines()) {
            this.b.whitespace();
        } else {
            this.b.line();
        }
    }

    private void writeEndOfLineIfNeeded(jxa jxaVar, Character ch) {
        if (!this.a.stripNewlines()) {
            if (jxaVar.getNext() != null) {
                this.b.line();
            }
        } else {
            if (ch != null) {
                this.b.write(ch.charValue());
            }
            if (jxaVar.getNext() != null) {
                this.b.whitespace();
            }
        }
    }

    private void writeLink(jxa jxaVar, String str, String str2) {
        boolean z = false;
        boolean z2 = jxaVar.getFirstChild() != null;
        boolean z3 = (str == null || str.equals(str2)) ? false : true;
        if (str2 != null && !str2.equals("")) {
            z = true;
        }
        if (z2) {
            this.b.write('\"');
            visitChildren(jxaVar);
            this.b.write('\"');
            if (z3 || z) {
                this.b.whitespace();
                this.b.write('(');
            }
        }
        if (z3) {
            this.b.write(str);
            if (z) {
                this.b.colon();
                this.b.whitespace();
            }
        }
        if (z) {
            this.b.write(str2);
        }
        if (z2) {
            if (z3 || z) {
                this.b.write(')');
            }
        }
    }

    private void writeText(String str) {
        if (this.a.stripNewlines()) {
            this.b.writeStripped(str);
        } else {
            this.b.write(str);
        }
    }

    @Override // defpackage.vxa
    public Set<Class<? extends jxa>> getNodeTypes() {
        return new HashSet(Arrays.asList(ra4.class, f67.class, jwb.class, s41.class, rf1.class, ff5.class, l97.class, p7g.class, an7.class, cu8.class, hw8.class, tqb.class, rf7.class, dr4.class, vmf.class, y0g.class, a42.class, q97.class, f8f.class, g47.class));
    }

    @Override // defpackage.vxa
    public void render(jxa jxaVar) {
        jxaVar.accept(this);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(ra4 ra4Var) {
        visitChildren(ra4Var);
    }

    @Override // defpackage.r5
    public void visitChildren(jxa jxaVar) {
        jxa firstChild = jxaVar.getFirstChild();
        while (firstChild != null) {
            jxa next = firstChild.getNext();
            this.a.render(firstChild);
            firstChild = next;
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(s41 s41Var) {
        this.b.write((char) 171);
        visitChildren(s41Var);
        this.b.write((char) 187);
        writeEndOfLineIfNeeded(s41Var, null);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(rf1 rf1Var) {
        if (this.c != null) {
            writeEndOfLine();
        }
        this.c = new sf1(this.c, rf1Var);
        visitChildren(rf1Var);
        writeEndOfLineIfNeeded(rf1Var, null);
        if (this.c.getParent() != null) {
            this.c = this.c.getParent();
        } else {
            this.c = null;
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(a42 a42Var) {
        this.b.write('\"');
        this.b.write(a42Var.getLiteral());
        this.b.write('\"');
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(ff5 ff5Var) {
        if (this.a.stripNewlines()) {
            this.b.writeStripped(ff5Var.getLiteral());
            writeEndOfLineIfNeeded(ff5Var, null);
        } else {
            this.b.write(ff5Var.getLiteral());
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(g47 g47Var) {
        writeEndOfLineIfNeeded(g47Var, null);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(f67 f67Var) {
        visitChildren(f67Var);
        writeEndOfLineIfNeeded(f67Var, ':');
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(p7g p7gVar) {
        if (!this.a.stripNewlines()) {
            this.b.write("***");
        }
        writeEndOfLineIfNeeded(p7gVar, null);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(q97 q97Var) {
        writeText(q97Var.getLiteral());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(l97 l97Var) {
        writeText(l97Var.getLiteral());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(rf7 rf7Var) {
        writeLink(rf7Var, rf7Var.getTitle(), rf7Var.getDestination());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(an7 an7Var) {
        if (this.a.stripNewlines()) {
            this.b.writeStripped(an7Var.getLiteral());
            writeEndOfLineIfNeeded(an7Var, null);
        } else {
            this.b.write(an7Var.getLiteral());
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(cu8 cu8Var) {
        writeLink(cu8Var, cu8Var.getTitle(), cu8Var.getDestination());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(hw8 hw8Var) {
        fw8 fw8Var = this.c;
        if (fw8Var != null && (fw8Var instanceof uqb)) {
            uqb uqbVar = (uqb) fw8Var;
            String indent = this.a.stripNewlines() ? "" : uqbVar.getIndent();
            this.b.write(indent + uqbVar.getCounter() + uqbVar.getDelimiter() + f.z);
            visitChildren(hw8Var);
            writeEndOfLineIfNeeded(hw8Var, null);
            uqbVar.increaseCounter();
            return;
        }
        if (fw8Var == null || !(fw8Var instanceof sf1)) {
            return;
        }
        sf1 sf1Var = (sf1) fw8Var;
        if (!this.a.stripNewlines()) {
            this.b.write(sf1Var.getIndent() + sf1Var.getMarker() + f.z);
        }
        visitChildren(hw8Var);
        writeEndOfLineIfNeeded(hw8Var, null);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(tqb tqbVar) {
        if (this.c != null) {
            writeEndOfLine();
        }
        this.c = new uqb(this.c, tqbVar);
        visitChildren(tqbVar);
        writeEndOfLineIfNeeded(tqbVar, null);
        if (this.c.getParent() != null) {
            this.c = this.c.getParent();
        } else {
            this.c = null;
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(jwb jwbVar) {
        visitChildren(jwbVar);
        if (jwbVar.getParent() == null || (jwbVar.getParent() instanceof ra4)) {
            writeEndOfLineIfNeeded(jwbVar, null);
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(f8f f8fVar) {
        writeEndOfLineIfNeeded(f8fVar, null);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(y0g y0gVar) {
        writeText(y0gVar.getLiteral());
    }
}
