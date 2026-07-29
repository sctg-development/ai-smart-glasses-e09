package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class ez7 implements ld5<dz7> {
    public final c0d<swd> a;

    public ez7(c0d<swd> c0dVar) {
        this.a = c0dVar;
    }

    public static ez7 create(c0d<swd> c0dVar) {
        return new ez7(c0dVar);
    }

    public static dz7 newInstance(swd swdVar) {
        return new dz7(swdVar);
    }

    @Override // defpackage.c0d
    public dz7 get() {
        return newInstance(this.a.get());
    }
}
