package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class c78 {
    public static final int e = -1;
    public static final int f = 0;
    public static final int g = 1;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 4;

    @dza
    public static final usf a = new usf("COMPLETING_ALREADY");

    @dza
    @cb8
    public static final usf b = new usf("COMPLETING_WAITING_CHILDREN");

    @dza
    public static final usf c = new usf("COMPLETING_RETRY");

    @dza
    public static final usf d = new usf("TOO_LATE_TO_CANCEL");

    @dza
    public static final usf h = new usf("SEALED");

    @dza
    public static final kr4 i = new kr4(false);

    @dza
    public static final kr4 j = new kr4(true);

    @k1b
    public static final Object boxIncomplete(@k1b Object obj) {
        return obj instanceof tm7 ? new wm7((tm7) obj) : obj;
    }

    @k1b
    public static final Object unboxState(@k1b Object obj) {
        tm7 tm7Var;
        wm7 wm7Var = obj instanceof wm7 ? (wm7) obj : null;
        return (wm7Var == null || (tm7Var = wm7Var.a) == null) ? obj : tm7Var;
    }
}
