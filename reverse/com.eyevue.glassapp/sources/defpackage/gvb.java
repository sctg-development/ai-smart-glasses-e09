package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface gvb {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        public final gvb atMost(int i) {
            if (i >= 0) {
                return new ivb(i);
            }
            throw new IllegalArgumentException(("pages should be greater than or equal to 0. You have used " + i + jo7.c).toString());
        }
    }

    int calculateTargetPage(int i, int i2, float f, int i3, int i4);
}
