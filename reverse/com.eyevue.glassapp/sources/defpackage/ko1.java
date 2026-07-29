package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = ux7.class)
public interface ko1<T> extends uy2<T> {

    public static final class a {
        public static /* synthetic */ boolean cancel$default(ko1 ko1Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return ko1Var.cancel(th);
        }

        public static /* synthetic */ Object tryResume$default(ko1 ko1Var, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i & 2) != 0) {
                obj2 = null;
            }
            return ko1Var.tryResume(obj, obj2);
        }
    }

    boolean cancel(@k1b Throwable th);

    @sx7
    void completeResume(@dza Object obj);

    @sx7
    void initCancellability();

    void invokeOnCancellation(@dza gm6<? super Throwable, u1h> gm6Var);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    <R extends T> void resume(R r, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var);

    @qz3(level = uz3.WARNING, message = "Use the overload that also accepts the `value` and the coroutine context in lambda", replaceWith = @bkd(expression = "resume(value) { cause, _, _ -> onCancellation(cause) }", imports = {}))
    void resume(T t, @k1b gm6<? super Throwable, u1h> gm6Var);

    @q55
    void resumeUndispatched(@dza g13 g13Var, T t);

    @q55
    void resumeUndispatchedWithException(@dza g13 g13Var, @dza Throwable th);

    @sx7
    @k1b
    Object tryResume(T t, @k1b Object obj);

    @sx7
    @k1b
    <R extends T> Object tryResume(R r, @k1b Object obj, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var);

    @sx7
    @k1b
    Object tryResumeWithException(@dza Throwable th);
}
