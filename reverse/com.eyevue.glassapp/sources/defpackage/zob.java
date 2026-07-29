package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
public interface zob {

    @fpd({fpd.a.LIBRARY_GROUP})
    @nrf({"SyntheticAccessor"})
    public static final b.c a;

    @fpd({fpd.a.LIBRARY_GROUP})
    @nrf({"SyntheticAccessor"})
    public static final b.C0821b b;

    public static abstract class b {

        public static final class a extends b {
            public final Throwable a;

            public a(@kya Throwable exception) {
                this.a = exception;
            }

            @kya
            public Throwable getThrowable() {
                return this.a;
            }

            @kya
            public String toString() {
                return String.format("FAILURE (%s)", this.a.getMessage());
            }
        }

        /* JADX INFO: renamed from: zob$b$b, reason: collision with other inner class name */
        public static final class C0821b extends b {
            @kya
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0821b() {
            }
        }

        public static final class c extends b {
            @kya
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public b() {
        }
    }

    static {
        a = new b.c();
        b = new b.C0821b();
    }

    @kya
    lx8<b.c> getResult();

    @kya
    q<b> getState();
}
