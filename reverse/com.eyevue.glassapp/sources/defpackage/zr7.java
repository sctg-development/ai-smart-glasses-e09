package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class zr7 extends ath.b {
    public final int[] C;
    public final View e;
    public int f;
    public int m;

    public zr7(View view) {
        super(0);
        this.C = new int[2];
        this.e = view;
    }

    @Override // ath.b
    public void onEnd(@kya ath athVar) {
        this.e.setTranslationY(0.0f);
    }

    @Override // ath.b
    public void onPrepare(@kya ath athVar) {
        this.e.getLocationOnScreen(this.C);
        this.f = this.C[1];
    }

    @Override // ath.b
    @kya
    public vth onProgress(@kya vth vthVar, @kya List<ath> list) {
        for (ath athVar : list) {
            if ((athVar.getTypeMask() & vth.m.ime()) != 0) {
                this.e.setTranslationY(qy.lerp(this.m, 0, athVar.getInterpolatedFraction()));
                break;
            }
        }
        return vthVar;
    }

    @Override // ath.b
    @kya
    public ath.a onStart(@kya ath athVar, @kya ath.a aVar) {
        this.e.getLocationOnScreen(this.C);
        int i = this.f - this.C[1];
        this.m = i;
        this.e.setTranslationY(i);
        return aVar;
    }
}
