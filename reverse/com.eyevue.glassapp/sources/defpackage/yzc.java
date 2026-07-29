package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ProvidedValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4582:1\n1#2:4583\n*E\n"})
public final class yzc<T> {
    public static final int i = 8;

    @dza
    public final qn2<T> a;
    public final boolean b;

    @k1b
    public final h7f<T> c;

    @k1b
    public final jqa<T> d;

    @k1b
    public final gm6<rn2, T> e;
    public final boolean f;

    @k1b
    public final T g;
    public boolean h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public yzc(@dza qn2<T> qn2Var, @k1b T t, boolean z, @k1b h7f<T> h7fVar, @k1b jqa<T> jqaVar, @k1b gm6<? super rn2, ? extends T> gm6Var, boolean z2) {
        this.a = qn2Var;
        this.b = z;
        this.c = h7fVar;
        this.d = jqaVar;
        this.e = gm6Var;
        this.f = z2;
        this.g = t;
    }

    public static /* synthetic */ void getEffectiveValue$runtime_release$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    @fb8(name = "getCanOverride")
    public final boolean getCanOverride() {
        return this.h;
    }

    @dza
    public final qn2<T> getCompositionLocal() {
        return this.a;
    }

    @k1b
    public final gm6<rn2, T> getCompute$runtime_release() {
        return this.e;
    }

    public final T getEffectiveValue$runtime_release() {
        if (this.b) {
            return null;
        }
        jqa<T> jqaVar = this.d;
        if (jqaVar != null) {
            return jqaVar.getValue();
        }
        T t = this.g;
        if (t != null) {
            return t;
        }
        qm2.composeRuntimeError("Unexpected form of a provided value");
        throw new bg8();
    }

    @k1b
    public final h7f<T> getMutationPolicy$runtime_release() {
        return this.c;
    }

    @k1b
    public final jqa<T> getState$runtime_release() {
        return this.d;
    }

    public final T getValue() {
        return this.g;
    }

    @dza
    public final yzc<T> ifNotAlreadyProvided$runtime_release() {
        this.h = false;
        return this;
    }

    public final boolean isDynamic$runtime_release() {
        return this.f;
    }

    public final boolean isStatic$runtime_release() {
        return (this.b || getValue() != null) && !this.f;
    }
}
