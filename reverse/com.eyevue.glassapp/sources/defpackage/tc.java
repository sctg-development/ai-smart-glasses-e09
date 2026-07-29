package defpackage;

import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
public final class tc {
    public static final void launch(@dza rc<Void> rcVar, @k1b ActivityOptionsCompat activityOptionsCompat) {
        rcVar.launch(null, activityOptionsCompat);
    }

    public static /* synthetic */ void launch$default(rc rcVar, ActivityOptionsCompat activityOptionsCompat, int i, Object obj) {
        if ((i & 1) != 0) {
            activityOptionsCompat = null;
        }
        launch(rcVar, activityOptionsCompat);
    }

    @fb8(name = "launchUnit")
    public static final void launchUnit(@dza rc<u1h> rcVar, @k1b ActivityOptionsCompat activityOptionsCompat) {
        rcVar.launch(u1h.a, activityOptionsCompat);
    }

    public static /* synthetic */ void launchUnit$default(rc rcVar, ActivityOptionsCompat activityOptionsCompat, int i, Object obj) {
        if ((i & 1) != 0) {
            activityOptionsCompat = null;
        }
        launchUnit(rcVar, activityOptionsCompat);
    }
}
