package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class nwf extends jwf {
    public final m1g a;
    public final j1g b;

    public nwf(j1g j1gVar) {
        this.a = j1gVar.getWriter();
        this.b = j1gVar;
    }

    private void renderChildren(jxa jxaVar) {
        jxa firstChild = jxaVar.getFirstChild();
        while (firstChild != null) {
            jxa next = firstChild.getNext();
            if ((firstChild instanceof rvf) && next == null) {
                renderLastCell((rvf) firstChild);
            } else {
                this.b.render(firstChild);
            }
            firstChild = next;
        }
    }

    private void renderLastCell(rvf rvfVar) {
        renderChildren(rvfVar);
    }

    @Override // defpackage.jwf
    public void a(ovf ovfVar) {
        renderChildren(ovfVar);
        if (ovfVar.getNext() != null) {
            this.a.write("\n");
        }
    }

    @Override // defpackage.jwf
    public void b(qvf qvfVar) {
        renderChildren(qvfVar);
    }

    @Override // defpackage.jwf
    public void c(rvf rvfVar) {
        renderChildren(rvfVar);
        this.a.write('|');
        this.a.whitespace();
    }

    @Override // defpackage.jwf
    public void d(ewf ewfVar) {
        renderChildren(ewfVar);
    }

    @Override // defpackage.jwf
    public void e(kwf kwfVar) {
        this.a.line();
        renderChildren(kwfVar);
        this.a.line();
    }

    @Override // defpackage.jwf, defpackage.vxa
    public /* bridge */ /* synthetic */ Set getNodeTypes() {
        return super.getNodeTypes();
    }

    @Override // defpackage.jwf, defpackage.vxa
    public /* bridge */ /* synthetic */ void render(jxa jxaVar) {
        super.render(jxaVar);
    }
}
