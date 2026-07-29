package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class qwf implements x0c.c, v97.c, l1g.d {

    public class a implements t97 {
        public a() {
        }

        @Override // defpackage.t97
        public vxa create(s97 s97Var) {
            return new fwf(s97Var);
        }
    }

    public class b implements k1g {
        public b() {
        }

        @Override // defpackage.k1g
        public vxa create(j1g j1gVar) {
            return new nwf(j1gVar);
        }
    }

    private qwf() {
    }

    public static k75 create() {
        return new qwf();
    }

    @Override // x0c.c
    public void extend(x0c.a aVar) {
        aVar.customBlockParserFactory(new pvf.b());
    }

    @Override // v97.c
    public void extend(v97.b bVar) {
        bVar.nodeRendererFactory(new a());
    }

    @Override // l1g.d
    public void extend(l1g.b bVar) {
        bVar.nodeRendererFactory(new b());
    }
}
