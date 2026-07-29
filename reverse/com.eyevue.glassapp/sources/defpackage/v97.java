package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class v97 implements ljd {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final List<zb0> d;
    public final List<t97> e;

    public class a implements t97 {
        public a() {
        }

        @Override // defpackage.t97
        public vxa create(s97 s97Var) {
            return new d03(s97Var);
        }
    }

    public static class b {
        public String a = "\n";
        public boolean b = false;
        public boolean c = false;
        public List<zb0> d = new ArrayList();
        public List<t97> e = new ArrayList();

        public b attributeProviderFactory(zb0 zb0Var) {
            if (zb0Var == null) {
                throw new NullPointerException("attributeProviderFactory must not be null");
            }
            this.d.add(zb0Var);
            return this;
        }

        public v97 build() {
            return new v97(this, null);
        }

        public b escapeHtml(boolean z) {
            this.b = z;
            return this;
        }

        public b extensions(Iterable<? extends k75> iterable) {
            if (iterable == null) {
                throw new NullPointerException("extensions must not be null");
            }
            for (k75 k75Var : iterable) {
                if (k75Var instanceof c) {
                    ((c) k75Var).extend(this);
                }
            }
            return this;
        }

        public b nodeRendererFactory(t97 t97Var) {
            if (t97Var == null) {
                throw new NullPointerException("nodeRendererFactory must not be null");
            }
            this.e.add(t97Var);
            return this;
        }

        public b percentEncodeUrls(boolean z) {
            this.c = z;
            return this;
        }

        public b softbreak(String str) {
            this.a = str;
            return this;
        }
    }

    public interface c extends k75 {
        void extend(b bVar);
    }

    public class d implements s97, yb0 {
        public final z97 a;
        public final List<xb0> b;
        public final wxa c;

        public /* synthetic */ d(v97 v97Var, z97 z97Var, a aVar) {
            this(z97Var);
        }

        private void setCustomAttributes(jxa jxaVar, String str, Map<String, String> map) {
            Iterator<xb0> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().setAttributes(jxaVar, str, map);
            }
        }

        @Override // defpackage.s97
        public String encodeUrl(String str) {
            return v97.this.c ? hx4.percentEncodeUrl(str) : str;
        }

        @Override // defpackage.s97
        public Map<String, String> extendAttributes(jxa jxaVar, String str, Map<String, String> map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            setCustomAttributes(jxaVar, str, linkedHashMap);
            return linkedHashMap;
        }

        @Override // defpackage.s97
        public String getSoftbreak() {
            return v97.this.a;
        }

        @Override // defpackage.s97
        public z97 getWriter() {
            return this.a;
        }

        @Override // defpackage.s97
        public void render(jxa jxaVar) {
            this.c.render(jxaVar);
        }

        @Override // defpackage.s97
        public boolean shouldEscapeHtml() {
            return v97.this.b;
        }

        private d(z97 z97Var) {
            this.c = new wxa();
            this.a = z97Var;
            this.b = new ArrayList(v97.this.d.size());
            Iterator it = v97.this.d.iterator();
            while (it.hasNext()) {
                this.b.add(((zb0) it.next()).create(this));
            }
            for (int size = v97.this.e.size() - 1; size >= 0; size--) {
                this.c.add(((t97) v97.this.e.get(size)).create(this));
            }
        }
    }

    public /* synthetic */ v97(b bVar, a aVar) {
        this(bVar);
    }

    public static b builder() {
        return new b();
    }

    @Override // defpackage.ljd
    public void render(jxa jxaVar, Appendable appendable) {
        if (jxaVar == null) {
            throw new NullPointerException("node must not be null");
        }
        new d(this, new z97(appendable), null).render(jxaVar);
    }

    private v97(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = new ArrayList(bVar.d);
        ArrayList arrayList = new ArrayList(bVar.e.size() + 1);
        this.e = arrayList;
        arrayList.addAll(bVar.e);
        arrayList.add(new a());
    }

    @Override // defpackage.ljd
    public String render(jxa jxaVar) {
        if (jxaVar != null) {
            StringBuilder sb = new StringBuilder();
            render(jxaVar, sb);
            return sb.toString();
        }
        throw new NullPointerException("node must not be null");
    }
}
