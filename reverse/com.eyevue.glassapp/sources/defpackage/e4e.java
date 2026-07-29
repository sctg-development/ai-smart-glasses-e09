package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e4e extends qf8<i4e> {
    public final i4e i;

    public e4e(List<pf8<i4e>> list) {
        super(list);
        this.i = new i4e();
    }

    @Override // defpackage.pp0
    public /* bridge */ /* synthetic */ Object getValue(pf8 pf8Var, float f) {
        return getValue((pf8<i4e>) pf8Var, f);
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
    public i4e getValue(pf8<i4e> pf8Var, float f) {
        i4e i4eVar;
        i4e i4eVar2;
        i4e i4eVar3 = pf8Var.b;
        if (i4eVar3 == null || (i4eVar = pf8Var.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        i4e i4eVar4 = i4eVar3;
        i4e i4eVar5 = i4eVar;
        sb9<A> sb9Var = this.e;
        if (sb9Var != 0 && (i4eVar2 = (i4e) sb9Var.getValueInternal(pf8Var.g, pf8Var.h.floatValue(), i4eVar4, i4eVar5, f, d(), getProgress())) != null) {
            return i4eVar2;
        }
        this.i.set(pfa.lerp(i4eVar4.getScaleX(), i4eVar5.getScaleX(), f), pfa.lerp(i4eVar4.getScaleY(), i4eVar5.getScaleY(), f));
        return this.i;
    }
}
