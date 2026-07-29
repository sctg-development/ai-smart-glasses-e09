package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d
@ee3
@h8e
public final class vsa implements ld5<usa> {

    public static final class a {
        public static final vsa a = new vsa();

        private a() {
        }
    }

    public static vsa create() {
        return a.a;
    }

    public static usa newInstance() {
        return new usa();
    }

    @Override // defpackage.c0d
    public usa get() {
        return newInstance();
    }
}
