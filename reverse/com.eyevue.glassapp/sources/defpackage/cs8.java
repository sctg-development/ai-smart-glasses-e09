package defpackage;

import androidx.lifecycle.j;
import java.util.Arrays;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,747:1\n74#2:748\n74#2:755\n74#2:762\n74#2:769\n74#2:776\n74#2:786\n74#2:793\n74#2:800\n74#2:807\n74#2:814\n74#2:824\n1116#3,6:749\n1116#3,6:756\n1116#3,6:763\n1116#3,6:770\n1116#3,6:780\n1116#3,6:787\n1116#3,6:794\n1116#3,6:801\n1116#3,6:808\n1116#3,6:818\n1116#3,6:825\n83#4,3:777\n83#4,3:815\n81#5:831\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt\n*L\n56#1:748\n134#1:755\n197#1:762\n262#1:769\n323#1:776\n349#1:786\n467#1:793\n530#1:800\n595#1:807\n656#1:814\n682#1:824\n67#1:749,6\n137#1:756,6\n200#1:763,6\n265#1:770,6\n326#1:780,6\n359#1:787,6\n470#1:794,6\n533#1:801,6\n598#1:808,6\n659#1:818,6\n692#1:825,6\n326#1:777,3\n659#1:815,3\n66#1:831\n*E\n"})
public final class cs8 {

    @dza
    public static final String a = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    @dza
    public static final String b = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    @p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleEventEffect$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,747:1\n64#2,5:748\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleEventEffect$1$1\n*L\n76#1:748,5\n*E\n"})
    public static final class a extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ androidx.lifecycle.j.a b;
        public final /* synthetic */ bff<dm6<u1h>> c;

        /* JADX INFO: renamed from: cs8$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleEventEffect$1$1\n*L\n1#1,497:1\n77#2,2:498\n*E\n"})
        public static final class C0306a implements y84 {
            public final /* synthetic */ js8 a;
            public final /* synthetic */ androidx.lifecycle.n b;

