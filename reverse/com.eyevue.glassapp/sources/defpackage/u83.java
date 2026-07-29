package defpackage;

import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,146:1\n1223#2,3:147\n1226#2,3:151\n1223#2,6:154\n1223#2,6:160\n1#3:150\n350#4,7:166\n33#5,6:173\n33#5,6:214\n68#6,6:179\n74#6:213\n78#6:224\n78#7,11:185\n91#7:223\n456#8,8:196\n464#8,3:210\n467#8,3:220\n3737#9,6:204\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt\n*L\n105#1:147,3\n105#1:151,3\n106#1:154,6\n111#1:160,6\n117#1:166,7\n126#1:173,6\n139#1:214,6\n138#1:179,6\n138#1:213\n138#1:224\n138#1:185,11\n138#1:223\n138#1:196,8\n138#1:210,3\n138#1:220,3\n138#1:204,6\n*E\n"})
public final class u83 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ T a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ dl5<Float> c;
        public final /* synthetic */ String d;
        public final /* synthetic */ an6<T, jm2, Integer, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(T t, androidx.compose.ui.e eVar, dl5<Float> dl5Var, String str, an6<? super T, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = t;
            this.b = eVar;
            this.c = dl5Var;
            this.d = str;
            this.e = an6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            u83.Crossfade(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ dl5<Float> c;
        public final /* synthetic */ an6<Object, jm2, Integer, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Object obj, androidx.compose.ui.e eVar, dl5<Float> dl5Var, an6<Object, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = eVar;
            this.c = dl5Var;
            this.d = an6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            u83.Crossfade(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class c<T> extends ah8 implements gm6<T, T> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public final T invoke(T t) {
            return t;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> extends ah8 implements gm6<T, Boolean> {
        public final /* synthetic */ hog<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(hog<T> hogVar) {
            super(1);
            this.a = hogVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(T t) {
            return Boolean.valueOf(!t08.areEqual(t, this.a.getTargetState()));
        }
    }

    @p9f({"SMAP\nCrossfade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,146:1\n1967#2:147\n1964#2:148\n1882#2,7:149\n1223#3,6:156\n68#4,6:162\n74#4:196\n78#4:201\n78#5,11:168\n91#5:200\n456#6,8:179\n464#6,3:193\n467#6,3:197\n3737#7,6:187\n81#8:202\n*S KotlinDebug\n*F\n+ 1 Crossfade.kt\nandroidx/compose/animation/CrossfadeKt$Crossfade$5$1\n*L\n128#1:147\n128#1:148\n128#1:149,7\n131#1:156,6\n131#1:162,6\n131#1:196\n131#1:201\n131#1:168,11\n131#1:200\n131#1:179,8\n131#1:193,3\n131#1:197,3\n131#1:187,6\n128#1:202\n*E\n"})
    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ hog<T> a;
        public final /* synthetic */ dl5<Float> b;
        public final /* synthetic */ T c;
        public final /* synthetic */ an6<T, jm2, Integer, u1h> d;

        public static final class a extends ah8 implements gm6<androidx.compose.ui.graphics.c, u1h> {
            public final /* synthetic */ bff<Float> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(bff<Float> bffVar) {
                super(1);
                this.a = bffVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.graphics.c cVar) {
                invoke2(cVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza androidx.compose.ui.graphics.c cVar) {
                cVar.setAlpha(e.invoke$lambda$1(this.a));
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        public static final class b<T> extends ah8 implements an6<hog.b<T>, jm2, Integer, dl5<Float>> {
            public final /* synthetic */ dl5<Float> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(dl5<Float> dl5Var) {
                super(3);
                this.a = dl5Var;
            }

            @Override // defpackage.an6
            public /* bridge */ /* synthetic */ dl5<Float> invoke(Object obj, jm2 jm2Var, Integer num) {
                return invoke((hog.b) obj, jm2Var, num.intValue());
            }

            @ll2(applier = "androidx.compose.ui.UiComposable")
            @dza
            @rk2
            public final dl5<Float> invoke(@dza hog.b<T> bVar, @k1b jm2 jm2Var, int i) {
                jm2Var.startReplaceGroup(438406499);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(438406499, i, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:128)");
                }
                dl5<Float> dl5Var = this.a;
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2Var.endReplaceGroup();
                return dl5Var;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(hog<T> hogVar, dl5<Float> dl5Var, T t, an6<? super T, ? super jm2, ? super Integer, u1h> an6Var) {
            super(2);
            this.a = hogVar;
            this.b = dl5Var;
            this.c = t;
            this.d = an6Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$1(bff<Float> bffVar) {
            return bffVar.getValue().floatValue();
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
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
        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1426421288, i, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            hog<T> hogVar = this.a;
            b bVar = new b(this.b);
            T t = this.c;
            wtg<Float, sy> vectorConverter = ibh.getVectorConverter(ns5.a);
            Object currentState = hogVar.getCurrentState();
            jm2Var.startReplaceGroup(-438678252);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
            }
            float f = t08.areEqual(currentState, t) ? 1.0f : 0.0f;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            Float fValueOf = Float.valueOf(f);
            Object targetState = hogVar.getTargetState();
            jm2Var.startReplaceGroup(-438678252);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
            }
            float f2 = t08.areEqual(targetState, t) ? 1.0f : 0.0f;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            bff bffVarCreateTransitionAnimation = oog.createTransitionAnimation(hogVar, fValueOf, Float.valueOf(f2), bVar.invoke(hogVar.getSegment(), jm2Var, 0), vectorConverter, "FloatAnimation", jm2Var, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
            boolean zChanged = jm2Var.changed(bffVarCreateTransitionAnimation);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(bffVarCreateTransitionAnimation);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarGraphicsLayer = androidx.compose.ui.graphics.b.graphicsLayer(aVar, (gm6) objRememberedValue);
            an6<T, jm2, Integer, u1h> an6Var = this.d;
            T t2 = this.c;
            jm2Var.startReplaceableGroup(733328855);
            iy9 iy9VarRememberBoxMeasurePolicy = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2Var, 0);
            jm2Var.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
            wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
            hm2.a aVar2 = hm2.p;
            dm6<hm2> constructor = aVar2.getConstructor();
            an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf = gj8.modifierMaterializerOf(eVarGraphicsLayer);
            if (jm2Var.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2Var.startReusableNode();
            if (jm2Var.getInserting()) {
                jm2Var.createNode(constructor);
            } else {
                jm2Var.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy, aVar2.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar2.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            an6VarModifierMaterializerOf.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2Var)), jm2Var, 0);
            jm2Var.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.e.a;
            an6Var.invoke(t2, jm2Var, 0);
            jm2Var.endReplaceableGroup();
            jm2Var.endNode();
            jm2Var.endReplaceableGroup();
            jm2Var.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ hog<T> a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ dl5<Float> c;
        public final /* synthetic */ gm6<T, Object> d;
        public final /* synthetic */ an6<T, jm2, Integer, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(hog<T> hogVar, androidx.compose.ui.e eVar, dl5<Float> dl5Var, gm6<? super T, ? extends Object> gm6Var, an6<? super T, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = hogVar;
            this.b = eVar;
            this.c = dl5Var;
            this.d = gm6Var;
            this.e = an6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            u83.Crossfade(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @rk2
    public static final <T> void Crossfade(T t, @k1b androidx.compose.ui.e eVar, @k1b dl5<Float> dl5Var, @k1b String str, @dza an6<? super T, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        dl5<Float> dl5Var2;
        int i5;
        int i6;
        String str2;
        int i7;
        int i8;
        androidx.compose.ui.e eVar3;
        dl5<Float> dl5VarTween$default;
        String str3;
        dl5<Float> dl5Var3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-310686752);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? jm2VarStartRestartGroup.changed(t) : jm2VarStartRestartGroup.changedInstance(t) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    dl5Var2 = dl5Var;
                    if (jm2VarStartRestartGroup.changedInstance(dl5Var2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & gu1.l) == 0) {
                        str2 = str;
                        if (jm2VarStartRestartGroup.changed(str2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i2 & 16) != 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((i & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 9363) == 9362 || !jm2VarStartRestartGroup.getSkipping()) {
                        if (i9 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                        } else {
                            dl5VarTween$default = dl5Var2;
                        }
                        if (i6 != 0) {
                            str3 = "Crossfade";
                        } else {
                            str3 = str2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                        }
                        int i10 = i3 & 58352;
                        String str4 = str3;
                        Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i10, 4);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        str2 = str4;
                        dl5Var3 = dl5VarTween$default;
                    } else {
                        jm2VarStartRestartGroup.skipToGroupEnd();
                        eVar3 = eVar2;
                        dl5Var3 = dl5Var2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
                    }
                }
                i3 |= gu1.l;
                str2 = str;
                if ((i2 & 16) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i11 = i3 & 58352;
                    String str5 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i11, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str5;
                    dl5Var3 = dl5VarTween$default;
                } else {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i12 = i3 & 58352;
                    String str6 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i12, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str6;
                    dl5Var3 = dl5VarTween$default;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
                }
            }
            i3 |= 384;
            dl5Var2 = dl5Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & gu1.l) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 16) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i13 = i3 & 58352;
                    String str7 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i13, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str7;
                    dl5Var3 = dl5VarTween$default;
                } else {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i14 = i3 & 58352;
                    String str8 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i14, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str8;
                    dl5Var3 = dl5VarTween$default;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
                }
            }
            i3 |= gu1.l;
            str2 = str;
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i15 = i3 & 58352;
                String str9 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i15, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str9;
                dl5Var3 = dl5VarTween$default;
            } else {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i16 = i3 & 58352;
                String str10 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i16, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str10;
                dl5Var3 = dl5VarTween$default;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                dl5Var2 = dl5Var;
                if (jm2VarStartRestartGroup.changedInstance(dl5Var2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & gu1.l) == 0) {
                    str2 = str;
                    if (jm2VarStartRestartGroup.changed(str2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 16) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i17 = i3 & 58352;
                    String str11 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i17, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str11;
                    dl5Var3 = dl5VarTween$default;
                } else {
                    if (i9 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i18 = i3 & 58352;
                    String str12 = str3;
                    Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i18, 4);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    str2 = str12;
                    dl5Var3 = dl5VarTween$default;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
                }
            }
            i3 |= gu1.l;
            str2 = str;
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i19 = i3 & 58352;
                String str13 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i19, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str13;
                dl5Var3 = dl5VarTween$default;
            } else {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i110 = i3 & 58352;
                String str14 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i110, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str14;
                dl5Var3 = dl5VarTween$default;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
            }
        }
        i3 |= 384;
        dl5Var2 = dl5Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & gu1.l) == 0) {
                str2 = str;
                if (jm2VarStartRestartGroup.changed(str2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i111 = i3 & 58352;
                String str15 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i111, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str15;
                dl5Var3 = dl5VarTween$default;
            } else {
                if (i9 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i112 = i3 & 58352;
                String str16 = str3;
                Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i112, 4);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                str2 = str16;
                dl5Var3 = dl5VarTween$default;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
            }
        }
        i3 |= gu1.l;
        str2 = str;
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) == 9362) {
            if (i9 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
            } else {
                dl5VarTween$default = dl5Var2;
            }
            if (i6 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            int i113 = i3 & 58352;
            String str17 = str3;
            Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i113, 4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            str2 = str17;
            dl5Var3 = dl5VarTween$default;
        } else {
            if (i9 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
            } else {
                dl5VarTween$default = dl5Var2;
            }
            if (i6 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            int i114 = i3 & 58352;
            String str18 = str3;
            Crossfade(oog.updateTransition(t, str3, jm2VarStartRestartGroup, (i3 & 14) | ((i3 >> 6) & 112), 0), eVar3, dl5VarTween$default, (gm6) null, an6Var, jm2VarStartRestartGroup, i114, 4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            str2 = str18;
            dl5Var3 = dl5VarTween$default;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(t, eVar3, dl5Var3, str2, an6Var, i, i2));
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Crossfade API now has a new label parameter added.")
    @rk2
    public static final /* synthetic */ void Crossfade(Object obj, androidx.compose.ui.e eVar, dl5 dl5Var, an6 an6Var, jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(523603005);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? jm2VarStartRestartGroup.changed(obj) : jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(dl5Var) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(an6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (i5 != 0) {
                dl5Var = ny.tween$default(0, 0, null, 7, null);
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(523603005, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:71)");
            }
            Crossfade(oog.updateTransition(obj, (String) null, jm2VarStartRestartGroup, i3 & 14, 2), eVar, (dl5<Float>) dl5Var, (gm6) null, an6Var, jm2VarStartRestartGroup, (i3 & 1008) | ((i3 << 3) & 57344), 4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        dl5 dl5Var2 = dl5Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(obj, eVar2, dl5Var2, an6Var, i, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016d  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195 A[LOOP:0: B:103:0x0178->B:108:0x0195, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x019b  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b4 A[LOOP:1: B:114:0x01b2->B:115:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x0208  */
    /* JADX WARN: Code duplicated, block: B:123:0x0214  */
    /* JADX WARN: Code duplicated, block: B:124:0x0218  */
    /* JADX WARN: Code duplicated, block: B:127:0x0237  */
    /* JADX WARN: Code duplicated, block: B:129:0x0245  */
    /* JADX WARN: Code duplicated, block: B:132:0x0278  */
    /* JADX WARN: Code duplicated, block: B:134:0x028e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0299  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:145:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0199 A[EDGE_INSN: B:146:0x0199->B:110:0x0199 BREAK  A[LOOP:0: B:103:0x0178->B:108:0x0195], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0134  */
    /* JADX WARN: Code duplicated, block: B:91:0x0136  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    @e55
    public static final <T> void Crossfade(@dza hog<T> hogVar, @k1b androidx.compose.ui.e eVar, @k1b dl5<Float> dl5Var, @k1b gm6<? super T, ? extends Object> gm6Var, @dza an6<? super T, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        dl5<Float> dl5Var2;
        int i5;
        int i6;
        gm6<? super T, ? extends Object> gm6Var2;
        int i7;
        int i8;
        dl5<Float> dl5VarTween$default;
        gm6<? super T, ? extends Object> gm6Var3;
        Object objRememberedValue;
        jm2.a aVar;
        Object obj;
        p7f p7fVar;
        Object objRememberedValue2;
        cqa cqaVar;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        int size;
        int i9;
        dl5<Float> dl5Var3;
        gm6<? super T, ? extends Object> gm6Var4;
        wm6 wm6Var;
        Iterator<T> it;
        int i10;
        int size2;
        int i11;
        boolean z;
        Object objRememberedValue3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(679005231);
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(hogVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 1;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    dl5Var2 = dl5Var;
                    if (jm2VarStartRestartGroup.changedInstance(dl5Var2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 4;
                if (i6 != 0) {
                    if ((i & gu1.l) == 0) {
                        gm6Var2 = gm6Var;
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i2 & 8) != 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((i & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 9363) != 9362 && jm2VarStartRestartGroup.getSkipping()) {
                        jm2VarStartRestartGroup.skipToGroupEnd();
                        dl5Var3 = dl5Var2;
                        gm6Var4 = gm6Var2;
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        }
                        if (i4 != 0) {
                            dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                        } else {
                            dl5VarTween$default = dl5Var2;
                        }
                        if (i6 != 0) {
                            gm6Var3 = c.a;
                        } else {
                            gm6Var3 = gm6Var2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        obj = objRememberedValue;
                        if (objRememberedValue == aVar.getEmpty()) {
                            p7f p7fVarMutableStateListOf = j7f.mutableStateListOf();
                            p7fVarMutableStateListOf.add(hogVar.getCurrentState());
                            jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf);
                            obj = p7fVarMutableStateListOf;
                        }
                        p7fVar = (p7f) obj;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == aVar.getEmpty()) {
                            objRememberedValue2 = n5e.mutableScatterMapOf();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        cqaVar = (cqa) objRememberedValue2;
                        if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                            jm2VarStartRestartGroup.startReplaceGroup(860660313);
                            if (p7fVar.size() != 1 && t08.areEqual(p7fVar.get(0), hogVar.getTargetState())) {
                                jm2VarStartRestartGroup.startReplaceGroup(860984945);
                                jm2VarStartRestartGroup.endReplaceGroup();
                            } else {
                                jm2VarStartRestartGroup.startReplaceGroup(860794667);
                                if ((i3 & 14) == 4) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                                if (!z || objRememberedValue3 == aVar.getEmpty()) {
                                    objRememberedValue3 = new d(hogVar);
                                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                                cqaVar.clear();
                                jm2VarStartRestartGroup.endReplaceGroup();
                            }
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860990897);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (!cqaVar.contains(hogVar.getTargetState())) {
                            jm2VarStartRestartGroup.startReplaceGroup(861052122);
                            it = p7fVar.iterator();
                            i10 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i10 = -1;
                                    break;
                                } else if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            if (i10 == -1) {
                                p7fVar.add(hogVar.getTargetState());
                            } else {
                                p7fVar.set(i10, hogVar.getTargetState());
                            }
                            cqaVar.clear();
                            size2 = p7fVar.size();
                            for (i11 = 0; i11 < size2; i11++) {
                                T t = p7fVar.get(i11);
                                cqaVar.set(t, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t, an6Var), jm2VarStartRestartGroup, 54));
                            }
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(861812273);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                        iy9 iy9VarRememberBoxMeasurePolicy = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        hm2.a aVar2 = hm2.p;
                        constructor = aVar2.getConstructor();
                        an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf = gj8.modifierMaterializerOf(eVar2);
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy, aVar2.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
                        if (!jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        an6VarModifierMaterializerOf.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                        androidx.compose.foundation.layout.e eVar3 = androidx.compose.foundation.layout.e.a;
                        jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                        size = p7fVar.size();
                        for (i9 = 0; i9 < size; i9++) {
                            T t2 = p7fVar.get(i9);
                            jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t2));
                            wm6Var = (wm6) cqaVar.get(t2);
                            if (wm6Var == null) {
                                jm2VarStartRestartGroup.startReplaceGroup(821713034);
                                jm2VarStartRestartGroup.endReplaceGroup();
                            } else {
                                jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                                wm6Var.invoke(jm2VarStartRestartGroup, 0);
                                jm2VarStartRestartGroup.endReplaceGroup();
                            }
                            jm2VarStartRestartGroup.endMovableGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                        jm2VarStartRestartGroup.endReplaceableGroup();
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceableGroup();
                        jm2VarStartRestartGroup.endReplaceableGroup();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        dl5Var3 = dl5VarTween$default;
                        gm6Var4 = gm6Var3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
                    }
                }
                i3 |= gu1.l;
                gm6Var2 = gm6Var;
                if ((i2 & 8) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf2 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf2.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf2);
                        obj = p7fVarMutableStateListOf2;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t3 = p7fVar.get(i11);
                            cqaVar.set(t3, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t3, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy2 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar3 = hm2.p;
                    constructor = aVar3.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf2 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy2, aVar3.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf2.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar4 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t4 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t4));
                        wm6Var = (wm6) cqaVar.get(t4);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf3 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf3.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf3);
                        obj = p7fVarMutableStateListOf3;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t5 = p7fVar.get(i11);
                            cqaVar.set(t5, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t5, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy3 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar4 = hm2.p;
                    constructor = aVar4.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf3 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy3, aVar4.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar4.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar4.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf3.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar5 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t6 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t6));
                        wm6Var = (wm6) cqaVar.get(t6);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
                }
            }
            i3 |= 384;
            dl5Var2 = dl5Var;
            i6 = i2 & 4;
            if (i6 != 0) {
                if ((i & gu1.l) == 0) {
                    gm6Var2 = gm6Var;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 8) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf4 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf4.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf4);
                        obj = p7fVarMutableStateListOf4;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t7 = p7fVar.get(i11);
                            cqaVar.set(t7, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t7, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy4 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar5 = hm2.p;
                    constructor = aVar5.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf4 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy4, aVar5.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar5.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf4.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar6 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t8 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t8));
                        wm6Var = (wm6) cqaVar.get(t8);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf5 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf5.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf5);
                        obj = p7fVarMutableStateListOf5;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t9 = p7fVar.get(i11);
                            cqaVar.set(t9, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t9, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy5 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar6 = hm2.p;
                    constructor = aVar6.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf5 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy5, aVar6.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar6.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar6.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf5.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar7 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t10 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t10));
                        wm6Var = (wm6) cqaVar.get(t10);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
                }
            }
            i3 |= gu1.l;
            gm6Var2 = gm6Var;
            if ((i2 & 8) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf6 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf6.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf6);
                    obj = p7fVarMutableStateListOf6;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t11 = p7fVar.get(i11);
                        cqaVar.set(t11, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t11, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy6 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar7 = hm2.p;
                constructor = aVar7.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf6 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy6, aVar7.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar7.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar7.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf6.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar8 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t12 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t12));
                    wm6Var = (wm6) cqaVar.get(t12);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf7 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf7.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf7);
                    obj = p7fVarMutableStateListOf7;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t13 = p7fVar.get(i11);
                        cqaVar.set(t13, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t13, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy7 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar8 = hm2.p;
                constructor = aVar8.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf7 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy7, aVar8.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar8.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar8.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf7.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar9 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t14 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t14));
                    wm6Var = (wm6) cqaVar.get(t14);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 2;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                dl5Var2 = dl5Var;
                if (jm2VarStartRestartGroup.changedInstance(dl5Var2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 4;
            if (i6 != 0) {
                if ((i & gu1.l) == 0) {
                    gm6Var2 = gm6Var;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 8) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf8 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf8.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf8);
                        obj = p7fVarMutableStateListOf8;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t15 = p7fVar.get(i11);
                            cqaVar.set(t15, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t15, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy8 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar9 = hm2.p;
                    constructor = aVar9.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf8 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy8, aVar9.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap8, aVar9.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar9.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf8.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar10 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t16 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t16));
                        wm6Var = (wm6) cqaVar.get(t16);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    }
                    if (i4 != 0) {
                        dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                    } else {
                        dl5VarTween$default = dl5Var2;
                    }
                    if (i6 != 0) {
                        gm6Var3 = c.a;
                    } else {
                        gm6Var3 = gm6Var2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    obj = objRememberedValue;
                    if (objRememberedValue == aVar.getEmpty()) {
                        p7f p7fVarMutableStateListOf9 = j7f.mutableStateListOf();
                        p7fVarMutableStateListOf9.add(hogVar.getCurrentState());
                        jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf9);
                        obj = p7fVarMutableStateListOf9;
                    }
                    p7fVar = (p7f) obj;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == aVar.getEmpty()) {
                        objRememberedValue2 = n5e.mutableScatterMapOf();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    cqaVar = (cqa) objRememberedValue2;
                    if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(860660313);
                        if (p7fVar.size() != 1) {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(860794667);
                            if ((i3 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (!z) {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new d(hogVar);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                            cqaVar.clear();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860990897);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (!cqaVar.contains(hogVar.getTargetState())) {
                        jm2VarStartRestartGroup.startReplaceGroup(861052122);
                        it = p7fVar.iterator();
                        i10 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i10 = -1;
                                break;
                            } else {
                                if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (i10 == -1) {
                            p7fVar.add(hogVar.getTargetState());
                        } else {
                            p7fVar.set(i10, hogVar.getTargetState());
                        }
                        cqaVar.clear();
                        size2 = p7fVar.size();
                        while (i11 < size2) {
                            T t17 = p7fVar.get(i11);
                            cqaVar.set(t17, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t17, an6Var), jm2VarStartRestartGroup, 54));
                        }
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(861812273);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                    iy9 iy9VarRememberBoxMeasurePolicy9 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    hm2.a aVar10 = hm2.p;
                    constructor = aVar10.getConstructor();
                    an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf9 = gj8.modifierMaterializerOf(eVar2);
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy9, aVar10.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar10.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar10.getSetCompositeKeyHash();
                    if (!jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    an6VarModifierMaterializerOf9.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.e eVar11 = androidx.compose.foundation.layout.e.a;
                    jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                    size = p7fVar.size();
                    while (i9 < size) {
                        T t18 = p7fVar.get(i9);
                        jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t18));
                        wm6Var = (wm6) cqaVar.get(t18);
                        if (wm6Var == null) {
                            jm2VarStartRestartGroup.startReplaceGroup(821713034);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                            wm6Var.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        jm2VarStartRestartGroup.endMovableGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    jm2VarStartRestartGroup.endReplaceableGroup();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    dl5Var3 = dl5VarTween$default;
                    gm6Var4 = gm6Var3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
                }
            }
            i3 |= gu1.l;
            gm6Var2 = gm6Var;
            if ((i2 & 8) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf10 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf10.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf10);
                    obj = p7fVarMutableStateListOf10;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t19 = p7fVar.get(i11);
                        cqaVar.set(t19, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t19, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy10 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar11 = hm2.p;
                constructor = aVar11.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf10 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy10, aVar11.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap10, aVar11.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar11.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf10.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar12 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t110 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t110));
                    wm6Var = (wm6) cqaVar.get(t110);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf11 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf11.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf11);
                    obj = p7fVarMutableStateListOf11;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t111 = p7fVar.get(i11);
                        cqaVar.set(t111, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t111, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy11 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar12 = hm2.p;
                constructor = aVar12.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf11 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy11, aVar12.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar12.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar12.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf11.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar13 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t112 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t112));
                    wm6Var = (wm6) cqaVar.get(t112);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
            }
        }
        i3 |= 384;
        dl5Var2 = dl5Var;
        i6 = i2 & 4;
        if (i6 != 0) {
            if ((i & gu1.l) == 0) {
                gm6Var2 = gm6Var;
                if (jm2VarStartRestartGroup.changedInstance(gm6Var2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i2 & 8) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf12 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf12.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf12);
                    obj = p7fVarMutableStateListOf12;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t113 = p7fVar.get(i11);
                        cqaVar.set(t113, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t113, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy12 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar13 = hm2.p;
                constructor = aVar13.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf12 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy12, aVar13.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap12, aVar13.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar13.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf12.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar14 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t114 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t114));
                    wm6Var = (wm6) cqaVar.get(t114);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                }
                if (i4 != 0) {
                    dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
                } else {
                    dl5VarTween$default = dl5Var2;
                }
                if (i6 != 0) {
                    gm6Var3 = c.a;
                } else {
                    gm6Var3 = gm6Var2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                obj = objRememberedValue;
                if (objRememberedValue == aVar.getEmpty()) {
                    p7f p7fVarMutableStateListOf13 = j7f.mutableStateListOf();
                    p7fVarMutableStateListOf13.add(hogVar.getCurrentState());
                    jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf13);
                    obj = p7fVarMutableStateListOf13;
                }
                p7fVar = (p7f) obj;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = n5e.mutableScatterMapOf();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                cqaVar = (cqa) objRememberedValue2;
                if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(860660313);
                    if (p7fVar.size() != 1) {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(860794667);
                        if ((i3 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (!z) {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new d(hogVar);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                        cqaVar.clear();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860990897);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (!cqaVar.contains(hogVar.getTargetState())) {
                    jm2VarStartRestartGroup.startReplaceGroup(861052122);
                    it = p7fVar.iterator();
                    i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        } else {
                            if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                                break;
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i10 == -1) {
                        p7fVar.add(hogVar.getTargetState());
                    } else {
                        p7fVar.set(i10, hogVar.getTargetState());
                    }
                    cqaVar.clear();
                    size2 = p7fVar.size();
                    while (i11 < size2) {
                        T t115 = p7fVar.get(i11);
                        cqaVar.set(t115, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t115, an6Var), jm2VarStartRestartGroup, 54));
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(861812273);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.startReplaceableGroup(733328855);
                iy9 iy9VarRememberBoxMeasurePolicy13 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                hm2.a aVar14 = hm2.p;
                constructor = aVar14.getConstructor();
                an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf13 = gj8.modifierMaterializerOf(eVar2);
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy13, aVar14.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar14.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar14.getSetCompositeKeyHash();
                if (!jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                an6VarModifierMaterializerOf13.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.e eVar15 = androidx.compose.foundation.layout.e.a;
                jm2VarStartRestartGroup.startReplaceGroup(-187482432);
                size = p7fVar.size();
                while (i9 < size) {
                    T t116 = p7fVar.get(i9);
                    jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t116));
                    wm6Var = (wm6) cqaVar.get(t116);
                    if (wm6Var == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(821713034);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                        wm6Var.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    jm2VarStartRestartGroup.endMovableGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceableGroup();
                jm2VarStartRestartGroup.endReplaceableGroup();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                dl5Var3 = dl5VarTween$default;
                gm6Var4 = gm6Var3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
            }
        }
        i3 |= gu1.l;
        gm6Var2 = gm6Var;
        if ((i2 & 8) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) != 9362) {
            if (i12 != 0) {
                eVar2 = androidx.compose.ui.e.m0;
            }
            if (i4 != 0) {
                dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
            } else {
                dl5VarTween$default = dl5Var2;
            }
            if (i6 != 0) {
                gm6Var3 = c.a;
            } else {
                gm6Var3 = gm6Var2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            obj = objRememberedValue;
            if (objRememberedValue == aVar.getEmpty()) {
                p7f p7fVarMutableStateListOf14 = j7f.mutableStateListOf();
                p7fVarMutableStateListOf14.add(hogVar.getCurrentState());
                jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf14);
                obj = p7fVarMutableStateListOf14;
            }
            p7fVar = (p7f) obj;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = n5e.mutableScatterMapOf();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            cqaVar = (cqa) objRememberedValue2;
            if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                jm2VarStartRestartGroup.startReplaceGroup(860660313);
                if (p7fVar.size() != 1) {
                    jm2VarStartRestartGroup.startReplaceGroup(860794667);
                    if ((i3 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                    cqaVar.clear();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860794667);
                    if ((i3 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                    cqaVar.clear();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(860990897);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (!cqaVar.contains(hogVar.getTargetState())) {
                jm2VarStartRestartGroup.startReplaceGroup(861052122);
                it = p7fVar.iterator();
                i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else {
                        if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 == -1) {
                    p7fVar.add(hogVar.getTargetState());
                } else {
                    p7fVar.set(i10, hogVar.getTargetState());
                }
                cqaVar.clear();
                size2 = p7fVar.size();
                while (i11 < size2) {
                    T t117 = p7fVar.get(i11);
                    cqaVar.set(t117, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t117, an6Var), jm2VarStartRestartGroup, 54));
                }
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(861812273);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            jm2VarStartRestartGroup.startReplaceableGroup(733328855);
            iy9 iy9VarRememberBoxMeasurePolicy14 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            hm2.a aVar15 = hm2.p;
            constructor = aVar15.getConstructor();
            an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf14 = gj8.modifierMaterializerOf(eVar2);
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy14, aVar15.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap14, aVar15.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar15.getSetCompositeKeyHash();
            if (!jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            an6VarModifierMaterializerOf14.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.e eVar16 = androidx.compose.foundation.layout.e.a;
            jm2VarStartRestartGroup.startReplaceGroup(-187482432);
            size = p7fVar.size();
            while (i9 < size) {
                T t118 = p7fVar.get(i9);
                jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t118));
                wm6Var = (wm6) cqaVar.get(t118);
                if (wm6Var == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(821713034);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                    wm6Var.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.endMovableGroup();
            }
            jm2VarStartRestartGroup.endReplaceGroup();
            jm2VarStartRestartGroup.endReplaceableGroup();
            jm2VarStartRestartGroup.endNode();
            jm2VarStartRestartGroup.endReplaceableGroup();
            jm2VarStartRestartGroup.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            dl5Var3 = dl5VarTween$default;
            gm6Var4 = gm6Var3;
        } else {
            if (i12 != 0) {
                eVar2 = androidx.compose.ui.e.m0;
            }
            if (i4 != 0) {
                dl5VarTween$default = ny.tween$default(0, 0, null, 7, null);
            } else {
                dl5VarTween$default = dl5Var2;
            }
            if (i6 != 0) {
                gm6Var3 = c.a;
            } else {
                gm6Var3 = gm6Var2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            obj = objRememberedValue;
            if (objRememberedValue == aVar.getEmpty()) {
                p7f p7fVarMutableStateListOf15 = j7f.mutableStateListOf();
                p7fVarMutableStateListOf15.add(hogVar.getCurrentState());
                jm2VarStartRestartGroup.updateRememberedValue(p7fVarMutableStateListOf15);
                obj = p7fVarMutableStateListOf15;
            }
            p7fVar = (p7f) obj;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = n5e.mutableScatterMapOf();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            cqaVar = (cqa) objRememberedValue2;
            if (t08.areEqual(hogVar.getCurrentState(), hogVar.getTargetState())) {
                jm2VarStartRestartGroup.startReplaceGroup(860660313);
                if (p7fVar.size() != 1) {
                    jm2VarStartRestartGroup.startReplaceGroup(860794667);
                    if ((i3 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                    cqaVar.clear();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(860794667);
                    if ((i3 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (!z) {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new d(hogVar);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    y82.removeAll((List) p7fVar, (gm6) objRememberedValue3);
                    cqaVar.clear();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(860990897);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (!cqaVar.contains(hogVar.getTargetState())) {
                jm2VarStartRestartGroup.startReplaceGroup(861052122);
                it = p7fVar.iterator();
                i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else {
                        if (t08.areEqual(gm6Var3.invoke(it.next()), gm6Var3.invoke(hogVar.getTargetState()))) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 == -1) {
                    p7fVar.add(hogVar.getTargetState());
                } else {
                    p7fVar.set(i10, hogVar.getTargetState());
                }
                cqaVar.clear();
                size2 = p7fVar.size();
                while (i11 < size2) {
                    T t119 = p7fVar.get(i11);
                    cqaVar.set(t119, wk2.rememberComposableLambda(-1426421288, true, new e(hogVar, dl5VarTween$default, t119, an6Var), jm2VarStartRestartGroup, 54));
                }
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(861812273);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            jm2VarStartRestartGroup.startReplaceableGroup(733328855);
            iy9 iy9VarRememberBoxMeasurePolicy15 = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap15 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            hm2.a aVar16 = hm2.p;
            constructor = aVar16.getConstructor();
            an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf15 = gj8.modifierMaterializerOf(eVar2);
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy15, aVar16.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap15, aVar16.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar16.getSetCompositeKeyHash();
            if (!jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            an6VarModifierMaterializerOf15.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2VarStartRestartGroup)), jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.e eVar17 = androidx.compose.foundation.layout.e.a;
            jm2VarStartRestartGroup.startReplaceGroup(-187482432);
            size = p7fVar.size();
            while (i9 < size) {
                T t1110 = p7fVar.get(i9);
                jm2VarStartRestartGroup.startMovableGroup(-1081873445, gm6Var3.invoke(t1110));
                wm6Var = (wm6) cqaVar.get(t1110);
                if (wm6Var == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(821713034);
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(-1081871785);
                    wm6Var.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                jm2VarStartRestartGroup.endMovableGroup();
            }
            jm2VarStartRestartGroup.endReplaceGroup();
            jm2VarStartRestartGroup.endReplaceableGroup();
            jm2VarStartRestartGroup.endNode();
            jm2VarStartRestartGroup.endReplaceableGroup();
            jm2VarStartRestartGroup.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            dl5Var3 = dl5VarTween$default;
            gm6Var4 = gm6Var3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(hogVar, eVar2, dl5Var3, gm6Var4, an6Var, i, i2));
        }
    }
}
