package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class ukc {
    public static final int c = 8;

    @k1b
    public ri8 a;
    public boolean b;

    public static /* synthetic */ void getShareWithSiblings$annotations() {
    }

    public boolean getInterceptOutOfBoundsChildEvents() {
        return false;
    }

    @k1b
    public final ri8 getLayoutCoordinates$ui_release() {
        return this.a;
    }

    public boolean getShareWithSiblings() {
        return false;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m4670getSizeYbymL2g() {
        ri8 ri8Var = this.a;
        return ri8Var != null ? ri8Var.mo1626getSizeYbymL2g() : xu7.b.m5253getZeroYbymL2g();
    }

    public final boolean isAttached$ui_release() {
        return this.b;
    }

    public abstract void onCancel();

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public abstract void mo910onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j);

    public final void setAttached$ui_release(boolean z) {
        this.b = z;
    }

    public final void setLayoutCoordinates$ui_release(@k1b ri8 ri8Var) {
        this.a = ri8Var;
    }
}
