package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class lme implements jd5<kme> {
    public final b0d<kbg> a;
    public final b0d<q9h> b;

    public lme(b0d<kbg> b0dVar, b0d<q9h> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static lme create(b0d<kbg> b0dVar, b0d<q9h> b0dVar2) {
        return new lme(b0dVar, b0dVar2);
    }

    public static kme newInstance(kbg kbgVar, q9h q9hVar) {
        return new kme(kbgVar, q9hVar);
    }

    @Override // defpackage.b0d
    public kme get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
