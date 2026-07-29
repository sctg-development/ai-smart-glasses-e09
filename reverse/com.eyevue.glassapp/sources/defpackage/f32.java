package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f32 {

    @dza
    public static final String a = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    @dza
    public static final e32 asCloseable(@dza r13 r13Var) {
        t08.checkNotNullParameter(r13Var, "<this>");
        return new e32(r13Var);
    }

    @dza
    public static final e32 createViewModelScope() {
        y03 immediate;
        try {
            immediate = g84.getMain().getImmediate();
        } catch (bza unused) {
            immediate = tr4.a;
        } catch (IllegalStateException unused2) {
            immediate = tr4.a;
        }
        return new e32(immediate.plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
    }
}
