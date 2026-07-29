package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class xfc implements d47 {
    public static final int b = 8;

    @dza
    public final View a;

    public xfc(@dza View view) {
        this.a = view;
    }

    @Override // defpackage.d47
    /* JADX INFO: renamed from: performHapticFeedback-CdsT49E */
    public void mo1222performHapticFeedbackCdsT49E(int i) {
        f47.a aVar = f47.b;
        if (f47.m1760equalsimpl0(i, aVar.m1764getLongPress5zf0vsI())) {
            this.a.performHapticFeedback(0);
        } else if (f47.m1760equalsimpl0(i, aVar.m1765getTextHandleMove5zf0vsI())) {
            this.a.performHapticFeedback(9);
        }
    }
}
