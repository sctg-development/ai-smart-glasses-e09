package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b21 {
    public final eaa a;
    public final y11 b;
    public final oj3 c;
    public a21 d;

    public b21(eaa eaaVar, y11 y11Var, oj3 oj3Var) {
        this.a = eaaVar;
        this.b = y11Var;
        this.c = oj3Var;
    }

    private static int getSizeInBytes(voc vocVar) {
        return z8h.getBitmapByteSize(vocVar.d(), vocVar.b(), vocVar.a());
    }

    @mkh
    public uoc a(voc... vocVarArr) {
        long maxSize = (this.a.getMaxSize() - this.a.getCurrentSize()) + this.b.getMaxSize();
        int iC = 0;
        for (voc vocVar : vocVarArr) {
            iC += vocVar.c();
        }
        float f = maxSize / iC;
        HashMap map = new HashMap();
        for (voc vocVar2 : vocVarArr) {
            map.put(vocVar2, Integer.valueOf(Math.round(vocVar2.c() * f) / getSizeInBytes(vocVar2)));
        }
        return new uoc(map);
    }

    public void preFill(voc.a... aVarArr) {
        a21 a21Var = this.d;
        if (a21Var != null) {
            a21Var.cancel();
        }
        voc[] vocVarArr = new voc[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            voc.a aVar = aVarArr[i];
            if (aVar.b() == null) {
                aVar.setConfig(this.c == oj3.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            vocVarArr[i] = aVar.a();
        }
        a21 a21Var2 = new a21(this.b, this.a, a(vocVarArr));
        this.d = a21Var2;
        z8h.postOnUiThread(a21Var2);
    }
}
