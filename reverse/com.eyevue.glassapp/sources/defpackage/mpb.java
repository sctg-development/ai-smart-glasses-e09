package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class mpb {
    public static final int a = 0;

    public static /* synthetic */ String toDebugString$default(mpb mpbVar, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toDebugString");
        }
        if ((i & 1) != 0) {
            str = ou6.a.d;
        }
        return mpbVar.toDebugString(str);
    }

    @dza
    public abstract String toDebugString(@dza String str);
}
