package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class sx4 implements jd5<qx4> {
    public final b0d<zzc<nqg>> a;

    public sx4(b0d<zzc<nqg>> b0dVar) {
        this.a = b0dVar;
    }

    public static sx4 create(b0d<zzc<nqg>> b0dVar) {
        return new sx4(b0dVar);
    }

    public static qx4 newInstance(zzc<nqg> zzcVar) {
        return new qx4(zzcVar);
    }

    @Override // defpackage.b0d
    public qx4 get() {
        return newInstance(this.a.get());
    }
}
