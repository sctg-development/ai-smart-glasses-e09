package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.sessions.LocalOverrideSettingsProvider", "com.google.firebase.sessions.RemoteSettingsProvider"})
public final class fne implements jd5<ene> {
    public final b0d<ooe> a;
    public final b0d<ooe> b;

    public fne(b0d<ooe> b0dVar, b0d<ooe> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static fne create(b0d<ooe> b0dVar, b0d<ooe> b0dVar2) {
        return new fne(b0dVar, b0dVar2);
    }

    public static ene newInstance(ooe ooeVar, ooe ooeVar2) {
        return new ene(ooeVar, ooeVar2);
    }

    @Override // defpackage.b0d
    public ene get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
