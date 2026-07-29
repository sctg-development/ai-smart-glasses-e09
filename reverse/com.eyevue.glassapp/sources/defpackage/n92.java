package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class n92 extends qf8<Integer> {
    public n92(List<pf8<Integer>> list) {
        super(list);
    }

    @Override // defpackage.pp0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer getValue(pf8<Integer> pf8Var, float f) {
        return Integer.valueOf(getIntValue(pf8Var, f));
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
    public int getIntValue(pf8<Integer> pf8Var, float f) {
        Integer num;
        if (pf8Var.b == null || pf8Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        sb9<A> sb9Var = this.e;
        return (sb9Var == 0 || (num = (Integer) sb9Var.getValueInternal(pf8Var.g, pf8Var.h.floatValue(), pf8Var.b, pf8Var.c, f, d(), getProgress())) == null) ? zp6.evaluate(pfa.clamp(f, 0.0f, 1.0f), pf8Var.b.intValue(), pf8Var.c.intValue()) : num.intValue();
    }

    public int getIntValue() {
        return getIntValue(a(), c());
    }
}
