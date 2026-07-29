package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qta implements ota {
    public static final int d = 8;

    @dza
    public final View a;

    @dza
    public final zta b;

    @dza
    public final int[] c;

    public qta(@dza View view) {
        this.a = view;
        zta ztaVar = new zta(view);
        ztaVar.setNestedScrollingEnabled(true);
        this.b = ztaVar;
        this.c = new int[2];
        vfh.setNestedScrollingEnabled(view, true);
    }

    private final void interruptOngoingScrolls() {
        if (this.b.hasNestedScrollingParent(0)) {
            this.b.stopNestedScroll(0);
        }
        if (this.b.hasNestedScrollingParent(1)) {
            this.b.stopNestedScroll(1);
        }
    }

    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        if (!this.b.dispatchNestedFling(rta.toViewVelocity(kch.m2580getXimpl(j2)), rta.toViewVelocity(kch.m2581getYimpl(j2)), true)) {
            j2 = kch.b.m2591getZero9UxMQ8M();
        }
        interruptOngoingScrolls();
        return kch.m2571boximpl(j2);
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        if (!this.b.startNestedScroll(rta.m4195getScrollAxesk4lQ0M(j2), rta.m4197toViewTypeGyEprt8(i))) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        q70.fill$default(this.c, 0, 0, 0, 6, (Object) null);
        this.b.dispatchNestedScroll(rta.composeToViewOffset(kib.m2899getXimpl(j)), rta.composeToViewOffset(kib.m2900getYimpl(j)), rta.composeToViewOffset(kib.m2899getXimpl(j2)), rta.composeToViewOffset(kib.m2900getYimpl(j2)), null, rta.m4197toViewTypeGyEprt8(i), this.c);
        return rta.m4196toOffsetUv8p0NA(this.c, j2);
    }

    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo3807onPreFlingQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        if (!this.b.dispatchNestedPreFling(rta.toViewVelocity(kch.m2580getXimpl(j)), rta.toViewVelocity(kch.m2581getYimpl(j)))) {
            j = kch.b.m2591getZero9UxMQ8M();
        }
        interruptOngoingScrolls();
        return kch.m2571boximpl(j);
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo3808onPreScrollOzD1aCk(long j, int i) {
        if (!this.b.startNestedScroll(rta.m4195getScrollAxesk4lQ0M(j), rta.m4197toViewTypeGyEprt8(i))) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        q70.fill$default(this.c, 0, 0, 0, 6, (Object) null);
        this.b.dispatchNestedPreScroll(rta.composeToViewOffset(kib.m2899getXimpl(j)), rta.composeToViewOffset(kib.m2900getYimpl(j)), this.c, null, rta.m4197toViewTypeGyEprt8(i));
        return rta.m4196toOffsetUv8p0NA(this.c, j);
    }
}
