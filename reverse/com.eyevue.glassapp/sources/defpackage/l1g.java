package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class l1g implements ljd {
    public final boolean a;
    public final List<k1g> b;

    public class a implements k1g {
        public a() {
        }

        @Override // defpackage.k1g
        public vxa create(j1g j1gVar) {
            return new k03(j1gVar);
        }
    }

    public static class b {
        public boolean a = false;
        public List<k1g> b = new ArrayList();

        public l1g build() {
            return new l1g(this, null);
        }

        public b extensions(Iterable<? extends k75> iterable) {
            for (k75 k75Var : iterable) {
                if (k75Var instanceof d) {
                    ((d) k75Var).extend(this);
                }
            }
            return this;
        }

        public b nodeRendererFactory(k1g k1gVar) {
            this.b.add(k1gVar);
            return this;
        }

        public b stripNewlines(boolean z) {
            this.a = z;
            return this;
        }
    }

    public class c implements j1g {
        public final m1g a;
        public final wxa b;

        public /* synthetic */ c(l1g l1gVar, m1g m1gVar, a aVar) {
            this(m1gVar);
        }

        @Override // defpackage.j1g
        public m1g getWriter() {
            return this.a;
        }

        @Override // defpackage.j1g
        public void render(jxa jxaVar) {
            this.b.render(jxaVar);
        }

        @Override // defpackage.j1g
        public boolean stripNewlines() {
            return l1g.this.a;
        }

        private c(m1g m1gVar) {
            this.b = new wxa();
            this.a = m1gVar;
            for (int size = l1g.this.b.size() - 1; size >= 0; size--) {
                this.b.add(((k1g) l1g.this.b.get(size)).create(this));
            }
        }
    }

    public interface d extends k75 {
        void extend(b bVar);
    }

    public /* synthetic */ l1g(b bVar, a aVar) {
        this(bVar);
    }

    public static b builder() {
        return new b();
    }

    @Override // defpackage.ljd
    public void render(jxa jxaVar, Appendable appendable) {
        new c(this, new m1g(appendable), null).render(jxaVar);
    }

    private l1g(b bVar) {
        this.a = bVar.a;
        ArrayList arrayList = new ArrayList(bVar.b.size() + 1);
        this.b = arrayList;
        arrayList.addAll(bVar.b);
        arrayList.add(new a());
    }

    @Override // defpackage.ljd
    public String render(jxa jxaVar) {
        StringBuilder sb = new StringBuilder();
        render(jxaVar, sb);
        return sb.toString();
    }
}
