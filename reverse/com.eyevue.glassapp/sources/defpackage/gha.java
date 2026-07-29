package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.e.d;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
@p9f({"SMAP\nModifierNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierNodeElement.kt\nandroidx/compose/ui/node/ModifierNodeElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
public abstract class gha<N extends e.d> implements e.c, is7 {
    public static final int b = 0;

    @k1b
    public ms7 a;

    private final ms7 getInspectorValues() {
        ms7 ms7Var = this.a;
        if (ms7Var != null) {
            return ms7Var;
        }
        ms7 ms7Var2 = new ms7();
        ms7Var2.setName(sdd.getOrCreateKotlinClass(getClass()).getSimpleName());
        inspectableProperties(ms7Var2);
        this.a = ms7Var2;
        return ms7Var2;
    }

    @dza
    public abstract N create();

    public abstract boolean equals(@k1b Object obj);

    @Override // defpackage.is7
    @dza
    public final yfe<iah> getInspectableElements() {
        return getInspectorValues().getProperties();
    }

    @Override // defpackage.is7
    @k1b
    public final String getNameFallback() {
        return getInspectorValues().getName();
    }

    @Override // defpackage.is7
    @k1b
    public final Object getValueOverride() {
        return getInspectorValues().getValue();
    }

    public abstract int hashCode();

    public void inspectableProperties(@dza ms7 ms7Var) {
        ke.tryPopulateReflectively(ms7Var, this);
    }

    public abstract void update(@dza N n);
}
