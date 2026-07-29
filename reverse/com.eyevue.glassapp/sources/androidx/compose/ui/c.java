package androidx.compose.ui;

import defpackage.ah8;
import defpackage.an6;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.hf8;
import defpackage.if8;
import defpackage.jf8;
import defpackage.jm2;
import defpackage.js7;
import defpackage.k1b;
import defpackage.kf8;
import defpackage.kug;
import defpackage.ms7;
import defpackage.o55;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    public static final class a extends ah8 implements gm6<e.c, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza e.c cVar) {
            return Boolean.valueOf(!(cVar instanceof androidx.compose.ui.b));
        }
    }

    public static final class b extends ah8 implements wm6<e, e.c, e> {
        public final /* synthetic */ jm2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(jm2 jm2Var) {
            super(2);
            this.a = jm2Var;
        }

        @Override // defpackage.wm6
        @dza
        public final e invoke(@dza e eVar, @dza e.c cVar) {
            boolean z = cVar instanceof androidx.compose.ui.b;
            e eVarMaterializeImpl = cVar;
            if (z) {
                an6<e, jm2, Integer, e> factory = ((androidx.compose.ui.b) cVar).getFactory();
                t08.checkNotNull(factory, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                eVarMaterializeImpl = c.materializeImpl(this.a, (e) ((an6) kug.beforeCheckcastToFunctionOfArity(factory, 3)).invoke(e.m0, this.a, 0));
            }
            return eVar.then(eVarMaterializeImpl);
        }
    }

    @dza
    public static final e composed(@dza e eVar, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        return eVar.then(new androidx.compose.ui.b(gm6Var, an6Var));
    }

    public static /* synthetic */ e composed$default(e eVar, gm6 gm6Var, an6 an6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = js7.getNoInspectorInfo();
        }
        return composed(eVar, gm6Var, an6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e materializeImpl(jm2 jm2Var, e eVar) {
        if (eVar.all(a.a)) {
            return eVar;
        }
        jm2Var.startReplaceableGroup(1219399079);
        e eVar2 = (e) eVar.foldIn(e.m0, new b(jm2Var));
        jm2Var.endReplaceableGroup();
        return eVar2;
    }

    @fb8(name = "materializeModifier")
    @dza
    public static final e materializeModifier(@dza jm2 jm2Var, @dza e eVar) {
        jm2Var.startReplaceGroup(439770924);
        e eVarMaterializeImpl = materializeImpl(jm2Var, eVar);
        jm2Var.endReplaceGroup();
        return eVarMaterializeImpl;
    }

    @dza
    public static final e materializeWithCompositionLocalInjectionInternal(@dza jm2 jm2Var, @dza e eVar) {
        return eVar == e.m0 ? eVar : materializeModifier(jm2Var, new CompositionLocalMapInjectionElement(jm2Var.getCurrentCompositionLocalMap()).then(eVar));
    }

    @dza
    @o55
    public static final e composed(@dza e eVar, @dza String str, @k1b Object obj, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        return eVar.then(new hf8(str, obj, gm6Var, an6Var));
    }

    public static /* synthetic */ e composed$default(e eVar, String str, Object obj, gm6 gm6Var, an6 an6Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            gm6Var = js7.getNoInspectorInfo();
        }
        return composed(eVar, str, obj, (gm6<? super ms7, u1h>) gm6Var, (an6<? super e, ? super jm2, ? super Integer, ? extends e>) an6Var);
    }

    @dza
    @o55
    public static final e composed(@dza e eVar, @dza String str, @k1b Object obj, @k1b Object obj2, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        return eVar.then(new if8(str, obj, obj2, gm6Var, an6Var));
    }

    public static /* synthetic */ e composed$default(e eVar, String str, Object obj, Object obj2, gm6 gm6Var, an6 an6Var, int i, Object obj3) {
        if ((i & 8) != 0) {
            gm6Var = js7.getNoInspectorInfo();
        }
        return composed(eVar, str, obj, obj2, gm6Var, an6Var);
    }

    @dza
    @o55
    public static final e composed(@dza e eVar, @dza String str, @k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        return eVar.then(new jf8(str, obj, obj2, obj3, gm6Var, an6Var));
    }

    public static /* synthetic */ e composed$default(e eVar, String str, Object obj, Object obj2, Object obj3, gm6 gm6Var, an6 an6Var, int i, Object obj4) {
        if ((i & 16) != 0) {
            gm6Var = js7.getNoInspectorInfo();
        }
        return composed(eVar, str, obj, obj2, obj3, gm6Var, an6Var);
    }

    @dza
    @o55
    public static final e composed(@dza e eVar, @dza String str, @dza Object[] objArr, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super e, ? super jm2, ? super Integer, ? extends e> an6Var) {
        return eVar.then(new kf8(str, objArr, gm6Var, an6Var));
    }

    public static /* synthetic */ e composed$default(e eVar, String str, Object[] objArr, gm6 gm6Var, an6 an6Var, int i, Object obj) {
        if ((i & 4) != 0) {
            gm6Var = js7.getNoInspectorInfo();
        }
        return composed(eVar, str, objArr, (gm6<? super ms7, u1h>) gm6Var, (an6<? super e, ? super jm2, ? super Integer, ? extends e>) an6Var);
    }
}
