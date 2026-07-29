package com.scwang.smart.refresh.layout.simple;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ced;
import defpackage.ded;
import defpackage.eed;
import defpackage.fed;
import defpackage.ged;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.nrf;
import defpackage.obf;
import defpackage.zdd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SimpleComponent extends RelativeLayout implements zdd {
    public View a;
    public obf b;
    public zdd c;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleComponent(@kya View view) {
        this(view, view instanceof zdd ? (zdd) view : null);
    }

    public boolean autoOpen(int i, float f, boolean z) {
        return false;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return (obj instanceof zdd) && getView() == ((zdd) obj).getView();
    }

    @Override // defpackage.zdd
    @kya
    public obf getSpinnerStyle() {
        int i;
        obf obfVar = this.b;
        if (obfVar != null) {
            return obfVar;
        }
        zdd zddVar = this.c;
        if (zddVar != null && zddVar != this) {
            return zddVar.getSpinnerStyle();
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.m) {
                obf obfVar2 = ((SmartRefreshLayout.m) layoutParams).b;
                this.b = obfVar2;
                if (obfVar2 != null) {
                    return obfVar2;
                }
            }
            if (layoutParams != null && ((i = layoutParams.height) == 0 || i == -1)) {
                for (obf obfVar3 : obf.i) {
                    if (obfVar3.c) {
                        this.b = obfVar3;
                        return obfVar3;
                    }
                }
            }
        }
        obf obfVar4 = obf.d;
        this.b = obfVar4;
        return obfVar4;
    }

    @Override // defpackage.zdd
    @kya
    public View getView() {
        View view = this.a;
        return view == null ? this : view;
    }

    @Override // defpackage.zdd
    public boolean isSupportHorizontalDrag() {
        zdd zddVar = this.c;
        return (zddVar == null || zddVar == this || !zddVar.isSupportHorizontalDrag()) ? false : true;
    }

    public int onFinish(@kya fed fedVar, boolean z) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return 0;
        }
        return zddVar.onFinish(fedVar, z);
    }

    @Override // defpackage.zdd
    public void onHorizontalDrag(float f, int i, int i2) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        zddVar.onHorizontalDrag(f, i, i2);
    }

    public void onInitialized(@kya eed eedVar, int i, int i2) {
        zdd zddVar = this.c;
        if (zddVar != null && zddVar != this) {
            zddVar.onInitialized(eedVar, i, i2);
            return;
        }
        View view = this.a;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof SmartRefreshLayout.m) {
                eedVar.requestDrawBackgroundFor(this, ((SmartRefreshLayout.m) layoutParams).a);
            }
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        zddVar.onMoving(z, f, i, i2, i3);
    }

    public void onReleased(@kya fed fedVar, int i, int i2) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        zddVar.onReleased(fedVar, i, i2);
    }

    public void onStartAnimator(@kya fed fedVar, int i, int i2) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        zddVar.onStartAnimator(fedVar, i, i2);
    }

    public void onStateChanged(@kya fed fedVar, @kya ged gedVar, @kya ged gedVar2) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        if ((this instanceof ced) && (zddVar instanceof ded)) {
            if (gedVar.b) {
                gedVar = gedVar.toHeader();
            }
            if (gedVar2.b) {
                gedVar2 = gedVar2.toHeader();
            }
        } else if ((this instanceof ded) && (zddVar instanceof ced)) {
            if (gedVar.a) {
                gedVar = gedVar.toFooter();
            }
            if (gedVar2.a) {
                gedVar2 = gedVar2.toFooter();
            }
        }
        zdd zddVar2 = this.c;
        if (zddVar2 != null) {
            zddVar2.onStateChanged(fedVar, gedVar, gedVar2);
        }
    }

    @nrf({"RestrictedApi"})
    public boolean setNoMoreData(boolean z) {
        zdd zddVar = this.c;
        return (zddVar instanceof ced) && ((ced) zddVar).setNoMoreData(z);
    }

    public void setPrimaryColors(@m92 int... iArr) {
        zdd zddVar = this.c;
        if (zddVar == null || zddVar == this) {
            return;
        }
        zddVar.setPrimaryColors(iArr);
    }

    public SimpleComponent(@kya View view, @l1b zdd zddVar) {
        super(view.getContext(), null, 0);
        this.a = view;
        this.c = zddVar;
        if ((this instanceof ced) && (zddVar instanceof ded) && zddVar.getSpinnerStyle() == obf.h) {
            zddVar.getView().setScaleY(-1.0f);
            return;
        }
        if (this instanceof ded) {
            zdd zddVar2 = this.c;
            if ((zddVar2 instanceof ced) && zddVar2.getSpinnerStyle() == obf.h) {
                zddVar.getView().setScaleY(-1.0f);
            }
        }
    }

    public SimpleComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
