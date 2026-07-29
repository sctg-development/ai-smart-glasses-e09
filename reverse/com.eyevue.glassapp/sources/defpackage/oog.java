package defpackage;

import hog.a;
import hog.d;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2183:1\n1882#1,7:2256\n1882#1,7:2263\n1882#1,7:2270\n1882#1,7:2277\n1882#1,7:2284\n1882#1,7:2291\n1882#1,7:2298\n1882#1,7:2305\n1223#2,6:2184\n1223#2,6:2190\n1223#2,6:2196\n1223#2,6:2202\n1223#2,6:2208\n1223#2,6:2214\n1223#2,6:2220\n1223#2,6:2226\n1223#2,6:2232\n1223#2,6:2238\n1223#2,6:2244\n1223#2,6:2250\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1967#1:2256,7\n1998#1:2263,7\n2029#1:2270,7\n2060#1:2277,7\n2091#1:2284,7\n2122#1:2291,7\n2152#1:2298,7\n2182#1:2305,7\n91#1:2184,6\n93#1:2190,6\n820#1:2196,6\n824#1:2202,6\n835#1:2208,6\n1779#1:2214,6\n1780#1:2220,6\n1812#1:2226,6\n1825#1:2232,6\n1829#1:2238,6\n1900#1:2244,6\n1923#1:2250,6\n*E\n"})
public final class oog {
    public static final int a = 1;

    @dza
    public static final gm6<obe<?>, u1h> b = q.a;

    @dza
    public static final kk8 c = mm8.lazy(mq8.NONE, (dm6) a.a);
    public static final float d = -1.0f;
    public static final float e = -2.0f;
    public static final float f = -3.0f;
    public static final float g = -4.0f;
    public static final float h = -5.0f;

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$SeekableStateObserver$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2183:1\n1#2:2184\n*E\n"})
    public static final class a extends ah8 implements dm6<t7f> {
        public static final a a = new a();

        /* JADX INFO: renamed from: oog$a$a, reason: collision with other inner class name */
        public static final class C0583a extends ah8 implements gm6<dm6<? extends u1h>, u1h> {
            public static final C0583a a = new C0583a();

