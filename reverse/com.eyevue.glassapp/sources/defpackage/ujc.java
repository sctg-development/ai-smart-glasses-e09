package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ujc extends qf8<PointF> {
    public final PointF i;

    public ujc(List<pf8<PointF>> list) {
        super(list);
        this.i = new PointF();
    }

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
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public PointF e(pf8<PointF> pf8Var, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = pf8Var.b;
        if (pointF3 == null || (pointF = pf8Var.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        sb9<A> sb9Var = this.e;
        if (sb9Var != 0 && (pointF2 = (PointF) sb9Var.getValueInternal(pf8Var.g, pf8Var.h.floatValue(), pointF4, pointF5, f, d(), getProgress())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.i;
        float f4 = pointF4.x;
        float f5 = f4 + (f2 * (pointF5.x - f4));
        float f6 = pointF4.y;
        pointF6.set(f5, f6 + (f3 * (pointF5.y - f6)));
        return this.i;
    }

    @Override // defpackage.pp0
    public /* bridge */ /* synthetic */ Object getValue(pf8 pf8Var, float f) {
        return getValue((pf8<PointF>) pf8Var, f);
    }

    @Override // defpackage.pp0
    public PointF getValue(pf8<PointF> pf8Var, float f) {
        return e(pf8Var, f, f, f);
    }
}
