package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xs5 extends qf8<Float> {
    public xs5(List<pf8<Float>> list) {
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
    public float f(pf8<Float> pf8Var, float f) {
        Float f2;
        if (pf8Var.b == null || pf8Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        sb9<A> sb9Var = this.e;
        return (sb9Var == 0 || (f2 = (Float) sb9Var.getValueInternal(pf8Var.g, pf8Var.h.floatValue(), pf8Var.b, pf8Var.c, f, d(), getProgress())) == null) ? pfa.lerp(pf8Var.getStartValueFloat(), pf8Var.getEndValueFloat(), f) : f2.floatValue();
    }

    @Override // defpackage.pp0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Float getValue(pf8<Float> pf8Var, float f) {
        return Float.valueOf(f(pf8Var, f));
    }

    public float getFloatValue() {
        return f(a(), c());
    }
}
