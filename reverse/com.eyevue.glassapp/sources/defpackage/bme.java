package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class bme implements jd5<ame> {
    public final b0d<kme> a;

    public bme(b0d<kme> b0dVar) {
        this.a = b0dVar;
    }

    public static bme create(b0d<kme> b0dVar) {
        return new bme(b0dVar);
    }

    public static ame newInstance(kme kmeVar) {
        return new ame(kmeVar);
    }

    @Override // defpackage.b0d
    public ame get() {
        return newInstance(this.a.get());
    }
}
