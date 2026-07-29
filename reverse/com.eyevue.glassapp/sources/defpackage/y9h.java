package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class y9h {
    public static final int b = 8;

    @k1b
    public gm6<? super y9h, u1h> a;

    public /* synthetic */ y9h(oo3 oo3Var) {
        this();
    }

    public abstract void draw(@dza wh4 wh4Var);

    @k1b
    public gm6<y9h, u1h> getInvalidateListener$ui_release() {
        return this.a;
    }

    public final void invalidate() {
        gm6<y9h, u1h> invalidateListener$ui_release = getInvalidateListener$ui_release();
        if (invalidateListener$ui_release != null) {
            invalidateListener$ui_release.invoke(this);
        }
    }

    public void setInvalidateListener$ui_release(@k1b gm6<? super y9h, u1h> gm6Var) {
        this.a = gm6Var;
    }

    private y9h() {
    }
}
