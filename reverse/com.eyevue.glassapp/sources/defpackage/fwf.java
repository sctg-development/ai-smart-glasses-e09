package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class fwf extends jwf {
    public final z97 a;
    public final s97 b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rvf.a.values().length];
            a = iArr;
            try {
                iArr[rvf.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[rvf.a.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[rvf.a.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public fwf(s97 s97Var) {
        this.a = s97Var.getWriter();
        this.b = s97Var;
    }

    private static String getAlignValue(rvf.a aVar) {
        int i = a.a[aVar.ordinal()];
        if (i == 1) {
            return itg.m0;
        }
        if (i == 2) {
            return itg.n0;
        }
        if (i == 3) {
            return itg.o0;
        }
        throw new IllegalStateException("Unknown alignment: " + aVar);
    }

    private Map<String, String> getAttributes(jxa jxaVar, String str) {
        return this.b.extendAttributes(jxaVar, str, Collections.emptyMap());
    }

    private Map<String, String> getCellAttributes(rvf rvfVar, String str) {
        return rvfVar.getAlignment() != null ? this.b.extendAttributes(rvfVar, str, Collections.singletonMap("align", getAlignValue(rvfVar.getAlignment()))) : this.b.extendAttributes(rvfVar, str, Collections.emptyMap());
    }

    private void renderChildren(jxa jxaVar) {
        jxa firstChild = jxaVar.getFirstChild();
        while (firstChild != null) {
            jxa next = firstChild.getNext();
            this.b.render(firstChild);
            firstChild = next;
        }
    }

    @Override // defpackage.jwf
    public void a(ovf ovfVar) {
        this.a.line();
        this.a.tag("table", getAttributes(ovfVar, "table"));
        renderChildren(ovfVar);
        this.a.tag("/table");
        this.a.line();
    }

    @Override // defpackage.jwf
    public void b(qvf qvfVar) {
        this.a.line();
        this.a.tag("tbody", getAttributes(qvfVar, "tbody"));
        renderChildren(qvfVar);
        this.a.tag("/tbody");
        this.a.line();
    }

    @Override // defpackage.jwf
    public void c(rvf rvfVar) {
        String str = rvfVar.isHeader() ? dpg.k : "td";
        this.a.line();
        this.a.tag(str, getCellAttributes(rvfVar, str));
        renderChildren(rvfVar);
        this.a.tag(rc4.b + str);
        this.a.line();
    }

    @Override // defpackage.jwf
    public void d(ewf ewfVar) {
        this.a.line();
        this.a.tag("thead", getAttributes(ewfVar, "thead"));
        renderChildren(ewfVar);
        this.a.tag("/thead");
        this.a.line();
    }

    @Override // defpackage.jwf
    public void e(kwf kwfVar) {
        this.a.line();
        this.a.tag("tr", getAttributes(kwfVar, "tr"));
        renderChildren(kwfVar);
        this.a.tag("/tr");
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
