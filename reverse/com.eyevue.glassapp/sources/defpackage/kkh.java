package defpackage;

import android.view.View;
import androidx.transition.a0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kkh extends uog {
    public static final String a = "android:visibilityPropagation:visibility";
    public static final String b = "android:visibilityPropagation:center";
    public static final String[] c = {a, b};

    private static int getViewCoordinate(bpg bpgVar, int i) {
        int[] iArr;
        if (bpgVar == null || (iArr = (int[]) bpgVar.a.get(b)) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // defpackage.uog
    public void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        Integer numValueOf = (Integer) bpgVar.a.get(a0.M1);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        bpgVar.a.put(a, numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        bpgVar.a.put(b, iArr);
    }

    @Override // defpackage.uog
    public String[] getPropagationProperties() {
        return c;
    }

    public int getViewVisibility(bpg bpgVar) {
        Integer num;
        if (bpgVar == null || (num = (Integer) bpgVar.a.get(a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int getViewX(bpg bpgVar) {
        return getViewCoordinate(bpgVar, 0);
    }

    public int getViewY(bpg bpgVar) {
        return getViewCoordinate(bpgVar, 1);
    }
}
