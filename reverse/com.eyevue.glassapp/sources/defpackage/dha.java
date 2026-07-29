package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nModifierLocalProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalProvider.kt\nandroidx/compose/ui/modifier/ModifierLocalProviderKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,70:1\n135#2:71\n*S KotlinDebug\n*F\n+ 1 ModifierLocalProvider.kt\nandroidx/compose/ui/modifier/ModifierLocalProviderKt\n*L\n59#1:71\n*E\n"})
public final class dha {

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 ModifierLocalProvider.kt\nandroidx/compose/ui/modifier/ModifierLocalProviderKt\n*L\n1#1,178:1\n60#2,4:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ vzc a;
        public final /* synthetic */ dm6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(vzc vzcVar, dm6 dm6Var) {
            super(1);
            this.a = vzcVar;
            this.b = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("modifierLocalProvider");
            ms7Var.getProperties().set("key", this.a);
            ms7Var.getProperties().set("value", this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nModifierLocalProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalProvider.kt\nandroidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,70:1\n81#2:71\n*S KotlinDebug\n*F\n+ 1 ModifierLocalProvider.kt\nandroidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1\n*L\n66#1:71\n*E\n"})
    public static final class b<T> extends ns7 implements cha<T> {

        @dza
        public final vzc<T> d;

        @dza
        public final bff e;

        public b(vzc<T> vzcVar, dm6<? extends T> dm6Var, gm6<? super ms7, u1h> gm6Var) {
            super(gm6Var);
            this.d = vzcVar;
            this.e = j7f.derivedStateOf(dm6Var);
        }

        @Override // defpackage.cha
        @dza
        public vzc<T> getKey() {
            return this.d;
        }

        @Override // defpackage.cha
        public T getValue() {
            return (T) this.e.getValue();
        }
    }

    @dza
    @o55
    public static final <T> e modifierLocalProvider(@dza e eVar, @dza vzc<T> vzcVar, @dza dm6<? extends T> dm6Var) {
        return eVar.then(new b(vzcVar, dm6Var, js7.isDebugInspectorInfoEnabled() ? new a(vzcVar, dm6Var) : js7.getNoInspectorInfo()));
    }
}
