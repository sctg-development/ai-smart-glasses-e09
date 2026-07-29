package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface hkc {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final hkc b = lkc.getPointerIconDefault();

        @dza
        public static final hkc c = lkc.getPointerIconCrosshair();

        @dza
        public static final hkc d = lkc.getPointerIconText();

        @dza
        public static final hkc e = lkc.getPointerIconHand();

        private a() {
        }

        @dza
        public final hkc getCrosshair() {
            return c;
        }

        @dza
        public final hkc getDefault() {
            return b;
        }

        @dza
        public final hkc getHand() {
            return e;
        }

        @dza
        public final hkc getText() {
            return d;
        }
    }
}
