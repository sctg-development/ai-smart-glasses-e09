package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v8e {

    @dza
    public final see a;
    public final int b;

    @dza
    public final ru7 c;

    @dza
    public final ri8 d;

    public v8e(@dza see seeVar, int i, @dza ru7 ru7Var, @dza ri8 ri8Var) {
        this.a = seeVar;
        this.b = i;
        this.c = ru7Var;
        this.d = ri8Var;
    }

    @dza
    public final ri8 getCoordinates() {
        return this.d;
    }

    public final int getDepth() {
        return this.b;
    }

    @dza
    public final see getNode() {
        return this.a;
    }

    @dza
    public final ru7 getViewportBoundsInWindow() {
        return this.c;
    }

    @dza
    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + ')';
    }
}
