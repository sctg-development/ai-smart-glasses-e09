package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ppe implements z1c, pp0.b {
    public final String b;
    public final boolean c;
    public final xa9 d;
    public final wpe e;

    @l1b
    public List<ype> f;
    public boolean g;
    public final Path a = new Path();
    public final ko2 h = new ko2();

    public ppe(xa9 xa9Var, rp0 rp0Var, aqe aqeVar) {
        this.b = aqeVar.getName();
        this.c = aqeVar.isHidden();
        this.d = xa9Var;
        wpe wpeVarCreateAnimation = aqeVar.getShapePath().createAnimation();
        this.e = wpeVarCreateAnimation;
        rp0Var.addAnimation(wpeVarCreateAnimation);
        wpeVarCreateAnimation.addUpdateListener(this);
    }

    private void invalidate() {
        this.g = false;
        this.d.invalidateSelf();
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.b;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        if (this.g) {
            return this.a;
        }
        this.a.reset();
        if (this.c) {
            this.g = true;
            return this.a;
        }
        Path value = this.e.getValue();
        if (value == null) {
            return this.a;
        }
        this.a.set(value);
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.h.apply(this.a);
        this.g = true;
        return this.a;
    }

    @Override // pp0.b
    public void onValueChanged() {
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            ev2 ev2Var = list.get(i);
            if (ev2Var instanceof isg) {
                isg isgVar = (isg) ev2Var;
                if (isgVar.b() == fqe.a.SIMULTANEOUSLY) {
                    this.h.a(isgVar);
                    isgVar.a(this);
                } else if (!(ev2Var instanceof ype)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((ype) ev2Var);
                }
            } else if (!(ev2Var instanceof ype)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((ype) ev2Var);
            }
        }
        this.e.setShapeModifiers(arrayList);
    }
}
