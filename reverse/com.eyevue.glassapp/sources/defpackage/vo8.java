package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n81#2:109\n107#2,2:110\n1855#3,2:112\n1#4:114\n1223#5,6:115\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n68#1:109\n68#1:110,2\n75#1:112,2\n86#1:115,6\n*E\n"})
public final class vo8 implements d3e, a3e {

    @dza
    public static final b d = new b(null);

    @dza
    public final d3e a;

    @dza
    public final jqa b;

    @dza
    public final Set<Object> c;

    public static final class a extends ah8 implements gm6<Object, Boolean> {
        public final /* synthetic */ d3e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d3e d3eVar) {
            super(1);
            this.a = d3eVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza Object obj) {
            d3e d3eVar = this.a;
            return Boolean.valueOf(d3eVar != null ? d3eVar.canBeSaved(obj) : true);
        }
    }

    public static final class b {

        @p9f({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion$saver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
        public static final class a extends ah8 implements wm6<q3e, vo8, Map<String, ? extends List<? extends Object>>> {
            public static final a a = new a();

            public a() {
                super(2);
            }

            @Override // defpackage.wm6
            @k1b
            public final Map<String, List<Object>> invoke(@dza q3e q3eVar, @dza vo8 vo8Var) {
                Map<String, List<Object>> mapPerformSave = vo8Var.performSave();
                if (mapPerformSave.isEmpty()) {
                    return null;
                }
                return mapPerformSave;
            }
        }

        /* JADX INFO: renamed from: vo8$b$b, reason: collision with other inner class name */
        public static final class C0745b extends ah8 implements gm6<Map<String, ? extends List<? extends Object>>, vo8> {
            public final /* synthetic */ d3e a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0745b(d3e d3eVar) {
                super(1);
                this.a = d3eVar;
            }

            @Override // defpackage.gm6
            @k1b
            public final vo8 invoke(@dza Map<String, ? extends List<? extends Object>> map) {
                return new vo8(this.a, map);
            }
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<vo8, Map<String, List<Object>>> saver(@k1b d3e d3eVar) {
            return p3e.Saver(a.a, new C0745b(d3eVar));
        }

        private b() {
        }
    }

    @p9f({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$SaveableStateProvider$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,108:1\n64#2,5:109\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$SaveableStateProvider$2$1\n*L\n88#1:109,5\n*E\n"})
    public static final class c extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ Object b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$SaveableStateProvider$2$1\n*L\n1#1,497:1\n89#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ vo8 a;
            public final /* synthetic */ Object b;

            public a(vo8 vo8Var, Object obj) {
                this.a = vo8Var;
                this.b = obj;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.c.add(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.b = obj;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            vo8.this.c.remove(this.b);
            return new a(vo8.this, this.b);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ wm6<jm2, Integer, u1h> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Object obj, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.b = obj;
            this.c = wm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            vo8.this.SaveableStateProvider(this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public vo8(@dza d3e d3eVar) {
        this.a = d3eVar;
        this.b = o7f.mutableStateOf$default(null, null, 2, null);
        this.c = new LinkedHashSet();
    }

    @Override // defpackage.a3e
    @rk2
    public void SaveableStateProvider(@dza Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-697180401);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-697180401, i2, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:82)");
            }
            a3e wrappedHolder = getWrappedHolder();
            if (wrappedHolder == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            int i3 = i2 & 14;
            wrappedHolder.SaveableStateProvider(obj, wm6Var, jm2VarStartRestartGroup, i2 & 126);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(this) | jm2VarStartRestartGroup.changedInstance(obj);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new c(obj);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            dp4.DisposableEffect(obj, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2VarStartRestartGroup, i3);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(obj, wm6Var, i));
        }
    }

    @Override // defpackage.d3e
    public boolean canBeSaved(@dza Object obj) {
        return this.a.canBeSaved(obj);
    }

    @Override // defpackage.d3e
    @k1b
    public Object consumeRestored(@dza String str) {
        return this.a.consumeRestored(str);
    }

    @k1b
    public final a3e getWrappedHolder() {
        return (a3e) this.b.getValue();
    }

    @Override // defpackage.d3e
    @dza
    public Map<String, List<Object>> performSave() {
        a3e wrappedHolder = getWrappedHolder();
        if (wrappedHolder != null) {
            Iterator<T> it = this.c.iterator();
            while (it.hasNext()) {
                wrappedHolder.removeState(it.next());
            }
        }
        return this.a.performSave();
    }

    @Override // defpackage.d3e
    @dza
    public d3e.a registerProvider(@dza String str, @dza dm6<? extends Object> dm6Var) {
        return this.a.registerProvider(str, dm6Var);
    }

    @Override // defpackage.a3e
    public void removeState(@dza Object obj) {
        a3e wrappedHolder = getWrappedHolder();
        if (wrappedHolder == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        wrappedHolder.removeState(obj);
    }

    public final void setWrappedHolder(@k1b a3e a3eVar) {
        this.b.setValue(a3eVar);
    }

    public vo8(@k1b d3e d3eVar, @k1b Map<String, ? extends List<? extends Object>> map) {
        this(f3e.SaveableStateRegistry(map, new a(d3eVar)));
    }
}
