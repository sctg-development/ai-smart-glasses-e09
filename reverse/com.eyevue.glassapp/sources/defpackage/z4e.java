package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d
@ee3
@h8e
public final class z4e implements ld5<y4e> {

    public static final class a {
        public static final z4e a = new z4e();

        private a() {
        }
    }

    public static z4e create() {
        return a.a;
    }

    public static y4e newInstance() {
        return new y4e();
    }

    @Override // defpackage.c0d
    public y4e get() {
        return newInstance();
    }
}
