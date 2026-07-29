package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CompletedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,701:1\n1#2:702\n*E\n"})
public final class vi2<R> {

    @cb8
    public final R a;

    @cb8
    @k1b
    public final ao1 b;

    @cb8
    @k1b
    public final an6<Throwable, R, y03, u1h> c;

    @cb8
    @k1b
    public final Object d;

    @cb8
    @k1b
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public vi2(R r, @k1b ao1 ao1Var, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var, @k1b Object obj, @k1b Throwable th) {
        this.a = r;
        this.b = ao1Var;
        this.c = an6Var;
        this.d = obj;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ vi2 copy$default(vi2 vi2Var, Object obj, ao1 ao1Var, an6 an6Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = vi2Var.a;
        }
        if ((i & 2) != 0) {
            ao1Var = vi2Var.b;
        }
        ao1 ao1Var2 = ao1Var;
        if ((i & 4) != 0) {
            an6Var = vi2Var.c;
        }
        an6 an6Var2 = an6Var;
        if ((i & 8) != 0) {
            obj2 = vi2Var.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = vi2Var.e;
        }
        return vi2Var.copy(obj, ao1Var2, an6Var2, obj4, th);
    }

    public final R component1() {
        return this.a;
    }

    @k1b
    public final ao1 component2() {
        return this.b;
    }

    @k1b
    public final an6<Throwable, R, y03, u1h> component3() {
        return this.c;
    }

    @k1b
    public final Object component4() {
        return this.d;
    }

    @k1b
    public final Throwable component5() {
        return this.e;
    }

    @dza
    public final vi2<R> copy(R r, @k1b ao1 ao1Var, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var, @k1b Object obj, @k1b Throwable th) {
        return new vi2<>(r, ao1Var, an6Var, obj, th);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi2)) {
            return false;
        }
        vi2 vi2Var = (vi2) obj;
        return t08.areEqual(this.a, vi2Var.a) && t08.areEqual(this.b, vi2Var.b) && t08.areEqual(this.c, vi2Var.c) && t08.areEqual(this.d, vi2Var.d) && t08.areEqual(this.e, vi2Var.e);
    }

    public final boolean getCancelled() {
        return this.e != null;
    }

    public int hashCode() {
        R r = this.a;
        int iHashCode = (r == null ? 0 : r.hashCode()) * 31;
        ao1 ao1Var = this.b;
        int iHashCode2 = (iHashCode + (ao1Var == null ? 0 : ao1Var.hashCode())) * 31;
        an6<Throwable, R, y03, u1h> an6Var = this.c;
        int iHashCode3 = (iHashCode2 + (an6Var == null ? 0 : an6Var.hashCode())) * 31;
        Object obj = this.d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final void invokeHandlers(@dza mo1<?> mo1Var, @dza Throwable th) {
        ao1 ao1Var = this.b;
        if (ao1Var != null) {
            mo1Var.callCancelHandler(ao1Var, th);
        }
        an6<Throwable, R, y03, u1h> an6Var = this.c;
        if (an6Var != null) {
            mo1Var.callOnCancellation(an6Var, th, this.a);
        }
    }

    @dza
    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ vi2(Object obj, ao1 ao1Var, an6 an6Var, Object obj2, Throwable th, int i, oo3 oo3Var) {
        this(obj, (i & 2) != 0 ? null : ao1Var, (i & 4) != 0 ? null : an6Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
