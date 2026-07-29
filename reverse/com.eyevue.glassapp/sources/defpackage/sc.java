package defpackage;

import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
public final class sc<I> {

    @k1b
    public rc<I> a;

    @k1b
    public final rc<I> getLauncher() {
        return this.a;
    }

    public final void launch(@k1b I i, @k1b ActivityOptionsCompat activityOptionsCompat) {
        u1h u1hVar;
        rc<I> rcVar = this.a;
        if (rcVar != null) {
            rcVar.launch(i, activityOptionsCompat);
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }

    public final void setLauncher(@k1b rc<I> rcVar) {
        this.a = rcVar;
    }

    public final void unregister() {
        u1h u1hVar;
        rc<I> rcVar = this.a;
        if (rcVar != null) {
            rcVar.unregister();
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
