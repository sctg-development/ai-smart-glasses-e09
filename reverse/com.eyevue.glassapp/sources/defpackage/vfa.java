package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MissingMainCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class vfa extends wd9 implements pw3 {

    @k1b
    public final Throwable c;

    @k1b
    public final String d;

    public /* synthetic */ vfa(Throwable th, String str, int i, oo3 oo3Var) {
        this(th, (i & 2) != 0 ? null : str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    private final Void missing() {
        String str;
        if (this.c == null) {
            zd9.throwMissingMainDispatcherException();
            throw new bg8();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.d;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.c);
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return pw3.a.delay(this, j, uy2Var);
    }

    @Override // defpackage.wd9
    @dza
    public wd9 getImmediate() {
        return this;
    }

    @Override // defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        missing();
        throw new bg8();
    }

    @Override // defpackage.g13
    public boolean isDispatchNeeded(@dza y03 y03Var) {
        missing();
        throw new bg8();
    }

    @Override // defpackage.wd9, defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        missing();
        throw new bg8();
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo4860scheduleResumeAfterDelay(long j, ko1 ko1Var) {
        scheduleResumeAfterDelay(j, (ko1<? super u1h>) ko1Var);
    }

    @Override // defpackage.wd9, defpackage.g13
    @dza
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.c != null) {
            str = ", cause=" + this.c;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(g2.l);
        return sb.toString();
    }

    public vfa(@k1b Throwable th, @k1b String str) {
        this.c = th;
        this.d = str;
    }

    @Override // defpackage.g13
    @dza
    /* JADX INFO: renamed from: dispatch, reason: merged with bridge method [inline-methods] */
    public Void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        missing();
        throw new bg8();
    }

    @dza
    public Void scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        missing();
        throw new bg8();
    }
}
