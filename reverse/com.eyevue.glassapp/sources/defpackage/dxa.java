package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class dxa implements jwd.f {

    public class a implements im6<jwd.f.a, c4b<jwd.f.a>> {
        public a() {
        }

        @Override // defpackage.im6
        public c4b<jwd.f.a> apply(jwd.f.a aVar) {
            return c4b.error(aVar.getCause());
        }
    }

    @Override // defpackage.wfb
    /* JADX INFO: renamed from: apply */
    public deb<jwd.f.a> apply2(c4b<jwd.f.a> c4bVar) {
        return c4bVar.flatMap(new a());
    }
}
