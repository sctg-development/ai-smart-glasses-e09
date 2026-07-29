package defpackage;

import defpackage.rf8;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpecBaseConfig\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1095:1\n26#2:1096\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpecBaseConfig\n*L\n527#1:1096\n*E\n"})
public abstract class vf8<T, E extends rf8<T>> {
    public static final int d = 8;
    public int a;
    public int b;

    @dza
    public final soa<E> c;

    public /* synthetic */ vf8(oo3 oo3Var) {
        this();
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
    @dza
    public E at(T t, @nu7(from = 0) int i) {
        E e = (E) createEntityFor$animation_core_release(t);
        this.c.set(i, e);
        return e;
    }

    @dza
    public E atFraction(T t, @it5(from = 0.0d, to = 1.0d) float f) {
        return (E) at(t, Math.round(this.a * f));
    }

    @dza
    public abstract E createEntityFor$animation_core_release(T t);

    @nu7(from = 0)
    public final int getDelayMillis() {
        return this.b;
    }

    @nu7(from = 0)
    public final int getDurationMillis() {
        return this.a;
    }

    @dza
    public final soa<E> getKeyframes$animation_core_release() {
        return this.c;
    }

    public final void setDelayMillis(@nu7(from = 0) int i) {
        this.b = i;
    }

    public final void setDurationMillis(@nu7(from = 0) int i) {
        this.a = i;
    }

    @dza
    public final E using(@dza E e, @dza en4 en4Var) {
        e.setEasing$animation_core_release(en4Var);
        return e;
    }

    private vf8() {
        this.a = 300;
        this.c = fu7.mutableIntObjectMapOf();
    }
}
