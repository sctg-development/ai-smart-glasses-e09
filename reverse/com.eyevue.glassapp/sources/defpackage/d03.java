package defpackage;

import com.blankj.utilcode.util.f;
import com.watchfun.voicenotes.CommonWebViewActivity;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class d03 extends r5 implements vxa {
    public final s97 a;
    public final z97 b;

    public static class b extends r5 {
        public final StringBuilder a;

        private b() {
            this.a = new StringBuilder();
        }

        public String a() {
            return this.a.toString();
        }

        @Override // defpackage.r5, defpackage.pkh
        public void visit(y0g y0gVar) {
            this.a.append(y0gVar.getLiteral());
        }

        @Override // defpackage.r5, defpackage.pkh
        public void visit(f8f f8fVar) {
            this.a.append('\n');
        }

        @Override // defpackage.r5, defpackage.pkh
        public void visit(g47 g47Var) {
            this.a.append('\n');
        }
    }

    public d03(s97 s97Var) {
        this.a = s97Var;
        this.b = s97Var.getWriter();
    }

    private Map<String, String> getAttrs(jxa jxaVar, String str) {
        return getAttrs(jxaVar, str, Collections.emptyMap());
    }

    private boolean isInTightList(jwb jwbVar) {
        jxa parent;
        f41 parent2 = jwbVar.getParent();
        if (parent2 == null || (parent = parent2.getParent()) == null || !(parent instanceof iv8)) {
            return false;
        }
        return ((iv8) parent).isTight();
    }

    private void renderCodeBlock(String str, jxa jxaVar, Map<String, String> map) {
        this.b.line();
        this.b.tag("pre", getAttrs(jxaVar, "pre"));
        this.b.tag(ax4.e, getAttrs(jxaVar, ax4.e, map));
        this.b.text(str);
        this.b.tag("/code");
        this.b.tag("/pre");
        this.b.line();
    }

    private void renderListBlock(iv8 iv8Var, String str, Map<String, String> map) {
        this.b.line();
        this.b.tag(str, map);
        this.b.line();
        visitChildren(iv8Var);
        this.b.line();
        this.b.tag(tqh.j + str);
        this.b.line();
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

    private Map<String, String> getAttrs(jxa jxaVar, String str, Map<String, String> map) {
        return this.a.extendAttributes(jxaVar, str, map);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(f67 f67Var) {
        String str = w32.g + f67Var.getLevel();
        this.b.line();
        this.b.tag(str, getAttrs(f67Var, str));
        visitChildren(f67Var);
        this.b.tag(tqh.j + str);
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(jwb jwbVar) {
        boolean zIsInTightList = isInTightList(jwbVar);
        if (!zIsInTightList) {
            this.b.line();
            this.b.tag("p", getAttrs(jwbVar, "p"));
        }
        visitChildren(jwbVar);
        if (zIsInTightList) {
            return;
        }
        this.b.tag("/p");
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(s41 s41Var) {
        this.b.line();
        this.b.tag("blockquote", getAttrs(s41Var, "blockquote"));
        this.b.line();
        visitChildren(s41Var);
        this.b.line();
        this.b.tag("/blockquote");
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(rf1 rf1Var) {
        renderListBlock(rf1Var, "ul", getAttrs(rf1Var, "ul"));
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(ff5 ff5Var) {
        String literal = ff5Var.getLiteral();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String info = ff5Var.getInfo();
        if (info != null && !info.isEmpty()) {
            int iIndexOf = info.indexOf(f.z);
            if (iIndexOf != -1) {
                info = info.substring(0, iIndexOf);
            }
            linkedHashMap.put("class", "language-" + info);
        }
        renderCodeBlock(literal, ff5Var, linkedHashMap);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(l97 l97Var) {
        this.b.line();
        if (this.a.shouldEscapeHtml()) {
            this.b.tag("p", getAttrs(l97Var, "p"));
            this.b.text(l97Var.getLiteral());
            this.b.tag("/p");
        } else {
            this.b.raw(l97Var.getLiteral());
        }
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(p7g p7gVar) {
        this.b.line();
        this.b.tag("hr", getAttrs(p7gVar, "hr"), true);
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(an7 an7Var) {
        renderCodeBlock(an7Var.getLiteral(), an7Var, Collections.emptyMap());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(cu8 cu8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("href", this.a.encodeUrl(cu8Var.getDestination()));
        if (cu8Var.getTitle() != null) {
            linkedHashMap.put(CommonWebViewActivity.N, cu8Var.getTitle());
        }
        this.b.tag("a", getAttrs(cu8Var, "a", linkedHashMap));
        visitChildren(cu8Var);
        this.b.tag("/a");
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(hw8 hw8Var) {
        this.b.tag(gh9.k, getAttrs(hw8Var, gh9.k));
        visitChildren(hw8Var);
        this.b.tag("/li");
        this.b.line();
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(tqb tqbVar) {
        int startNumber = tqbVar.getStartNumber();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (startNumber != 1) {
            linkedHashMap.put("start", String.valueOf(startNumber));
        }
        renderListBlock(tqbVar, "ol", getAttrs(tqbVar, "ol", linkedHashMap));
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(rf7 rf7Var) {
        String strEncodeUrl = this.a.encodeUrl(rf7Var.getDestination());
        b bVar = new b();
        rf7Var.accept(bVar);
        String strA = bVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("src", strEncodeUrl);
        linkedHashMap.put("alt", strA);
        if (rf7Var.getTitle() != null) {
            linkedHashMap.put(CommonWebViewActivity.N, rf7Var.getTitle());
        }
        this.b.tag("img", getAttrs(rf7Var, "img", linkedHashMap), true);
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(dr4 dr4Var) {
        this.b.tag(bj7.b, getAttrs(dr4Var, bj7.b));
        visitChildren(dr4Var);
        this.b.tag("/em");
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(vmf vmfVar) {
        this.b.tag("strong", getAttrs(vmfVar, "strong"));
        visitChildren(vmfVar);
        this.b.tag("/strong");
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(y0g y0gVar) {
        this.b.text(y0gVar.getLiteral());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(a42 a42Var) {
        this.b.tag(ax4.e, getAttrs(a42Var, ax4.e));
        this.b.text(a42Var.getLiteral());
        this.b.tag("/code");
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(q97 q97Var) {
        if (this.a.shouldEscapeHtml()) {
            this.b.text(q97Var.getLiteral());
        } else {
            this.b.raw(q97Var.getLiteral());
        }
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(f8f f8fVar) {
        this.b.raw(this.a.getSoftbreak());
    }

    @Override // defpackage.r5, defpackage.pkh
    public void visit(g47 g47Var) {
        this.b.tag("br", getAttrs(g47Var, "br"), true);
        this.b.line();
    }
}
