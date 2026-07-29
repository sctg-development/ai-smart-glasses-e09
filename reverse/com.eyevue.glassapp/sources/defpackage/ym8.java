package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@u55
public final class ym8 {
    public static final int d = 8;

    @dza
    public final a3e a;

    @dza
    public final dm6<an8> b;

    @dza
    public final Map<Object, a> c = new LinkedHashMap();

    @p9f({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
    public final class a {

        @dza
        public final Object a;

        @k1b
        public final Object b;
        public int c;

        @k1b
        public wm6<? super jm2, ? super Integer, u1h> d;

        /* JADX INFO: renamed from: ym8$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,138:1\n173#2,9:139\n1223#3,6:148\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1\n*L\n100#1:139,9\n108#1:148,6\n*E\n"})
        public static final class C0801a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ ym8 a;
            public final /* synthetic */ a b;

            /* JADX INFO: renamed from: ym8$a$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,138:1\n64#2,5:139\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$1\n*L\n109#1:139,5\n*E\n"})
            public static final class C0802a extends ah8 implements gm6<z84, y84> {
                public final /* synthetic */ a a;

                /* JADX INFO: renamed from: ym8$a$a$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent$createContentLambda$1$2$1\n*L\n1#1,497:1\n111#2,2:498\n*E\n"})
                public static final class C0803a implements y84 {
                    public final /* synthetic */ a a;

                    public C0803a(a aVar) {
                        this.a = aVar;
                    }

                    @Override // defpackage.y84
                    public void dispose() {
                        this.a.d = null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0802a(a aVar) {
                    super(1);
                    this.a = aVar;
                }

                @Override // defpackage.gm6
                @dza
                public final y84 invoke(@dza z84 z84Var) {
                    return new C0803a(this.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0801a(ym8 ym8Var, a aVar) {
                super(2);
                this.a = ym8Var;
                this.b = aVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                invoke(jm2Var, num.intValue());
                return u1h.a;
            }

            @rk2
            public final void invoke(@k1b jm2 jm2Var, int i) {
                if ((i & 3) == 2 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1403994769, i, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:91)");
                }
                an8 an8VarInvoke = this.a.getItemProvider().invoke();
                int index = this.b.getIndex();
                if ((index >= an8VarInvoke.getItemCount() || !t08.areEqual(an8VarInvoke.getKey(index), this.b.getKey())) && (index = an8VarInvoke.getIndex(this.b.getKey())) != -1) {
                    this.b.c = index;
                }
                int i2 = index;
                boolean z = i2 != -1;
                ym8 ym8Var = this.a;
                a aVar = this.b;
                jm2Var.startReusableGroup(qm2.q, Boolean.valueOf(z));
                boolean zChanged = jm2Var.changed(z);
                jm2Var.startReplaceGroup(-869707859);
                if (z) {
                    jm2Var.startReplaceGroup(-2120167269);
                    zm8.m5656SkippableItemJVlU9Rs(an8VarInvoke, gdf.m1940constructorimpl(ym8Var.a), i2, gdf.m1940constructorimpl(aVar.getKey()), jm2Var, 0);
                    jm2Var.endReplaceGroup();
                } else {
                    jm2Var.deactivateToEndGroup(zChanged);
                }
                jm2Var.endReplaceGroup();
                jm2Var.endReusableGroup();
                Object key = this.b.getKey();
                boolean zChangedInstance = jm2Var.changedInstance(this.b);
                a aVar2 = this.b;
                Object objRememberedValue = jm2Var.rememberedValue();
                if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = new C0802a(aVar2);
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                dp4.DisposableEffect(key, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        public a(@dza int i, @k1b Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
            this.c = i;
        }

        private final wm6<jm2, Integer, u1h> createContentLambda() {
            return wk2.composableLambdaInstance(1403994769, true, new C0801a(ym8.this, this));
        }

        @dza
        public final wm6<jm2, Integer, u1h> getContent() {
            wm6 wm6Var = this.d;
            if (wm6Var != null) {
                return wm6Var;
            }
            wm6<jm2, Integer, u1h> wm6VarCreateContentLambda = createContentLambda();
            this.d = wm6VarCreateContentLambda;
            return wm6VarCreateContentLambda;
        }

        @k1b
        public final Object getContentType() {
            return this.b;
        }

        public final int getIndex() {
            return this.c;
        }

        @dza
        public final Object getKey() {
            return this.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ym8(@dza a3e a3eVar, @dza dm6<? extends an8> dm6Var) {
        this.a = a3eVar;
        this.b = dm6Var;
    }

    @dza
    public final wm6<jm2, Integer, u1h> getContent(int i, @dza Object obj, @k1b Object obj2) {
        a aVar = this.c.get(obj);
        if (aVar != null && aVar.getIndex() == i && t08.areEqual(aVar.getContentType(), obj2)) {
            return aVar.getContent();
        }
        a aVar2 = new a(i, obj, obj2);
        this.c.put(obj, aVar2);
        return aVar2.getContent();
    }

    @k1b
    public final Object getContentType(@k1b Object obj) {
        if (obj == null) {
            return null;
        }
        a aVar = this.c.get(obj);
        if (aVar != null) {
            return aVar.getContentType();
        }
        an8 an8VarInvoke = this.b.invoke();
        int index = an8VarInvoke.getIndex(obj);
        if (index != -1) {
            return an8VarInvoke.getContentType(index);
        }
        return null;
    }

    @dza
    public final dm6<an8> getItemProvider() {
        return this.b;
    }
}
