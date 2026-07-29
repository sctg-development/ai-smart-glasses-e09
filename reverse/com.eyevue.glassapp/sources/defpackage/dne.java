package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class dne implements jd5<cne> {
    public final b0d<gre> a;

    public dne(b0d<gre> b0dVar) {
        this.a = b0dVar;
    }

    public static dne create(b0d<gre> b0dVar) {
        return new dne(b0dVar);
    }

    public static cne newInstance(gre greVar) {
        return new cne(greVar);
    }

    @Override // defpackage.b0d
    public cne get() {
        return newInstance(this.a.get());
    }
}