            public C0306a(js8 js8Var, androidx.lifecycle.n nVar) {
                this.a = js8Var;
                this.b = nVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.getLifecycle().removeObserver(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(js8 js8Var, androidx.lifecycle.j.a aVar, bff<? extends dm6<u1h>> bffVar) {
            super(1);
            this.a = js8Var;
            this.b = aVar;
            this.c = bffVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(androidx.lifecycle.j.a aVar, bff bffVar, js8 js8Var, androidx.lifecycle.j.a aVar2) {
            if (aVar2 == aVar) {
                cs8.LifecycleEventEffect$lambda$0(bffVar).invoke();
            }
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            final androidx.lifecycle.j.a aVar = this.b;
            final bff<dm6<u1h>> bffVar = this.c;
            androidx.lifecycle.n nVar = new androidx.lifecycle.n() { // from class: bs8
                @Override // androidx.lifecycle.n
                public final void onStateChanged(js8 js8Var, j.a aVar2) {
                    cs8.a.invoke$lambda$0(aVar, bffVar, js8Var, aVar2);
                }
            };
            this.a.getLifecycle().addObserver(nVar);
            return new C0306a(this.a, nVar);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.lifecycle.j.a a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ dm6<u1h> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.lifecycle.j.a aVar, js8 js8Var, dm6<u1h> dm6Var, int i, int i2) {
            super(2);
            this.a = aVar;
            this.b = js8Var;
            this.c = dm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleEventEffect(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ gm6<os8, ls8> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Object obj, js8 js8Var, gm6<? super os8, ? extends ls8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = js8Var;
            this.c = gm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleResumeEffect(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ js8 c;
        public final /* synthetic */ gm6<os8, ls8> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Object obj, Object obj2, js8 js8Var, gm6<? super os8, ? extends ls8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = obj2;
            this.c = js8Var;
            this.d = gm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleResumeEffect(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ js8 d;
        public final /* synthetic */ gm6<os8, ls8> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Object obj, Object obj2, Object obj3, js8 js8Var, gm6<? super os8, ? extends ls8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = obj2;
            this.c = obj3;
            this.d = js8Var;
            this.e = gm6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleResumeEffect(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object[] a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ gm6<os8, ls8> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Object[] objArr, js8 js8Var, gm6<? super os8, ? extends ls8> gm6Var, int i, int i2) {
            super(2);
            this.a = objArr;
            this.b = js8Var;
            this.c = gm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            Object[] objArr = this.a;
            cs8.LifecycleResumeEffect(Arrays.copyOf(objArr, objArr.length), this.b, (gm6<? super os8, ? extends ls8>) this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ gm6<os8, ls8> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(js8 js8Var, gm6<? super os8, ? extends ls8> gm6Var, int i, int i2) {
            super(2);
            this.a = js8Var;
            this.b = gm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleResumeEffect(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    @p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleResumeEffectImpl$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,747:1\n64#2,5:748\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleResumeEffectImpl$1$1\n*L\n708#1:748,5\n*E\n"})
    public static final class h extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ os8 b;
        public final /* synthetic */ gm6<os8, ls8> c;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[androidx.lifecycle.j.a.values().length];
                try {
                    iArr[androidx.lifecycle.j.a.ON_RESUME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.j.a.ON_PAUSE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleResumeEffectImpl$1$1\n*L\n1#1,497:1\n709#2,3:498\n*E\n"})
        public static final class b implements y84 {
            public final /* synthetic */ js8 a;
            public final /* synthetic */ androidx.lifecycle.n b;
            public final /* synthetic */ gdd.h c;

            public b(js8 js8Var, androidx.lifecycle.n nVar, gdd.h hVar) {
                this.a = js8Var;
                this.b = nVar;
                this.c = hVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.getLifecycle().removeObserver(this.b);
                ls8 ls8Var = (ls8) this.c.a;
                if (ls8Var != null) {
                    ls8Var.runPauseOrOnDisposeEffect();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(js8 js8Var, os8 os8Var, gm6<? super os8, ? extends ls8> gm6Var) {
            super(1);
            this.a = js8Var;
            this.b = os8Var;
            this.c = gm6Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        public static final void invoke$lambda$1(os8 os8Var, gdd.h hVar, gm6 gm6Var, js8 js8Var, androidx.lifecycle.j.a aVar) {
            ls8 ls8Var;
            int i = a.a[aVar.ordinal()];
            if (i == 1) {
                hVar.a = gm6Var.invoke(os8Var);
            } else if (i == 2 && (ls8Var = (ls8) hVar.a) != null) {
                ls8Var.runPauseOrOnDisposeEffect();
            }
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            final gdd.h hVar = new gdd.h();
            final os8 os8Var = this.b;
            final gm6<os8, ls8> gm6Var = this.c;
            androidx.lifecycle.n nVar = new androidx.lifecycle.n() { // from class: ds8
                @Override // androidx.lifecycle.n
                public final void onStateChanged(js8 js8Var, j.a aVar) {
                    cs8.h.invoke$lambda$1(os8Var, hVar, gm6Var, js8Var, aVar);
                }
            };
            this.a.getLifecycle().addObserver(nVar);
            return new b(this.a, nVar, hVar);
        }
    }

    public static final class i extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ os8 b;
        public final /* synthetic */ gm6<os8, ls8> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(js8 js8Var, os8 os8Var, gm6<? super os8, ? extends ls8> gm6Var, int i) {
            super(2);
            this.a = js8Var;
            this.b = os8Var;
            this.c = gm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleResumeEffectImpl(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public static final class j extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ gm6<ps8, qs8> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Object obj, js8 js8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = js8Var;
            this.c = gm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleStartEffect(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class k extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ js8 c;
        public final /* synthetic */ gm6<ps8, qs8> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Object obj, Object obj2, js8 js8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = obj2;
            this.c = js8Var;
            this.d = gm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleStartEffect(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class l extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ js8 d;
        public final /* synthetic */ gm6<ps8, qs8> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Object obj, Object obj2, Object obj3, js8 js8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i, int i2) {
            super(2);
            this.a = obj;
            this.b = obj2;
            this.c = obj3;
            this.d = js8Var;
            this.e = gm6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleStartEffect(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    public static final class m extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object[] a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ gm6<ps8, qs8> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Object[] objArr, js8 js8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i, int i2) {
            super(2);
            this.a = objArr;
            this.b = js8Var;
            this.c = gm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            Object[] objArr = this.a;
            cs8.LifecycleStartEffect(Arrays.copyOf(objArr, objArr.length), this.b, (gm6<? super ps8, ? extends qs8>) this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class n extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ gm6<ps8, qs8> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(js8 js8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i, int i2) {
            super(2);
            this.a = js8Var;
            this.b = gm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleStartEffect(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    @p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleStartEffectImpl$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,747:1\n64#2,5:748\n*S KotlinDebug\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleStartEffectImpl$1$1\n*L\n375#1:748,5\n*E\n"})
    public static final class o extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ ps8 b;
        public final /* synthetic */ gm6<ps8, qs8> c;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[androidx.lifecycle.j.a.values().length];
                try {
                    iArr[androidx.lifecycle.j.a.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.lifecycle.j.a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleEffectKt$LifecycleStartEffectImpl$1$1\n*L\n1#1,497:1\n376#2,3:498\n*E\n"})
        public static final class b implements y84 {
            public final /* synthetic */ js8 a;
            public final /* synthetic */ androidx.lifecycle.n b;
            public final /* synthetic */ gdd.h c;

            public b(js8 js8Var, androidx.lifecycle.n nVar, gdd.h hVar) {
                this.a = js8Var;
                this.b = nVar;
                this.c = hVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.getLifecycle().removeObserver(this.b);
                qs8 qs8Var = (qs8) this.c.a;
                if (qs8Var != null) {
                    qs8Var.runStopOrDisposeEffect();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(js8 js8Var, ps8 ps8Var, gm6<? super ps8, ? extends qs8> gm6Var) {
            super(1);
            this.a = js8Var;
            this.b = ps8Var;
            this.c = gm6Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        public static final void invoke$lambda$1(ps8 ps8Var, gdd.h hVar, gm6 gm6Var, js8 js8Var, androidx.lifecycle.j.a aVar) {
            qs8 qs8Var;
            int i = a.a[aVar.ordinal()];
            if (i == 1) {
                hVar.a = gm6Var.invoke(ps8Var);
            } else if (i == 2 && (qs8Var = (qs8) hVar.a) != null) {
                qs8Var.runStopOrDisposeEffect();
            }
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            final gdd.h hVar = new gdd.h();
            final ps8 ps8Var = this.b;
            final gm6<ps8, qs8> gm6Var = this.c;
            androidx.lifecycle.n nVar = new androidx.lifecycle.n() { // from class: es8
                @Override // androidx.lifecycle.n
                public final void onStateChanged(js8 js8Var, j.a aVar) {
                    cs8.o.invoke$lambda$1(ps8Var, hVar, gm6Var, js8Var, aVar);
                }
            };
            this.a.getLifecycle().addObserver(nVar);
            return new b(this.a, nVar, hVar);
        }
    }

    public static final class p extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ ps8 b;
        public final /* synthetic */ gm6<ps8, qs8> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(js8 js8Var, ps8 ps8Var, gm6<? super ps8, ? extends qs8> gm6Var, int i) {
            super(2);
            this.a = js8Var;
            this.b = ps8Var;
            this.c = gm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cs8.LifecycleStartEffectImpl(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    @rk2
    public static final void LifecycleEventEffect(@dza androidx.lifecycle.j.a aVar, @k1b js8 js8Var, @dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-709389590);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(aVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 256 : 128;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -113;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-709389590, i4, -1, "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:57)");
            }
            if (aVar == androidx.lifecycle.j.a.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(dm6Var, jm2VarStartRestartGroup, (i4 >> 6) & 14);
            jm2VarStartRestartGroup.startReplaceableGroup(380955345);
            boolean zChanged = ((i4 & 14) == 4) | jm2VarStartRestartGroup.changed(bffVarRememberUpdatedState) | jm2VarStartRestartGroup.changedInstance(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(js8Var, aVar, bffVarRememberUpdatedState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            dp4.DisposableEffect(js8Var, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2VarStartRestartGroup, (i4 >> 3) & 14);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(aVar, js8Var2, dm6Var, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dm6<u1h> LifecycleEventEffect$lambda$0(bff<? extends dm6<u1h>> bffVar) {
        return bffVar.getValue();
    }

    @rk2
    public static final void LifecycleResumeEffect(@k1b Object obj, @k1b js8 js8Var, @dza gm6<? super os8, ? extends ls8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1220373486);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -113;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1220373486, i4, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:468)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(1469998571);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new os8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleResumeEffectImpl(js8Var, (os8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 3) & 14) | (i4 & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(obj, js8Var2, gm6Var, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @rk2
    public static final void LifecycleResumeEffectImpl(js8 js8Var, os8 os8Var, gm6<? super os8, ? extends ls8> gm6Var, jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(912823238);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(js8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(os8Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(912823238, i3, -1, "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:690)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(657406551);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(os8Var) | ((i3 & androidx.mediarouter.media.j.b) == 256) | jm2VarStartRestartGroup.changedInstance(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new h(js8Var, os8Var, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            dp4.DisposableEffect(js8Var, os8Var, (gm6) objRememberedValue, jm2VarStartRestartGroup, i3 & 126);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new i(js8Var, os8Var, gm6Var, i2));
        }
    }

    @rk2
    public static final void LifecycleStartEffect(@k1b Object obj, @k1b js8 js8Var, @dza gm6<? super ps8, ? extends qs8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1408314671);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -113;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1408314671, i4, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:135)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(-1877970380);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ps8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleStartEffectImpl(js8Var, (ps8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 3) & 14) | (i4 & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new j(obj, js8Var2, gm6Var, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @rk2
    public static final void LifecycleStartEffectImpl(js8 js8Var, ps8 ps8Var, gm6<? super ps8, ? extends qs8> gm6Var, jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(228371534);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(js8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(ps8Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(228371534, i3, -1, "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:357)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(-1076218375);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(ps8Var) | ((i3 & androidx.mediarouter.media.j.b) == 256) | jm2VarStartRestartGroup.changedInstance(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new o(js8Var, ps8Var, gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            dp4.DisposableEffect(js8Var, ps8Var, (gm6) objRememberedValue, jm2VarStartRestartGroup, i3 & 126);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new p(js8Var, ps8Var, gm6Var, i2));
        }
    }

    @rk2
    public static final void LifecycleResumeEffect(@k1b Object obj, @k1b Object obj2, @k1b js8 js8Var, @dza gm6<? super os8, ? extends ls8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(752680142);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= gu1.l;
        } else if ((i2 & gu1.l) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -897;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(752680142, i4, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:531)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(1470097201);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(obj2) | jm2VarStartRestartGroup.changed(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new os8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleResumeEffectImpl(js8Var, (os8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 6) & 14) | ((i4 >> 3) & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(obj, obj2, js8Var2, gm6Var, i2, i3));
        }
    }

    @rk2
    public static final void LifecycleStartEffect(@k1b Object obj, @k1b Object obj2, @k1b js8 js8Var, @dza gm6<? super ps8, ? extends qs8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(696924721);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= gu1.l;
        } else if ((i2 & gu1.l) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -897;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(696924721, i4, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:198)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(-1877873222);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(obj2) | jm2VarStartRestartGroup.changed(js8Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ps8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleStartEffectImpl(js8Var, (ps8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 6) & 14) | ((i4 >> 3) & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new k(obj, obj2, js8Var2, gm6Var, i2, i3));
        }
    }

    @rk2
    public static final void LifecycleResumeEffect(@k1b Object obj, @k1b Object obj2, @k1b Object obj3, @k1b js8 js8Var, @dza gm6<? super os8, ? extends ls8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        js8 js8Var2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-485941842);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj3) ? 256 : 128;
        }
        if ((i2 & gu1.l) == 0) {
            if ((i3 & 8) == 0) {
                js8Var2 = js8Var;
                int i5 = jm2VarStartRestartGroup.changedInstance(js8Var) ? 2048 : 1024;
                i4 |= i5;
            } else {
                js8Var2 = js8Var;
            }
            i4 |= i5;
        } else {
            js8Var2 = js8Var;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                js8Var2 = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -7169;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-485941842, i4, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:596)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(1470198999);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(obj2) | jm2VarStartRestartGroup.changed(obj3) | jm2VarStartRestartGroup.changed(js8Var2);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new os8(js8Var2.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleResumeEffectImpl(js8Var2, (os8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 9) & 14) | ((i4 >> 6) & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new e(obj, obj2, obj3, js8Var2, gm6Var, i2, i3));
        }
    }

    @rk2
    public static final void LifecycleStartEffect(@k1b Object obj, @k1b Object obj2, @k1b Object obj3, @k1b js8 js8Var, @dza gm6<? super ps8, ? extends qs8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        js8 js8Var2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(574812561);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj2) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj3) ? 256 : 128;
        }
        if ((i2 & gu1.l) == 0) {
            if ((i3 & 8) == 0) {
                js8Var2 = js8Var;
                int i5 = jm2VarStartRestartGroup.changedInstance(js8Var) ? 2048 : 1024;
                i4 |= i5;
            } else {
                js8Var2 = js8Var;
            }
            i4 |= i5;
        } else {
            js8Var2 = js8Var;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                js8Var2 = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -7169;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(574812561, i4, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:263)");
            }
            jm2VarStartRestartGroup.startReplaceableGroup(-1877772704);
            boolean zChanged = jm2VarStartRestartGroup.changed(obj) | jm2VarStartRestartGroup.changed(obj2) | jm2VarStartRestartGroup.changed(obj3) | jm2VarStartRestartGroup.changed(js8Var2);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ps8(js8Var2.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleStartEffectImpl(js8Var2, (ps8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, ((i4 >> 9) & 14) | ((i4 >> 6) & androidx.mediarouter.media.j.b));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new l(obj, obj2, obj3, js8Var2, gm6Var, i2, i3));
        }
    }

    @rk2
    public static final void LifecycleResumeEffect(@dza Object[] objArr, @k1b js8 js8Var, @dza gm6<? super os8, ? extends ls8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-781756895);
        int i4 = (i2 & 48) == 0 ? (((i3 & 2) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 32 : 16) | i2 : i2;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        jm2VarStartRestartGroup.startMovableGroup(1470288308, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 0;
        }
        jm2VarStartRestartGroup.endMovableGroup();
        if ((i4 & 14) == 0) {
            i4 |= 2;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -113;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-781756895, i4, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:657)");
            }
            icf icfVar = new icf(2);
            icfVar.addSpread(objArr);
            icfVar.add(js8Var);
            Object[] array = icfVar.toArray(new Object[icfVar.size()]);
            jm2VarStartRestartGroup.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (Object obj2 : array) {
                zChanged |= jm2VarStartRestartGroup.changed(obj2);
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new os8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleResumeEffectImpl(js8Var, (os8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, (i4 & androidx.mediarouter.media.j.b) | ((i4 >> 3) & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(objArr, js8Var2, gm6Var, i2, i3));
        }
    }

    @rk2
    public static final void LifecycleStartEffect(@dza Object[] objArr, @k1b js8 js8Var, @dza gm6<? super ps8, ? extends qs8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1510305724);
        int i4 = (i2 & 48) == 0 ? (((i3 & 2) == 0 && jm2VarStartRestartGroup.changedInstance(js8Var)) ? 32 : 16) | i2 : i2;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        jm2VarStartRestartGroup.startMovableGroup(-1877684705, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i4 |= jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 0;
        }
        jm2VarStartRestartGroup.endMovableGroup();
        if ((i4 & 14) == 0) {
            i4 |= 2;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                i4 &= -113;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1510305724, i4, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:324)");
            }
            icf icfVar = new icf(2);
            icfVar.addSpread(objArr);
            icfVar.add(js8Var);
            Object[] array = icfVar.toArray(new Object[icfVar.size()]);
            jm2VarStartRestartGroup.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (Object obj2 : array) {
                zChanged |= jm2VarStartRestartGroup.changed(obj2);
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ps8(js8Var.getLifecycle());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            LifecycleStartEffectImpl(js8Var, (ps8) objRememberedValue, gm6Var, jm2VarStartRestartGroup, (i4 & androidx.mediarouter.media.j.b) | ((i4 >> 3) & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        js8 js8Var2 = js8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new m(objArr, js8Var2, gm6Var, i2, i3));
        }
    }

    @qz3(level = uz3.ERROR, message = b)
    @rk2
    public static final void LifecycleResumeEffect(@k1b js8 js8Var, @dza gm6<? super os8, ? extends ls8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-747476210);
        int i4 = i2 & 1;
        if (i4 == 0 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
            i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(js8Var, gm6Var, i2, i3));
                return;
            }
            return;
        }
        jm2VarStartRestartGroup.startDefaults();
        if (i4 != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
            if ((i3 & 1) != 0) {
                i2 &= -15;
            }
        } else if ((i3 & 1) != 0) {
            i2 &= -15;
        }
        jm2VarStartRestartGroup.endDefaults();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-747476210, i2, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:683)");
        }
        throw new IllegalStateException(b);
    }

    @qz3(level = uz3.ERROR, message = a)
    @rk2
    public static final void LifecycleStartEffect(@k1b js8 js8Var, @dza gm6<? super ps8, ? extends qs8> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-50807951);
        int i4 = i2 & 1;
        if (i4 == 0 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
            i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new n(js8Var, gm6Var, i2, i3));
                return;
            }
            return;
        }
        jm2VarStartRestartGroup.startDefaults();
        if (i4 != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
            if ((i3 & 1) != 0) {
                i2 &= -15;
            }
        } else if ((i3 & 1) != 0) {
            i2 &= -15;
        }
        jm2VarStartRestartGroup.endDefaults();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-50807951, i2, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:350)");
        }
        throw new IllegalStateException(a);
    }
}
