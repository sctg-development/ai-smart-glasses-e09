package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class l2c extends qf8<PointF> {
    public final PointF i;
    public final float[] j;
    public final PathMeasure k;
    public k2c l;

    public l2c(List<? extends pf8<PointF>> list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new PathMeasure();
    }

    @Override // defpackage.pp0
    public /* bridge */ /* synthetic */ Object getValue(pf8 pf8Var, float f) {
        return getValue((pf8<PointF>) pf8Var, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.pp0
    public PointF getValue(pf8<PointF> pf8Var, float f) {
        PointF pointF;
        k2c k2cVar = (k2c) pf8Var;
        Path pathA = k2cVar.a();
        if (pathA == null) {
            return pf8Var.b;
        }
        sb9<A> sb9Var = this.e;
        if (sb9Var != 0 && (pointF = (PointF) sb9Var.getValueInternal(k2cVar.g, k2cVar.h.floatValue(), (PointF) k2cVar.b, (PointF) k2cVar.c, d(), f, getProgress())) != null) {
            return pointF;
        }
        if (this.l != k2cVar) {
            this.k.setPath(pathA, false);
            this.l = k2cVar;
        }
        PathMeasure pathMeasure = this.k;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
