package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
public class zh9 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final npe d = npe.getInstance();
    public mpe e;

    public void a(Canvas canvas) {
        canvas.clipPath(this.a);
    }

    public void b(float f, mpe mpeVar, mpe mpeVar2, RectF rectF, RectF rectF2, RectF rectF3, gj9.e eVar) {
        mpe mpeVarO = apg.o(mpeVar, mpeVar2, rectF, rectF3, eVar.getStart(), eVar.getEnd(), f);
        this.e = mpeVarO;
        this.d.calculatePath(mpeVarO, 1.0f, rectF2, this.b);
        this.d.calculatePath(this.e, 1.0f, rectF3, this.c);
        this.a.op(this.b, this.c, Path.Op.UNION);
    }

    public mpe c() {
        return this.e;
    }

    public Path d() {
        return this.a;
    }
}
