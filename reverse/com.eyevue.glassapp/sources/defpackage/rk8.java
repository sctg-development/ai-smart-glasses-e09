package defpackage;

import androidx.compose.foundation.layout.y;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,433:1\n143#1,12:434\n179#1,12:446\n215#1,12:458\n251#1,12:470\n148#2:482\n148#2:483\n148#2:484\n148#2:485\n*S KotlinDebug\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n161#1:434,12\n197#1:446,12\n233#1:458,12\n269#1:470,12\n303#1:482\n359#1:483\n387#1:484\n413#1:485\n*E\n"})
public final class rk8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ gm6<mo8, u1h> F;
        public final /* synthetic */ int H;
        public final /* synthetic */ int L;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m e;
        public final /* synthetic */ om.b f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.m mVar, om.b bVar, cs5 cs5Var, boolean z2, gm6<? super mo8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = ro8Var;
            this.c = cubVar;
            this.d = z;
            this.e = mVar;
            this.f = bVar;
            this.m = cs5Var;
            this.C = z2;
            this.F = gm6Var;
            this.H = i;
            this.L = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            rk8.LazyColumn(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, jm2Var, oad.updateChangedFlags(this.H | 1), this.L);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<mo8, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m e;
        public final /* synthetic */ om.b f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.m mVar, om.b bVar, cs5 cs5Var, gm6<? super mo8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = ro8Var;
            this.c = cubVar;
            this.d = z;
            this.e = mVar;
            this.f = bVar;
            this.m = cs5Var;
            this.C = gm6Var;
            this.F = i;
            this.H = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            rk8.LazyColumn(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, jm2Var, oad.updateChangedFlags(this.F | 1), this.H);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ gm6<mo8, u1h> F;
        public final /* synthetic */ int H;
        public final /* synthetic */ int L;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e e;
        public final /* synthetic */ om.c f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.e eVar2, om.c cVar, cs5 cs5Var, boolean z2, gm6<? super mo8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = ro8Var;
            this.c = cubVar;
            this.d = z;
            this.e = eVar2;
            this.f = cVar;
            this.m = cs5Var;
            this.C = z2;
            this.F = gm6Var;
            this.H = i;
            this.L = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            rk8.LazyRow(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, jm2Var, oad.updateChangedFlags(this.H | 1), this.L);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<mo8, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int H;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ cub c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e e;
        public final /* synthetic */ om.c f;
        public final /* synthetic */ cs5 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.e eVar2, om.c cVar, cs5 cs5Var, gm6<? super mo8, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = ro8Var;
            this.c = cubVar;
            this.d = z;
            this.e = eVar2;
            this.f = cVar;
            this.m = cs5Var;
            this.C = gm6Var;
            this.F = i;
            this.H = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            rk8.LazyRow(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, jm2Var, oad.updateChangedFlags(this.F | 1), this.H);
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,433:1\n*E\n"})
    public static final class e extends ah8 implements gm6 {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Void invoke(Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$2\n*L\n1#1,433:1\n*E\n"})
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke((T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,433:1\n*E\n"})
    public static final class g extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ gm6<T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(gm6<? super T, ? extends Object> gm6Var, List<? extends T> list) {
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n*L\n1#1,433:1\n*E\n"})
    public static final class h extends ah8 implements en6<km8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<km8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(en6<? super km8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, List<? extends T> list) {
            super(4);
            this.a = en6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(km8 km8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(km8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza km8 km8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(km8Var) ? 4 : 2) | i2;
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
                qm2.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            this.a.invoke(km8Var, (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$5\n*L\n1#1,433:1\n*E\n"})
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$6\n*L\n1#1,433:1\n*E\n"})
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$7\n*L\n1#1,433:1\n*E\n"})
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$8\n*L\n1#1,433:1\n*E\n"})
    public static final class l extends ah8 implements en6<km8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ en6<km8, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(en6<? super km8, ? super T, ? super jm2, ? super Integer, u1h> en6Var, T[] tArr) {
            super(4);
            this.a = en6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(km8 km8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(km8Var, num.intValue(), jm2Var, num2.intValue());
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
        public final void invoke(@dza km8 km8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(km8Var) ? 4 : 2) | i2;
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
                qm2.traceEventStart(-1043393750, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:224)");
            }
            this.a.invoke(km8Var, this.b[i], jm2Var, Integer.valueOf(i3 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,433:1\n182#2:434\n*E\n"})
    public static final class m extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List list) {
            super(1);
            this.a = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @k1b
        public final Object invoke(int i) {
            this.a.get(i);
            return null;
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$7\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$5\n*L\n1#1,433:1\n254#2:434\n*E\n"})
    public static final class n extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object[] objArr) {
            super(1);
            this.a = objArr;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @k1b
        public final Object invoke(int i) {
            Object obj = this.a[i];
            return null;
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,433:1\n*E\n"})
    public static final class o extends ah8 implements wm6 {
        public static final o a = new o();

        public o() {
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2\n*L\n1#1,433:1\n*E\n"})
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), (T) this.b.get(i));
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n*L\n1#1,433:1\n*E\n"})
    public static final class q extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ wm6<Integer, T, Object> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(wm6<? super Integer, ? super T, ? extends Object> wm6Var, List<? extends T> list) {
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n*L\n1#1,433:1\n*E\n"})
    public static final class r extends ah8 implements en6<km8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<km8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ List<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(hn6<? super km8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, List<? extends T> list) {
            super(4);
            this.a = hn6Var;
            this.b = list;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(km8 km8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(km8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @rk2
        public final void invoke(@dza km8 km8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(km8Var) ? 4 : 2) | i2;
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
                qm2.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            this.a.invoke(km8Var, Integer.valueOf(i), (T) this.b.get(i), jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$5\n*L\n1#1,433:1\n*E\n"})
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$6\n*L\n1#1,433:1\n*E\n"})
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
        @dza
        public final Object invoke(int i) {
            return this.a.invoke(Integer.valueOf(i), this.b[i]);
        }
    }

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$7\n*L\n1#1,433:1\n*E\n"})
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

    @p9f({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$8\n*L\n1#1,433:1\n*E\n"})
    public static final class v extends ah8 implements en6<km8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ hn6<km8, Integer, T, jm2, Integer, u1h> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public v(hn6<? super km8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var, T[] tArr) {
            super(4);
            this.a = hn6Var;
            this.b = tArr;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(km8 km8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(km8Var, num.intValue(), jm2Var, num2.intValue());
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
        public final void invoke(@dza km8 km8Var, int i, @k1b jm2 jm2Var, int i2) {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (jm2Var.changed(km8Var) ? 4 : 2) | i2;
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
                qm2.traceEventStart(1600639390, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:260)");
            }
            this.a.invoke(km8Var, Integer.valueOf(i), this.b[i], jm2Var, Integer.valueOf(i3 & 126));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:121:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x019f  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:0x022a  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyColumn(@k1b androidx.compose.ui.e eVar, @k1b ro8 ro8Var, @k1b cub cubVar, boolean z, @k1b androidx.compose.foundation.layout.c.m mVar, @k1b om.b bVar, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super mo8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        cub cubVar2;
        int i5;
        boolean z3;
        int i6;
        androidx.compose.foundation.layout.c.m mVar2;
        int i7;
        om.b bVar2;
        int i8;
        cs5 cs5Var2;
        int i9;
        int i10;
        int i11;
        androidx.compose.ui.e eVar2;
        ro8 ro8VarRememberLazyListState;
        cub cubVarM420PaddingValues0680j_4;
        boolean z4;
        androidx.compose.foundation.layout.c.m bottom;
        om.b start;
        cs5 cs5VarFlingBehavior;
        boolean z5;
        androidx.compose.foundation.layout.c cVar;
        boolean z6;
        androidx.compose.foundation.layout.c.m mVar3;
        cs5 cs5Var3;
        boolean z7;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-740714857);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && jm2VarStartRestartGroup.changed(ro8Var)) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                cubVar2 = cubVar;
                i4 |= jm2VarStartRestartGroup.changed(cubVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if ((i3 & 16) == 0) {
                        mVar2 = mVar;
                        int i14 = jm2VarStartRestartGroup.changed(mVar2) ? 16384 : 8192;
                        i4 |= i14;
                    } else {
                        mVar2 = mVar;
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        bVar2 = bVar;
                        if (jm2VarStartRestartGroup.changed(bVar2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            cs5Var2 = cs5Var;
                            int i15 = jm2VarStartRestartGroup.changed(cs5Var2) ? 1048576 : 524288;
                            i4 |= i15;
                        } else {
                            cs5Var2 = cs5Var;
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i9 = i3 & 128;
                    if (i9 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 256) != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i11 = 67108864;
                            } else {
                                i11 = 33554432;
                            }
                            i4 |= i11;
                        }
                        if ((i4 & 38347923) == 38347922 || !jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                if (i12 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if ((i3 & 2) != 0) {
                                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -113;
                                } else {
                                    ro8VarRememberLazyListState = ro8Var;
                                }
                                if (i13 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                z4 = i5 == 0 ? z3 : false;
                                if ((i3 & 16) != 0) {
                                    cVar = androidx.compose.foundation.layout.c.a;
                                    if (z4) {
                                        bottom = cVar.getBottom();
                                    } else {
                                        bottom = cVar.getTop();
                                    }
                                    i4 &= -57345;
                                } else {
                                    bottom = mVar2;
                                }
                                if (i7 != 0) {
                                    start = om.a.getStart();
                                } else {
                                    start = bVar2;
                                }
                                if ((i3 & 64) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -3670017;
                                } else {
                                    cs5VarFlingBehavior = cs5Var2;
                                }
                                if (i9 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z2;
                                }
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                }
                                eVar2 = eVar;
                                ro8VarRememberLazyListState = ro8Var;
                                z5 = z2;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z4 = z3;
                                bottom = mVar2;
                                start = bVar2;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                            }
                            int i16 = i4 >> 3;
                            co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i16) | (i16 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            z6 = z4;
                            mVar3 = bottom;
                            cs5Var3 = cs5VarFlingBehavior;
                            z7 = z5;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar2 = eVar;
                            ro8VarRememberLazyListState = ro8Var;
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                            z6 = z3;
                            mVar3 = mVar2;
                            start = bVar2;
                            cs5Var3 = cs5Var2;
                            z7 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 100663296;
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i17 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i17) | (i17 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i18 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i18) | (i18 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                bVar2 = bVar;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i19 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i19) | (i19 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i110 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i110) | (i110 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i111 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i111) | (i111 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i112 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i112) | (i112 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            z3 = z;
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    bVar2 = bVar;
                    if (jm2VarStartRestartGroup.changed(bVar2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i113 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i113) | (i113 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i114 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i114) | (i114 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i115 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i115) | (i115 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i116 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i116) | (i116 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            bVar2 = bVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i117 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i117) | (i117 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i118 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i118) | (i118 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i119 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i119) | (i119 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1110 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1110) | (i1110 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 384;
        cubVar2 = cubVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    bVar2 = bVar;
                    if (jm2VarStartRestartGroup.changed(bVar2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i1111 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1111) | (i1111 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                i4 &= -57345;
                            } else {
                                bottom = mVar2;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            } else {
                                start = bVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                        }
                        int i1112 = i4 >> 3;
                        co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1112) | (i1112 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        mVar3 = bottom;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1113 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1113) | (i1113 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1114 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1114) | (i1114 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            bVar2 = bVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1115 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1115) | (i1115 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1116 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1116) | (i1116 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1117 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1117) | (i1117 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i1118 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1118) | (i1118 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        z3 = z;
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if ((i3 & 16) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i4 |= i14;
        } else {
            mVar2 = mVar;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                bVar2 = bVar;
                if (jm2VarStartRestartGroup.changed(bVar2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i1119 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1119) | (i1119 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            i4 &= -57345;
                        } else {
                            bottom = mVar2;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        } else {
                            start = bVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                    }
                    int i11110 = i4 >> 3;
                    co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11110) | (i11110 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    mVar3 = bottom;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11111 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11111) | (i11111 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11112 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11112) | (i11112 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        bVar2 = bVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                cs5Var2 = cs5Var;
                if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i4 |= i15;
        } else {
            cs5Var2 = cs5Var;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        if ((i3 & 256) != 0) {
            if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i4 |= i11;
            }
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11113 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11113) | (i11113 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        i4 &= -57345;
                    } else {
                        bottom = mVar2;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    } else {
                        start = bVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
                }
                int i11114 = i4 >> 3;
                co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11114) | (i11114 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                mVar3 = bottom;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 100663296;
        if ((i4 & 38347923) == 38347922) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -57345;
                } else {
                    bottom = mVar2;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                } else {
                    start = bVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -57345;
                } else {
                    bottom = mVar2;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                } else {
                    start = bVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
            }
            int i11115 = i4 >> 3;
            co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11115) | (i11115 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z4;
            mVar3 = bottom;
            cs5Var3 = cs5VarFlingBehavior;
            z7 = z5;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -57345;
                } else {
                    bottom = mVar2;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                } else {
                    start = bVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i12 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    i4 &= -57345;
                } else {
                    bottom = mVar2;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                } else {
                    start = bVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-740714857, i4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)");
            }
            int i11116 = i4 >> 3;
            co8.LazyList(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, true, cs5VarFlingBehavior, z5, 0, start, bottom, null, null, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11116) | (i11116 & 3670016) | ((i4 << 9) & 234881024) | ((i4 << 15) & 1879048192), (i4 >> 18) & androidx.mediarouter.media.j.b, 3200);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z4;
            mVar3 = bottom;
            cs5Var3 = cs5VarFlingBehavior;
            z7 = z5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar2, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, mVar3, start, cs5Var3, z7, gm6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:106:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:121:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0190  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x019f  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x021a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0227  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void LazyRow(@k1b androidx.compose.ui.e eVar, @k1b ro8 ro8Var, @k1b cub cubVar, boolean z, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b om.c cVar, @k1b cs5 cs5Var, boolean z2, @dza gm6<? super mo8, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        cub cubVar2;
        int i5;
        boolean z3;
        int i6;
        androidx.compose.foundation.layout.c.e eVar3;
        int i7;
        om.c cVar2;
        int i8;
        cs5 cs5Var2;
        int i9;
        int i10;
        int i11;
        androidx.compose.ui.e eVar4;
        ro8 ro8VarRememberLazyListState;
        cub cubVarM420PaddingValues0680j_4;
        boolean z4;
        androidx.compose.foundation.layout.c.e end;
        om.c top;
        cs5 cs5VarFlingBehavior;
        boolean z5;
        androidx.compose.foundation.layout.c cVar3;
        boolean z6;
        androidx.compose.foundation.layout.c.e eVar5;
        cs5 cs5Var3;
        boolean z7;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1724297413);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && jm2VarStartRestartGroup.changed(ro8Var)) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                cubVar2 = cubVar;
                i4 |= jm2VarStartRestartGroup.changed(cubVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if ((i3 & 16) == 0) {
                        eVar3 = eVar2;
                        int i14 = jm2VarStartRestartGroup.changed(eVar3) ? 16384 : 8192;
                        i4 |= i14;
                    } else {
                        eVar3 = eVar2;
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        cVar2 = cVar;
                        if (jm2VarStartRestartGroup.changed(cVar2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            cs5Var2 = cs5Var;
                            int i15 = jm2VarStartRestartGroup.changed(cs5Var2) ? 1048576 : 524288;
                            i4 |= i15;
                        } else {
                            cs5Var2 = cs5Var;
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i9 = i3 & 128;
                    if (i9 != 0) {
                        i4 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changed(z2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 256) != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i11 = 67108864;
                            } else {
                                i11 = 33554432;
                            }
                            i4 |= i11;
                        }
                        if ((i4 & 38347923) == 38347922 || !jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                if (i12 != 0) {
                                    eVar4 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar4 = eVar;
                                }
                                if ((i3 & 2) != 0) {
                                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                    i4 &= -113;
                                } else {
                                    ro8VarRememberLazyListState = ro8Var;
                                }
                                if (i13 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                } else {
                                    cubVarM420PaddingValues0680j_4 = cubVar2;
                                }
                                z4 = i5 == 0 ? z3 : false;
                                if ((i3 & 16) != 0) {
                                    cVar3 = androidx.compose.foundation.layout.c.a;
                                    if (z4) {
                                        end = cVar3.getEnd();
                                    } else {
                                        end = cVar3.getStart();
                                    }
                                    i4 &= -57345;
                                } else {
                                    end = eVar3;
                                }
                                if (i7 != 0) {
                                    top = om.a.getTop();
                                } else {
                                    top = cVar2;
                                }
                                if ((i3 & 64) != 0) {
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    i4 &= -3670017;
                                } else {
                                    cs5VarFlingBehavior = cs5Var2;
                                }
                                if (i9 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z2;
                                }
                            } else {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                }
                                eVar4 = eVar;
                                ro8VarRememberLazyListState = ro8Var;
                                z5 = z2;
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                                z4 = z3;
                                end = eVar3;
                                top = cVar2;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                            }
                            int i16 = i4 >> 3;
                            co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i16) | (i16 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            z6 = z4;
                            eVar5 = end;
                            cs5Var3 = cs5VarFlingBehavior;
                            z7 = z5;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar;
                            ro8VarRememberLazyListState = ro8Var;
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                            z6 = z3;
                            eVar5 = eVar3;
                            top = cVar2;
                            cs5Var3 = cs5Var2;
                            z7 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                        }
                    }
                    i4 |= 100663296;
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i17 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i17) | (i17 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i18 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i18) | (i18 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                cVar2 = cVar;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i19 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i19) | (i19 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i110 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i110) | (i110 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i111 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i111) | (i111 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i112 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i112) | (i112 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            z3 = z;
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    cVar2 = cVar;
                    if (jm2VarStartRestartGroup.changed(cVar2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i113 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i113) | (i113 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i114 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i114) | (i114 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i115 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i115) | (i115 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i116 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i116) | (i116 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            cVar2 = cVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i117 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i117) | (i117 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i118 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i118) | (i118 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i119 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i119) | (i119 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1110 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1110) | (i1110 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 384;
        cubVar2 = cubVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    cVar2 = cVar;
                    if (jm2VarStartRestartGroup.changed(cVar2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i3 & 256) != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i4 |= i11;
                    }
                    if ((i4 & 38347923) == 38347922) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i1111 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1111) | (i1111 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        } else {
                            if (i12 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if ((i3 & 2) != 0) {
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                i4 &= -113;
                            } else {
                                ro8VarRememberLazyListState = ro8Var;
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            } else {
                                cubVarM420PaddingValues0680j_4 = cubVar2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z4) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                i4 &= -57345;
                            } else {
                                end = eVar3;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            } else {
                                top = cVar2;
                            }
                            if ((i3 & 64) != 0) {
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                i4 &= -3670017;
                            } else {
                                cs5VarFlingBehavior = cs5Var2;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                        }
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                        }
                        int i1112 = i4 >> 3;
                        co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1112) | (i1112 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        z6 = z4;
                        eVar5 = end;
                        cs5Var3 = cs5VarFlingBehavior;
                        z7 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                    }
                }
                i4 |= 100663296;
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1113 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1113) | (i1113 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1114 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1114) | (i1114 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            cVar2 = cVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1115 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1115) | (i1115 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1116 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1116) | (i1116 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1117 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1117) | (i1117 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i1118 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1118) | (i1118 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        z3 = z;
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if ((i3 & 16) == 0) {
                eVar3 = eVar2;
                if (jm2VarStartRestartGroup.changed(eVar3)) {
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i4 |= i14;
        } else {
            eVar3 = eVar2;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                cVar2 = cVar;
                if (jm2VarStartRestartGroup.changed(cVar2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i3 & 256) != 0) {
                if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i4 |= i11;
                }
                if ((i4 & 38347923) == 38347922) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i1119 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i1119) | (i1119 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    } else {
                        if (i12 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if ((i3 & 2) != 0) {
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            i4 &= -113;
                        } else {
                            ro8VarRememberLazyListState = ro8Var;
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        } else {
                            cubVarM420PaddingValues0680j_4 = cubVar2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z4) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            i4 &= -57345;
                        } else {
                            end = eVar3;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        } else {
                            top = cVar2;
                        }
                        if ((i3 & 64) != 0) {
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            i4 &= -3670017;
                        } else {
                            cs5VarFlingBehavior = cs5Var2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                    }
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                    }
                    int i11110 = i4 >> 3;
                    co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11110) | (i11110 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    z6 = z4;
                    eVar5 = end;
                    cs5Var3 = cs5VarFlingBehavior;
                    z7 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
                }
            }
            i4 |= 100663296;
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11111 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11111) | (i11111 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11112 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11112) | (i11112 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        cVar2 = cVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                cs5Var2 = cs5Var;
                if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i4 |= i15;
        } else {
            cs5Var2 = cs5Var;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changed(z2)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        if ((i3 & 256) != 0) {
            if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i4 |= i11;
            }
            if ((i4 & 38347923) == 38347922) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11113 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11113) | (i11113 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                } else {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if ((i3 & 2) != 0) {
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        i4 &= -113;
                    } else {
                        ro8VarRememberLazyListState = ro8Var;
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    } else {
                        cubVarM420PaddingValues0680j_4 = cubVar2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z4) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        i4 &= -57345;
                    } else {
                        end = eVar3;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    } else {
                        top = cVar2;
                    }
                    if ((i3 & 64) != 0) {
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        i4 &= -3670017;
                    } else {
                        cs5VarFlingBehavior = cs5Var2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                }
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
                }
                int i11114 = i4 >> 3;
                co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11114) | (i11114 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                z6 = z4;
                eVar5 = end;
                cs5Var3 = cs5VarFlingBehavior;
                z7 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
            }
        }
        i4 |= 100663296;
        if ((i4 & 38347923) == 38347922) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    i4 &= -57345;
                } else {
                    end = eVar3;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                } else {
                    top = cVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    i4 &= -57345;
                } else {
                    end = eVar3;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                } else {
                    top = cVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
            }
            int i11115 = i4 >> 3;
            co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11115) | (i11115 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z4;
            eVar5 = end;
            cs5Var3 = cs5VarFlingBehavior;
            z7 = z5;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    i4 &= -57345;
                } else {
                    end = eVar3;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                } else {
                    top = cVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            } else {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if ((i3 & 2) != 0) {
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    i4 &= -113;
                } else {
                    ro8VarRememberLazyListState = ro8Var;
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                } else {
                    cubVarM420PaddingValues0680j_4 = cubVar2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z4) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    i4 &= -57345;
                } else {
                    end = eVar3;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                } else {
                    top = cVar2;
                }
                if ((i3 & 64) != 0) {
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    i4 &= -3670017;
                } else {
                    cs5VarFlingBehavior = cs5Var2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1724297413, i4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)");
            }
            int i11116 = i4 >> 3;
            co8.LazyList(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z4, false, cs5VarFlingBehavior, z5, 0, null, null, top, end, gm6Var, jm2VarStartRestartGroup, (i4 & 14) | CpioConstants.C_ISBLK | (i4 & 112) | (i4 & androidx.mediarouter.media.j.b) | (i4 & 7168) | (458752 & i11116) | (i11116 & 3670016), ((i4 >> 15) & 14) | ((i4 >> 9) & 112) | ((i4 >> 18) & androidx.mediarouter.media.j.b), androidx.mediarouter.media.j.b);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            z6 = z4;
            eVar5 = end;
            cs5Var3 = cs5VarFlingBehavior;
            z7 = z5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(eVar4, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z6, eVar5, top, cs5Var3, z7, gm6Var, i2, i3));
        }
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza mo8 mo8Var, @dza List<? extends T> list, @k1b gm6<? super T, ? extends Object> gm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @dza en6<? super km8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        mo8Var.items(list.size(), gm6Var != null ? new f(gm6Var, list) : null, new g(gm6Var2, list), wk2.composableLambdaInstance(-632812321, true, new h(en6Var, list)));
    }

    public static /* synthetic */ void items$default(mo8 mo8Var, List list, gm6 gm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            gm6Var2 = e.a;
        }
        mo8Var.items(list.size(), gm6Var != null ? new f(gm6Var, list) : null, new g(gm6Var2, list), wk2.composableLambdaInstance(-632812321, true, new h(en6Var, list)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza mo8 mo8Var, @dza List<? extends T> list, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @dza hn6<? super km8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        mo8Var.items(list.size(), wm6Var != null ? new p(wm6Var, list) : null, new q(wm6Var2, list), wk2.composableLambdaInstance(-1091073711, true, new r(hn6Var, list)));
    }

    public static /* synthetic */ void itemsIndexed$default(mo8 mo8Var, List list, wm6 wm6Var, wm6 wm6Var2, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var2 = o.a;
        }
        mo8Var.items(list.size(), wm6Var != null ? new p(wm6Var, list) : null, new q(wm6Var2, list), wk2.composableLambdaInstance(-1091073711, true, new r(hn6Var, list)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void items(@dza mo8 mo8Var, @dza T[] tArr, @k1b gm6<? super T, ? extends Object> gm6Var, @dza gm6<? super T, ? extends Object> gm6Var2, @dza en6<? super km8, ? super T, ? super jm2, ? super Integer, u1h> en6Var) {
        mo8Var.items(tArr.length, gm6Var != null ? new j(gm6Var, tArr) : null, new k(gm6Var2, tArr), wk2.composableLambdaInstance(-1043393750, true, new l(en6Var, tArr)));
    }

    @sk2(scheme = "[0[0]]")
    public static final <T> void itemsIndexed(@dza mo8 mo8Var, @dza T[] tArr, @k1b wm6<? super Integer, ? super T, ? extends Object> wm6Var, @dza wm6<? super Integer, ? super T, ? extends Object> wm6Var2, @dza hn6<? super km8, ? super Integer, ? super T, ? super jm2, ? super Integer, u1h> hn6Var) {
        mo8Var.items(tArr.length, wm6Var != null ? new t(wm6Var, tArr) : null, new u(wm6Var2, tArr), wk2.composableLambdaInstance(1600639390, true, new v(hn6Var, tArr)));
    }

    public static /* synthetic */ void items$default(mo8 mo8Var, Object[] objArr, gm6 gm6Var, gm6 gm6Var2, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        if ((i2 & 4) != 0) {
            gm6Var2 = i.a;
        }
        mo8Var.items(objArr.length, gm6Var != null ? new j(gm6Var, objArr) : null, new k(gm6Var2, objArr), wk2.composableLambdaInstance(-1043393750, true, new l(en6Var, objArr)));
    }

    public static /* synthetic */ void itemsIndexed$default(mo8 mo8Var, Object[] objArr, wm6 wm6Var, wm6 wm6Var2, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        if ((i2 & 4) != 0) {
            wm6Var2 = s.a;
        }
        mo8Var.items(objArr.length, wm6Var != null ? new t(wm6Var, objArr) : null, new u(wm6Var2, objArr), wk2.composableLambdaInstance(1600639390, true, new v(hn6Var, objArr)));
    }

    public static /* synthetic */ void items$default(mo8 mo8Var, List list, gm6 gm6Var, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        mo8Var.items(list.size(), gm6Var != null ? new f(gm6Var, list) : null, new g(e.a, list), wk2.composableLambdaInstance(-632812321, true, new h(en6Var, list)));
    }

    public static /* synthetic */ void itemsIndexed$default(mo8 mo8Var, List list, wm6 wm6Var, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        mo8Var.items(list.size(), wm6Var != null ? new p(wm6Var, list) : null, new m(list), wk2.composableLambdaInstance(-1091073711, true, new r(hn6Var, list)));
    }

    public static /* synthetic */ void itemsIndexed$default(mo8 mo8Var, Object[] objArr, wm6 wm6Var, hn6 hn6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = null;
        }
        mo8Var.items(objArr.length, wm6Var != null ? new t(wm6Var, objArr) : null, new n(objArr), wk2.composableLambdaInstance(1600639390, true, new v(hn6Var, objArr)));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0133 A[PHI: r4 r5 r7 r11 r12 r14 r23
      0x0133: PHI (r4v26 int) = (r4v19 int), (r4v28 int), (r4v29 int) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r5v6 ro8) = (r5v3 ro8), (r5v2 ro8), (r5v2 ro8) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r7v7 cub) = (r7v3 cub), (r7v2 cub), (r7v2 cub) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r11v7 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r12v22 androidx.compose.foundation.layout.c$m) = 
      (r12v7 androidx.compose.foundation.layout.c$m)
      (r12v6 androidx.compose.foundation.layout.c$m)
      (r12v6 androidx.compose.foundation.layout.c$m)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r14v8 om$b) = (r14v4 om$b), (r14v3 om$b), (r14v3 om$b) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r23v2 androidx.compose.ui.e) = (r23v1 androidx.compose.ui.e), (r23v0 androidx.compose.ui.e), (r23v0 androidx.compose.ui.e) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x015e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x016c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0176  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @qz3(level = uz3.HIDDEN, message = "Use the non deprecated overload")
    @rk2
    public static final /* synthetic */ void LazyColumn(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.m mVar, om.b bVar, cs5 cs5Var, gm6 gm6Var, jm2 jm2Var, int i2, int i3) {
        int i4;
        ro8 ro8VarRememberLazyListState;
        cub cubVarM420PaddingValues0680j_4;
        int i5;
        boolean z2;
        int i6;
        androidx.compose.foundation.layout.c.m mVar2;
        int i7;
        om.b start;
        int i8;
        cs5 cs5Var2;
        int i9;
        androidx.compose.ui.e eVar2;
        cs5 cs5VarFlingBehavior;
        boolean z3;
        om.b bVar2;
        androidx.compose.ui.e eVar3;
        androidx.compose.foundation.layout.c cVar;
        androidx.compose.foundation.layout.c.m bottom;
        int i10;
        cub cubVar2;
        cs5 cs5Var3;
        boolean z4;
        androidx.compose.ui.e eVar4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-563353797);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                ro8VarRememberLazyListState = ro8Var;
                int i12 = jm2VarStartRestartGroup.changed(ro8VarRememberLazyListState) ? 32 : 16;
                i4 |= i12;
            } else {
                ro8VarRememberLazyListState = ro8Var;
            }
            i4 |= i12;
        } else {
            ro8VarRememberLazyListState = ro8Var;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                cubVarM420PaddingValues0680j_4 = cubVar;
                i4 |= jm2VarStartRestartGroup.changed(cubVarM420PaddingValues0680j_4) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    z2 = z;
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if ((i3 & 16) == 0) {
                        mVar2 = mVar;
                        int i14 = jm2VarStartRestartGroup.changed(mVar2) ? 16384 : 8192;
                        i4 |= i14;
                    } else {
                        mVar2 = mVar;
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        start = bVar;
                        if (jm2VarStartRestartGroup.changed(start)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            cs5Var2 = cs5Var;
                            int i15 = jm2VarStartRestartGroup.changed(cs5Var2) ? 1048576 : 524288;
                            i4 |= i15;
                        } else {
                            cs5Var2 = cs5Var;
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    if ((i3 & 128) != 0) {
                        if ((i2 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                            i4 |= i9;
                        }
                        if ((i4 & 4793491) != 4793490 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar;
                            cubVar2 = cubVarM420PaddingValues0680j_4;
                            z4 = z2;
                            bVar2 = start;
                            cs5Var3 = cs5Var2;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) == 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                }
                            } else {
                                if (i11 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                eVar = eVar2;
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                }
                                if (i13 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                }
                                if (i5 != 0) {
                                    z2 = false;
                                }
                                if ((i3 & 16) != 0) {
                                    cVar = androidx.compose.foundation.layout.c.a;
                                    if (z2) {
                                        bottom = cVar.getBottom();
                                    } else {
                                        bottom = cVar.getTop();
                                    }
                                    mVar2 = bottom;
                                    i4 &= -57345;
                                }
                                if (i7 != 0) {
                                    start = om.a.getStart();
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    z3 = z2;
                                    bVar2 = start;
                                    eVar3 = eVar;
                                }
                                i10 = i4;
                                androidx.compose.foundation.layout.c.m mVar3 = mVar2;
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                                }
                                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar3, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                mVar2 = mVar3;
                                cubVar2 = cubVarM420PaddingValues0680j_4;
                                cs5Var3 = cs5VarFlingBehavior;
                                z4 = z3;
                                eVar4 = eVar3;
                            }
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                            i10 = i4;
                            androidx.compose.foundation.layout.c.m mVar4 = mVar2;
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                            }
                            LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar4, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            mVar2 = mVar4;
                            cubVar2 = cubVarM420PaddingValues0680j_4;
                            cs5Var3 = cs5VarFlingBehavior;
                            z4 = z3;
                            eVar4 = eVar3;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                        }
                    }
                    i4 |= RecordingService.f;
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar5 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar5, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar5;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar6 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar6, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar6;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                start = bVar;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar7 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar7, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar7;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar8 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar8, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar8;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar9 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar9, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar9;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar10 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar10, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar10;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            z2 = z;
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    start = bVar;
                    if (jm2VarStartRestartGroup.changed(start)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar11 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar11, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar11;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar12 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar12, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar12;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar13 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar13, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar13;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar14 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar14, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar14;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            start = bVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar15 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar15, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar15;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar16 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar16, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar16;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar17 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar17, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar17;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar18 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar18, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar18;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= 384;
        cubVarM420PaddingValues0680j_4 = cubVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                z2 = z;
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                    }
                    i4 |= i14;
                } else {
                    mVar2 = mVar;
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    start = bVar;
                    if (jm2VarStartRestartGroup.changed(start)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar19 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar19, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar19;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            eVar = eVar2;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    bottom = cVar.getTop();
                                } else {
                                    bottom = cVar.getBottom();
                                }
                                mVar2 = bottom;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                start = om.a.getStart();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                bVar2 = start;
                                eVar3 = eVar;
                            } else {
                                eVar3 = eVar;
                                z3 = z2;
                                bVar2 = start;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.m mVar110 = mVar2;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                        }
                        LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar110, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        mVar2 = mVar110;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar4 = eVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar111 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar111, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar111;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar112 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar112, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar112;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            start = bVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar113 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar113, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar113;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar114 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar114, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar114;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar115 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar115, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar115;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar116 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar116, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar116;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        z2 = z;
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if ((i3 & 16) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                }
                i4 |= i14;
            } else {
                mVar2 = mVar;
            }
            i4 |= i14;
        } else {
            mVar2 = mVar;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                start = bVar;
                if (jm2VarStartRestartGroup.changed(start)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar117 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar117, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar117;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        eVar = eVar2;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                bottom = cVar.getTop();
                            } else {
                                bottom = cVar.getBottom();
                            }
                            mVar2 = bottom;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            start = om.a.getStart();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            bVar2 = start;
                            eVar3 = eVar;
                        } else {
                            eVar3 = eVar;
                            z3 = z2;
                            bVar2 = start;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.m mVar118 = mVar2;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                    }
                    LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar118, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    mVar2 = mVar118;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar4 = eVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar119 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar119, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar119;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar1110 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar1110, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar1110;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        start = bVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                cs5Var2 = cs5Var;
                if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i4 |= i15;
        } else {
            cs5Var2 = cs5Var;
        }
        if ((i3 & 128) != 0) {
            if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar1111 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar1111, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar1111;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            bottom = cVar.getTop();
                        } else {
                            bottom = cVar.getBottom();
                        }
                        mVar2 = bottom;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        start = om.a.getStart();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        bVar2 = start;
                        eVar3 = eVar;
                    } else {
                        eVar3 = eVar;
                        z3 = z2;
                        bVar2 = start;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.m mVar1112 = mVar2;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
                }
                LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar1112, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                mVar2 = mVar1112;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= RecordingService.f;
        if ((i4 & 4793491) != 4793490) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                eVar = eVar2;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    mVar2 = bottom;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    bVar2 = start;
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                    z3 = z2;
                    bVar2 = start;
                    cs5VarFlingBehavior = cs5Var2;
                }
            } else {
                if (i11 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                eVar = eVar2;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    mVar2 = bottom;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    bVar2 = start;
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                    z3 = z2;
                    bVar2 = start;
                    cs5VarFlingBehavior = cs5Var2;
                }
            }
            i10 = i4;
            androidx.compose.foundation.layout.c.m mVar1113 = mVar2;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
            }
            LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar1113, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            mVar2 = mVar1113;
            cubVar2 = cubVarM420PaddingValues0680j_4;
            cs5Var3 = cs5VarFlingBehavior;
            z4 = z3;
            eVar4 = eVar3;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                eVar = eVar2;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    mVar2 = bottom;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    bVar2 = start;
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                    z3 = z2;
                    bVar2 = start;
                    cs5VarFlingBehavior = cs5Var2;
                }
            } else {
                if (i11 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                eVar = eVar2;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        bottom = cVar.getTop();
                    } else {
                        bottom = cVar.getBottom();
                    }
                    mVar2 = bottom;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    start = om.a.getStart();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    bVar2 = start;
                    eVar3 = eVar;
                } else {
                    eVar3 = eVar;
                    z3 = z2;
                    bVar2 = start;
                    cs5VarFlingBehavior = cs5Var2;
                }
            }
            i10 = i4;
            androidx.compose.foundation.layout.c.m mVar1114 = mVar2;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-563353797, i10, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)");
            }
            LazyColumn(eVar3, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, mVar1114, bVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            mVar2 = mVar1114;
            cubVar2 = cubVarM420PaddingValues0680j_4;
            cs5Var3 = cs5VarFlingBehavior;
            z4 = z3;
            eVar4 = eVar3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(eVar4, ro8VarRememberLazyListState, cubVar2, z4, mVar2, bVar2, cs5Var3, gm6Var, i2, i3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0133 A[PHI: r4 r5 r7 r11 r12 r14 r23
      0x0133: PHI (r4v26 int) = (r4v19 int), (r4v28 int), (r4v29 int) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r5v6 ro8) = (r5v3 ro8), (r5v2 ro8), (r5v2 ro8) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r7v7 cub) = (r7v3 cub), (r7v2 cub), (r7v2 cub) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r11v7 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r12v22 androidx.compose.foundation.layout.c$e) = 
      (r12v7 androidx.compose.foundation.layout.c$e)
      (r12v6 androidx.compose.foundation.layout.c$e)
      (r12v6 androidx.compose.foundation.layout.c$e)
     binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r14v8 om$c) = (r14v4 om$c), (r14v3 om$c), (r14v3 om$c) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r23v2 androidx.compose.ui.e) = (r23v1 androidx.compose.ui.e), (r23v0 androidx.compose.ui.e), (r23v0 androidx.compose.ui.e) binds: [B:132:0x017f, B:108:0x012f, B:109:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x015e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x016c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0176  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @qz3(level = uz3.HIDDEN, message = "Use the non deprecated overload")
    @rk2
    public static final /* synthetic */ void LazyRow(androidx.compose.ui.e eVar, ro8 ro8Var, cub cubVar, boolean z, androidx.compose.foundation.layout.c.e eVar2, om.c cVar, cs5 cs5Var, gm6 gm6Var, jm2 jm2Var, int i2, int i3) {
        int i4;
        ro8 ro8VarRememberLazyListState;
        cub cubVarM420PaddingValues0680j_4;
        int i5;
        boolean z2;
        int i6;
        androidx.compose.foundation.layout.c.e eVar3;
        int i7;
        om.c top;
        int i8;
        cs5 cs5Var2;
        int i9;
        androidx.compose.ui.e eVar4;
        cs5 cs5VarFlingBehavior;
        boolean z3;
        om.c cVar2;
        androidx.compose.ui.e eVar5;
        androidx.compose.foundation.layout.c cVar3;
        androidx.compose.foundation.layout.c.e end;
        int i10;
        cub cubVar2;
        cs5 cs5Var3;
        boolean z4;
        androidx.compose.ui.e eVar6;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(407929823);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                ro8VarRememberLazyListState = ro8Var;
                int i12 = jm2VarStartRestartGroup.changed(ro8VarRememberLazyListState) ? 32 : 16;
                i4 |= i12;
            } else {
                ro8VarRememberLazyListState = ro8Var;
            }
            i4 |= i12;
        } else {
            ro8VarRememberLazyListState = ro8Var;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                cubVarM420PaddingValues0680j_4 = cubVar;
                i4 |= jm2VarStartRestartGroup.changed(cubVarM420PaddingValues0680j_4) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & gu1.l) == 0) {
                    z2 = z;
                    if (jm2VarStartRestartGroup.changed(z2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if ((i3 & 16) == 0) {
                        eVar3 = eVar2;
                        int i14 = jm2VarStartRestartGroup.changed(eVar3) ? 16384 : 8192;
                        i4 |= i14;
                    } else {
                        eVar3 = eVar2;
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        top = cVar;
                        if (jm2VarStartRestartGroup.changed(top)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((1572864 & i2) == 0) {
                        if ((i3 & 64) == 0) {
                            cs5Var2 = cs5Var;
                            int i15 = jm2VarStartRestartGroup.changed(cs5Var2) ? 1048576 : 524288;
                            i4 |= i15;
                        } else {
                            cs5Var2 = cs5Var;
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    if ((i3 & 128) != 0) {
                        if ((i2 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                            i4 |= i9;
                        }
                        if ((i4 & 4793491) != 4793490 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar6 = eVar;
                            cubVar2 = cubVarM420PaddingValues0680j_4;
                            z4 = z2;
                            cVar2 = top;
                            cs5Var3 = cs5Var2;
                        } else {
                            jm2VarStartRestartGroup.startDefaults();
                            if ((i2 & 1) == 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                }
                            } else {
                                if (i11 != 0) {
                                    eVar4 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar4 = eVar;
                                }
                                eVar = eVar4;
                                if ((i3 & 2) != 0) {
                                    i4 &= -113;
                                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                                }
                                if (i13 != 0) {
                                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                                }
                                if (i5 != 0) {
                                    z2 = false;
                                }
                                if ((i3 & 16) != 0) {
                                    cVar3 = androidx.compose.foundation.layout.c.a;
                                    if (z2) {
                                        end = cVar3.getEnd();
                                    } else {
                                        end = cVar3.getStart();
                                    }
                                    eVar3 = end;
                                    i4 &= -57345;
                                }
                                if (i7 != 0) {
                                    top = om.a.getTop();
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                    z3 = z2;
                                    cVar2 = top;
                                    eVar5 = eVar;
                                }
                                i10 = i4;
                                androidx.compose.foundation.layout.c.e eVar7 = eVar3;
                                jm2VarStartRestartGroup.endDefaults();
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                                }
                                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar7, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                eVar3 = eVar7;
                                cubVar2 = cubVarM420PaddingValues0680j_4;
                                cs5Var3 = cs5VarFlingBehavior;
                                z4 = z3;
                                eVar6 = eVar5;
                            }
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                            i10 = i4;
                            androidx.compose.foundation.layout.c.e eVar8 = eVar3;
                            jm2VarStartRestartGroup.endDefaults();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                            }
                            LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar8, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar3 = eVar8;
                            cubVar2 = cubVarM420PaddingValues0680j_4;
                            cs5Var3 = cs5VarFlingBehavior;
                            z4 = z3;
                            eVar6 = eVar5;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                        }
                    }
                    i4 |= RecordingService.f;
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar9 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar9, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar9;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar10 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar10, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar10;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                top = cVar;
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar11 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar11, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar11;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar12 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar12, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar12;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar13 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar13, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar13;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar14 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar14, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar14;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            z2 = z;
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    top = cVar;
                    if (jm2VarStartRestartGroup.changed(top)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar15 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar15, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar15;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar16 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar16, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar16;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar17 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar17, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar17;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar18 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar18, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar18;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            top = cVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar19 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar19, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar19;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar110 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar110, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar110;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar111 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar111, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar111;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar112 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar112, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar112;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= 384;
        cubVarM420PaddingValues0680j_4 = cubVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & gu1.l) == 0) {
                z2 = z;
                if (jm2VarStartRestartGroup.changed(z2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if ((i3 & 16) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                    }
                    i4 |= i14;
                } else {
                    eVar3 = eVar2;
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    top = cVar;
                    if (jm2VarStartRestartGroup.changed(top)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        cs5Var2 = cs5Var;
                        if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                        }
                        i4 |= i15;
                    } else {
                        cs5Var2 = cs5Var;
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                if ((i3 & 128) != 0) {
                    if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 4793491) != 4793490) {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar113 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar113, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar113;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    } else {
                        jm2VarStartRestartGroup.startDefaults();
                        if ((i2 & 1) == 0) {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        } else {
                            if (i11 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            eVar = eVar4;
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                            }
                            if (i13 != 0) {
                                cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 16) != 0) {
                                cVar3 = androidx.compose.foundation.layout.c.a;
                                if (z2) {
                                    end = cVar3.getStart();
                                } else {
                                    end = cVar3.getEnd();
                                }
                                eVar3 = end;
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                top = om.a.getTop();
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                                z3 = z2;
                                cVar2 = top;
                                eVar5 = eVar;
                            } else {
                                eVar5 = eVar;
                                z3 = z2;
                                cVar2 = top;
                                cs5VarFlingBehavior = cs5Var2;
                            }
                        }
                        i10 = i4;
                        androidx.compose.foundation.layout.c.e eVar114 = eVar3;
                        jm2VarStartRestartGroup.endDefaults();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                        }
                        LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar114, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar3 = eVar114;
                        cubVar2 = cubVarM420PaddingValues0680j_4;
                        cs5Var3 = cs5VarFlingBehavior;
                        z4 = z3;
                        eVar6 = eVar5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                    }
                }
                i4 |= RecordingService.f;
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar115 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar115, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar115;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar116 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar116, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar116;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            top = cVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar117 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar117, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar117;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar118 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar118, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar118;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar119 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar119, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar119;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar1110 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1110, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar1110;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        z2 = z;
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            if ((i3 & 16) == 0) {
                eVar3 = eVar2;
                if (jm2VarStartRestartGroup.changed(eVar3)) {
                }
                i4 |= i14;
            } else {
                eVar3 = eVar2;
            }
            i4 |= i14;
        } else {
            eVar3 = eVar2;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                top = cVar;
                if (jm2VarStartRestartGroup.changed(top)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    cs5Var2 = cs5Var;
                    if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                    }
                    i4 |= i15;
                } else {
                    cs5Var2 = cs5Var;
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            if ((i3 & 128) != 0) {
                if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i4 & 4793491) != 4793490) {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar1111 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1111, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar1111;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                } else {
                    jm2VarStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        eVar = eVar4;
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                        }
                        if (i13 != 0) {
                            cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                        }
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 16) != 0) {
                            cVar3 = androidx.compose.foundation.layout.c.a;
                            if (z2) {
                                end = cVar3.getStart();
                            } else {
                                end = cVar3.getEnd();
                            }
                            eVar3 = end;
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            top = om.a.getTop();
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                            z3 = z2;
                            cVar2 = top;
                            eVar5 = eVar;
                        } else {
                            eVar5 = eVar;
                            z3 = z2;
                            cVar2 = top;
                            cs5VarFlingBehavior = cs5Var2;
                        }
                    }
                    i10 = i4;
                    androidx.compose.foundation.layout.c.e eVar1112 = eVar3;
                    jm2VarStartRestartGroup.endDefaults();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                    }
                    LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1112, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar3 = eVar1112;
                    cubVar2 = cubVarM420PaddingValues0680j_4;
                    cs5Var3 = cs5VarFlingBehavior;
                    z4 = z3;
                    eVar6 = eVar5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
                }
            }
            i4 |= RecordingService.f;
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar1113 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1113, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar1113;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar1114 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1114, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar1114;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        top = cVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                cs5Var2 = cs5Var;
                if (jm2VarStartRestartGroup.changed(cs5Var2)) {
                }
                i4 |= i15;
            } else {
                cs5Var2 = cs5Var;
            }
            i4 |= i15;
        } else {
            cs5Var2 = cs5Var;
        }
        if ((i3 & 128) != 0) {
            if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i4 & 4793491) != 4793490) {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar1115 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1115, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar1115;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            } else {
                jm2VarStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    eVar = eVar4;
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                    }
                    if (i13 != 0) {
                        cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 16) != 0) {
                        cVar3 = androidx.compose.foundation.layout.c.a;
                        if (z2) {
                            end = cVar3.getStart();
                        } else {
                            end = cVar3.getEnd();
                        }
                        eVar3 = end;
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        top = om.a.getTop();
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                        z3 = z2;
                        cVar2 = top;
                        eVar5 = eVar;
                    } else {
                        eVar5 = eVar;
                        z3 = z2;
                        cVar2 = top;
                        cs5VarFlingBehavior = cs5Var2;
                    }
                }
                i10 = i4;
                androidx.compose.foundation.layout.c.e eVar1116 = eVar3;
                jm2VarStartRestartGroup.endDefaults();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
                }
                LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1116, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar3 = eVar1116;
                cubVar2 = cubVarM420PaddingValues0680j_4;
                cs5Var3 = cs5VarFlingBehavior;
                z4 = z3;
                eVar6 = eVar5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
            }
        }
        i4 |= RecordingService.f;
        if ((i4 & 4793491) != 4793490) {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                eVar = eVar4;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    eVar3 = end;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    cVar2 = top;
                    eVar5 = eVar;
                } else {
                    eVar5 = eVar;
                    z3 = z2;
                    cVar2 = top;
                    cs5VarFlingBehavior = cs5Var2;
                }
            } else {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                eVar = eVar4;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    eVar3 = end;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    cVar2 = top;
                    eVar5 = eVar;
                } else {
                    eVar5 = eVar;
                    z3 = z2;
                    cVar2 = top;
                    cs5VarFlingBehavior = cs5Var2;
                }
            }
            i10 = i4;
            androidx.compose.foundation.layout.c.e eVar1117 = eVar3;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
            }
            LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1117, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar3 = eVar1117;
            cubVar2 = cubVarM420PaddingValues0680j_4;
            cs5Var3 = cs5VarFlingBehavior;
            z4 = z3;
            eVar6 = eVar5;
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                eVar = eVar4;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    eVar3 = end;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    cVar2 = top;
                    eVar5 = eVar;
                } else {
                    eVar5 = eVar;
                    z3 = z2;
                    cVar2 = top;
                    cs5VarFlingBehavior = cs5Var2;
                }
            } else {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                eVar = eVar4;
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    ro8VarRememberLazyListState = so8.rememberLazyListState(0, 0, jm2VarStartRestartGroup, 0, 3);
                }
                if (i13 != 0) {
                    cubVarM420PaddingValues0680j_4 = y.m420PaddingValues0680j_4(yf4.m5426constructorimpl(0));
                }
                if (i5 != 0) {
                    z2 = false;
                }
                if ((i3 & 16) != 0) {
                    cVar3 = androidx.compose.foundation.layout.c.a;
                    if (z2) {
                        end = cVar3.getStart();
                    } else {
                        end = cVar3.getEnd();
                    }
                    eVar3 = end;
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    top = om.a.getTop();
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    cs5VarFlingBehavior = f9e.a.flingBehavior(jm2VarStartRestartGroup, 6);
                    z3 = z2;
                    cVar2 = top;
                    eVar5 = eVar;
                } else {
                    eVar5 = eVar;
                    z3 = z2;
                    cVar2 = top;
                    cs5VarFlingBehavior = cs5Var2;
                }
            }
            i10 = i4;
            androidx.compose.foundation.layout.c.e eVar1118 = eVar3;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(407929823, i10, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)");
            }
            LazyRow(eVar5, ro8VarRememberLazyListState, cubVarM420PaddingValues0680j_4, z3, eVar1118, cVar2, cs5VarFlingBehavior, true, gm6Var, jm2VarStartRestartGroup, (i10 & 14) | RecordingService.f | (i10 & 112) | (i10 & androidx.mediarouter.media.j.b) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | ((i10 << 3) & 234881024), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar3 = eVar1118;
            cubVar2 = cubVarM420PaddingValues0680j_4;
            cs5Var3 = cs5VarFlingBehavior;
            z4 = z3;
            eVar6 = eVar5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(eVar6, ro8VarRememberLazyListState, cubVar2, z4, eVar3, cVar2, cs5Var3, gm6Var, i2, i3));
        }
    }

    public static /* synthetic */ void items$default(mo8 mo8Var, Object[] objArr, gm6 gm6Var, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            gm6Var = null;
        }
        mo8Var.items(objArr.length, gm6Var != null ? new j(gm6Var, objArr) : null, new k(i.a, objArr), wk2.composableLambdaInstance(-1043393750, true, new l(en6Var, objArr)));
    }
}
