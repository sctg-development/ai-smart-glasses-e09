package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Background"})
public final class eoe implements jd5<doe> {
    public final b0d<y03> a;
    public final b0d<kbg> b;
    public final b0d<sg3<xle>> c;

    public eoe(b0d<y03> b0dVar, b0d<kbg> b0dVar2, b0d<sg3<xle>> b0dVar3) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
    }

    public static eoe create(b0d<y03> b0dVar, b0d<kbg> b0dVar2, b0d<sg3<xle>> b0dVar3) {
        return new eoe(b0dVar, b0dVar2, b0dVar3);
    }

    public static doe newInstance(y03 y03Var, kbg kbgVar, sg3<xle> sg3Var) {
        return new doe(y03Var, kbgVar, sg3Var);
    }

    @Override // defpackage.b0d
    public doe get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
