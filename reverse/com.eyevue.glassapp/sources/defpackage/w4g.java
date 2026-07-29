package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class w4g extends qf8<ya4> {

    public class a extends sb9<ya4> {
        public final /* synthetic */ za9 d;
        public final /* synthetic */ sb9 e;
        public final /* synthetic */ ya4 f;

        public a(za9 za9Var, sb9 sb9Var, ya4 ya4Var) {
            this.d = za9Var;
            this.e = sb9Var;
            this.f = ya4Var;
        }

        @Override // defpackage.sb9
        public ya4 getValue(za9<ya4> za9Var) {
            this.d.set(za9Var.getStartFrame(), za9Var.getEndFrame(), za9Var.getStartValue().a, za9Var.getEndValue().a, za9Var.getLinearKeyframeProgress(), za9Var.getInterpolatedKeyframeProgress(), za9Var.getOverallProgress());
            String str = (String) this.e.getValue(this.d);
            ya4 endValue = za9Var.getInterpolatedKeyframeProgress() == 1.0f ? za9Var.getEndValue() : za9Var.getStartValue();
            this.f.set(str, endValue.b, endValue.c, endValue.d, endValue.e, endValue.f, endValue.g, endValue.h, endValue.i, endValue.j, endValue.k);
            return this.f;
        }
    }

    public w4g(List<pf8<ya4>> list) {
        super(list);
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
    public ya4 getValue(pf8<ya4> pf8Var, float f) {
        ya4 ya4Var;
        sb9<A> sb9Var = this.e;
        if (sb9Var == 0) {
            return (f != 1.0f || (ya4Var = pf8Var.c) == null) ? pf8Var.b : ya4Var;
        }
        float f2 = pf8Var.g;
        Float f3 = pf8Var.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        ya4 ya4Var2 = pf8Var.b;
        ya4 ya4Var3 = ya4Var2;
        ya4 ya4Var4 = pf8Var.c;
        return (ya4) sb9Var.getValueInternal(f2, fFloatValue, ya4Var3, ya4Var4 == null ? ya4Var2 : ya4Var4, f, c(), getProgress());
    }

    public void setStringValueCallback(sb9<String> sb9Var) {
        super.setValueCallback(new a(new za9(), sb9Var, new ya4()));
    }
}
