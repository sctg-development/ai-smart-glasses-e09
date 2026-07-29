package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/SaveableHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
public final class z2e<T> implements q3e, cgd {

    @dza
    public o3e<T, Object> a;

    @k1b
    public d3e b;

    @dza
    public String c;
    public T d;

    @dza
    public Object[] e;

    @k1b
    public d3e.a f;

    @dza
    public final dm6<Object> m = new a(this);

    @p9f({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/SaveableHolder$valueProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
    public static final class a extends ah8 implements dm6<Object> {
        public final /* synthetic */ z2e<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z2e<T> z2eVar) {
            super(0);
            this.a = z2eVar;
        }

        @Override // defpackage.dm6
        @k1b
        public final Object invoke() {
            o3e o3eVar = this.a.a;
            z2e<T> z2eVar = this.a;
            Object obj = z2eVar.d;
            if (obj != null) {
                return o3eVar.save(z2eVar, obj);
            }
            throw new IllegalArgumentException("Value should be initialized");
        }
    }

    public z2e(@dza o3e<T, Object> o3eVar, @k1b d3e d3eVar, @dza String str, T t, @dza Object[] objArr) {
        this.a = o3eVar;
        this.b = d3eVar;
        this.c = str;
        this.d = t;
        this.e = objArr;
    }

    private final void register() {
        d3e d3eVar = this.b;
        if (this.f == null) {
            if (d3eVar != null) {
                egd.requireCanBeSaved(d3eVar, this.m.invoke());
                this.f = d3eVar.registerProvider(this.c, this.m);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.f + ") is not null").toString());
    }

    @Override // defpackage.q3e
    public boolean canBeSaved(@dza Object obj) {
        d3e d3eVar = this.b;
        return d3eVar == null || d3eVar.canBeSaved(obj);
    }

    @k1b
    public final T getValueIfInputsDidntChange(@dza Object[] objArr) {
        if (Arrays.equals(objArr, this.e)) {
            return this.d;
        }
        return null;
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
        d3e.a aVar = this.f;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        d3e.a aVar = this.f;
        if (aVar != null) {
            aVar.unregister();
        }
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        register();
    }

    public final void update(@dza o3e<T, Object> o3eVar, @k1b d3e d3eVar, @dza String str, T t, @dza Object[] objArr) {
        boolean z;
        boolean z2 = true;
        if (this.b != d3eVar) {
            this.b = d3eVar;
            z = true;
        } else {
            z = false;
        }
        if (t08.areEqual(this.c, str)) {
            z2 = z;
        } else {
            this.c = str;
        }
        this.a = o3eVar;
        this.d = t;
        this.e = objArr;
        d3e.a aVar = this.f;
        if (aVar == null || !z2) {
            return;
        }
        if (aVar != null) {
            aVar.unregister();
        }
        this.f = null;
        register();
    }
}
