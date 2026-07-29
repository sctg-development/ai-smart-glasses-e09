package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qz3(message = "Use PointerInputChange.isConsumed and PointerInputChange.consume() instead")
public final class ou2 {
    public static final int c = 8;
    public boolean a;
    public boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public ou2() {
        boolean z = false;
        this(z, z, 3, null);
    }

    @qz3(message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead.")
    public static /* synthetic */ void getDownChange$annotations() {
    }

    @qz3(message = "Partial consumption was deprecated. Use PointerEvent.isConsumed and PointerEvent.consume() instead.")
    public static /* synthetic */ void getPositionChange$annotations() {
    }

    public final boolean getDownChange() {
        return this.b;
    }

    public final boolean getPositionChange() {
        return this.a;
    }

    public final void setDownChange(boolean z) {
        this.b = z;
    }

    public final void setPositionChange(boolean z) {
        this.a = z;
    }

    public ou2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public /* synthetic */ ou2(boolean z, boolean z2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}
