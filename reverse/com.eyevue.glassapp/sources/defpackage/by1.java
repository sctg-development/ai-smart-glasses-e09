package defpackage;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.q;

/* JADX INFO: loaded from: classes3.dex */
public class by1 extends kkh {
    public float d = 3.0f;

    private static float distance(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Override // defpackage.uog
    public long getStartDelay(ViewGroup viewGroup, q qVar, bpg bpgVar, bpg bpgVar2) {
        int i;
        int iRound;
        int iCenterX;
        if (bpgVar == null && bpgVar2 == null) {
            return 0L;
        }
        if (bpgVar2 == null || getViewVisibility(bpgVar) == 0) {
            i = -1;
        } else {
            bpgVar = bpgVar2;
            i = 1;
        }
        int viewX = getViewX(bpgVar);
        int viewY = getViewY(bpgVar);
        Rect epicenter = qVar.getEpicenter();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iRound = epicenter.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fDistance = distance(viewX, viewY, iCenterX, iRound) / distance(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long duration = qVar.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round(((duration * ((long) i)) / this.d) * fDistance);
    }

    public void setPropagationSpeed(float f) {
        if (f == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.d = f;
    }
}
