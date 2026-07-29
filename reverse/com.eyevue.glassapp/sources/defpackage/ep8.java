package defpackage;

import androidx.compose.foundation.layout.y;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,469:1\n148#2:470\n148#2:471\n148#2:472\n148#2:479\n148#2:480\n148#2:481\n1223#3,6:473\n1223#3,6:482\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n*L\n66#1:470\n68#1:471\n69#1:472\n156#1:479\n158#1:480\n159#1:481\n95#1:473,6\n185#1:482,6\n*E\n"})
public final class ep8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ cs5 C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ gm6<xp8, u1h> H;
        public final /* synthetic */ int L;
        public final /* synthetic */ int M;
        public final /* synthetic */ odf a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ fq8 c;
        public final /* synthetic */ cub d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m f;
        public final /* synthetic */ float m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(odf odfVar, androidx.compose.ui.e eVar, fq8 fq8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.m mVar, float f, cs5 cs5Var, boolean z2, gm6<? super xp8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = odfVar;
            this.b = eVar;
            this.c = fq8Var;
            this.d = cubVar;
            this.e = z;
            this.f = mVar;
            this.m = f;
            this.C = cs5Var;
            this.F = z2;
            this.H = gm6Var;
            this.L = i;
            this.M = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ep8.m1721LazyHorizontalStaggeredGridcJHQLPU(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, jm2Var, oad.updateChangedFlags(this.L | 1), this.M);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ cs5 C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ gm6<xp8, u1h> H;
        public final /* synthetic */ int L;
        public final /* synthetic */ int M;
        public final /* synthetic */ odf a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ fq8 c;
        public final /* synthetic */ cub d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ float f;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(odf odfVar, androidx.compose.ui.e eVar, fq8 fq8Var, cub cubVar, boolean z, float f, androidx.compose.foundation.layout.c.e eVar2, cs5 cs5Var, boolean z2, gm6<? super xp8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = odfVar;
            this.b = eVar;
            this.c = fq8Var;
            this.d = cubVar;
            this.e = z;
            this.f = f;
            this.m = eVar2;
            this.C = cs5Var;
            this.F = z2;
            this.H = gm6Var;
            this.L = i;
            this.M = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ep8.m1722LazyVerticalStaggeredGridzadm560(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, jm2Var, oad.updateChangedFlags(this.L | 1), this.M);
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$10\n*L\n1#1,469:1\n*E\n"})
    public static final class c extends ah8 implements en6<lp8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<lp8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(en6<? super lp8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, T[] tArr) {
            super(4);
            this.a = en6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(lp8 lp8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(lp8Var, num.intValue(), jm2Var, num2.intValue());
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
        @rk2
        public final void invoke(@dza lp8 lp8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(lp8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2101296000, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:425)");
            }
            this.a.invoke(lp8Var, this.b[i], jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$1\n*L\n1#1,469:1\n*E\n"})
    public static final class d extends ah8 implements gm6 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Void invoke(Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$2$1\n*L\n1#1,469:1\n*E\n"})
    public static final class e extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super T, ? extends Object> gm6Var, List<? extends T> list) {
            super(1);
            this.a = gm6Var;
            this.b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$3\n*L\n1#1,469:1\n*E\n"})
    public static final class f extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(gm6<? super T, ? extends Object> gm6Var, List<? extends T> list) {
            super(1);
            this.a = gm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$4$1\n*L\n1#1,469:1\n*E\n"})
    public static final class g extends ah8 implements gm6<Integer, pdf> {
        public final /* synthetic */ gm6<T, pdf> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(gm6<? super T, pdf> gm6Var, List<? extends T> list) {
            super(1);
            this.a = gm6Var;
            this.b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final pdf invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ pdf invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$5\n*L\n1#1,469:1\n*E\n"})
    public static final class h extends ah8 implements en6<lp8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<lp8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(en6<? super lp8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, List<? extends T> list) {
            super(4);
            this.a = en6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(lp8 lp8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(lp8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza lp8 lp8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(lp8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-886456479, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:345)");
            }
            this.a.invoke(lp8Var, (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$6\n*L\n1#1,469:1\n*E\n"})
    public static final class i extends ah8 implements gm6 {
        public static final i a = new i();

        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Void invoke(Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$7$1\n*L\n1#1,469:1\n*E\n"})
    public static final class j extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(gm6<? super T, ? extends Object> gm6Var, T[] tArr) {
            super(1);
            this.a = gm6Var;
            this.b = tArr;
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(this.b[i]);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$8\n*L\n1#1,469:1\n*E\n"})
    public static final class k extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(gm6<? super T, ? extends Object> gm6Var, T[] tArr) {
            super(1);
            this.a = gm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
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
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$9$1\n*L\n1#1,469:1\n*E\n"})
    public static final class l extends ah8 implements gm6<Integer, pdf> {
        public final /* synthetic */ gm6<T, pdf> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(gm6<? super T, pdf> gm6Var, T[] tArr) {
            super(1);
            this.a = gm6Var;
            this.b = tArr;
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
        @dza
        public final pdf invoke(int i) {
            return this.a.invoke(this.b[i]);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ pdf invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$10\n*L\n1#1,469:1\n*E\n"})
    public static final class m extends ah8 implements en6<lp8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<lp8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(hn6<? super lp8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, T[] tArr) {
            super(4);
            this.a = hn6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(lp8 lp8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(lp8Var, num.intValue(), jm2Var, num2.intValue());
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
        @rk2
        public final void invoke(@dza lp8 lp8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(lp8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-804487775, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:465)");
            }
            this.a.invoke(lp8Var, Integer.valueOf(i), this.b[i], jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$1\n*L\n1#1,469:1\n*E\n"})
    public static final class n extends ah8 implements wm6 {
        public static final n a = new n();

        public n() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), obj2);
        }

        @k1b
        public final Void invoke(int i, Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$2$1\n*L\n1#1,469:1\n*E\n"})
    public static final class o extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(wm6<? super Integer, ? super T, ? extends Object> wm6Var, List<? extends T> list) {
            super(1);
            this.a = wm6Var;
            this.b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$3\n*L\n1#1,469:1\n*E\n"})
    public static final class p extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(wm6<? super Integer, ? super T, ? extends Object> wm6Var, List<? extends T> list) {
            super(1);
            this.a = wm6Var;
            this.b = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$4$1\n*L\n1#1,469:1\n*E\n"})
    public static final class q extends ah8 implements gm6<Integer, pdf> {
        public final /* synthetic */ wm6<Integer, T, pdf> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(wm6<? super Integer, ? super T, pdf> wm6Var, List<? extends T> list) {
            super(1);
            this.a = wm6Var;
            this.b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        public final pdf invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ pdf invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$5\n*L\n1#1,469:1\n*E\n"})
    public static final class r extends ah8 implements en6<lp8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<lp8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(hn6<? super lp8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, List<? extends T> list) {
            super(4);
            this.a = hn6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(lp8 lp8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(lp8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza lp8 lp8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(lp8Var) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= jm2Var.changed(i) ? 32 : 16;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(284833944, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:385)");
            }
            this.a.invoke(lp8Var, Integer.valueOf(i), (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$6\n*L\n1#1,469:1\n*E\n"})
    public static final class s extends ah8 implements wm6 {
        public static final s a = new s();

        public s() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), obj2);
        }

        @k1b
        public final Void invoke(int i, Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$7$1\n*L\n1#1,469:1\n*E\n"})
    public static final class t extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(wm6<? super Integer, ? super T, ? extends Object> wm6Var, T[] tArr) {
            super(1);
            this.a = wm6Var;
            this.b = tArr;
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$8\n*L\n1#1,469:1\n*E\n"})
    public static final class u extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(wm6<? super Integer, ? super T, ? extends Object> wm6Var, T[] tArr) {
            super(1);
            this.a = wm6Var;
            this.b = tArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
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
        @k1b
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$9$1\n*L\n1#1,469:1\n*E\n"})
    public static final class v extends ah8 implements gm6<Integer, pdf> {
        public final /* synthetic */ wm6<Integer, T, pdf> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(wm6<? super Integer, ? super T, pdf> wm6Var, T[] tArr) {
            super(1);
            this.a = wm6Var;
            this.b = tArr;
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
        @dza
        public final pdf invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ pdf invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$rememberColumnSlots$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,469:1\n50#2:470\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$rememberColumnSlots$1$1\n*L\n105#1:470\n*E\n"})
    public static final class w extends ah8 implements wm6<cz3, ku2, dq8> {
        public final /* synthetic */ cub a;
        public final /* synthetic */ odf b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(cub cubVar, odf odfVar, androidx.compose.foundation.layout.c.e eVar) {
            super(2);
            this.a = cubVar;
            this.b = odfVar;
            this.c = eVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ dq8 invoke(cz3 cz3Var, ku2 ku2Var) {
            return m1723invoke0kLqBqw(cz3Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final dq8 m1723invoke0kLqBqw(@dza cz3 cz3Var, long j) {
            if (ku2.m2962getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
            }
            cub cubVar = this.a;
            ti8 ti8Var = ti8.Ltr;
            int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j) - cz3Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(y.calculateStartPadding(cubVar, ti8Var) + y.calculateEndPadding(this.a, ti8Var)));
            odf odfVar = this.b;
            androidx.compose.foundation.layout.c.e eVar = this.c;
            int[] iArrCalculateCrossAxisCellSizes = odfVar.calculateCrossAxisCellSizes(cz3Var, iM2962getMaxWidthimpl, cz3Var.mo642roundToPx0680j_4(eVar.mo356getSpacingD9Ej5fM()));
            int[] iArr = new int[iArrCalculateCrossAxisCellSizes.length];
            eVar.arrange(cz3Var, iM2962getMaxWidthimpl, iArrCalculateCrossAxisCellSizes, ti8Var, iArr);
            return new dq8(iArr, iArrCalculateCrossAxisCellSizes);
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$rememberRowSlots$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,469:1\n50#2:470\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$rememberRowSlots$1$1\n*L\n194#1:470\n*E\n"})
    public static final class x extends ah8 implements wm6<cz3, ku2, dq8> {
        public final /* synthetic */ cub a;
        public final /* synthetic */ odf b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(cub cubVar, odf odfVar, androidx.compose.foundation.layout.c.m mVar) {
            super(2);
            this.a = cubVar;
            this.b = odfVar;
            this.c = mVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ dq8 invoke(cz3 cz3Var, ku2 ku2Var) {
            return m1724invoke0kLqBqw(cz3Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final dq8 m1724invoke0kLqBqw(@dza cz3 cz3Var, long j) {
            if (ku2.m2961getMaxHeightimpl(j) == Integer.MAX_VALUE) {
                throw new IllegalArgumentException("LazyHorizontalStaggeredGrid's height should be bound by parent.");
            }
            int iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j) - cz3Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(this.a.mo1098calculateTopPaddingD9Ej5fM() + this.a.mo1095calculateBottomPaddingD9Ej5fM()));
            odf odfVar = this.b;
            androidx.compose.foundation.layout.c.m mVar = this.c;
            int[] iArrCalculateCrossAxisCellSizes = odfVar.calculateCrossAxisCellSizes(cz3Var, iM2961getMaxHeightimpl, cz3Var.mo642roundToPx0680j_4(mVar.mo356getSpacingD9Ej5fM()));
            int[] iArr = new int[iArrCalculateCrossAxisCellSizes.length];
            mVar.arrange(cz3Var, iM2961getMaxHeightimpl, iArrCalculateCrossAxisCellSizes, iArr);
            return new dq8(iArr, iArrCalculateCrossAxisCellSizes);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x0116  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0121  */
    /* JADX WARN: Code duplicated, block: B:112:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:128:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:133:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x024b  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: LazyHorizontalStaggeredGrid-cJHQLPU, reason: not valid java name */
    public static final void m1721LazyHorizontalStaggeredGridcJHQLPU(@dza odf odfVar, @k1b androidx.compose.ui.e eVar, @k1b fq8 fq8Var, @k1b cub cubVar, boolean z, @k1b androidx.compose.foundation.layout.c.m mVar, float f2, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super xp8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        cub cubVar2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        androidx.compose.foundation.layout.c.m mVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.e eVar2;
        fq8 fq8VarRememberLazyStaggeredGridState;
        cub cubVarM420PaddingValues0680j_4;
        androidx.compose.foundation.layout.c.m mVarM350spacedBy0680j_4;
        float fM5426constructorimpl;
        cs5 cs5VarFlingBehavior;
        boolean z4;
        fq8 fq8Var2;
        float f3;
        boolean z5;
        androidx.compose.foundation.layout.c.m mVar3;
        boolean z6;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-8666074);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(odfVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i16 = i3 & 2;
        if (i16 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
            }
            if ((i2 & 384) != 0) {
                i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changedInstance(fq8Var)) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    cubVar2 = cubVar;
                    if (jm2VarStartRestartGroup.changed(cubVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        z3 = z;
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            mVar2 = mVar;
                            if (jm2VarStartRestartGroup.changed(mVar2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 64;
                        if (i11 != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(f2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        if ((i2 & RecordingService.f) != 0) {
                            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                        }
                        i13 = i3 & 256;
                        if (i13 != 0) {
                            i4 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changed(z2)) {
                                i14 = 67108864;
                            } else {
                                i14 = 33554432;
                            }
                            i4 |= i14;
                        }
                        if ((i3 & 512) != 0) {
                            if ((i2 & 805306368) == 0) {
                                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                                i4 |= i15;
                            }
                            if ((i4 & 306783379) == 306783378 || !jm2VarStartRestartGroup.getSkipping()) {
                                jm2VarStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                    if (i16 != 0) {
                                        eVar2 = androidx.compose.ui.e.m0;
                                    } else {
                                        eVar2 = eVar;
                                    }
                                    if ((i3 & 4) != 0) {
                                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                        i4 &= -897;
                                    } else {
                                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                                    }
                                    if (i5 != 0) {
                                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                    } else {
                                        cubVarM420PaddingValues0680j_4 = cubVar2;
                                    }
                                    if (i7 != 0) {
                                        z3 = false;
                                    }
                                    if (i9 != 0) {
                                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                    } else {
                                        mVarM350spacedBy0680j_4 = mVar2;
                                    }
                                    if (i11 != 0) {
                                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                    } else {
                                        fM5426constructorimpl = f2;
                                    }
                                    if ((i3 & 128) != 0) {
                                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                        i4 &= -29360129;
                                    } else {
                                        cs5VarFlingBehavior = cs5Var;
                                    }
                                    if (i13 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z2;
                                    }
                                } else {
                                    jm2VarStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 128) != 0) {
                                        i4 &= -29360129;
                                    }
                                    eVar2 = eVar;
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                    fM5426constructorimpl = f2;
                                    cs5VarFlingBehavior = cs5Var;
                                    z4 = z2;
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                                }
                                int i17 = i4 >> 3;
                                int i18 = i4 << 6;
                                androidx.compose.foundation.layout.c.m mVar4 = mVarM350spacedBy0680j_4;
                                int i19 = i4 << 3;
                                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i17 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i18 & 7168) | ((i4 >> 6) & 14) | 48 | (i19 & 57344) | (i19 & 458752) | (3670016 & i17) | (29360128 & i17) | (i18 & 234881024), (i4 >> 27) & 14, 0);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                                f3 = fM5426constructorimpl;
                                z5 = z3;
                                mVar3 = mVar4;
                                z6 = z4;
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                eVar2 = eVar;
                                fq8Var2 = fq8Var;
                                cs5VarFlingBehavior = cs5Var;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z5 = z3;
                                mVar3 = mVar2;
                                f3 = f2;
                                z6 = z2;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                            }
                        }
                        i4 |= 805306368;
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i110 = i4 >> 3;
                            int i111 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar5 = mVarM350spacedBy0680j_4;
                            int i112 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111 & 7168) | ((i4 >> 6) & 14) | 48 | (i112 & 57344) | (i112 & 458752) | (3670016 & i110) | (29360128 & i110) | (i111 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar5;
                            z6 = z4;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i113 = i4 >> 3;
                            int i114 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar6 = mVarM350spacedBy0680j_4;
                            int i115 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i114 & 7168) | ((i4 >> 6) & 14) | 48 | (i115 & 57344) | (i115 & 458752) | (3670016 & i113) | (29360128 & i113) | (i114 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar6;
                            z6 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    mVar2 = mVar;
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i116 = i4 >> 3;
                            int i117 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar7 = mVarM350spacedBy0680j_4;
                            int i118 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i117 & 7168) | ((i4 >> 6) & 14) | 48 | (i118 & 57344) | (i118 & 458752) | (3670016 & i116) | (29360128 & i116) | (i117 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar7;
                            z6 = z4;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i119 = i4 >> 3;
                            int i1110 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar8 = mVarM350spacedBy0680j_4;
                            int i1111 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111 & 57344) | (i1111 & 458752) | (3670016 & i119) | (29360128 & i119) | (i1110 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar8;
                            z6 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1112 = i4 >> 3;
                        int i1113 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar9 = mVarM350spacedBy0680j_4;
                        int i1114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1114 & 57344) | (i1114 & 458752) | (3670016 & i1112) | (29360128 & i1112) | (i1113 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar9;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1115 = i4 >> 3;
                        int i1116 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar10 = mVarM350spacedBy0680j_4;
                        int i1117 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1117 & 57344) | (i1117 & 458752) | (3670016 & i1115) | (29360128 & i1115) | (i1116 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar10;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                z3 = z;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i1118 = i4 >> 3;
                            int i1119 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar11 = mVarM350spacedBy0680j_4;
                            int i11110 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11110 & 57344) | (i11110 & 458752) | (3670016 & i1118) | (29360128 & i1118) | (i1119 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar11;
                            z6 = z4;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i11111 = i4 >> 3;
                            int i11112 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar12 = mVarM350spacedBy0680j_4;
                            int i11113 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11113 & 57344) | (i11113 & 458752) | (3670016 & i11111) | (29360128 & i11111) | (i11112 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar12;
                            z6 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11114 = i4 >> 3;
                        int i11115 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar13 = mVarM350spacedBy0680j_4;
                        int i11116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11116 & 57344) | (i11116 & 458752) | (3670016 & i11114) | (29360128 & i11114) | (i11115 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar13;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11117 = i4 >> 3;
                        int i11118 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar14 = mVarM350spacedBy0680j_4;
                        int i11119 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11119 & 57344) | (i11119 & 458752) | (3670016 & i11117) | (29360128 & i11117) | (i11118 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar14;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                mVar2 = mVar;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111110 = i4 >> 3;
                        int i111111 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar15 = mVarM350spacedBy0680j_4;
                        int i111112 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111112 & 57344) | (i111112 & 458752) | (3670016 & i111110) | (29360128 & i111110) | (i111111 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar15;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111113 = i4 >> 3;
                        int i111114 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar16 = mVarM350spacedBy0680j_4;
                        int i111115 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111115 & 57344) | (i111115 & 458752) | (3670016 & i111113) | (29360128 & i111113) | (i111114 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar16;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111116 = i4 >> 3;
                    int i111117 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar17 = mVarM350spacedBy0680j_4;
                    int i111118 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111117 & 7168) | ((i4 >> 6) & 14) | 48 | (i111118 & 57344) | (i111118 & 458752) | (3670016 & i111116) | (29360128 & i111116) | (i111117 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar17;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111119 = i4 >> 3;
                    int i1111110 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar18 = mVarM350spacedBy0680j_4;
                    int i1111111 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111 & 57344) | (i1111111 & 458752) | (3670016 & i111119) | (29360128 & i111119) | (i1111110 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar18;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            cubVar2 = cubVar;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i1111112 = i4 >> 3;
                            int i1111113 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar19 = mVarM350spacedBy0680j_4;
                            int i1111114 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111114 & 57344) | (i1111114 & 458752) | (3670016 & i1111112) | (29360128 & i1111112) | (i1111113 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar19;
                            z6 = z4;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i1111115 = i4 >> 3;
                            int i1111116 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar110 = mVarM350spacedBy0680j_4;
                            int i1111117 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111117 & 57344) | (i1111117 & 458752) | (3670016 & i1111115) | (29360128 & i1111115) | (i1111116 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar110;
                            z6 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111118 = i4 >> 3;
                        int i1111119 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar111 = mVarM350spacedBy0680j_4;
                        int i11111110 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111110 & 57344) | (i11111110 & 458752) | (3670016 & i1111118) | (29360128 & i1111118) | (i1111119 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar111;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111111 = i4 >> 3;
                        int i11111112 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar112 = mVarM350spacedBy0680j_4;
                        int i11111113 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111113 & 57344) | (i11111113 & 458752) | (3670016 & i11111111) | (29360128 & i11111111) | (i11111112 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar112;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                mVar2 = mVar;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111114 = i4 >> 3;
                        int i11111115 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar113 = mVarM350spacedBy0680j_4;
                        int i11111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111116 & 57344) | (i11111116 & 458752) | (3670016 & i11111114) | (29360128 & i11111114) | (i11111115 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar113;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111117 = i4 >> 3;
                        int i11111118 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar114 = mVarM350spacedBy0680j_4;
                        int i11111119 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111119 & 57344) | (i11111119 & 458752) | (3670016 & i11111117) | (29360128 & i11111117) | (i11111118 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar114;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111110 = i4 >> 3;
                    int i111111111 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar115 = mVarM350spacedBy0680j_4;
                    int i111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111112 & 57344) | (i111111112 & 458752) | (3670016 & i111111110) | (29360128 & i111111110) | (i111111111 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar115;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111113 = i4 >> 3;
                    int i111111114 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar116 = mVarM350spacedBy0680j_4;
                    int i111111115 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111115 & 57344) | (i111111115 & 458752) | (3670016 & i111111113) | (29360128 & i111111113) | (i111111114 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar116;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111116 = i4 >> 3;
                        int i111111117 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar117 = mVarM350spacedBy0680j_4;
                        int i111111118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111117 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111118 & 57344) | (i111111118 & 458752) | (3670016 & i111111116) | (29360128 & i111111116) | (i111111117 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar117;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111119 = i4 >> 3;
                        int i1111111110 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar118 = mVarM350spacedBy0680j_4;
                        int i1111111111 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111 & 57344) | (i1111111111 & 458752) | (3670016 & i111111119) | (29360128 & i111111119) | (i1111111110 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar118;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111112 = i4 >> 3;
                    int i1111111113 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar119 = mVarM350spacedBy0680j_4;
                    int i1111111114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111114 & 57344) | (i1111111114 & 458752) | (3670016 & i1111111112) | (29360128 & i1111111112) | (i1111111113 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar119;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111115 = i4 >> 3;
                    int i1111111116 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar1110 = mVarM350spacedBy0680j_4;
                    int i1111111117 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111117 & 57344) | (i1111111117 & 458752) | (3670016 & i1111111115) | (29360128 & i1111111115) | (i1111111116 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar1110;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            mVar2 = mVar;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111118 = i4 >> 3;
                    int i1111111119 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar1111 = mVarM350spacedBy0680j_4;
                    int i11111111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111110 & 57344) | (i11111111110 & 458752) | (3670016 & i1111111118) | (29360128 & i1111111118) | (i1111111119 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar1111;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111111 = i4 >> 3;
                    int i11111111112 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar1112 = mVarM350spacedBy0680j_4;
                    int i11111111113 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111113 & 57344) | (i11111111113 & 458752) | (3670016 & i11111111111) | (29360128 & i11111111111) | (i11111111112 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar1112;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111114 = i4 >> 3;
                int i11111111115 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1113 = mVarM350spacedBy0680j_4;
                int i11111111116 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111116 & 57344) | (i11111111116 & 458752) | (3670016 & i11111111114) | (29360128 & i11111111114) | (i11111111115 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1113;
                z6 = z4;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111117 = i4 >> 3;
                int i11111111118 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1114 = mVarM350spacedBy0680j_4;
                int i11111111119 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111119 & 57344) | (i11111111119 & 458752) | (3670016 & i11111111117) | (29360128 & i11111111117) | (i11111111118 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1114;
                z6 = z4;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= 48;
        if ((i2 & 384) != 0) {
            i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changedInstance(fq8Var)) ? 128 : 256;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                cubVar2 = cubVar;
                if (jm2VarStartRestartGroup.changed(cubVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        mVar2 = mVar;
                        if (jm2VarStartRestartGroup.changed(mVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(f2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i111111111110 = i4 >> 3;
                            int i111111111111 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar1115 = mVarM350spacedBy0680j_4;
                            int i111111111112 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111112 & 57344) | (i111111111112 & 458752) | (3670016 & i111111111110) | (29360128 & i111111111110) | (i111111111111 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar1115;
                            z6 = z4;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    mVarM350spacedBy0680j_4 = mVar2;
                                }
                                if (i11 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                            }
                            int i111111111113 = i4 >> 3;
                            int i111111111114 = i4 << 6;
                            androidx.compose.foundation.layout.c.m mVar1116 = mVarM350spacedBy0680j_4;
                            int i111111111115 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111115 & 57344) | (i111111111115 & 458752) | (3670016 & i111111111113) | (29360128 & i111111111113) | (i111111111114 & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            f3 = fM5426constructorimpl;
                            z5 = z3;
                            mVar3 = mVar1116;
                            z6 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111111116 = i4 >> 3;
                        int i111111111117 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar1117 = mVarM350spacedBy0680j_4;
                        int i111111111118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111117 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111118 & 57344) | (i111111111118 & 458752) | (3670016 & i111111111116) | (29360128 & i111111111116) | (i111111111117 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar1117;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i111111111119 = i4 >> 3;
                        int i1111111111110 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar1118 = mVarM350spacedBy0680j_4;
                        int i1111111111111 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111 & 57344) | (i1111111111111 & 458752) | (3670016 & i111111111119) | (29360128 & i111111111119) | (i1111111111110 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar1118;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                mVar2 = mVar;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111111112 = i4 >> 3;
                        int i1111111111113 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar1119 = mVarM350spacedBy0680j_4;
                        int i1111111111114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111114 & 57344) | (i1111111111114 & 458752) | (3670016 & i1111111111112) | (29360128 & i1111111111112) | (i1111111111113 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar1119;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111111115 = i4 >> 3;
                        int i1111111111116 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar11110 = mVarM350spacedBy0680j_4;
                        int i1111111111117 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111117 & 57344) | (i1111111111117 & 458752) | (3670016 & i1111111111115) | (29360128 & i1111111111115) | (i1111111111116 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar11110;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111118 = i4 >> 3;
                    int i1111111111119 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11111 = mVarM350spacedBy0680j_4;
                    int i11111111111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111110 & 57344) | (i11111111111110 & 458752) | (3670016 & i1111111111118) | (29360128 & i1111111111118) | (i1111111111119 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11111;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111111111 = i4 >> 3;
                    int i11111111111112 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11112 = mVarM350spacedBy0680j_4;
                    int i11111111111113 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111113 & 57344) | (i11111111111113 & 458752) | (3670016 & i11111111111111) | (29360128 & i11111111111111) | (i11111111111112 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11112;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111111111114 = i4 >> 3;
                        int i11111111111115 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar11113 = mVarM350spacedBy0680j_4;
                        int i11111111111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111116 & 57344) | (i11111111111116 & 458752) | (3670016 & i11111111111114) | (29360128 & i11111111111114) | (i11111111111115 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar11113;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111111111117 = i4 >> 3;
                        int i11111111111118 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar11114 = mVarM350spacedBy0680j_4;
                        int i11111111111119 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111119 & 57344) | (i11111111111119 & 458752) | (3670016 & i11111111111117) | (29360128 & i11111111111117) | (i11111111111118 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar11114;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111110 = i4 >> 3;
                    int i111111111111111 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11115 = mVarM350spacedBy0680j_4;
                    int i111111111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111112 & 57344) | (i111111111111112 & 458752) | (3670016 & i111111111111110) | (29360128 & i111111111111110) | (i111111111111111 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11115;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111113 = i4 >> 3;
                    int i111111111111114 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11116 = mVarM350spacedBy0680j_4;
                    int i111111111111115 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111115 & 57344) | (i111111111111115 & 458752) | (3670016 & i111111111111113) | (29360128 & i111111111111113) | (i111111111111114 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11116;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            mVar2 = mVar;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111116 = i4 >> 3;
                    int i111111111111117 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11117 = mVarM350spacedBy0680j_4;
                    int i111111111111118 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111117 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111118 & 57344) | (i111111111111118 & 458752) | (3670016 & i111111111111116) | (29360128 & i111111111111116) | (i111111111111117 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11117;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111119 = i4 >> 3;
                    int i1111111111111110 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar11118 = mVarM350spacedBy0680j_4;
                    int i1111111111111111 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111111 & 57344) | (i1111111111111111 & 458752) | (3670016 & i111111111111119) | (29360128 & i111111111111119) | (i1111111111111110 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar11118;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1111111111111112 = i4 >> 3;
                int i1111111111111113 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar11119 = mVarM350spacedBy0680j_4;
                int i1111111111111114 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111114 & 57344) | (i1111111111111114 & 458752) | (3670016 & i1111111111111112) | (29360128 & i1111111111111112) | (i1111111111111113 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar11119;
                z6 = z4;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1111111111111115 = i4 >> 3;
                int i1111111111111116 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar111110 = mVarM350spacedBy0680j_4;
                int i1111111111111117 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111117 & 57344) | (i1111111111111117 & 458752) | (3670016 & i1111111111111115) | (29360128 & i1111111111111115) | (i1111111111111116 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar111110;
                z6 = z4;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        cubVar2 = cubVar;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(f2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i1111111111111118 = i4 >> 3;
                        int i1111111111111119 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar111111 = mVarM350spacedBy0680j_4;
                        int i11111111111111110 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111110 & 57344) | (i11111111111111110 & 458752) | (3670016 & i1111111111111118) | (29360128 & i1111111111111118) | (i1111111111111119 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar111111;
                        z6 = z4;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                mVarM350spacedBy0680j_4 = mVar2;
                            }
                            if (i11 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                        }
                        int i11111111111111111 = i4 >> 3;
                        int i11111111111111112 = i4 << 6;
                        androidx.compose.foundation.layout.c.m mVar111112 = mVarM350spacedBy0680j_4;
                        int i11111111111111113 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111113 & 57344) | (i11111111111111113 & 458752) | (3670016 & i11111111111111111) | (29360128 & i11111111111111111) | (i11111111111111112 & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        f3 = fM5426constructorimpl;
                        z5 = z3;
                        mVar3 = mVar111112;
                        z6 = z4;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111111111114 = i4 >> 3;
                    int i11111111111111115 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar111113 = mVarM350spacedBy0680j_4;
                    int i11111111111111116 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111116 & 57344) | (i11111111111111116 & 458752) | (3670016 & i11111111111111114) | (29360128 & i11111111111111114) | (i11111111111111115 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar111113;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i11111111111111117 = i4 >> 3;
                    int i11111111111111118 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar111114 = mVarM350spacedBy0680j_4;
                    int i11111111111111119 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111119 & 57344) | (i11111111111111119 & 458752) | (3670016 & i11111111111111117) | (29360128 & i11111111111111117) | (i11111111111111118 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar111114;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            mVar2 = mVar;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111111110 = i4 >> 3;
                    int i111111111111111111 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar111115 = mVarM350spacedBy0680j_4;
                    int i111111111111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111111112 & 57344) | (i111111111111111112 & 458752) | (3670016 & i111111111111111110) | (29360128 & i111111111111111110) | (i111111111111111111 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar111115;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i111111111111111113 = i4 >> 3;
                    int i111111111111111114 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar111116 = mVarM350spacedBy0680j_4;
                    int i111111111111111115 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111111115 & 57344) | (i111111111111111115 & 458752) | (3670016 & i111111111111111113) | (29360128 & i111111111111111113) | (i111111111111111114 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar111116;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i111111111111111116 = i4 >> 3;
                int i111111111111111117 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar111117 = mVarM350spacedBy0680j_4;
                int i111111111111111118 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111116 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111117 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111111118 & 57344) | (i111111111111111118 & 458752) | (3670016 & i111111111111111116) | (29360128 & i111111111111111116) | (i111111111111111117 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar111117;
                z6 = z4;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i111111111111111119 = i4 >> 3;
                int i1111111111111111110 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar111118 = mVarM350spacedBy0680j_4;
                int i1111111111111111111 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111111110 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111111111 & 57344) | (i1111111111111111111 & 458752) | (3670016 & i111111111111111119) | (29360128 & i111111111111111119) | (i1111111111111111110 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar111118;
                z6 = z4;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z3 = z;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(f2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111111111112 = i4 >> 3;
                    int i1111111111111111113 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar111119 = mVarM350spacedBy0680j_4;
                    int i1111111111111111114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111111112 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111111113 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111111114 & 57344) | (i1111111111111111114 & 458752) | (3670016 & i1111111111111111112) | (29360128 & i1111111111111111112) | (i1111111111111111113 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar111119;
                    z6 = z4;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            mVarM350spacedBy0680j_4 = mVar2;
                        }
                        if (i11 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                    }
                    int i1111111111111111115 = i4 >> 3;
                    int i1111111111111111116 = i4 << 6;
                    androidx.compose.foundation.layout.c.m mVar1111110 = mVarM350spacedBy0680j_4;
                    int i1111111111111111117 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111111116 & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111111111117 & 57344) | (i1111111111111111117 & 458752) | (3670016 & i1111111111111111115) | (29360128 & i1111111111111111115) | (i1111111111111111116 & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    f3 = fM5426constructorimpl;
                    z5 = z3;
                    mVar3 = mVar1111110;
                    z6 = z4;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i1111111111111111118 = i4 >> 3;
                int i1111111111111111119 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1111111 = mVarM350spacedBy0680j_4;
                int i11111111111111111110 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111111118 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i1111111111111111119 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111111110 & 57344) | (i11111111111111111110 & 458752) | (3670016 & i1111111111111111118) | (29360128 & i1111111111111111118) | (i1111111111111111119 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1111111;
                z6 = z4;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111111111111 = i4 >> 3;
                int i11111111111111111112 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1111112 = mVarM350spacedBy0680j_4;
                int i11111111111111111113 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111111112 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111111113 & 57344) | (i11111111111111111113 & 458752) | (3670016 & i11111111111111111111) | (29360128 & i11111111111111111111) | (i11111111111111111112 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1111112;
                z6 = z4;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        mVar2 = mVar;
        i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(f2)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i4 |= i12;
        }
        if ((i2 & RecordingService.f) != 0) {
            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i4 |= i14;
        }
        if ((i3 & 512) != 0) {
            if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111111111114 = i4 >> 3;
                int i11111111111111111115 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1111113 = mVarM350spacedBy0680j_4;
                int i11111111111111111116 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111111114 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111111115 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111111116 & 57344) | (i11111111111111111116 & 458752) | (3670016 & i11111111111111111114) | (29360128 & i11111111111111111114) | (i11111111111111111115 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1111113;
                z6 = z4;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        mVarM350spacedBy0680j_4 = mVar2;
                    }
                    if (i11 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
                }
                int i11111111111111111117 = i4 >> 3;
                int i11111111111111111118 = i4 << 6;
                androidx.compose.foundation.layout.c.m mVar1111114 = mVarM350spacedBy0680j_4;
                int i11111111111111111119 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i11111111111111111118 & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111111111119 & 57344) | (i11111111111111111119 & 458752) | (3670016 & i11111111111111111117) | (29360128 & i11111111111111111117) | (i11111111111111111118 & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                f3 = fM5426constructorimpl;
                z5 = z3;
                mVar3 = mVar1111114;
                z6 = z4;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) == 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    mVarM350spacedBy0680j_4 = mVar2;
                }
                if (i11 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            } else {
                if (i16 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    mVarM350spacedBy0680j_4 = mVar2;
                }
                if (i11 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i111111111111111111110 = i4 >> 3;
            int i111111111111111111111 = i4 << 6;
            androidx.compose.foundation.layout.c.m mVar1111115 = mVarM350spacedBy0680j_4;
            int i111111111111111111112 = i4 << 3;
            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111111110 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111111111 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111111111112 & 57344) | (i111111111111111111112 & 458752) | (3670016 & i111111111111111111110) | (29360128 & i111111111111111111110) | (i111111111111111111111 & 234881024), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
            f3 = fM5426constructorimpl;
            z5 = z3;
            mVar3 = mVar1111115;
            z6 = z4;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    mVarM350spacedBy0680j_4 = mVar2;
                }
                if (i11 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            } else {
                if (i16 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    mVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    mVarM350spacedBy0680j_4 = mVar2;
                }
                if (i11 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-8666074, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:162)");
            }
            int i111111111111111111113 = i4 >> 3;
            int i111111111111111111114 = i4 << 6;
            androidx.compose.foundation.layout.c.m mVar1111116 = mVarM350spacedBy0680j_4;
            int i111111111111111111115 = i4 << 3;
            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Horizontal, rememberRowSlots(odfVar, mVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 12) & 112)), eVar2, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, mVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, (i111111111111111111114 & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111111111115 & 57344) | (i111111111111111111115 & 458752) | (3670016 & i111111111111111111113) | (29360128 & i111111111111111111113) | (i111111111111111111114 & 234881024), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
            f3 = fM5426constructorimpl;
            z5 = z3;
            mVar3 = mVar1111116;
            z6 = z4;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(odfVar, eVar2, fq8Var2, cubVarM420PaddingValues0680j_4, z5, mVar3, f3, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x0116  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0121  */
    /* JADX WARN: Code duplicated, block: B:112:0x012f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:128:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:133:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0188  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x024d  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: LazyVerticalStaggeredGrid-zadm560, reason: not valid java name */
    public static final void m1722LazyVerticalStaggeredGridzadm560(@dza odf odfVar, @k1b androidx.compose.ui.e eVar, @k1b fq8 fq8Var, @k1b cub cubVar, boolean z, float f2, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super xp8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        int i5;
        cub cubVar2;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        float f3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.e eVar3;
        fq8 fq8VarRememberLazyStaggeredGridState;
        cub cubVarM420PaddingValues0680j_4;
        float fM5426constructorimpl;
        androidx.compose.foundation.layout.c.e eVarM350spacedBy0680j_4;
        cs5 cs5VarFlingBehavior;
        boolean z4;
        fq8 fq8Var2;
        boolean z5;
        boolean z6;
        androidx.compose.foundation.layout.c.e eVar4;
        float f4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1695323794);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(odfVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i16 = i3 & 2;
        if (i16 == 0) {
            if ((i2 & 48) == 0) {
                i4 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
            }
            if ((i2 & 384) != 0) {
                i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changedInstance(fq8Var)) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    cubVar2 = cubVar;
                    if (jm2VarStartRestartGroup.changed(cubVar2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        z3 = z;
                        if (jm2VarStartRestartGroup.changed(z3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            f3 = f2;
                            if (jm2VarStartRestartGroup.changed(f3)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 64;
                        if (i11 != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(eVar2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        if ((i2 & RecordingService.f) != 0) {
                            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                        }
                        i13 = i3 & 256;
                        if (i13 != 0) {
                            i4 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changed(z2)) {
                                i14 = 67108864;
                            } else {
                                i14 = 33554432;
                            }
                            i4 |= i14;
                        }
                        if ((i3 & 512) != 0) {
                            if ((i2 & 805306368) == 0) {
                                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                    i15 = 536870912;
                                } else {
                                    i15 = 268435456;
                                }
                                i4 |= i15;
                            }
                            if ((i4 & 306783379) == 306783378 || !jm2VarStartRestartGroup.getSkipping()) {
                                jm2VarStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                    if (i16 != 0) {
                                        eVar3 = androidx.compose.ui.e.m0;
                                    } else {
                                        eVar3 = eVar;
                                    }
                                    if ((i3 & 4) != 0) {
                                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                        i4 &= -897;
                                    } else {
                                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                                    }
                                    if (i5 != 0) {
                                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                    } else {
                                        cubVarM420PaddingValues0680j_4 = cubVar2;
                                    }
                                    if (i7 != 0) {
                                        z3 = false;
                                    }
                                    if (i9 != 0) {
                                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                    } else {
                                        fM5426constructorimpl = f3;
                                    }
                                    if (i11 != 0) {
                                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                    } else {
                                        eVarM350spacedBy0680j_4 = eVar2;
                                    }
                                    if ((i3 & 128) != 0) {
                                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                        i4 &= -29360129;
                                    } else {
                                        cs5VarFlingBehavior = cs5Var;
                                    }
                                    if (i13 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z2;
                                    }
                                } else {
                                    jm2VarStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 4) != 0) {
                                        i4 &= -897;
                                    }
                                    if ((i3 & 128) != 0) {
                                        i4 &= -29360129;
                                    }
                                    eVar3 = eVar;
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                    eVarM350spacedBy0680j_4 = eVar2;
                                    cs5VarFlingBehavior = cs5Var;
                                    z4 = z2;
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                    fM5426constructorimpl = f3;
                                }
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                                }
                                int i17 = i4 >> 3;
                                int i18 = i4 << 3;
                                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i17 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i18 & 57344) | (i18 & 458752) | (3670016 & i17) | (29360128 & i17) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                                z5 = z3;
                                z6 = z4;
                                float f5 = fM5426constructorimpl;
                                eVar4 = eVarM350spacedBy0680j_4;
                                f4 = f5;
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                eVar3 = eVar;
                                fq8Var2 = fq8Var;
                                cs5VarFlingBehavior = cs5Var;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z5 = z3;
                                f4 = f3;
                                eVar4 = eVar2;
                                z6 = z2;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                            }
                        }
                        i4 |= 805306368;
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i19 = i4 >> 3;
                            int i110 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i19 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i110 & 57344) | (i110 & 458752) | (3670016 & i19) | (29360128 & i19) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f6 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f6;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i111 = i4 >> 3;
                            int i112 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i112 & 57344) | (i112 & 458752) | (3670016 & i111) | (29360128 & i111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f7 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f7;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= androidx.profileinstaller.d.c.k;
                    f3 = f2;
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i113 = i4 >> 3;
                            int i114 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i114 & 57344) | (i114 & 458752) | (3670016 & i113) | (29360128 & i113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f8 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f8;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i115 = i4 >> 3;
                            int i116 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i116 & 57344) | (i116 & 458752) | (3670016 & i115) | (29360128 & i115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f9 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f9;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i117 = i4 >> 3;
                        int i118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i118 & 57344) | (i118 & 458752) | (3670016 & i117) | (29360128 & i117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f10 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f10;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i119 = i4 >> 3;
                        int i1110 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1110 & 57344) | (i1110 & 458752) | (3670016 & i119) | (29360128 & i119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f11 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f11;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                z3 = z;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i1111 = i4 >> 3;
                            int i1112 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1112 & 57344) | (i1112 & 458752) | (3670016 & i1111) | (29360128 & i1111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f12 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f12;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i1113 = i4 >> 3;
                            int i1114 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1114 & 57344) | (i1114 & 458752) | (3670016 & i1113) | (29360128 & i1113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f13 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f13;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1115 = i4 >> 3;
                        int i1116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1116 & 57344) | (i1116 & 458752) | (3670016 & i1115) | (29360128 & i1115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f14 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f14;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1117 = i4 >> 3;
                        int i1118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1118 & 57344) | (i1118 & 458752) | (3670016 & i1117) | (29360128 & i1117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f15 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f15;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1119 = i4 >> 3;
                        int i11110 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11110 & 57344) | (i11110 & 458752) | (3670016 & i1119) | (29360128 & i1119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f16 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f16;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i11111 = i4 >> 3;
                        int i11112 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11112 & 57344) | (i11112 & 458752) | (3670016 & i11111) | (29360128 & i11111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f17 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f17;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11113 = i4 >> 3;
                    int i11114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11114 & 57344) | (i11114 & 458752) | (3670016 & i11113) | (29360128 & i11113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f18 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f18;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11115 = i4 >> 3;
                    int i11116 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11116 & 57344) | (i11116 & 458752) | (3670016 & i11115) | (29360128 & i11115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f19 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f19;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            cubVar2 = cubVar;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i11117 = i4 >> 3;
                            int i11118 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11118 & 57344) | (i11118 & 458752) | (3670016 & i11117) | (29360128 & i11117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f110 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f110;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i11119 = i4 >> 3;
                            int i111110 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111110 & 57344) | (i111110 & 458752) | (3670016 & i11119) | (29360128 & i11119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f111 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f111;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111 = i4 >> 3;
                        int i111112 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111112 & 57344) | (i111112 & 458752) | (3670016 & i111111) | (29360128 & i111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f112 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f112;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111113 = i4 >> 3;
                        int i111114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111114 & 57344) | (i111114 & 458752) | (3670016 & i111113) | (29360128 & i111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f113 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f113;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111115 = i4 >> 3;
                        int i111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111116 & 57344) | (i111116 & 458752) | (3670016 & i111115) | (29360128 & i111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f114 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f114;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111117 = i4 >> 3;
                        int i111118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111118 & 57344) | (i111118 & 458752) | (3670016 & i111117) | (29360128 & i111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f115 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f115;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111119 = i4 >> 3;
                    int i1111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111110 & 57344) | (i1111110 & 458752) | (3670016 & i111119) | (29360128 & i111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f116 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f116;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111 = i4 >> 3;
                    int i1111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111112 & 57344) | (i1111112 & 458752) | (3670016 & i1111111) | (29360128 & i1111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f117 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f117;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111113 = i4 >> 3;
                        int i1111114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111114 & 57344) | (i1111114 & 458752) | (3670016 & i1111113) | (29360128 & i1111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f118 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f118;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111115 = i4 >> 3;
                        int i1111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111116 & 57344) | (i1111116 & 458752) | (3670016 & i1111115) | (29360128 & i1111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f119 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f119;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111117 = i4 >> 3;
                    int i1111118 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111118 & 57344) | (i1111118 & 458752) | (3670016 & i1111117) | (29360128 & i1111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1110 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1110;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111119 = i4 >> 3;
                    int i11111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111110 & 57344) | (i11111110 & 458752) | (3670016 & i1111119) | (29360128 & i1111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1111 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1111;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111 = i4 >> 3;
                    int i11111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111112 & 57344) | (i11111112 & 458752) | (3670016 & i11111111) | (29360128 & i11111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1112 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1112;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111113 = i4 >> 3;
                    int i11111114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111114 & 57344) | (i11111114 & 458752) | (3670016 & i11111113) | (29360128 & i11111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1113 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1113;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111115 = i4 >> 3;
                int i11111116 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111116 & 57344) | (i11111116 & 458752) | (3670016 & i11111115) | (29360128 & i11111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1114 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1114;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111117 = i4 >> 3;
                int i11111118 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111118 & 57344) | (i11111118 & 458752) | (3670016 & i11111117) | (29360128 & i11111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1115 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1115;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= 48;
        if ((i2 & 384) != 0) {
            i4 |= ((i3 & 4) == 0 || !jm2VarStartRestartGroup.changedInstance(fq8Var)) ? 128 : 256;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                cubVar2 = cubVar;
                if (jm2VarStartRestartGroup.changed(cubVar2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (jm2VarStartRestartGroup.changed(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(eVar2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & RecordingService.f) != 0) {
                        i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i4 |= i14;
                    }
                    if ((i3 & 512) != 0) {
                        if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i11111119 = i4 >> 3;
                            int i111111110 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111110 & 57344) | (i111111110 & 458752) | (3670016 & i11111119) | (29360128 & i11111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f1116 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f1116;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            } else {
                                if (i16 != 0) {
                                    eVar3 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar3 = eVar;
                                }
                                if ((i3 & 4) != 0) {
                                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                                }
                                if (i5 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                if (i7 != 0) {
                                    z3 = false;
                                }
                                if (i9 != 0) {
                                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                                } else {
                                    fM5426constructorimpl = f3;
                                }
                                if (i11 != 0) {
                                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    eVarM350spacedBy0680j_4 = eVar2;
                                }
                                if ((i3 & 128) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -29360129;
                                } else {
                                    cs5VarFlingBehavior = cs5Var;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                            }
                            int i111111111 = i4 >> 3;
                            int i111111112 = i4 << 3;
                            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111112 & 57344) | (i111111112 & 458752) | (3670016 & i111111111) | (29360128 & i111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                            z5 = z3;
                            z6 = z4;
                            float f1117 = fM5426constructorimpl;
                            eVar4 = eVarM350spacedBy0680j_4;
                            f4 = f1117;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 805306368;
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111113 = i4 >> 3;
                        int i111111114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111114 & 57344) | (i111111114 & 458752) | (3670016 & i111111113) | (29360128 & i111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f1118 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f1118;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111115 = i4 >> 3;
                        int i111111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111116 & 57344) | (i111111116 & 458752) | (3670016 & i111111115) | (29360128 & i111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f1119 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f1119;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111117 = i4 >> 3;
                        int i111111118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111118 & 57344) | (i111111118 & 458752) | (3670016 & i111111117) | (29360128 & i111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f11110 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f11110;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111119 = i4 >> 3;
                        int i1111111110 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111110 & 57344) | (i1111111110 & 458752) | (3670016 & i111111119) | (29360128 & i111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f11111 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f11111;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111 = i4 >> 3;
                    int i1111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111112 & 57344) | (i1111111112 & 458752) | (3670016 & i1111111111) | (29360128 & i1111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11112 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11112;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111113 = i4 >> 3;
                    int i1111111114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111114 & 57344) | (i1111111114 & 458752) | (3670016 & i1111111113) | (29360128 & i1111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11113 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11113;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111111115 = i4 >> 3;
                        int i1111111116 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111116 & 57344) | (i1111111116 & 458752) | (3670016 & i1111111115) | (29360128 & i1111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f11114 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f11114;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i1111111117 = i4 >> 3;
                        int i1111111118 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111118 & 57344) | (i1111111118 & 458752) | (3670016 & i1111111117) | (29360128 & i1111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f11115 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f11115;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111119 = i4 >> 3;
                    int i11111111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111110 & 57344) | (i11111111110 & 458752) | (3670016 & i1111111119) | (29360128 & i1111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11116 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11116;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111111 = i4 >> 3;
                    int i11111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111112 & 57344) | (i11111111112 & 458752) | (3670016 & i11111111111) | (29360128 & i11111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11117 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11117;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111113 = i4 >> 3;
                    int i11111111114 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111114 & 57344) | (i11111111114 & 458752) | (3670016 & i11111111113) | (29360128 & i11111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11118 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11118;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i11111111115 = i4 >> 3;
                    int i11111111116 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111116 & 57344) | (i11111111116 & 458752) | (3670016 & i11111111115) | (29360128 & i11111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f11119 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f11119;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111117 = i4 >> 3;
                int i11111111118 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111118 & 57344) | (i11111111118 & 458752) | (3670016 & i11111111117) | (29360128 & i11111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f111110 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f111110;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111119 = i4 >> 3;
                int i111111111110 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111110 & 57344) | (i111111111110 & 458752) | (3670016 & i11111111119) | (29360128 & i11111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f111111 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f111111;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        cubVar2 = cubVar;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (jm2VarStartRestartGroup.changed(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(eVar2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & RecordingService.f) != 0) {
                    i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i4 |= i14;
                }
                if ((i3 & 512) != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111111111 = i4 >> 3;
                        int i111111111112 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111112 & 57344) | (i111111111112 & 458752) | (3670016 & i111111111111) | (29360128 & i111111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f111112 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f111112;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        } else {
                            if (i16 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if ((i3 & 4) != 0) {
                                fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                fq8VarRememberLazyStaggeredGridState = fq8Var;
                            }
                            if (i5 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i7 != 0) {
                                z3 = false;
                            }
                            if (i9 != 0) {
                                fM5426constructorimpl = yf4.m5426constructorimpl(0);
                            } else {
                                fM5426constructorimpl = f3;
                            }
                            if (i11 != 0) {
                                eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                eVarM350spacedBy0680j_4 = eVar2;
                            }
                            if ((i3 & 128) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -29360129;
                            } else {
                                cs5VarFlingBehavior = cs5Var;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                        }
                        int i111111111113 = i4 >> 3;
                        int i111111111114 = i4 << 3;
                        np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111114 & 57344) | (i111111111114 & 458752) | (3670016 & i111111111113) | (29360128 & i111111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                        z5 = z3;
                        z6 = z4;
                        float f111113 = fM5426constructorimpl;
                        eVar4 = eVarM350spacedBy0680j_4;
                        f4 = f111113;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111111111115 = i4 >> 3;
                    int i111111111116 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111116 & 57344) | (i111111111116 & 458752) | (3670016 & i111111111115) | (29360128 & i111111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f111114 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f111114;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111111111117 = i4 >> 3;
                    int i111111111118 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111118 & 57344) | (i111111111118 & 458752) | (3670016 & i111111111117) | (29360128 & i111111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f111115 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f111115;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i111111111119 = i4 >> 3;
                    int i1111111111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111110 & 57344) | (i1111111111110 & 458752) | (3670016 & i111111111119) | (29360128 & i111111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f111116 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f111116;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111111 = i4 >> 3;
                    int i1111111111112 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111112 & 57344) | (i1111111111112 & 458752) | (3670016 & i1111111111111) | (29360128 & i1111111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f111117 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f111117;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1111111111113 = i4 >> 3;
                int i1111111111114 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111114 & 57344) | (i1111111111114 & 458752) | (3670016 & i1111111111113) | (29360128 & i1111111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f111118 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f111118;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i1111111111115 = i4 >> 3;
                int i1111111111116 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111116 & 57344) | (i1111111111116 & 458752) | (3670016 & i1111111111115) | (29360128 & i1111111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f111119 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f111119;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z3 = z;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f2;
                if (jm2VarStartRestartGroup.changed(f3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(eVar2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & RecordingService.f) != 0) {
                i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            if ((i3 & 512) != 0) {
                if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                if ((i4 & 306783379) == 306783378) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111117 = i4 >> 3;
                    int i1111111111118 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i1111111111118 & 57344) | (i1111111111118 & 458752) | (3670016 & i1111111111117) | (29360128 & i1111111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1111110 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1111110;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if ((i3 & 4) != 0) {
                            fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            fq8VarRememberLazyStaggeredGridState = fq8Var;
                        }
                        if (i5 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i7 != 0) {
                            z3 = false;
                        }
                        if (i9 != 0) {
                            fM5426constructorimpl = yf4.m5426constructorimpl(0);
                        } else {
                            fM5426constructorimpl = f3;
                        }
                        if (i11 != 0) {
                            eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            eVarM350spacedBy0680j_4 = eVar2;
                        }
                        if ((i3 & 128) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -29360129;
                        } else {
                            cs5VarFlingBehavior = cs5Var;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                    }
                    int i1111111111119 = i4 >> 3;
                    int i11111111111110 = i4 << 3;
                    np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i1111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111110 & 57344) | (i11111111111110 & 458752) | (3670016 & i1111111111119) | (29360128 & i1111111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                    z5 = z3;
                    z6 = z4;
                    float f1111111 = fM5426constructorimpl;
                    eVar4 = eVarM350spacedBy0680j_4;
                    f4 = f1111111;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111111 = i4 >> 3;
                int i11111111111112 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111112 & 57344) | (i11111111111112 & 458752) | (3670016 & i11111111111111) | (29360128 & i11111111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1111112 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1111112;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111113 = i4 >> 3;
                int i11111111111114 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111113 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111114 & 57344) | (i11111111111114 & 458752) | (3670016 & i11111111111113) | (29360128 & i11111111111113) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1111113 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1111113;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        f3 = f2;
        i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(eVar2)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i4 |= i12;
        }
        if ((i2 & RecordingService.f) != 0) {
            i4 |= ((i3 & 128) == 0 || !jm2VarStartRestartGroup.changed(cs5Var)) ? 4194304 : 8388608;
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i4 |= i14;
        }
        if ((i3 & 512) != 0) {
            if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i4 & 306783379) == 306783378) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111115 = i4 >> 3;
                int i11111111111116 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111115 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111116 & 57344) | (i11111111111116 & 458752) | (3670016 & i11111111111115) | (29360128 & i11111111111115) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1111114 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1111114;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                } else {
                    if (i16 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if ((i3 & 4) != 0) {
                        fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        fq8VarRememberLazyStaggeredGridState = fq8Var;
                    }
                    if (i5 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i9 != 0) {
                        fM5426constructorimpl = yf4.m5426constructorimpl(0);
                    } else {
                        fM5426constructorimpl = f3;
                    }
                    if (i11 != 0) {
                        eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        eVarM350spacedBy0680j_4 = eVar2;
                    }
                    if ((i3 & 128) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -29360129;
                    } else {
                        cs5VarFlingBehavior = cs5Var;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
                }
                int i11111111111117 = i4 >> 3;
                int i11111111111118 = i4 << 3;
                np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111117 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i11111111111118 & 57344) | (i11111111111118 & 458752) | (3670016 & i11111111111117) | (29360128 & i11111111111117) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                fq8Var2 = fq8VarRememberLazyStaggeredGridState;
                z5 = z3;
                z6 = z4;
                float f1111115 = fM5426constructorimpl;
                eVar4 = eVarM350spacedBy0680j_4;
                f4 = f1111115;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) == 306783378) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f3;
                }
                if (i11 != 0) {
                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    eVarM350spacedBy0680j_4 = eVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            } else {
                if (i16 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f3;
                }
                if (i11 != 0) {
                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    eVarM350spacedBy0680j_4 = eVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i11111111111119 = i4 >> 3;
            int i111111111111110 = i4 << 3;
            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i11111111111119 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111110 & 57344) | (i111111111111110 & 458752) | (3670016 & i11111111111119) | (29360128 & i11111111111119) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
            z5 = z3;
            z6 = z4;
            float f1111116 = fM5426constructorimpl;
            eVar4 = eVarM350spacedBy0680j_4;
            f4 = f1111116;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f3;
                }
                if (i11 != 0) {
                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    eVarM350spacedBy0680j_4 = eVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            } else {
                if (i16 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if ((i3 & 4) != 0) {
                    fq8VarRememberLazyStaggeredGridState = gq8.rememberLazyStaggeredGridState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    fq8VarRememberLazyStaggeredGridState = fq8Var;
                }
                if (i5 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i7 != 0) {
                    z3 = false;
                }
                if (i9 != 0) {
                    fM5426constructorimpl = yf4.m5426constructorimpl(0);
                } else {
                    fM5426constructorimpl = f3;
                }
                if (i11 != 0) {
                    eVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    eVarM350spacedBy0680j_4 = eVar2;
                }
                if ((i3 & 128) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -29360129;
                } else {
                    cs5VarFlingBehavior = cs5Var;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1695323794, i4, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:72)");
            }
            int i111111111111111 = i4 >> 3;
            int i111111111111112 = i4 << 3;
            np8.m3436LazyStaggeredGridLJWHXA8(fq8VarRememberLazyStaggeredGridState, xqb.Vertical, rememberColumnSlots(odfVar, eVarM350spacedBy0680j_4, cubVarM420PaddingValues0680j_4, jm2VarStartRestartGroup, (i111111111111111 & androidx.mediarouter.media.j.b) | (i4 & 14) | ((i4 >> 15) & 112)), eVar3, cubVarM420PaddingValues0680j_4, z3, cs5VarFlingBehavior, z4, fM5426constructorimpl, eVarM350spacedBy0680j_4.mo356getSpacingD9Ej5fM(), gm6Var, jm2VarStartRestartGroup, ((i4 << 6) & 7168) | ((i4 >> 6) & 14) | 48 | (i111111111111112 & 57344) | (i111111111111112 & 458752) | (3670016 & i111111111111111) | (29360128 & i111111111111111) | ((i4 << 9) & 234881024), (i4 >> 27) & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            fq8Var2 = fq8VarRememberLazyStaggeredGridState;
            z5 = z3;
            z6 = z4;
            float f1111117 = fM5426constructorimpl;
            eVar4 = eVarM350spacedBy0680j_4;
            f4 = f1111117;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(odfVar, eVar3, fq8Var2, cubVarM420PaddingValues0680j_4, z5, f4, eVar4, cs5VarFlingBehavior, z6, gm6Var, i2, i3));
        }
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza xp8 xp8Var, @dza List<? extends T> list, @k1b gm6<? super T, ? extends Object> gm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @k1b gm6<? super T, pdf> gm6Var3, @dza en6<? super lp8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        xp8Var.items(list.size(), gm6Var != null ? new e(gm6Var, list) : null, new f(gm6Var2, list), gm6Var3 != null ? new g(gm6Var3, list) : null, wk2.composableLambdaInstance(-886456479, true, new h(en6Var, list)));
    }

    public static /* synthetic */ void items$default(xp8 xp8Var, List list, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            gm6Var2 = d.a;
        }
        if ((i2 & 8) != 0) {
            gm6Var3 = null;
        }
        xp8Var.items(list.size(), gm6Var != null ? new e(gm6Var, list) : null, new f(gm6Var2, list), gm6Var3 != null ? new g(gm6Var3, list) : null, wk2.composableLambdaInstance(-886456479, true, new h(en6Var, list)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza xp8 xp8Var, @dza List<? extends T> list, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @k1b wm6<? super Integer, ? super T, pdf> wm6Var3, @dza hn6<? super lp8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        xp8Var.items(list.size(), wm6Var != null ? new o(wm6Var, list) : null, new p(wm6Var2, list), wm6Var3 != null ? new q(wm6Var3, list) : null, wk2.composableLambdaInstance(284833944, true, new r(hn6Var, list)));
    }

    public static /* synthetic */ void itemsIndexed$default(xp8 xp8Var, List list, wm6 wm6Var, wm6 wm6Var2, wm6 wm6Var3, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var2 = n.a;
        }
        if ((i2 & 8) != 0) {
            wm6Var3 = null;
        }
        xp8Var.items(list.size(), wm6Var != null ? new o(wm6Var, list) : null, new p(wm6Var2, list), wm6Var3 != null ? new q(wm6Var3, list) : null, wk2.composableLambdaInstance(284833944, true, new r(hn6Var, list)));
    }

    @rk2
    private static final em8 rememberColumnSlots(odf odfVar, androidx.compose.foundation.layout.c.e eVar, cub cubVar, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1267076841, i2, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:94)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(odfVar)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(eVar)) || (i2 & 48) == 32) | ((((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new cq8(new w(cubVar, odfVar, eVar));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        em8 em8Var = (em8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return em8Var;
    }

    @rk2
    private static final em8 rememberRowSlots(odf odfVar, androidx.compose.foundation.layout.c.m mVar, cub cubVar, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1532383053, i2, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:184)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(odfVar)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(mVar)) || (i2 & 48) == 32) | ((((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(cubVar)) || (i2 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new cq8(new x(cubVar, odfVar, mVar));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        em8 em8Var = (em8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return em8Var;
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza xp8 xp8Var, @dza T[] tArr, @k1b gm6<? super T, ? extends Object> gm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @k1b gm6<? super T, pdf> gm6Var3, @dza en6<? super lp8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        xp8Var.items(tArr.length, gm6Var != null ? new j(gm6Var, tArr) : null, new k(gm6Var2, tArr), gm6Var3 != null ? new l(gm6Var3, tArr) : null, wk2.composableLambdaInstance(2101296000, true, new c(en6Var, tArr)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza xp8 xp8Var, @dza T[] tArr, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @k1b wm6<? super Integer, ? super T, pdf> wm6Var3, @dza hn6<? super lp8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        xp8Var.items(tArr.length, wm6Var != null ? new t(wm6Var, tArr) : null, new u(wm6Var2, tArr), wm6Var3 != null ? new v(wm6Var3, tArr) : null, wk2.composableLambdaInstance(-804487775, true, new m(hn6Var, tArr)));
    }

    public static /* synthetic */ void items$default(xp8 xp8Var, Object[] objArr, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            gm6Var2 = i.a;
        }
        if ((i2 & 8) != 0) {
            gm6Var3 = null;
        }
        xp8Var.items(objArr.length, gm6Var != null ? new j(gm6Var, objArr) : null, new k(gm6Var2, objArr), gm6Var3 != null ? new l(gm6Var3, objArr) : null, wk2.composableLambdaInstance(2101296000, true, new c(en6Var, objArr)));
    }

    public static /* synthetic */ void itemsIndexed$default(xp8 xp8Var, Object[] objArr, wm6 wm6Var, wm6 wm6Var2, wm6 wm6Var3, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var2 = s.a;
        }
        if ((i2 & 8) != 0) {
            wm6Var3 = null;
        }
        xp8Var.items(objArr.length, wm6Var != null ? new t(wm6Var, objArr) : null, new u(wm6Var2, objArr), wm6Var3 != null ? new v(wm6Var3, objArr) : null, wk2.composableLambdaInstance(-804487775, true, new m(hn6Var, objArr)));
    }
}
