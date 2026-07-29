package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(28)
public final class igc implements hgc {

    @dza
    public static final igc b = new igc();
    public static final boolean c = false;
    public static final int d = 0;

    @ddf(parameters = 0)
    @smd(28)
    public static class a implements ggc {
        public static final int b = 8;

        @dza
        public final Magnifier a;

        public a(@dza Magnifier magnifier) {
            this.a = magnifier;
        }

        @Override // defpackage.ggc
        public void dismiss() {
            this.a.dismiss();
        }

        @dza
        public final Magnifier getMagnifier() {
            return this.a;
        }

        @Override // defpackage.ggc
        /* JADX INFO: renamed from: getSize-YbymL2g */
        public long mo1957getSizeYbymL2g() {
            return yu7.IntSize(this.a.getWidth(), this.a.getHeight());
        }

        @Override // defpackage.ggc
        /* JADX INFO: renamed from: update-Wko1d7g */
        public void mo1958updateWko1d7g(long j, long j2, float f) {
            this.a.show(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
        }

        @Override // defpackage.ggc
        public void updateContent() {
            this.a.update();
        }
    }

    private igc() {
    }

    @Override // defpackage.hgc
    public boolean getCanUpdateZoom() {
        return c;
    }

    @Override // defpackage.hgc
    @dza
    /* JADX INFO: renamed from: create-nHHXs2Y */
    public a mo2173createnHHXs2Y(@dza View view, boolean z, long j, float f, float f2, boolean z2, @dza cz3 cz3Var, float f3) {
        return new a(new Magnifier(view));
    }
}
