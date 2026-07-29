package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
@o1d
public final class d2e<T> implements uy2<T>, u13 {

    @dza
    public static final a b = new a(null);
    public static final AtomicReferenceFieldUpdater<d2e<?>, Object> c = AtomicReferenceFieldUpdater.newUpdater(d2e.class, Object.class, "result");

    @dza
    public final uy2<T> a;

    @k1b
    private volatile Object result;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private static /* synthetic */ void getRESULT$annotations() {
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d2e(@dza uy2<? super T> uy2Var, @k1b Object obj) {
        t08.checkNotNullParameter(uy2Var, "delegate");
        this.a = uy2Var;
        this.result = obj;
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<T> uy2Var = this.a;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return this.a.getContext();
    }

    @k1b
    @o1d
    public final Object getOrThrow() throws Throwable {
        Object obj = this.result;
        t13 t13Var = t13.UNDECIDED;
        if (obj == t13Var) {
            if (j4.a(c, this, t13Var, w08.getCOROUTINE_SUSPENDED())) {
                return w08.getCOROUTINE_SUSPENDED();
            }
            obj = this.result;
        }
        if (obj == t13.RESUMED) {
            return w08.getCOROUTINE_SUSPENDED();
        }
        if (obj instanceof lpd.b) {
            throw ((lpd.b) obj).a;
        }
        return obj;
    }

    @Override // defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        while (true) {
            Object obj2 = this.result;
            t13 t13Var = t13.UNDECIDED;
            if (obj2 == t13Var) {
                if (j4.a(c, this, t13Var, obj)) {
                    return;
                }
            } else {
                if (obj2 != w08.getCOROUTINE_SUSPENDED()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (j4.a(c, this, w08.getCOROUTINE_SUSPENDED(), t13.RESUMED)) {
                    this.a.resumeWith(obj);
                    return;
                }
            }
        }
    }

    @dza
    public String toString() {
        return "SafeContinuation for " + this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @o1d
    public d2e(@dza uy2<? super T> uy2Var) {
        this(uy2Var, t13.UNDECIDED);
        t08.checkNotNullParameter(uy2Var, "delegate");
    }
}
