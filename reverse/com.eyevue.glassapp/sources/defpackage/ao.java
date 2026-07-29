package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ao {
    public static final int b = 8;
    public int a;

    public ao(int i) {
        this.a = i;
    }

    public final int getLocation$runtime_release() {
        return this.a;
    }

    public final boolean getValid() {
        return this.a != Integer.MIN_VALUE;
    }

    public final void setLocation$runtime_release(int i) {
        this.a = i;
    }

    public final int toIndexFor(@dza d5f d5fVar) {
        return d5fVar.anchorIndex(this);
    }

    @dza
    public String toString() {
        return super.toString() + "{ location = " + this.a + " }";
    }

    public final int toIndexFor(@dza g5f g5fVar) {
        return g5fVar.anchorIndex(this);
    }
}
