package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dc6 extends e.d implements crg, cv6 {

    @dza
    public static final a g1 = new a(null);
    public static final int h1 = 8;
    public boolean X;
    public final boolean Y;

    @k1b
    public ri8 Z;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    private final ec6 getObserver() {
        if (!isAttached()) {
            return null;
        }
        crg crgVarFindNearestAncestor = drg.findNearestAncestor(this, ec6.Z);
        if (crgVarFindNearestAncestor instanceof ec6) {
            return (ec6) crgVarFindNearestAncestor;
        }
        return null;
    }

    private final void notifyObserverWhenAttached() {
        ec6 observer;
        ri8 ri8Var = this.Z;
        if (ri8Var != null) {
            t08.checkNotNull(ri8Var);
            if (!ri8Var.isAttached() || (observer = getObserver()) == null) {
                return;
            }
            observer.onFocusBoundsChanged(this.Z);
        }
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.Y;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return g1;
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.Z = ri8Var;
        if (this.X) {
            if (ri8Var.isAttached()) {
                notifyObserverWhenAttached();
                return;
            }
            ec6 observer = getObserver();
            if (observer != null) {
                observer.onFocusBoundsChanged(null);
            }
        }
    }

    public final void setFocus(boolean z) {
        if (z == this.X) {
            return;
        }
        if (z) {
            notifyObserverWhenAttached();
        } else {
            ec6 observer = getObserver();
            if (observer != null) {
                observer.onFocusBoundsChanged(null);
            }
        }
        this.X = z;
    }
}
