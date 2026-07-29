package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.q;

/* JADX INFO: loaded from: classes3.dex */
public class yse extends kkh {
    public float d = 3.0f;
    public int e = 80;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    private int distance(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.e;
        if (i9 == 8388611) {
            if (vfh.getLayoutDirection(view) == 1) {
                i9 = 5;
            } else {
                i9 = 3;
            }
        } else if (i9 == 8388613) {
            if (vfh.getLayoutDirection(view) == 1) {
                i9 = 3;
            } else {
                i9 = 5;
            }
        }
        if (i9 == 3) {
            return Math.abs(i4 - i2) + (i7 - i);
        }
        if (i9 == 5) {
            return Math.abs(i4 - i2) + (i - i5);
        }
        if (i9 == 48) {
            return Math.abs(i3 - i) + (i8 - i2);
        }
        if (i9 != 80) {
            return 0;
        }
        return Math.abs(i3 - i) + (i2 - i6);
    }

    private int getMaxDistance(ViewGroup viewGroup) {
        int i = this.e;
        return (i == 3 || i == 5 || i == 8388611 || i == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // defpackage.uog
    public long getStartDelay(ViewGroup viewGroup, q qVar, bpg bpgVar, bpg bpgVar2) {
        int i;
        int iCenterX;
        int iCenterY;
        bpg bpgVar3 = bpgVar;
        if (bpgVar3 == null && bpgVar2 == null) {
            return 0L;
        }
        Rect epicenter = qVar.getEpicenter();
        if (bpgVar2 == null || getViewVisibility(bpgVar3) == 0) {
            i = -1;
        } else {
            bpgVar3 = bpgVar2;
            i = 1;
        }
        int viewX = getViewX(bpgVar3);
        int viewY = getViewY(bpgVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (epicenter != null) {
            iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fDistance = distance(viewGroup, viewX, viewY, iCenterX, iCenterY, iRound, iRound2, width, height) / getMaxDistance(viewGroup);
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

    public void setSide(int i) {
        this.e = i;
    }
}
