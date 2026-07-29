package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class jdf implements u13 {

    @k1b
    public final u13 a;

    @dza
    public final StackTraceElement b;

    public jdf(@k1b u13 u13Var, @dza StackTraceElement stackTraceElement) {
        this.a = u13Var;
        this.b = stackTraceElement;
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        return this.a;
    }

    @Override // defpackage.u13
    @dza
    public StackTraceElement getStackTraceElement() {
        return this.b;
    }
}
