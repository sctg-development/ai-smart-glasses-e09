package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bs7 extends ath.b implements Runnable, pkb, View.OnAttachStateChangeListener {

    @k1b
    public vth C;

    @dza
    public final ivh e;
    public boolean f;
    public boolean m;

    public bs7(@dza ivh ivhVar) {
        super(!ivhVar.getConsumes() ? 1 : 0);
        this.e = ivhVar;
    }

    @dza
    public final ivh getComposeInsets() {
        return this.e;
    }

    public final boolean getPrepared() {
        return this.f;
    }

    public final boolean getRunningAnimation() {
        return this.m;
    }

    @k1b
    public final vth getSavedInsets() {
        return this.C;
    }

    @Override // defpackage.pkb
    @dza
    public vth onApplyWindowInsets(@dza View view, @dza vth vthVar) {
        this.C = vthVar;
        this.e.updateImeAnimationTarget(vthVar);
        if (this.f) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.m) {
            this.e.updateImeAnimationSource(vthVar);
            ivh.update$default(this.e, vthVar, 0, 2, null);
        }
        return this.e.getConsumes() ? vth.c : vthVar;
    }

    @Override // ath.b
    public void onEnd(@dza ath athVar) {
        this.f = false;
        this.m = false;
        vth vthVar = this.C;
        if (athVar.getDurationMillis() != 0 && vthVar != null) {
            this.e.updateImeAnimationSource(vthVar);
            this.e.updateImeAnimationTarget(vthVar);
            ivh.update$default(this.e, vthVar, 0, 2, null);
        }
        this.C = null;
        super.onEnd(athVar);
    }

    @Override // ath.b
    public void onPrepare(@dza ath athVar) {
        this.f = true;
        this.m = true;
        super.onPrepare(athVar);
    }

    @Override // ath.b
    @dza
    public vth onProgress(@dza vth vthVar, @dza List<ath> list) {
        ivh.update$default(this.e, vthVar, 0, 2, null);
        return this.e.getConsumes() ? vth.c : vthVar;
    }

    @Override // ath.b
    @dza
    public ath.a onStart(@dza ath athVar, @dza ath.a aVar) {
        this.f = false;
        return super.onStart(athVar, aVar);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@dza View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@dza View view) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f) {
            this.f = false;
            this.m = false;
            vth vthVar = this.C;
            if (vthVar != null) {
                this.e.updateImeAnimationSource(vthVar);
                ivh.update$default(this.e, vthVar, 0, 2, null);
                this.C = null;
            }
        }
    }

    public final void setPrepared(boolean z) {
        this.f = z;
    }

    public final void setRunningAnimation(boolean z) {
        this.m = z;
    }

    public final void setSavedInsets(@k1b vth vthVar) {
        this.C = vthVar;
    }
}
