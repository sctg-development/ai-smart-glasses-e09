package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class zwf extends e.d {
    public static final int Y = 8;
    public boolean X;

    public zwf() {
        setAggregateChildKindSet$ui_release(0);
    }

    public final boolean getAttachHasBeenRun() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        this.X = true;
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        this.X = false;
    }

    public final void setAttachHasBeenRun(boolean z) {
        this.X = z;
    }

    @dza
    public String toString() {
        return "<tail>";
    }
}
