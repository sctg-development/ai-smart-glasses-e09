package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,174:1\n1223#2,6:175\n1223#2,6:182\n77#3:181\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n54#1:175,6\n57#1:182,6\n56#1:181\n*E\n"})
public final class ln8 {

    @p9f({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,174:1\n64#2,5:175\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1\n*L\n57#1:175,5\n*E\n"})
    public static final class a extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ kn8 a;

        /* JADX INFO: renamed from: ln8$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1\n*L\n1#1,497:1\n57#2:498\n*E\n"})
        public static final class C0508a implements y84 {
            public final /* synthetic */ kn8 a;

            public C0508a(kn8 kn8Var) {
                this.a = kn8Var;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.onDisposed();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kn8 kn8Var) {
            super(1);
            this.a = kn8Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new C0508a(this.a);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ int b;
        public final /* synthetic */ mn8 c;
        public final /* synthetic */ wm6<jm2, Integer, u1h> d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Object obj, int i, mn8 mn8Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i2) {
            super(2);
            this.a = obj;
            this.b = i;
            this.c = mn8Var;
            this.d = wm6Var;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ln8.LazyLayoutPinnableItem(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1));
        }
    }

    @rk2
    @u55
    public static final void LazyLayoutPinnableItem(@k1b Object obj, int i, @dza mn8 mn8Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2079116560);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(mn8Var) ? 256 : 128;
        }
        if ((i2 & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2079116560, i3, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:52)");
            }
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(mn8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new kn8(obj, mn8Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            kn8 kn8Var = (kn8) objRememberedValue;
            kn8Var.setIndex(i);
            kn8Var.setParentPinnableContainer((vec) jm2VarStartRestartGroup.consume(wec.getLocalPinnableContainer()));
            boolean zChanged2 = jm2VarStartRestartGroup.changed(kn8Var);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = new a(kn8Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.DisposableEffect(kn8Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, 0);
            vn2.CompositionLocalProvider(wec.getLocalPinnableContainer().provides(kn8Var), wm6Var, jm2VarStartRestartGroup, ((i3 >> 6) & 112) | yzc.i);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(obj, i, mn8Var, wm6Var, i2));
        }
    }
}
