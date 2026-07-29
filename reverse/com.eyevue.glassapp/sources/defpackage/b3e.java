package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n148#2,3:144\n151#2,2:159\n1223#3,6:147\n1223#3,6:153\n1855#4,2:161\n1#5:163\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n77#1:144,3\n77#1:159,2\n78#1:147,6\n89#1:153,6\n103#1:161,2\n*E\n"})
public final class b3e implements a3e {

    @dza
    public static final c d = new c(null);

    @dza
    public static final o3e<b3e, ?> e = p3e.Saver(a.a, b.a);

    @dza
    public final Map<Object, Map<String, List<Object>>> a;

    @dza
    public final Map<Object, d> b;

    @k1b
    public d3e c;

    public static final class a extends ah8 implements wm6<q3e, b3e, Map<Object, Map<String, ? extends List<? extends Object>>>> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Map<Object, Map<String, List<Object>>> invoke(@dza q3e q3eVar, @dza b3e b3eVar) {
            return b3eVar.saveAll();
        }
    }

    public static final class b extends ah8 implements gm6<Map<Object, Map<String, ? extends List<? extends Object>>>, b3e> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ b3e invoke(Map<Object, Map<String, ? extends List<? extends Object>>> map) {
            return invoke2((Map<Object, Map<String, List<Object>>>) map);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final b3e invoke2(@dza Map<Object, Map<String, List<Object>>> map) {
            return new b3e(map);
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<b3e, ?> getSaver() {
            return b3e.e;
        }

        private c() {
        }
    }

    public final class d {

        @dza
        public final Object a;
        public boolean b = true;

        @dza
        public final d3e c;

        public static final class a extends ah8 implements gm6<Object, Boolean> {
            public final /* synthetic */ b3e a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b3e b3eVar) {
                super(1);
                this.a = b3eVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza Object obj) {
                d3e parentSaveableStateRegistry = this.a.getParentSaveableStateRegistry();
                return Boolean.valueOf(parentSaveableStateRegistry != null ? parentSaveableStateRegistry.canBeSaved(obj) : true);
            }
        }

        public d(Object obj) {
            this.a = obj;
            this.c = f3e.SaveableStateRegistry((Map) b3e.this.a.get(obj), new a(b3e.this));
        }

        @dza
        public final Object getKey() {
            return this.a;
        }

        @dza
        public final d3e getRegistry() {
            return this.c;
        }

        public final boolean getShouldSave() {
            return this.b;
        }

        public final void saveTo(@dza Map<Object, Map<String, List<Object>>> map) {
            if (this.b) {
                Map<String, List<Object>> mapPerformSave = this.c.performSave();
                if (mapPerformSave.isEmpty()) {
                    map.remove(this.a);
                } else {
                    map.put(this.a, mapPerformSave);
                }
            }
        }

        public final void setShouldSave(boolean z) {
            this.b = z;
        }
    }

    @p9f({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl$SaveableStateProvider$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,143:1\n1#2:144\n64#3,5:145\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl$SaveableStateProvider$1$1$1\n*L\n93#1:145,5\n*E\n"})
    public static final class e extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ d c;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl$SaveableStateProvider$1$1$1\n*L\n1#1,497:1\n94#2,3:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ d a;
            public final /* synthetic */ b3e b;
            public final /* synthetic */ Object c;

            public a(d dVar, b3e b3eVar, Object obj) {
                this.a = dVar;
                this.b = b3eVar;
                this.c = obj;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.saveTo(this.b.a);
                this.b.b.remove(this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, d dVar) {
            super(1);
            this.b = obj;
            this.c = dVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            boolean zContainsKey = b3e.this.b.containsKey(this.b);
            Object obj = this.b;
            if (!zContainsKey) {
                b3e.this.a.remove(this.b);
                b3e.this.b.put(this.b, this.c);
                return new a(this.c, b3e.this, this.b);
            }
            throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object b;
        public final /* synthetic */ wm6<jm2, Integer, u1h> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Object obj, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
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
            b3e.this.SaveableStateProvider(this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b3e() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<Object, Map<String, List<Object>>> saveAll() {
        Map<Object, Map<String, List<Object>>> mutableMap = pg9.toMutableMap(this.a);
        Iterator<T> it = this.b.values().iterator();
        while (it.hasNext()) {
            ((d) it.next()).saveTo(mutableMap);
        }
        if (mutableMap.isEmpty()) {
            return null;
        }
        return mutableMap;
    }

    @Override // defpackage.a3e
    @rk2
    public void SaveableStateProvider(@dza Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1198538093);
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
                qm2.traceEventStart(-1198538093, i2, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:75)");
            }
            jm2VarStartRestartGroup.startReusableGroup(qm2.q, obj);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                d3e d3eVar = this.c;
                if (!(d3eVar != null ? d3eVar.canBeSaved(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objRememberedValue = new d(obj);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            d dVar = (d) objRememberedValue;
            vn2.CompositionLocalProvider(f3e.getLocalSaveableStateRegistry().provides(dVar.getRegistry()), wm6Var, jm2VarStartRestartGroup, (i2 & 112) | yzc.i);
            u1h u1hVar = u1h.a;
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(this) | jm2VarStartRestartGroup.changedInstance(obj) | jm2VarStartRestartGroup.changedInstance(dVar);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new e(obj, dVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.DisposableEffect(u1hVar, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, 6);
            jm2VarStartRestartGroup.endReusableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(obj, wm6Var, i));
        }
    }

    @k1b
    public final d3e getParentSaveableStateRegistry() {
        return this.c;
    }

    @Override // defpackage.a3e
    public void removeState(@dza Object obj) {
        d dVar = this.b.get(obj);
        if (dVar != null) {
            dVar.setShouldSave(false);
        } else {
            this.a.remove(obj);
        }
    }

    public final void setParentSaveableStateRegistry(@k1b d3e d3eVar) {
        this.c = d3eVar;
    }

    public b3e(@dza Map<Object, Map<String, List<Object>>> map) {
        this.a = map;
        this.b = new LinkedHashMap();
    }

    public /* synthetic */ b3e(Map map, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new LinkedHashMap() : map);
    }
}