            public C0583a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
                invoke2((dm6<u1h>) dm6Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza dm6<u1h> dm6Var) {
                dm6Var.invoke();
            }
        }

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final t7f invoke() {
            t7f t7fVar = new t7f(C0583a.a);
            t7fVar.start();
            return t7fVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateDp$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class b<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<yf4>> {
        public static final b a = new b();

        public b() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<yf4> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final pcf<yf4> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-575880366);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-575880366, i, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1992)");
            }
            pcf<yf4> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, yf4.m5424boximpl(lkh.getVisibilityThreshold(yf4.b)), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateFloat$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class c<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<Float>> {
        public static final c a = new c();

        public c() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<Float> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-522164544);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-522164544, i, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:1962)");
            }
            pcf<Float> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, null, 7, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<Float> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateInt$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class d<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<Integer>> {
        public static final d a = new d();

        public d() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<Integer> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final pcf<Integer> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-785273069);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-785273069, i, -1, "androidx.compose.animation.core.animateInt.<anonymous> (Transition.kt:2116)");
            }
            pcf<Integer> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, 1, 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntOffset$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class e<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<gu7>> {
        public static final e a = new e();

        public e() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<gu7> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1953479610);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1953479610, i, -1, "androidx.compose.animation.core.animateIntOffset.<anonymous> (Transition.kt:2086)");
            }
            pcf<gu7> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, gu7.m2070boximpl(hu7.IntOffset(1, 1)), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<gu7> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateIntSize$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class f<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<xu7>> {
        public static final f a = new f();

        public f() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<xu7> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(967893300);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(967893300, i, -1, "androidx.compose.animation.core.animateIntSize.<anonymous> (Transition.kt:2147)");
            }
            pcf<xu7> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, xu7.m5240boximpl(yu7.IntSize(1, 1)), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<xu7> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateOffset$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class g<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<kib>> {
        public static final g a = new g();

        public g() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<kib> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final pcf<kib> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(1623385561);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1623385561, i, -1, "androidx.compose.animation.core.animateOffset.<anonymous> (Transition.kt:2023)");
            }
            pcf<kib> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, kib.m2888boximpl(lkh.getVisibilityThreshold(kib.b)), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateRect$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class h<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<ocd>> {
        public static final h a = new h();

        public h() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<ocd> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(691336298);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(691336298, i, -1, "androidx.compose.animation.core.animateRect.<anonymous> (Transition.kt:2177)");
            }
            pcf<ocd> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, lkh.getVisibilityThreshold(ocd.e), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<ocd> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateSize$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class i<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<v3f>> {
        public static final i a = new i();

        public i() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<v3f> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final pcf<v3f> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1607152761);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1607152761, i, -1, "androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2054)");
            }
            pcf<v3f> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, v3f.m4806boximpl(lkh.getVisibilityThreshold(v3f.b)), 3, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S, T] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$animateValue$1\n*L\n1#1,2183:1\n*E\n"})
    public static final class j<S, T> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<T>> {
        public static final j a = new j();

        public j() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<T> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-895531546);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-895531546, i, -1, "androidx.compose.animation.core.animateValue.<anonymous> (Transition.kt:1878)");
            }
            pcf<T> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, null, 7, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createChildTransitionInternal$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2183:1\n64#2,5:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createChildTransitionInternal$1$1\n*L\n1831#1:2184,5\n*E\n"})
    public static final class k extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ hog<S> a;
        public final /* synthetic */ hog<T> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createChildTransitionInternal$1$1\n*L\n1#1,497:1\n1832#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ hog a;
            public final /* synthetic */ hog b;

            public a(hog hogVar, hog hogVar2) {
                this.a = hogVar;
                this.b = hogVar2;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.removeTransition$animation_core_release(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(hog<S> hogVar, hog<T> hogVar2) {
            super(1);
            this.a = hogVar;
            this.b = hogVar2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.addTransition$animation_core_release(this.b);
            return new a(this.a, this.b);
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createDeferredAnimation$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2183:1\n64#2,5:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createDeferredAnimation$1$1\n*L\n1781#1:2184,5\n*E\n"})
    public static final class l extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ hog<S> a;
        public final /* synthetic */ hog<S>.a<T, V> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createDeferredAnimation$1$1\n*L\n1#1,497:1\n1782#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ hog a;
            public final /* synthetic */ hog.a b;

            public a(hog hogVar, hog.a aVar) {
                this.a = hogVar;
                this.b = aVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.removeAnimation$animation_core_release(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(hog<S> hogVar, hog<S>.a<T, V> aVar) {
            super(1);
            this.a = hogVar;
            this.b = aVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a, this.b);
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createTransitionAnimation$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2183:1\n64#2,5:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createTransitionAnimation$1$1\n*L\n1925#1:2184,5\n*E\n"})
    public static final class m extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ hog<S> a;
        public final /* synthetic */ hog<S>.d<T, V> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt$createTransitionAnimation$1$1\n*L\n1#1,497:1\n1926#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ hog a;
            public final /* synthetic */ hog.d b;

            public a(hog hogVar, hog.d dVar) {
                this.a = hogVar;
                this.b = dVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.removeAnimation$animation_core_release(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(hog<S> hogVar, hog<S>.d<T, V> dVar) {
            super(1);
            this.a = hogVar;
            this.b = dVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.addAnimation$animation_core_release(this.b);
            return new a(this.a, this.b);
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2183:1\n120#2,10:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$1$1\n*L\n826#1:2184,10\n*E\n"})
    @si3(c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", f = "Transition.kt", i = {0}, l = {2189}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class n extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public final /* synthetic */ wog<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(wog<T> wogVar, uy2<? super n> uy2Var) {
            super(2, uy2Var);
            this.d = wogVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new n(this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((n) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ira compositionContinuationMutex$animation_core_release;
            wog wogVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ((obe) this.d).observeTotalDuration$animation_core_release();
                compositionContinuationMutex$animation_core_release = ((obe) this.d).getCompositionContinuationMutex$animation_core_release();
                wog wogVar2 = this.d;
                this.a = compositionContinuationMutex$animation_core_release;
                this.b = wogVar2;
                this.c = 1;
                if (compositionContinuationMutex$animation_core_release.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wogVar = wogVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wogVar = (wog) this.b;
                compositionContinuationMutex$animation_core_release = (ira) this.a;
                opd.throwOnFailure(obj);
            }
            try {
                ((obe) wogVar).setComposedTargetState$animation_core_release(wogVar.getTargetState());
                ko1 compositionContinuation$animation_core_release = ((obe) wogVar).getCompositionContinuation$animation_core_release();
                if (compositionContinuation$animation_core_release != null) {
                    lpd.a aVar = lpd.b;
                    compositionContinuation$animation_core_release.resumeWith(lpd.m3125constructorimpl(wogVar.getTargetState()));
                }
                ((obe) wogVar).setCompositionContinuation$animation_core_release(null);
                return u1h.a;
            } finally {
                compositionContinuationMutex$animation_core_release.unlock(null);
            }
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2183:1\n64#2,5:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$2$1\n*L\n836#1:2184,5\n*E\n"})
    public static final class o extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ hog<T> a;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt$rememberTransition$2$1\n*L\n1#1,497:1\n839#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ hog a;

            public a(hog hogVar) {
                this.a = hogVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.onDisposed$animation_core_release();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(hog<T> hogVar) {
            super(1);
            this.a = hogVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a);
        }
    }

    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$updateTransition$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2183:1\n64#2,5:2184\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/TransitionKt$updateTransition$1$1\n*L\n94#1:2184,5\n*E\n"})
    public static final class p extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ hog<T> a;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt$updateTransition$1$1\n*L\n1#1,497:1\n97#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ hog a;

            public a(hog hogVar) {
                this.a = hogVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.onDisposed$animation_core_release();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(hog<T> hogVar) {
            super(1);
            this.a = hogVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a);
        }
    }

    public static final class q extends ah8 implements gm6<obe<?>, u1h> {
        public static final q a = new q();

        public q() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(obe<?> obeVar) {
            invoke2(obeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza obe<?> obeVar) {
            obeVar.onTotalDurationChanged$animation_core_release();
        }
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<yf4> animateDp(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<yf4>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, yf4> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = b.a;
        }
        if ((i3 & 2) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        wtg<yf4, sy> vectorConverter = ibh.getVectorConverter(yf4.b);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<Float> animateFloat(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<Float>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, Float> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = c.a;
        }
        if ((i3 & 2) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        wtg<Float, sy> vectorConverter = ibh.getVectorConverter(ns5.a);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<Integer> animateInt(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<Integer>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, Integer> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = d.a;
        }
        if ((i3 & 2) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        wtg<Integer, sy> vectorConverter = ibh.getVectorConverter(lt7.a);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<gu7> animateIntOffset(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<gu7>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, gu7> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = e.a;
        }
        if ((i3 & 2) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        wtg<gu7, ty> vectorConverter = ibh.getVectorConverter(gu7.b);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<xu7> animateIntSize(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<xu7>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, xu7> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = f.a;
        }
        if ((i3 & 2) != 0) {
            str = "IntSizeAnimation";
        }
        String str2 = str;
        wtg<xu7, ty> vectorConverter = ibh.getVectorConverter(xu7.b);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<kib> animateOffset(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<kib>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, kib> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = g.a;
        }
        if ((i3 & 2) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        wtg<kib, ty> vectorConverter = ibh.getVectorConverter(kib.b);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<ocd> animateRect(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<ocd>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, ocd> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = h.a;
        }
        if ((i3 & 2) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        wtg<ocd, vy> vectorConverter = ibh.getVectorConverter(ocd.e);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<v3f> animateSize(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<v3f>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, v3f> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            an6Var = i.a;
        }
        if ((i3 & 2) != 0) {
            str = "SizeAnimation";
        }
        String str2 = str;
        wtg<v3f, ty> vectorConverter = ibh.getVectorConverter(v3f.b);
        int i4 = i2 & 14;
        int i5 = i2 << 3;
        int i6 = i4 | (i5 & androidx.mediarouter.media.j.b) | (i5 & 7168) | (i5 & 57344);
        int i7 = (i6 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i7)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i7)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i6 >> 3) & 112)), vectorConverter, str2, jm2Var, (i6 & 14) | ((i6 << 6) & 458752));
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S, T, V extends wy> bff<T> animateValue(@dza hog<S> hogVar, @dza wtg<T, V> wtgVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<T>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, ? extends T> an6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            an6Var = j.a;
        }
        if ((i3 & 4) != 0) {
            str = "ValueAnimation";
        }
        int i4 = (i2 >> 9) & 112;
        return createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i4)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i4)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i2 >> 3) & 112)), wtgVar, str, jm2Var, (i2 & 14) | (57344 & (i2 << 9)) | ((i2 << 6) & 458752));
    }

    @sk2(scheme = "[0[0]]")
    @dza
    @p65
    @rk2
    public static final <S, T> hog<T> createChildTransition(@dza hog<S> hogVar, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, ? extends T> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            str = "ChildTransition";
        }
        String str2 = str;
        int i4 = i2 & 14;
        if (((i4 ^ 6) <= 4 || !jm2Var.changed(hogVar)) && (i2 & 6) != 4) {
            z = false;
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = hogVar.getCurrentState();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (hogVar.isSeeking()) {
            objRememberedValue = hogVar.getCurrentState();
        }
        int i5 = (i2 >> 3) & 112;
        return createChildTransitionInternal(hogVar, an6Var.invoke(objRememberedValue, jm2Var, Integer.valueOf(i5)), an6Var.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i5)), str2, jm2Var, i4 | ((i2 << 6) & 7168));
    }

    @dza
    @rk2
    @o1d
    public static final <S, T> hog<T> createChildTransitionInternal(@dza hog<S> hogVar, T t, T t2, @dza String str, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-198307638, i2, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1823)");
        }
        int i3 = (i2 & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && jm2Var.changed(hogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new hog(new lqa(t), hogVar, hogVar.getLabel() + " > " + str);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        hog<T> hogVar2 = (hog) objRememberedValue;
        if ((i3 <= 4 || !jm2Var.changed(hogVar)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zChanged = jm2Var.changed(hogVar2) | z;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new k(hogVar, hogVar2);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.DisposableEffect(hogVar2, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2Var, 0);
        if (hogVar.isSeeking()) {
            hogVar2.seek(t, t2, hogVar.getLastSeekedTimeNanos$animation_core_release());
        } else {
            hogVar2.updateTarget$animation_core_release(t2);
            hogVar2.setSeeking$animation_core_release(false);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hogVar2;
    }

    @dza
    @fpd({fpd.a.LIBRARY})
    @rk2
    public static final <S, T, V extends wy> hog<S>.a<T, V> createDeferredAnimation(@dza hog<S> hogVar, @dza wtg<T, V> wtgVar, @k1b String str, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1714122528, i2, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1777)");
        }
        int i4 = (i2 & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i4 > 4 && jm2Var.changed(hogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = hogVar.new a(wtgVar, str);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        hog<S>.a<T, V> aVar = (hog.a) objRememberedValue;
        if ((i4 <= 4 || !jm2Var.changed(hogVar)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zChangedInstance = jm2Var.changedInstance(aVar) | z;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new l(hogVar, aVar);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.DisposableEffect(aVar, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2Var, 0);
        if (hogVar.isSeeking()) {
            aVar.setupSeeking$animation_core_release();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return aVar;
    }

    @dza
    @rk2
    @o1d
    public static final <S, T, V extends wy> bff<T> createTransitionAnimation(@dza hog<S> hogVar, T t, T t2, @dza dl5<T> dl5Var, @dza wtg<T, V> wtgVar, @dza String str, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-304821198, i2, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1898)");
        }
        int i3 = (i2 & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && jm2Var.changed(hogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            Object dVar = hogVar.new d(t, py.createZeroVectorFrom(wtgVar, t2), wtgVar, str);
            jm2Var.updateRememberedValue(dVar);
            objRememberedValue = dVar;
        }
        hog.d dVar2 = (hog.d) objRememberedValue;
        if (hogVar.isSeeking()) {
            dVar2.updateInitialAndTargetValue$animation_core_release(t, t2, dl5Var);
        } else {
            dVar2.updateTargetValue$animation_core_release(t2, dl5Var);
        }
        if ((i3 <= 4 || !jm2Var.changed(hogVar)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zChanged = jm2Var.changed(dVar2) | z;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new m(hogVar, dVar2);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.DisposableEffect(dVar2, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return dVar2;
    }

    @dza
    public static final t7f getSeekableStateObserver() {
        return (t7f) c.getValue();
    }

    @dza
    @rk2
    public static final <T> hog<T> rememberTransition(@dza wog<T> wogVar, @k1b String str, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1643203617, i2, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:818)");
        }
        int i4 = (i2 & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i4 > 4 && jm2Var.changed(wogVar)) || (i2 & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new hog((wog) wogVar, str);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        hog<T> hogVar = (hog) objRememberedValue;
        if (wogVar instanceof obe) {
            jm2Var.startReplaceGroup(1030282692);
            T currentState = wogVar.getCurrentState();
            T targetState = wogVar.getTargetState();
            if ((i4 <= 4 || !jm2Var.changed(wogVar)) && (i2 & 6) != 4) {
                z = false;
            }
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (z || objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = new n(wogVar, null);
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            dp4.LaunchedEffect(currentState, targetState, (wm6) objRememberedValue2, jm2Var, 0);
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(1030744251);
            hogVar.animateTo$animation_core_release(wogVar.getTargetState(), jm2Var, 0);
            jm2Var.endReplaceGroup();
        }
        boolean zChanged = jm2Var.changed(hogVar);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue3 == jm2.a.getEmpty()) {
            objRememberedValue3 = new o(hogVar);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        dp4.DisposableEffect(hogVar, (gm6<? super z84, ? extends y84>) objRememberedValue3, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hogVar;
    }

    @dza
    @rk2
    public static final <T> hog<T> updateTransition(T t, @k1b String str, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(2029166765, i2, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:89)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = new hog(t, str);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        hog<T> hogVar = (hog) objRememberedValue;
        hogVar.animateTo$animation_core_release(t, jm2Var, (i2 & 8) | 48 | (i2 & 14));
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new p(hogVar);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.DisposableEffect(hogVar, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2Var, 54);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hogVar;
    }

    @qz3(message = "Use rememberTransition() instead", replaceWith = @bkd(expression = "rememberTransition(transitionState, label)", imports = {}))
    @dza
    @rk2
    public static final <T> hog<T> updateTransition(@dza lqa<T> lqaVar, @k1b String str, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(882913843, i2, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:871)");
        }
        hog<T> hogVarRememberTransition = rememberTransition(lqaVar, str, jm2Var, i2 & 126, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return hogVarRememberTransition;
    }
}
