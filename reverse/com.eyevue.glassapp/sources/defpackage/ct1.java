package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n24#1,5:510\n94#2,8:515\n94#2,8:523\n94#2,8:531\n94#2,8:539\n160#2:547\n94#2,3:548\n161#2:551\n101#2:552\n162#2:553\n97#2,3:554\n94#2,8:557\n160#2:565\n94#2,3:566\n161#2,2:569\n101#2:571\n97#2,3:572\n94#2,8:575\n94#2,8:583\n94#2,8:591\n160#2:599\n94#2,3:600\n161#2,2:603\n101#2:605\n97#2,3:606\n160#2:609\n94#2,3:610\n161#2,2:613\n101#2:615\n97#2,3:616\n160#2:619\n94#2,3:620\n161#2,2:623\n101#2:625\n97#2,3:626\n160#2:629\n94#2,3:630\n161#2,2:633\n101#2:635\n97#2,3:636\n160#2:639\n94#2,3:640\n161#2,2:643\n101#2:645\n97#2,3:646\n94#2,8:649\n160#2:657\n94#2,3:658\n161#2,2:661\n101#2:663\n97#2,3:664\n94#2,8:667\n94#2,8:675\n94#2,8:683\n1#3:691\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n*L\n40#1:510,5\n64#1:515,8\n79#1:523,8\n93#1:531,8\n103#1:539,8\n114#1:547\n114#1:548,3\n114#1:551\n114#1:552\n114#1:553\n114#1:554,3\n125#1:557,8\n140#1:565\n140#1:566,3\n140#1:569,2\n140#1:571\n140#1:572,3\n151#1:575,8\n164#1:583,8\n177#1:591,8\n262#1:599\n262#1:600,3\n262#1:603,2\n262#1:605\n262#1:606,3\n271#1:609\n271#1:610,3\n271#1:613,2\n271#1:615\n271#1:616,3\n307#1:619\n307#1:620,3\n307#1:623,2\n307#1:625\n307#1:626,3\n315#1:629\n315#1:630,3\n315#1:633,2\n315#1:635\n315#1:636,3\n328#1:639\n328#1:640,3\n328#1:643,2\n328#1:645\n328#1:646,3\n433#1:649,8\n441#1:657\n441#1:658,3\n441#1:661,2\n441#1:663\n441#1:664,3\n448#1:667,8\n462#1:675,8\n476#1:683,8\n*E\n"})
public final /* synthetic */ class ct1 {

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {h7h.e}, m = "any", n = {"$this$consume$iv"}, s = {"L$0"})
    public static final class a<E> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return ct1.any(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {477}, m = "none", n = {"$this$consume$iv"}, s = {"L$0"})
    public static final class a0<E> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a0(uy2<? super a0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return ct1.none(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {41}, m = "consumeEach", n = {"action", "channel$iv"}, s = {"L$0", "L$1"})
    public static final class b<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.consumeEach(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$requireNoNulls$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b0 extends yrf implements wm6<Object, uy2<Object>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ bad<Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(bad<Object> badVar, uy2<? super b0> uy2Var) {
            super(2, uy2Var);
            this.c = badVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b0 b0Var = new b0(this.c, uy2Var);
            b0Var.b = obj;
            return b0Var;
        }

        @Override // defpackage.wm6
        public final Object invoke(Object obj, uy2<Object> uy2Var) {
            return ((b0) create(obj, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            Object obj2 = this.b;
            if (obj2 != null) {
                return obj2;
            }
            throw new IllegalArgumentException("null element found in " + this.c + jo7.c);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "count", n = {"count", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class c<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.count(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {uq9.y1, cea.F}, m = "single", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class c0<E> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public c0(uy2<? super c0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return ct1.single(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinct$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<Object, uy2<Object>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            d dVar = new d(uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(Object obj, uy2<Object> uy2Var) {
            return ((d) create(obj, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return this.b;
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {179, l17.r}, m = "singleOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class d0<E> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public d0(uy2<? super d0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return ct1.singleOrNull(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {417, 418, 420}, m = "invokeSuspend", n = {"$this$produce", "keys", "$this$produce", "keys", "e", "$this$produce", "keys", "k"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
    public static final class e<E> extends yrf implements wm6<yvc<? super E>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ bad<E> f;
        public final /* synthetic */ wm6<E, uy2<? super K>, Object> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(bad<? extends E> badVar, wm6<? super E, ? super uy2<? super K>, ? extends Object> wm6Var, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.f = badVar;
            this.m = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            e eVar = new e(this.f, this.m, uy2Var);
            eVar.e = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super E> yvcVar, uy2<? super u1h> uy2Var) {
            return ((e) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.HashSet] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r6v7, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, pfe] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a1 -> B:29:0x00ba). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b4 -> B:28:0x00b6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ct1$e<E> for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r10.d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L51
                if (r1 == r4) goto L41
                if (r1 == r3) goto L2c
                if (r1 != r2) goto L24
                java.lang.Object r1 = r10.c
                java.lang.Object r5 = r10.b
                ls1 r5 = (defpackage.ls1) r5
                java.lang.Object r6 = r10.a
                java.util.HashSet r6 = (java.util.HashSet) r6
                java.lang.Object r7 = r10.e
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r11)
                goto Lb6
            L24:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L2c:
                java.lang.Object r1 = r10.c
                java.lang.Object r5 = r10.b
                ls1 r5 = (defpackage.ls1) r5
                java.lang.Object r6 = r10.a
                java.util.HashSet r6 = (java.util.HashSet) r6
                java.lang.Object r7 = r10.e
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r11)
                r9 = r5
                r5 = r1
                r1 = r9
                goto L9d
            L41:
                java.lang.Object r1 = r10.b
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r10.a
                java.util.HashSet r5 = (java.util.HashSet) r5
                java.lang.Object r6 = r10.e
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r11)
                goto L79
            L51:
                defpackage.opd.throwOnFailure(r11)
                java.lang.Object r11 = r10.e
                yvc r11 = (defpackage.yvc) r11
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                bad<E> r5 = r10.f
                ls1 r5 = r5.iterator()
                r6 = r11
                r9 = r5
                r5 = r1
                r1 = r9
            L67:
                r10.e = r6
                r10.a = r5
                r10.b = r1
                r11 = 0
                r10.c = r11
                r10.d = r4
                java.lang.Object r11 = r1.hasNext(r10)
                if (r11 != r0) goto L79
                return r0
            L79:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto Lbd
                java.lang.Object r11 = r1.next()
                wm6<E, uy2<? super K>, java.lang.Object> r7 = r10.m
                r10.e = r6
                r10.a = r5
                r10.b = r1
                r10.c = r11
                r10.d = r3
                java.lang.Object r7 = r7.invoke(r11, r10)
                if (r7 != r0) goto L98
                return r0
            L98:
                r9 = r5
                r5 = r11
                r11 = r7
                r7 = r6
                r6 = r9
            L9d:
                boolean r8 = r6.contains(r11)
                if (r8 != 0) goto Lba
                r10.e = r7
                r10.a = r6
                r10.b = r1
                r10.c = r11
                r10.d = r2
                java.lang.Object r5 = r7.send(r5, r10)
                if (r5 != r0) goto Lb4
                return r0
            Lb4:
                r5 = r1
                r1 = r11
            Lb6:
                r6.add(r1)
                r1 = r5
            Lba:
                r5 = r6
                r6 = r7
                goto L67
            Lbd:
                u1h r11 = defpackage.u1h.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$take$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {284, 285}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "remaining"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class e0 extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ int e;
        public final /* synthetic */ bad<Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(int i, bad<Object> badVar, uy2<? super e0> uy2Var) {
            super(2, uy2Var);
            this.e = i;
            this.f = badVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            e0 e0Var = new e0(this.e, this.f, uy2Var);
            e0Var.d = obj;
            return e0Var;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((e0) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x005d  */
        /* JADX WARN: Code duplicated, block: B:26:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x007a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x007f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0078 -> B:7:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r7.c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L33
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                int r1 = r7.b
                java.lang.Object r4 = r7.a
                ls1 r4 = (defpackage.ls1) r4
                java.lang.Object r5 = r7.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r8)
            L1b:
                r8 = r5
                goto L7b
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L25:
                int r1 = r7.b
                java.lang.Object r4 = r7.a
                ls1 r4 = (defpackage.ls1) r4
                java.lang.Object r5 = r7.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r8)
                goto L60
            L33:
                defpackage.opd.throwOnFailure(r8)
                java.lang.Object r8 = r7.d
                yvc r8 = (defpackage.yvc) r8
                int r1 = r7.e
                if (r1 != 0) goto L41
                u1h r8 = defpackage.u1h.a
                return r8
            L41:
                if (r1 < 0) goto L45
                r4 = r3
                goto L46
            L45:
                r4 = 0
            L46:
                if (r4 == 0) goto L85
                bad<java.lang.Object> r4 = r7.f
                ls1 r4 = r4.iterator()
            L4e:
                r7.d = r8
                r7.a = r4
                r7.b = r1
                r7.c = r3
                java.lang.Object r5 = r4.hasNext(r7)
                if (r5 != r0) goto L5d
                return r0
            L5d:
                r6 = r5
                r5 = r8
                r8 = r6
            L60:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L82
                java.lang.Object r8 = r4.next()
                r7.d = r5
                r7.a = r4
                r7.b = r1
                r7.c = r2
                java.lang.Object r8 = r5.send(r8, r7)
                if (r8 != r0) goto L1b
                return r0
            L7b:
                int r1 = r1 + (-1)
                if (r1 != 0) goto L4e
                u1h r8 = defpackage.u1h.a
                return r8
            L82:
                u1h r8 = defpackage.u1h.a
                return r8
            L85:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "Requested element count "
                r8.append(r0)
                r8.append(r1)
                java.lang.String r0 = " is less than zero."
                r8.append(r0)
                java.lang.String r8 = r8.toString()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r8 = r8.toString()
                r0.<init>(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.e0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$drop$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", i = {0, 0, 1, 2}, l = {rb2.r, u8c.b, 200}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "$this$produce"}, s = {"L$0", "I$0", "L$0", "L$0"})
    public static final class f extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ int e;
        public final /* synthetic */ bad<Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, bad<Object> badVar, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.e = i;
            this.f = badVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            f fVar = new f(this.e, this.f, uy2Var);
            fVar.d = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((f) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        /* JADX WARN: Code duplicated, block: B:31:0x008a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x008b  */
        /* JADX WARN: Code duplicated, block: B:35:0x0096  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:23:0x0068). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a4 -> B:8:0x001c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {299, 300, 301}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    public static final class f0 extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ bad<Object> e;
        public final /* synthetic */ wm6<Object, uy2<? super Boolean>, Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f0(bad<Object> badVar, wm6<Object, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super f0> uy2Var) {
            super(2, uy2Var);
            this.e = badVar;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            f0 f0Var = new f0(this.e, this.f, uy2Var);
            f0Var.d = obj;
            return f0Var;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((f0) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0059 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0077  */
        /* JADX WARN: Code duplicated, block: B:24:0x0084  */
        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:28:0x0096 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0097 -> B:13:0x004d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r8.c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3f
                if (r1 == r4) goto L33
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r8.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r9)
                goto L4d
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.b
                java.lang.Object r5 = r8.a
                ls1 r5 = (defpackage.ls1) r5
                java.lang.Object r6 = r8.d
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r9)
                goto L7c
            L33:
                java.lang.Object r1 = r8.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r8.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r9)
                goto L5a
            L3f:
                defpackage.opd.throwOnFailure(r9)
                java.lang.Object r9 = r8.d
                yvc r9 = (defpackage.yvc) r9
                bad<java.lang.Object> r1 = r8.e
                ls1 r1 = r1.iterator()
                r5 = r9
            L4d:
                r8.d = r5
                r8.a = r1
                r8.c = r4
                java.lang.Object r9 = r1.hasNext(r8)
                if (r9 != r0) goto L5a
                return r0
            L5a:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L9a
                java.lang.Object r9 = r1.next()
                wm6<java.lang.Object, uy2<? super java.lang.Boolean>, java.lang.Object> r6 = r8.f
                r8.d = r5
                r8.a = r1
                r8.b = r9
                r8.c = r3
                java.lang.Object r6 = r6.invoke(r9, r8)
                if (r6 != r0) goto L77
                return r0
            L77:
                r7 = r1
                r1 = r9
                r9 = r6
                r6 = r5
                r5 = r7
            L7c:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L87
                u1h r9 = defpackage.u1h.a
                return r9
            L87:
                r8.d = r6
                r8.a = r5
                r9 = 0
                r8.b = r9
                r8.c = r2
                java.lang.Object r9 = r6.send(r1, r8)
                if (r9 != r0) goto L97
                return r0
            L97:
                r1 = r5
                r5 = r6
                goto L4d
            L9a:
                u1h r9 = defpackage.u1h.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.f0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2, 3, 4}, l = {211, rb2.p, 213, 217, lq3.j}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0", "L$0", "L$0"})
    public static final class g extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ bad<Object> e;
        public final /* synthetic */ wm6<Object, uy2<? super Boolean>, Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(bad<Object> badVar, wm6<Object, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super g> uy2Var) {
            super(2, uy2Var);
            this.e = badVar;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            g gVar = new g(this.e, this.f, uy2Var);
            gVar.d = obj;
            return gVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((g) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x008a  */
        /* JADX WARN: Code duplicated, block: B:27:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ba A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:43:0x00de  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ee A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009f -> B:16:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ec -> B:10:0x0023). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {514, 308}, m = "toChannel", n = {FirebaseAnalytics.d.z, "$this$consume$iv$iv", FirebaseAnalytics.d.z, "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class g0<E, C extends pfe<? super E>> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public g0(uy2<? super g0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ws1.toChannel(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {68}, m = "elementAt", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    public static final class h<E> extends xy2 {
        public int a;
        public int b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public h(uy2<? super h> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ct1.elementAt(null, 0, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "toCollection", n = {FirebaseAnalytics.d.z, "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class h0<E, C extends Collection<? super E>> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public h0(uy2<? super h0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ws1.toCollection(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {83}, m = "elementAtOrNull", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    public static final class i<E> extends xy2 {
        public int a;
        public int b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public i(uy2<? super i> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ct1.elementAtOrNull(null, 0, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "toMap", n = {FirebaseAnalytics.d.z, "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class i0<K, V, M extends Map<? super K, ? super V>> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public i0(uy2<? super i0> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ws1.toMap(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {rb2.j, rb2.k, rb2.k}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    public static final class j<E> extends yrf implements wm6<yvc<? super E>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ bad<E> e;
        public final /* synthetic */ wm6<E, uy2<? super Boolean>, Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(bad<? extends E> badVar, wm6<? super E, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super j> uy2Var) {
            super(2, uy2Var);
            this.e = badVar;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            j jVar = new j(this.e, this.f, uy2Var);
            jVar.d = obj;
            return jVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super E> yvcVar, uy2<? super u1h> uy2Var) {
            return ((j) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0068  */
        /* JADX WARN: Code duplicated, block: B:20:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x007d  */
        /* JADX WARN: Code duplicated, block: B:24:0x0089  */
        /* JADX WARN: Code duplicated, block: B:26:0x0097 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0098  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v13, types: [yvc] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, pfe] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r9.c
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L43
                if (r1 == r5) goto L37
                if (r1 == r4) goto L26
                if (r1 != r3) goto L1e
                java.lang.Object r1 = r9.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r6 = r9.d
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r10)
                goto L51
            L1e:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L26:
                java.lang.Object r1 = r9.b
                java.lang.Object r6 = r9.a
                ls1 r6 = (defpackage.ls1) r6
                java.lang.Object r7 = r9.d
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r10)
                r8 = r6
                r6 = r1
                r1 = r8
                goto L81
            L37:
                java.lang.Object r1 = r9.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r6 = r9.d
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r10)
                goto L60
            L43:
                defpackage.opd.throwOnFailure(r10)
                java.lang.Object r10 = r9.d
                yvc r10 = (defpackage.yvc) r10
                bad<E> r1 = r9.e
                ls1 r1 = r1.iterator()
                r6 = r10
            L51:
                r9.d = r6
                r9.a = r1
                r9.b = r2
                r9.c = r5
                java.lang.Object r10 = r1.hasNext(r9)
                if (r10 != r0) goto L60
                return r0
            L60:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L9a
                java.lang.Object r10 = r1.next()
                wm6<E, uy2<? super java.lang.Boolean>, java.lang.Object> r7 = r9.f
                r9.d = r6
                r9.a = r1
                r9.b = r10
                r9.c = r4
                java.lang.Object r7 = r7.invoke(r10, r9)
                if (r7 != r0) goto L7d
                return r0
            L7d:
                r8 = r6
                r6 = r10
                r10 = r7
                r7 = r8
            L81:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L98
                r9.d = r7
                r9.a = r1
                r9.b = r2
                r9.c = r3
                java.lang.Object r10 = r7.send(r6, r9)
                if (r10 != r0) goto L98
                return r0
            L98:
                r6 = r7
                goto L51
            L9a:
                u1h r10 = defpackage.u1h.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {400, 401}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class j0 extends yrf implements wm6<yvc<? super zn7<Object>>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ bad<Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(bad<Object> badVar, uy2<? super j0> uy2Var) {
            super(2, uy2Var);
            this.e = badVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            j0 j0Var = new j0(this.e, uy2Var);
            j0Var.d = obj;
            return j0Var;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super zn7<Object>> yvcVar, uy2<? super u1h> uy2Var) {
            return ((j0) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0052 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0053  */
        /* JADX WARN: Code duplicated, block: B:17:0x0061  */
        /* JADX WARN: Code duplicated, block: B:19:0x007a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x007b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007b -> B:11:0x0044). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r10.c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L36
                if (r1 == r3) goto L28
                if (r1 != r2) goto L20
                int r1 = r10.b
                java.lang.Object r4 = r10.a
                ls1 r4 = (defpackage.ls1) r4
                java.lang.Object r5 = r10.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r11)
                r11 = r5
                r8 = r4
                r4 = r1
                r1 = r8
                goto L44
            L20:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L28:
                int r1 = r10.b
                java.lang.Object r4 = r10.a
                ls1 r4 = (defpackage.ls1) r4
                java.lang.Object r5 = r10.d
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r11)
                goto L59
            L36:
                defpackage.opd.throwOnFailure(r11)
                java.lang.Object r11 = r10.d
                yvc r11 = (defpackage.yvc) r11
                bad<java.lang.Object> r1 = r10.e
                ls1 r1 = r1.iterator()
                r4 = 0
            L44:
                r10.d = r11
                r10.a = r1
                r10.b = r4
                r10.c = r3
                java.lang.Object r5 = r1.hasNext(r10)
                if (r5 != r0) goto L53
                return r0
            L53:
                r8 = r5
                r5 = r11
                r11 = r8
                r9 = r4
                r4 = r1
                r1 = r9
            L59:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L7f
                java.lang.Object r11 = r4.next()
                zn7 r6 = new zn7
                int r7 = r1 + 1
                r6.<init>(r1, r11)
                r10.d = r5
                r10.a = r4
                r10.b = r7
                r10.c = r2
                java.lang.Object r11 = r5.send(r6, r10)
                if (r11 != r0) goto L7b
                return r0
            L7b:
                r1 = r4
                r11 = r5
                r4 = r7
                goto L44
            L7f:
                u1h r11 = defpackage.u1h.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.j0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {uq9.t2, 242, 242}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "e", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
    public static final class k extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ bad<Object> f;
        public final /* synthetic */ an6<Integer, Object, uy2<? super Boolean>, Object> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(bad<Object> badVar, an6<? super Integer, Object, ? super uy2<? super Boolean>, ? extends Object> an6Var, uy2<? super k> uy2Var) {
            super(2, uy2Var);
            this.f = badVar;
            this.m = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            k kVar = new k(this.f, this.m, uy2Var);
            kVar.e = obj;
            return kVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((k) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0074  */
        /* JADX WARN: Code duplicated, block: B:20:0x0090 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0091  */
        /* JADX WARN: Code duplicated, block: B:24:0x009d  */
        /* JADX WARN: Code duplicated, block: B:26:0x00ad A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r11.d
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L49
                if (r1 == r5) goto L3b
                if (r1 == r4) goto L28
                if (r1 != r3) goto L20
                int r1 = r11.c
                java.lang.Object r6 = r11.a
                ls1 r6 = (defpackage.ls1) r6
                java.lang.Object r7 = r11.e
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r12)
                goto L5b
            L20:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L28:
                int r1 = r11.c
                java.lang.Object r6 = r11.b
                java.lang.Object r7 = r11.a
                ls1 r7 = (defpackage.ls1) r7
                java.lang.Object r8 = r11.e
                yvc r8 = (defpackage.yvc) r8
                defpackage.opd.throwOnFailure(r12)
                r10 = r7
                r7 = r6
                r6 = r10
                goto L95
            L3b:
                int r1 = r11.c
                java.lang.Object r6 = r11.a
                ls1 r6 = (defpackage.ls1) r6
                java.lang.Object r7 = r11.e
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r12)
                goto L6c
            L49:
                defpackage.opd.throwOnFailure(r12)
                java.lang.Object r12 = r11.e
                yvc r12 = (defpackage.yvc) r12
                bad<java.lang.Object> r1 = r11.f
                ls1 r1 = r1.iterator()
                r6 = 0
                r7 = r12
                r10 = r6
                r6 = r1
                r1 = r10
            L5b:
                r11.e = r7
                r11.a = r6
                r11.b = r2
                r11.c = r1
                r11.d = r5
                java.lang.Object r12 = r6.hasNext(r11)
                if (r12 != r0) goto L6c
                return r0
            L6c:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Lb0
                java.lang.Object r12 = r6.next()
                an6<java.lang.Integer, java.lang.Object, uy2<? super java.lang.Boolean>, java.lang.Object> r8 = r11.m
                int r9 = r1 + 1
                java.lang.Integer r1 = defpackage.fb1.boxInt(r1)
                r11.e = r7
                r11.a = r6
                r11.b = r12
                r11.c = r9
                r11.d = r4
                java.lang.Object r1 = r8.invoke(r1, r12, r11)
                if (r1 != r0) goto L91
                return r0
            L91:
                r8 = r7
                r7 = r12
                r12 = r1
                r1 = r9
            L95:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Lae
                r11.e = r8
                r11.a = r6
                r11.b = r2
                r11.c = r1
                r11.d = r3
                java.lang.Object r12 = r8.send(r7, r11)
                if (r12 != r0) goto Lae
                return r0
            Lae:
                r7 = r8
                goto L5b
            Lb0:
                u1h r12 = defpackage.u1h.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V] */
    @p9f({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,509:1\n160#2:510\n94#2,3:511\n161#2,2:514\n101#2:516\n97#2,3:517\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n*L\n498#1:510\n498#1:511,3\n498#1:514,2\n498#1:516\n498#1:517,3\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {514, 499, svg.g.i}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
    public static final class k0<V> extends yrf implements wm6<yvc<? super V>, uy2<? super u1h>, Object> {
        public final /* synthetic */ bad<R> C;
        public final /* synthetic */ bad<E> F;
        public final /* synthetic */ wm6<E, R, V> H;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public int f;
        public /* synthetic */ Object m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k0(bad<? extends R> badVar, bad<? extends E> badVar2, wm6<? super E, ? super R, ? extends V> wm6Var, uy2<? super k0> uy2Var) {
            super(2, uy2Var);
            this.C = badVar;
            this.F = badVar2;
            this.H = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            k0 k0Var = new k0(this.C, this.F, this.H, uy2Var);
            k0Var.m = obj;
            return k0Var;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super V> yvcVar, uy2<? super u1h> uy2Var) {
            return ((k0) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #2 {all -> 0x002a, blocks: (B:8:0x0026, B:24:0x0088, B:27:0x009d, B:29:0x00a5, B:39:0x00ef, B:20:0x006b, B:23:0x0080), top: B:50:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00be  */
        /* JADX WARN: Code duplicated, block: B:35:0x00cd A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:33:0x00c5, B:35:0x00cd, B:15:0x004b), top: B:46:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.k0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNot$1", f = "Deprecated.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends yrf implements wm6<Object, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<Object, uy2<? super Boolean>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(wm6<Object, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super l> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            l lVar = new l(this.c, uy2Var);
            lVar.b = obj;
            return lVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(Object obj, uy2<? super Boolean> uy2Var) {
            return ((l) create(obj, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                Object obj2 = this.b;
                wm6<Object, uy2<? super Boolean>, Object> wm6Var = this.c;
                this.a = 1;
                obj = wm6Var.invoke(obj2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return fb1.boxBoolean(!((Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNull$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class m<E> extends yrf implements wm6<E, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public m(uy2<? super m> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            m mVar = new m(uy2Var);
            mVar.b = obj;
            return mVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(E e, uy2<? super Boolean> uy2Var) {
            return ((m) create(e, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(this.b != null);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "filterNotNullTo", n = {FirebaseAnalytics.d.z, "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    public static final class n<E, C extends Collection<? super E>> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public n(uy2<? super n> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.filterNotNullTo((bad) null, (Collection) null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {514, 272}, m = "filterNotNullTo", n = {FirebaseAnalytics.d.z, "$this$consume$iv$iv", FirebaseAnalytics.d.z, "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class o<E, C extends pfe<? super E>> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public o(uy2<? super o> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.filterNotNullTo((bad) null, (pfe) null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {95}, m = "first", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    public static final class p<E> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public p(uy2<? super p> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return ct1.first(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {105}, m = "firstOrNull", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    public static final class q<E> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public q(uy2<? super q> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return ct1.firstOrNull(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", i = {0, 1, 2}, l = {351, 352, 352}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    public static final class r extends yrf implements wm6<yvc<Object>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ bad<Object> d;
        public final /* synthetic */ wm6<Object, uy2<? super bad<Object>>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(bad<Object> badVar, wm6<Object, ? super uy2<? super bad<Object>>, ? extends Object> wm6Var, uy2<? super r> uy2Var) {
            super(2, uy2Var);
            this.d = badVar;
            this.e = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            r rVar = new r(this.d, this.e, uy2Var);
            rVar.c = obj;
            return rVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
            return ((r) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0057 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:20:0x0072 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:13:0x004b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0060
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r7.b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L3d
                if (r1 == r4) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r7.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r7.c
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r8)
                goto L4b
            L1d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L25:
                java.lang.Object r1 = r7.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r7.c
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r8)
                goto L73
            L31:
                java.lang.Object r1 = r7.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r5 = r7.c
                yvc r5 = (defpackage.yvc) r5
                defpackage.opd.throwOnFailure(r8)
                goto L58
            L3d:
                defpackage.opd.throwOnFailure(r8)
                java.lang.Object r8 = r7.c
                yvc r8 = (defpackage.yvc) r8
                bad<java.lang.Object> r1 = r7.d
                ls1 r1 = r1.iterator()
                r5 = r8
            L4b:
                r7.c = r5
                r7.a = r1
                r7.b = r4
                java.lang.Object r8 = r1.hasNext(r7)
                if (r8 != r0) goto L58
                return r0
            L58:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L82
                java.lang.Object r8 = r1.next()
                wm6<java.lang.Object, uy2<? super bad<java.lang.Object>>, java.lang.Object> r6 = r7.e
                r7.c = r5
                r7.a = r1
                r7.b = r3
                java.lang.Object r8 = r6.invoke(r8, r7)
                if (r8 != r0) goto L73
                return r0
            L73:
                bad r8 = (defpackage.bad) r8
                r7.c = r5
                r7.a = r1
                r7.b = r2
                java.lang.Object r8 = defpackage.ws1.toChannel(r8, r5, r7)
                if (r8 != r0) goto L4b
                return r0
            L82:
                u1h r8 = defpackage.u1h.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {514}, m = "indexOf", n = {"element", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class s<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public s(uy2<? super s> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ct1.indexOf(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {127, 130}, m = "last", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class t<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public t(uy2<? super t> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.last(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 0}, l = {514}, m = "lastIndexOf", n = {"element", "lastIndex", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class u<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;
        public int m;

        public u(uy2<? super u> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.m |= Integer.MIN_VALUE;
            return ct1.lastIndexOf(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {153, 156}, m = "lastOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class v<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public v(uy2<? super v> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ct1.lastOrNull(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,509:1\n160#2:510\n94#2,3:511\n161#2,2:514\n101#2:516\n97#2,3:517\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n*L\n362#1:510\n362#1:511,3\n362#1:514,2\n362#1:516\n362#1:517,3\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {514, 363, 363}, m = "invokeSuspend", n = {"$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
    public static final class w<R> extends yrf implements wm6<yvc<? super R>, uy2<? super u1h>, Object> {
        public final /* synthetic */ wm6<E, uy2<? super R>, Object> C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public /* synthetic */ Object f;
        public final /* synthetic */ bad<E> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(bad<? extends E> badVar, wm6<? super E, ? super uy2<? super R>, ? extends Object> wm6Var, uy2<? super w> uy2Var) {
            super(2, uy2Var);
            this.m = badVar;
            this.C = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            w wVar = new w(this.m, this.C, uy2Var);
            wVar.f = obj;
            return wVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super R> yvcVar, uy2<? super u1h> uy2Var) {
            return ((w) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0086  */
        /* JADX WARN: Code duplicated, block: B:30:0x0091 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0022, B:24:0x0075, B:28:0x0089, B:30:0x0091, B:38:0x00c5, B:20:0x005f, B:23:0x006e), top: B:45:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00bf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c0 -> B:24:0x0075). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.w.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {374, 375, 375}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class x<R> extends yrf implements wm6<yvc<? super R>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ bad<E> f;
        public final /* synthetic */ an6<Integer, E, uy2<? super R>, Object> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public x(bad<? extends E> badVar, an6<? super Integer, ? super E, ? super uy2<? super R>, ? extends Object> an6Var, uy2<? super x> uy2Var) {
            super(2, uy2Var);
            this.f = badVar;
            this.m = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            x xVar = new x(this.f, this.m, uy2Var);
            xVar.e = obj;
            return xVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super R> yvcVar, uy2<? super u1h> uy2Var) {
            return ((x) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a6 -> B:13:0x0059). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ct1$x<R> for r10v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r10.d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L48
                if (r1 == r4) goto L3a
                if (r1 == r3) goto L28
                if (r1 != r2) goto L20
                int r1 = r10.c
                java.lang.Object r5 = r10.a
                ls1 r5 = (defpackage.ls1) r5
                java.lang.Object r6 = r10.e
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r11)
                r11 = r6
                goto L59
            L20:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L28:
                int r1 = r10.c
                java.lang.Object r5 = r10.b
                yvc r5 = (defpackage.yvc) r5
                java.lang.Object r6 = r10.a
                ls1 r6 = (defpackage.ls1) r6
                java.lang.Object r7 = r10.e
                yvc r7 = (defpackage.yvc) r7
                defpackage.opd.throwOnFailure(r11)
                goto L94
            L3a:
                int r1 = r10.c
                java.lang.Object r5 = r10.a
                ls1 r5 = (defpackage.ls1) r5
                java.lang.Object r6 = r10.e
                yvc r6 = (defpackage.yvc) r6
                defpackage.opd.throwOnFailure(r11)
                goto L6b
            L48:
                defpackage.opd.throwOnFailure(r11)
                java.lang.Object r11 = r10.e
                yvc r11 = (defpackage.yvc) r11
                bad<E> r1 = r10.f
                ls1 r1 = r1.iterator()
                r5 = 0
                r9 = r5
                r5 = r1
                r1 = r9
            L59:
                r10.e = r11
                r10.a = r5
                r10.c = r1
                r10.d = r4
                java.lang.Object r6 = r5.hasNext(r10)
                if (r6 != r0) goto L68
                return r0
            L68:
                r9 = r6
                r6 = r11
                r11 = r9
            L6b:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto La9
                java.lang.Object r11 = r5.next()
                an6<java.lang.Integer, E, uy2<? super R>, java.lang.Object> r7 = r10.m
                int r8 = r1 + 1
                java.lang.Integer r1 = defpackage.fb1.boxInt(r1)
                r10.e = r6
                r10.a = r5
                r10.b = r6
                r10.c = r8
                r10.d = r3
                java.lang.Object r11 = r7.invoke(r1, r11, r10)
                if (r11 != r0) goto L90
                return r0
            L90:
                r7 = r6
                r1 = r8
                r6 = r5
                r5 = r7
            L94:
                r10.e = r7
                r10.a = r6
                r8 = 0
                r10.b = r8
                r10.c = r1
                r10.d = r2
                java.lang.Object r11 = r5.send(r11, r10)
                if (r11 != r0) goto La6
                return r0
            La6:
                r5 = r6
                r11 = r7
                goto L59
            La9:
                u1h r11 = defpackage.u1h.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ct1.x.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {450, 452}, m = "maxWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "max"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class y<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public y(uy2<? super y> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ct1.maxWith(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {TarConstants.XSTAR_MULTIVOLUME_OFFSET, 466}, m = "minWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "min"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class z<E> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public int f;

        public z(uy2<? super z> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.f |= Integer.MIN_VALUE;
            return ct1.minWith(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object any(bad badVar, uy2 uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i2 = aVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object objHasNext = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = aVar.c;
        try {
            if (i3 == 0) {
                opd.throwOnFailure(objHasNext);
                ls1 it = badVar.iterator();
                aVar.a = badVar;
                aVar.c = 1;
                objHasNext = it.hasNext(aVar);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                badVar = (bad) aVar.a;
                opd.throwOnFailure(objHasNext);
            }
            ws1.cancelConsumed(badVar, null);
            return objHasNext;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ws1.cancelConsumed(badVar, th);
                throw th2;
            }
        }
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @ehb
    public static final <E, R> R consume(@dza dc1<E> dc1Var, @dza gm6<? super bad<? extends E>, ? extends R> gm6Var) {
        bad<E> badVarOpenSubscription = dc1Var.openSubscription();
        try {
            return gm6Var.invoke(badVarOpenSubscription);
        } finally {
            wp7.finallyStart(1);
            bad.a.cancel$default((bad) badVarOpenSubscription, (CancellationException) null, 1, (Object) null);
            wp7.finallyEnd(1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:26:0x0065, B:28:0x006d, B:31:0x007a), top: B:42:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0061 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @defpackage.k1b
    public static final <E> java.lang.Object consumeEach(@defpackage.dza defpackage.dc1<E> r6, @defpackage.dza defpackage.gm6<? super E, defpackage.u1h> r7, @defpackage.dza defpackage.uy2<? super defpackage.u1h> r8) {
        /*
            boolean r0 = r8 instanceof ct1.b
            if (r0 == 0) goto L13
            r0 = r8
            ct1$b r0 = (ct1.b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$b r0 = new ct1$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            gm6 r2 = (defpackage.gm6) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3a
            r5 = r0
            r0 = r7
            r7 = r2
        L38:
            r2 = r5
            goto L65
        L3a:
            r6 = move-exception
            goto L8d
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            defpackage.opd.throwOnFailure(r8)
            bad r6 = r6.openSubscription()
            ls1 r8 = r6.iterator()     // Catch: java.lang.Throwable -> L89
            r5 = r8
            r8 = r6
            r6 = r5
        L52:
            r0.a = r7     // Catch: java.lang.Throwable -> L86
            r0.b = r8     // Catch: java.lang.Throwable -> L86
            r0.c = r6     // Catch: java.lang.Throwable -> L86
            r0.e = r4     // Catch: java.lang.Throwable -> L86
            java.lang.Object r2 = r6.hasNext(r0)     // Catch: java.lang.Throwable -> L86
            if (r2 != r1) goto L61
            return r1
        L61:
            r5 = r0
            r0 = r8
            r8 = r2
            goto L38
        L65:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L7a
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L77
            r7.invoke(r8)     // Catch: java.lang.Throwable -> L77
            r8 = r0
            r0 = r2
            goto L52
        L77:
            r6 = move-exception
            r7 = r0
            goto L8d
        L7a:
            u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L77
            defpackage.wp7.finallyStart(r4)
            bad.a.cancel$default(r0, r3, r4, r3)
            defpackage.wp7.finallyEnd(r4)
            return r6
        L86:
            r6 = move-exception
            r7 = r8
            goto L8d
        L89:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L8d:
            defpackage.wp7.finallyStart(r4)
            bad.a.cancel$default(r7, r3, r4, r3)
            defpackage.wp7.finallyEnd(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.consumeEach(dc1, gm6, uy2):java.lang.Object");
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    private static final <E> Object consumeEach$$forInline(dc1<E> dc1Var, gm6<? super E, u1h> gm6Var, uy2<? super u1h> uy2Var) {
        bad<E> badVarOpenSubscription = dc1Var.openSubscription();
        try {
            ls1<E> it = badVarOpenSubscription.iterator();
            while (true) {
                wp7.mark(3);
                wp7.mark(0);
                Object objHasNext = it.hasNext(null);
                wp7.mark(1);
                if (!((Boolean) objHasNext).booleanValue()) {
                    return u1h.a;
                }
                gm6Var.invoke(it.next());
            }
        } finally {
            wp7.finallyStart(1);
            bad.a.cancel$default((bad) badVarOpenSubscription, (CancellationException) null, 1, (Object) null);
            wp7.finallyEnd(1);
        }
    }

    @dza
    @o1d
    public static final gm6<Throwable, u1h> consumes(@dza final bad<?> badVar) {
        return new gm6() { // from class: zs1
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return ct1.consumes$lambda$24$ChannelsKt__DeprecatedKt(badVar, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h consumes$lambda$24$ChannelsKt__DeprecatedKt(bad badVar, Throwable th) {
        ws1.cancelConsumed(badVar, th);
        return u1h.a;
    }

    @dza
    @o1d
    public static final gm6<Throwable, u1h> consumesAll(@dza final bad<?>... badVarArr) {
        return new gm6() { // from class: at1
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return ct1.consumesAll$lambda$2$ChannelsKt__DeprecatedKt(badVarArr, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h consumesAll$lambda$2$ChannelsKt__DeprecatedKt(bad[] badVarArr, Throwable th) throws Throwable {
        Throwable th2 = null;
        for (bad badVar : badVarArr) {
            try {
                ws1.cancelConsumed(badVar, th);
            } catch (Throwable th3) {
                if (th2 == null) {
                    th2 = th3;
                } else {
                    rz4.addSuppressed(th2, th3);
                }
            }
        }
        if (th2 == null) {
            return u1h.a;
        }
        throw th2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[Catch: all -> 0x0035, TryCatch #1 {, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object count(defpackage.bad r6, defpackage.uy2 r7) {
        /*
            boolean r0 = r7 instanceof ct1.c
            if (r0 == 0) goto L13
            r0 = r7
            ct1$c r0 = (ct1.c) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$c r0 = new ct1$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r2 = r0.b
            bad r2 = (defpackage.bad) r2
            java.lang.Object r4 = r0.a
            gdd$f r4 = (gdd.f) r4
            defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L35
            goto L60
        L35:
            r6 = move-exception
            goto L85
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            defpackage.opd.throwOnFailure(r7)
            gdd$f r7 = new gdd$f
            r7.<init>()
            ls1 r2 = r6.iterator()     // Catch: java.lang.Throwable -> L82
            r4 = r7
            r7 = r6
            r6 = r2
        L4e:
            r0.a = r4     // Catch: java.lang.Throwable -> L7f
            r0.b = r7     // Catch: java.lang.Throwable -> L7f
            r0.c = r6     // Catch: java.lang.Throwable -> L7f
            r0.e = r3     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r2 = r6.hasNext(r0)     // Catch: java.lang.Throwable -> L7f
            if (r2 != r1) goto L5d
            return r1
        L5d:
            r5 = r2
            r2 = r7
            r7 = r5
        L60:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L72
            r6.next()     // Catch: java.lang.Throwable -> L35
            int r7 = r4.a     // Catch: java.lang.Throwable -> L35
            int r7 = r7 + r3
            r4.a = r7     // Catch: java.lang.Throwable -> L35
            r7 = r2
            goto L4e
        L72:
            u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L35
            r6 = 0
            defpackage.ws1.cancelConsumed(r2, r6)
            int r6 = r4.a
            java.lang.Integer r6 = defpackage.fb1.boxInt(r6)
            return r6
        L7f:
            r6 = move-exception
            r2 = r7
            goto L85
        L82:
            r7 = move-exception
            r2 = r6
            r6 = r7
        L85:
            throw r6     // Catch: java.lang.Throwable -> L86
        L86:
            r7 = move-exception
            defpackage.ws1.cancelConsumed(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.count(bad, uy2):java.lang.Object");
    }

    @dza
    @o1d
    public static final <E, K> bad<E> distinctBy(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super K>, ? extends Object> wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new e(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad distinctBy$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return ws1.distinctBy(badVar, y03Var, wm6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad drop(bad badVar, int i2, y03 y03Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new f(i2, badVar, null), 6, null);
    }

    public static /* synthetic */ bad drop$default(bad badVar, int i2, y03 y03Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            y03Var = g84.getUnconfined();
        }
        return drop(badVar, i2, y03Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad dropWhile(bad badVar, y03 y03Var, wm6 wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new g(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad dropWhile$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return dropWhile(badVar, y03Var, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:25:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object elementAt(defpackage.bad r9, int r10, defpackage.uy2 r11) {
        /*
            boolean r0 = r11 instanceof ct1.h
            if (r0 == 0) goto L13
            r0 = r11
            ct1$h r0 = (ct1.h) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ct1$h r0 = new ct1$h
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 46
            java.lang.String r4 = "ReceiveChannel doesn't contain element at index "
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 != r5) goto L3c
            int r9 = r0.b
            int r10 = r0.a
            java.lang.Object r2 = r0.d
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r6 = r0.c
            bad r6 = (defpackage.bad) r6
            defpackage.opd.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L39
            goto L64
        L39:
            r9 = move-exception
            goto Lb1
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            defpackage.opd.throwOnFailure(r11)
            if (r10 < 0) goto L99
            ls1 r11 = r9.iterator()     // Catch: java.lang.Throwable -> L95
            r2 = 0
        L4e:
            r0.c = r9     // Catch: java.lang.Throwable -> L95
            r0.d = r11     // Catch: java.lang.Throwable -> L95
            r0.a = r10     // Catch: java.lang.Throwable -> L95
            r0.b = r2     // Catch: java.lang.Throwable -> L95
            r0.f = r5     // Catch: java.lang.Throwable -> L95
            java.lang.Object r6 = r11.hasNext(r0)     // Catch: java.lang.Throwable -> L95
            if (r6 != r1) goto L5f
            return r1
        L5f:
            r8 = r6
            r6 = r9
            r9 = r2
            r2 = r11
            r11 = r8
        L64:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L39
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L39
            if (r11 == 0) goto L7d
            java.lang.Object r11 = r2.next()     // Catch: java.lang.Throwable -> L39
            int r7 = r9 + 1
            if (r10 != r9) goto L79
            r9 = 0
            defpackage.ws1.cancelConsumed(r6, r9)
            return r11
        L79:
            r11 = r2
            r9 = r6
            r2 = r7
            goto L4e
        L7d:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L39
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r11.<init>()     // Catch: java.lang.Throwable -> L39
            r11.append(r4)     // Catch: java.lang.Throwable -> L39
            r11.append(r10)     // Catch: java.lang.Throwable -> L39
            r11.append(r3)     // Catch: java.lang.Throwable -> L39
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> L39
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L39
            throw r9     // Catch: java.lang.Throwable -> L39
        L95:
            r10 = move-exception
            r6 = r9
            r9 = r10
            goto Lb1
        L99:
            java.lang.IndexOutOfBoundsException r11 = new java.lang.IndexOutOfBoundsException     // Catch: java.lang.Throwable -> L95
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r0.<init>()     // Catch: java.lang.Throwable -> L95
            r0.append(r4)     // Catch: java.lang.Throwable -> L95
            r0.append(r10)     // Catch: java.lang.Throwable -> L95
            r0.append(r3)     // Catch: java.lang.Throwable -> L95
            java.lang.String r10 = r0.toString()     // Catch: java.lang.Throwable -> L95
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L95
            throw r11     // Catch: java.lang.Throwable -> L95
        Lb1:
            throw r9     // Catch: java.lang.Throwable -> Lb2
        Lb2:
            r10 = move-exception
            defpackage.ws1.cancelConsumed(r6, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.elementAt(bad, int, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:27:0x0068, B:29:0x0070, B:23:0x0053, B:22:0x004e), top: B:43:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:27:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object elementAtOrNull(defpackage.bad r8, int r9, defpackage.uy2 r10) {
        /*
            boolean r0 = r10 instanceof ct1.i
            if (r0 == 0) goto L13
            r0 = r10
            ct1$i r0 = (ct1.i) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ct1$i r0 = new ct1$i
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            int r8 = r0.b
            int r9 = r0.a
            java.lang.Object r2 = r0.d
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r5 = r0.c
            bad r5 = (defpackage.bad) r5
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3b
            r7 = r2
            r2 = r8
            r8 = r5
            r5 = r0
            r0 = r7
            goto L68
        L3b:
            r8 = move-exception
            goto L88
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L45:
            defpackage.opd.throwOnFailure(r10)
            if (r9 >= 0) goto L4e
            defpackage.ws1.cancelConsumed(r8, r4)
            return r4
        L4e:
            ls1 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L80
            r2 = 0
        L53:
            r0.c = r8     // Catch: java.lang.Throwable -> L80
            r0.d = r10     // Catch: java.lang.Throwable -> L80
            r0.a = r9     // Catch: java.lang.Throwable -> L80
            r0.b = r2     // Catch: java.lang.Throwable -> L80
            r0.f = r3     // Catch: java.lang.Throwable -> L80
            java.lang.Object r5 = r10.hasNext(r0)     // Catch: java.lang.Throwable -> L80
            if (r5 != r1) goto L64
            return r1
        L64:
            r7 = r0
            r0 = r10
            r10 = r5
            r5 = r7
        L68:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L80
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L80
            if (r10 == 0) goto L84
            java.lang.Object r10 = r0.next()     // Catch: java.lang.Throwable -> L80
            int r6 = r2 + 1
            if (r9 != r2) goto L7c
            defpackage.ws1.cancelConsumed(r8, r4)
            return r10
        L7c:
            r10 = r0
            r0 = r5
            r2 = r6
            goto L53
        L80:
            r9 = move-exception
            r5 = r8
            r8 = r9
            goto L88
        L84:
            defpackage.ws1.cancelConsumed(r8, r4)
            return r4
        L88:
            throw r8     // Catch: java.lang.Throwable -> L89
        L89:
            r9 = move-exception
            defpackage.ws1.cancelConsumed(r5, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.elementAtOrNull(bad, int, uy2):java.lang.Object");
    }

    @dza
    @o1d
    public static final <E> bad<E> filter(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new j(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad filter$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return ws1.filter(badVar, y03Var, wm6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad filterIndexed(bad badVar, y03 y03Var, an6 an6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new k(badVar, an6Var, null), 6, null);
    }

    public static /* synthetic */ bad filterIndexed$default(bad badVar, y03 y03Var, an6 an6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return filterIndexed(badVar, y03Var, an6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad filterNot(bad badVar, y03 y03Var, wm6 wm6Var) {
        return ws1.filter(badVar, y03Var, new l(wm6Var, null));
    }

    public static /* synthetic */ bad filterNot$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return filterNot(badVar, y03Var, wm6Var);
    }

    @dza
    @o1d
    public static final <E> bad<E> filterNotNull(@dza bad<? extends E> badVar) {
        bad<E> badVarFilter$default = filter$default(badVar, null, new m(null), 1, null);
        t08.checkNotNull(badVarFilter$default, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull>");
        return badVarFilter$default;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object filterNotNullTo(defpackage.bad r5, java.util.Collection r6, defpackage.uy2 r7) {
        /*
            boolean r0 = r7 instanceof ct1.n
            if (r0 == 0) goto L13
            r0 = r7
            ct1$n r0 = (ct1.n) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$n r0 = new ct1$n
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.c
            ls1 r5 = (defpackage.ls1) r5
            java.lang.Object r6 = r0.b
            bad r6 = (defpackage.bad) r6
            java.lang.Object r2 = r0.a
            java.util.Collection r2 = (java.util.Collection) r2
            defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r5 = move-exception
            goto L7a
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            defpackage.opd.throwOnFailure(r7)
            ls1 r7 = r5.iterator()     // Catch: java.lang.Throwable -> L76
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4a:
            r0.a = r7     // Catch: java.lang.Throwable -> L35
            r0.b = r6     // Catch: java.lang.Throwable -> L35
            r0.c = r5     // Catch: java.lang.Throwable -> L35
            r0.e = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r5.hasNext(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r4 = r2
            r2 = r7
            r7 = r4
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6f
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6d
            r2.add(r7)     // Catch: java.lang.Throwable -> L35
        L6d:
            r7 = r2
            goto L4a
        L6f:
            u1h r5 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L35
            r5 = 0
            defpackage.ws1.cancelConsumed(r6, r5)
            return r2
        L76:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L7a:
            throw r5     // Catch: java.lang.Throwable -> L7b
        L7b:
            r7 = move-exception
            defpackage.ws1.cancelConsumed(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.filterNotNullTo(bad, java.util.Collection, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005b A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object first(bad badVar, uy2 uy2Var) {
        p pVar;
        bad badVar2;
        Throwable th;
        ls1 ls1Var;
        if (uy2Var instanceof p) {
            pVar = (p) uy2Var;
            int i2 = pVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pVar.d = i2 - Integer.MIN_VALUE;
            } else {
                pVar = new p(uy2Var);
            }
        } else {
            pVar = new p(uy2Var);
        }
        Object obj = pVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = pVar.d;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ls1Var = (ls1) pVar.b;
            badVar2 = (bad) pVar.a;
            try {
                opd.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = ls1Var.next();
                ws1.cancelConsumed(badVar2, null);
                return next;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    ws1.cancelConsumed(badVar2, th);
                    throw th3;
                }
            }
        }
        opd.throwOnFailure(obj);
        try {
            ls1 it = badVar.iterator();
            pVar.a = badVar;
            pVar.b = it;
            pVar.d = 1;
            Object objHasNext = it.hasNext(pVar);
            if (objHasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            badVar2 = badVar;
            ls1Var = it;
            obj = objHasNext;
            if (((Boolean) obj).booleanValue()) {
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
            Object next2 = ls1Var.next();
            ws1.cancelConsumed(badVar2, null);
            return next2;
        } catch (Throwable th4) {
            badVar2 = badVar;
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object firstOrNull(bad badVar, uy2 uy2Var) {
        q qVar;
        bad badVar2;
        Throwable th;
        ls1 ls1Var;
        if (uy2Var instanceof q) {
            qVar = (q) uy2Var;
            int i2 = qVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qVar.d = i2 - Integer.MIN_VALUE;
            } else {
                qVar = new q(uy2Var);
            }
        } else {
            qVar = new q(uy2Var);
        }
        Object obj = qVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = qVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            try {
                ls1 it = badVar.iterator();
                qVar.a = badVar;
                qVar.b = it;
                qVar.d = 1;
                Object objHasNext = it.hasNext(qVar);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                badVar2 = badVar;
                ls1Var = it;
                obj = objHasNext;
            } catch (Throwable th2) {
                badVar2 = badVar;
                th = th2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ls1Var = (ls1) qVar.b;
            badVar2 = (bad) qVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ws1.cancelConsumed(badVar2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ws1.cancelConsumed(badVar2, null);
            return null;
        }
        Object next = ls1Var.next();
        ws1.cancelConsumed(badVar2, null);
        return next;
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad flatMap(bad badVar, y03 y03Var, wm6 wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new r(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad flatMap$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return flatMap(badVar, y03Var, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object indexOf(defpackage.bad r7, java.lang.Object r8, defpackage.uy2 r9) {
        /*
            boolean r0 = r9 instanceof ct1.s
            if (r0 == 0) goto L13
            r0 = r9
            ct1$s r0 = (ct1.s) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ct1$s r0 = new ct1$s
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r7 = r0.d
            ls1 r7 = (defpackage.ls1) r7
            java.lang.Object r8 = r0.c
            bad r8 = (defpackage.bad) r8
            java.lang.Object r2 = r0.b
            gdd$f r2 = (gdd.f) r2
            java.lang.Object r4 = r0.a
            defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L37
            goto L67
        L37:
            r7 = move-exception
            goto L9a
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            defpackage.opd.throwOnFailure(r9)
            gdd$f r9 = new gdd$f
            r9.<init>()
            ls1 r2 = r7.iterator()     // Catch: java.lang.Throwable -> L96
            r6 = r8
            r8 = r7
            r7 = r2
            r2 = r9
            r9 = r6
        L53:
            r0.a = r9     // Catch: java.lang.Throwable -> L37
            r0.b = r2     // Catch: java.lang.Throwable -> L37
            r0.c = r8     // Catch: java.lang.Throwable -> L37
            r0.d = r7     // Catch: java.lang.Throwable -> L37
            r0.f = r3     // Catch: java.lang.Throwable -> L37
            java.lang.Object r4 = r7.hasNext(r0)     // Catch: java.lang.Throwable -> L37
            if (r4 != r1) goto L64
            return r1
        L64:
            r6 = r4
            r4 = r9
            r9 = r6
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L37
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L37
            r5 = 0
            if (r9 == 0) goto L8b
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L37
            boolean r9 = defpackage.t08.areEqual(r4, r9)     // Catch: java.lang.Throwable -> L37
            if (r9 == 0) goto L84
            int r7 = r2.a     // Catch: java.lang.Throwable -> L37
            java.lang.Integer r7 = defpackage.fb1.boxInt(r7)     // Catch: java.lang.Throwable -> L37
            defpackage.ws1.cancelConsumed(r8, r5)
            return r7
        L84:
            int r9 = r2.a     // Catch: java.lang.Throwable -> L37
            int r9 = r9 + r3
            r2.a = r9     // Catch: java.lang.Throwable -> L37
            r9 = r4
            goto L53
        L8b:
            u1h r7 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L37
            defpackage.ws1.cancelConsumed(r8, r5)
            r7 = -1
            java.lang.Integer r7 = defpackage.fb1.boxInt(r7)
            return r7
        L96:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L9a:
            throw r7     // Catch: java.lang.Throwable -> L9b
        L9b:
            r9 = move-exception
            defpackage.ws1.cancelConsumed(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.indexOf(bad, java.lang.Object, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:37:0x008b, B:39:0x0093), top: B:51:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0087 -> B:37:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object last(defpackage.bad r6, defpackage.uy2 r7) {
        /*
            boolean r0 = r7 instanceof ct1.t
            if (r0 == 0) goto L13
            r0 = r7
            ct1$t r0 = (ct1.t) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$t r0 = new ct1$t
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L51
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r6 = r0.c
            java.lang.Object r2 = r0.b
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r4 = r0.a
            bad r4 = (defpackage.bad) r4
            defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L36
            goto L8b
        L36:
            r6 = move-exception
            r2 = r4
            goto Laa
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            java.lang.Object r6 = r0.b
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r2 = r0.a
            bad r2 = (defpackage.bad) r2
            defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L4e
            goto L69
        L4e:
            r6 = move-exception
            goto Laa
        L51:
            defpackage.opd.throwOnFailure(r7)
            ls1 r7 = r6.iterator()     // Catch: java.lang.Throwable -> L9e
            r0.a = r6     // Catch: java.lang.Throwable -> L9e
            r0.b = r7     // Catch: java.lang.Throwable -> L9e
            r0.e = r4     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r7.hasNext(r0)     // Catch: java.lang.Throwable -> L9e
            if (r2 != r1) goto L65
            return r1
        L65:
            r5 = r2
            r2 = r6
            r6 = r7
            r7 = r5
        L69:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L4e
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L4e
            if (r7 == 0) goto La2
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L4e
            r5 = r2
            r2 = r6
            r6 = r5
        L78:
            r0.a = r6     // Catch: java.lang.Throwable -> L9e
            r0.b = r2     // Catch: java.lang.Throwable -> L9e
            r0.c = r7     // Catch: java.lang.Throwable -> L9e
            r0.e = r3     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r4 = r2.hasNext(r0)     // Catch: java.lang.Throwable -> L9e
            if (r4 != r1) goto L87
            return r1
        L87:
            r5 = r4
            r4 = r6
            r6 = r7
            r7 = r5
        L8b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L36
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r7 == 0) goto L99
            java.lang.Object r7 = r2.next()     // Catch: java.lang.Throwable -> L36
            r6 = r4
            goto L78
        L99:
            r7 = 0
            defpackage.ws1.cancelConsumed(r4, r7)
            return r6
        L9e:
            r7 = move-exception
            r2 = r6
            r6 = r7
            goto Laa
        La2:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L4e
            java.lang.String r7 = "ReceiveChannel is empty."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4e
            throw r6     // Catch: java.lang.Throwable -> L4e
        Laa:
            throw r6     // Catch: java.lang.Throwable -> Lab
        Lab:
            r7 = move-exception
            defpackage.ws1.cancelConsumed(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.last(bad, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0087 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0072 -> B:25:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object lastIndexOf(defpackage.bad r7, java.lang.Object r8, defpackage.uy2 r9) {
        /*
            boolean r0 = r9 instanceof ct1.u
            if (r0 == 0) goto L13
            r0 = r9
            ct1$u r0 = (ct1.u) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ct1$u r0 = new ct1$u
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r7 = r0.e
            ls1 r7 = (defpackage.ls1) r7
            java.lang.Object r8 = r0.d
            bad r8 = (defpackage.bad) r8
            java.lang.Object r2 = r0.c
            gdd$f r2 = (gdd.f) r2
            java.lang.Object r4 = r0.b
            gdd$f r4 = (gdd.f) r4
            java.lang.Object r5 = r0.a
            defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3b
            goto L75
        L3b:
            r7 = move-exception
            goto La3
        L3e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L46:
            defpackage.opd.throwOnFailure(r9)
            gdd$f r9 = new gdd$f
            r9.<init>()
            r2 = -1
            r9.a = r2
            gdd$f r2 = new gdd$f
            r2.<init>()
            ls1 r4 = r7.iterator()     // Catch: java.lang.Throwable -> L9f
            r6 = r8
            r8 = r7
            r7 = r4
            r4 = r9
            r9 = r6
        L5f:
            r0.a = r9     // Catch: java.lang.Throwable -> L3b
            r0.b = r4     // Catch: java.lang.Throwable -> L3b
            r0.c = r2     // Catch: java.lang.Throwable -> L3b
            r0.d = r8     // Catch: java.lang.Throwable -> L3b
            r0.e = r7     // Catch: java.lang.Throwable -> L3b
            r0.m = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r5 = r7.hasNext(r0)     // Catch: java.lang.Throwable -> L3b
            if (r5 != r1) goto L72
            return r1
        L72:
            r6 = r5
            r5 = r9
            r9 = r6
        L75:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L92
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L3b
            boolean r9 = defpackage.t08.areEqual(r5, r9)     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L8b
            int r9 = r2.a     // Catch: java.lang.Throwable -> L3b
            r4.a = r9     // Catch: java.lang.Throwable -> L3b
        L8b:
            int r9 = r2.a     // Catch: java.lang.Throwable -> L3b
            int r9 = r9 + r3
            r2.a = r9     // Catch: java.lang.Throwable -> L3b
            r9 = r5
            goto L5f
        L92:
            u1h r7 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L3b
            r7 = 0
            defpackage.ws1.cancelConsumed(r8, r7)
            int r7 = r4.a
            java.lang.Integer r7 = defpackage.fb1.boxInt(r7)
            return r7
        L9f:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La3:
            throw r7     // Catch: java.lang.Throwable -> La4
        La4:
            r9 = move-exception
            defpackage.ws1.cancelConsumed(r8, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.lastIndexOf(bad, java.lang.Object, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0033, B:39:0x008f, B:41:0x0097), top: B:55:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008b -> B:39:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object lastOrNull(defpackage.bad r7, defpackage.uy2 r8) {
        /*
            boolean r0 = r8 instanceof ct1.v
            if (r0 == 0) goto L13
            r0 = r8
            ct1$v r0 = (ct1.v) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$v r0 = new ct1$v
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L51
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r7 = r0.c
            java.lang.Object r2 = r0.b
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r4 = r0.a
            bad r4 = (defpackage.bad) r4
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L37
            goto L8f
        L37:
            r7 = move-exception
            r2 = r4
            goto La4
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            java.lang.Object r7 = r0.b
            ls1 r7 = (defpackage.ls1) r7
            java.lang.Object r2 = r0.a
            bad r2 = (defpackage.bad) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L4f
            goto L69
        L4f:
            r7 = move-exception
            goto La4
        L51:
            defpackage.opd.throwOnFailure(r8)
            ls1 r8 = r7.iterator()     // Catch: java.lang.Throwable -> La1
            r0.a = r7     // Catch: java.lang.Throwable -> La1
            r0.b = r8     // Catch: java.lang.Throwable -> La1
            r0.e = r4     // Catch: java.lang.Throwable -> La1
            java.lang.Object r2 = r8.hasNext(r0)     // Catch: java.lang.Throwable -> La1
            if (r2 != r1) goto L65
            return r1
        L65:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L69:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L4f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L4f
            if (r8 != 0) goto L75
            defpackage.ws1.cancelConsumed(r2, r5)
            return r5
        L75:
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L4f
            r6 = r2
            r2 = r7
            r7 = r6
        L7c:
            r0.a = r7     // Catch: java.lang.Throwable -> La1
            r0.b = r2     // Catch: java.lang.Throwable -> La1
            r0.c = r8     // Catch: java.lang.Throwable -> La1
            r0.e = r3     // Catch: java.lang.Throwable -> La1
            java.lang.Object r4 = r2.hasNext(r0)     // Catch: java.lang.Throwable -> La1
            if (r4 != r1) goto L8b
            return r1
        L8b:
            r6 = r4
            r4 = r7
            r7 = r8
            r8 = r6
        L8f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L37
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L37
            if (r8 == 0) goto L9d
            java.lang.Object r8 = r2.next()     // Catch: java.lang.Throwable -> L37
            r7 = r4
            goto L7c
        L9d:
            defpackage.ws1.cancelConsumed(r4, r5)
            return r7
        La1:
            r8 = move-exception
            r2 = r7
            r7 = r8
        La4:
            throw r7     // Catch: java.lang.Throwable -> La5
        La5:
            r8 = move-exception
            defpackage.ws1.cancelConsumed(r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.lastOrNull(bad, uy2):java.lang.Object");
    }

    @dza
    @o1d
    public static final <E, R> bad<R> map(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new w(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad map$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return ws1.map(badVar, y03Var, wm6Var);
    }

    @dza
    @o1d
    public static final <E, R> bad<R> mapIndexed(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza an6<? super Integer, ? super E, ? super uy2<? super R>, ? extends Object> an6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new x(badVar, an6Var, null), 6, null);
    }

    public static /* synthetic */ bad mapIndexed$default(bad badVar, y03 y03Var, an6 an6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return ws1.mapIndexed(badVar, y03Var, an6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad mapIndexedNotNull(bad badVar, y03 y03Var, an6 an6Var) {
        return ws1.filterNotNull(ws1.mapIndexed(badVar, y03Var, an6Var));
    }

    public static /* synthetic */ bad mapIndexedNotNull$default(bad badVar, y03 y03Var, an6 an6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return mapIndexedNotNull(badVar, y03Var, an6Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad mapNotNull(bad badVar, y03 y03Var, wm6 wm6Var) {
        return ws1.filterNotNull(ws1.map(badVar, y03Var, wm6Var));
    }

    public static /* synthetic */ bad mapNotNull$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return mapNotNull(badVar, y03Var, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object maxWith(defpackage.bad r8, java.util.Comparator r9, defpackage.uy2 r10) {
        /*
            boolean r0 = r10 instanceof ct1.y
            if (r0 == 0) goto L13
            r0 = r10
            ct1$y r0 = (ct1.y) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ct1$y r0 = new ct1$y
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4c
            if (r2 != r3) goto L44
            java.lang.Object r8 = r0.d
            java.lang.Object r9 = r0.c
            ls1 r9 = (defpackage.ls1) r9
            java.lang.Object r2 = r0.b
            bad r2 = (defpackage.bad) r2
            java.lang.Object r4 = r0.a
            java.util.Comparator r4 = (java.util.Comparator) r4
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L40
            r7 = r0
            r0 = r8
            r8 = r2
        L3d:
            r2 = r7
            goto La3
        L40:
            r8 = move-exception
            r9 = r2
            goto Lc2
        L44:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4c:
            java.lang.Object r8 = r0.c
            ls1 r8 = (defpackage.ls1) r8
            java.lang.Object r9 = r0.b
            bad r9 = (defpackage.bad) r9
            java.lang.Object r2 = r0.a
            java.util.Comparator r2 = (java.util.Comparator) r2
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5c
            goto L7a
        L5c:
            r8 = move-exception
            goto Lc2
        L5f:
            defpackage.opd.throwOnFailure(r10)
            ls1 r10 = r8.iterator()     // Catch: java.lang.Throwable -> Lb9
            r0.a = r9     // Catch: java.lang.Throwable -> Lb9
            r0.b = r8     // Catch: java.lang.Throwable -> Lb9
            r0.c = r10     // Catch: java.lang.Throwable -> Lb9
            r0.f = r4     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r10.hasNext(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L75
            return r1
        L75:
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r2
            r2 = r7
        L7a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L5c
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r10 != 0) goto L86
            defpackage.ws1.cancelConsumed(r9, r5)
            return r5
        L86:
            java.lang.Object r10 = r8.next()     // Catch: java.lang.Throwable -> L5c
            r4 = r2
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r0.a = r4     // Catch: java.lang.Throwable -> Lb9
            r0.b = r8     // Catch: java.lang.Throwable -> Lb9
            r0.c = r9     // Catch: java.lang.Throwable -> Lb9
            r0.d = r10     // Catch: java.lang.Throwable -> Lb9
            r0.f = r3     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r9.hasNext(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L9f
            return r1
        L9f:
            r7 = r0
            r0 = r10
            r10 = r2
            goto L3d
        La3:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb9
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb9
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r4.compare(r0, r10)     // Catch: java.lang.Throwable -> Lb9
            if (r6 >= 0) goto Lb7
        Lb5:
            r0 = r2
            goto L8e
        Lb7:
            r10 = r0
            goto Lb5
        Lb9:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto Lc2
        Lbe:
            defpackage.ws1.cancelConsumed(r8, r5)
            return r0
        Lc2:
            throw r8     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r10 = move-exception
            defpackage.ws1.cancelConsumed(r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.maxWith(bad, java.util.Comparator, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object minWith(defpackage.bad r8, java.util.Comparator r9, defpackage.uy2 r10) {
        /*
            boolean r0 = r10 instanceof ct1.z
            if (r0 == 0) goto L13
            r0 = r10
            ct1$z r0 = (ct1.z) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            ct1$z r0 = new ct1$z
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.e
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4c
            if (r2 != r3) goto L44
            java.lang.Object r8 = r0.d
            java.lang.Object r9 = r0.c
            ls1 r9 = (defpackage.ls1) r9
            java.lang.Object r2 = r0.b
            bad r2 = (defpackage.bad) r2
            java.lang.Object r4 = r0.a
            java.util.Comparator r4 = (java.util.Comparator) r4
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L40
            r7 = r0
            r0 = r8
            r8 = r2
        L3d:
            r2 = r7
            goto La3
        L40:
            r8 = move-exception
            r9 = r2
            goto Lc2
        L44:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4c:
            java.lang.Object r8 = r0.c
            ls1 r8 = (defpackage.ls1) r8
            java.lang.Object r9 = r0.b
            bad r9 = (defpackage.bad) r9
            java.lang.Object r2 = r0.a
            java.util.Comparator r2 = (java.util.Comparator) r2
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5c
            goto L7a
        L5c:
            r8 = move-exception
            goto Lc2
        L5f:
            defpackage.opd.throwOnFailure(r10)
            ls1 r10 = r8.iterator()     // Catch: java.lang.Throwable -> Lb9
            r0.a = r9     // Catch: java.lang.Throwable -> Lb9
            r0.b = r8     // Catch: java.lang.Throwable -> Lb9
            r0.c = r10     // Catch: java.lang.Throwable -> Lb9
            r0.f = r4     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r10.hasNext(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L75
            return r1
        L75:
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r2
            r2 = r7
        L7a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L5c
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r10 != 0) goto L86
            defpackage.ws1.cancelConsumed(r9, r5)
            return r5
        L86:
            java.lang.Object r10 = r8.next()     // Catch: java.lang.Throwable -> L5c
            r4 = r2
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r0.a = r4     // Catch: java.lang.Throwable -> Lb9
            r0.b = r8     // Catch: java.lang.Throwable -> Lb9
            r0.c = r9     // Catch: java.lang.Throwable -> Lb9
            r0.d = r10     // Catch: java.lang.Throwable -> Lb9
            r0.f = r3     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r2 = r9.hasNext(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r2 != r1) goto L9f
            return r1
        L9f:
            r7 = r0
            r0 = r10
            r10 = r2
            goto L3d
        La3:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lb9
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lb9
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r4.compare(r0, r10)     // Catch: java.lang.Throwable -> Lb9
            if (r6 <= 0) goto Lb7
        Lb5:
            r0 = r2
            goto L8e
        Lb7:
            r10 = r0
            goto Lb5
        Lb9:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto Lc2
        Lbe:
            defpackage.ws1.cancelConsumed(r8, r5)
            return r0
        Lc2:
            throw r8     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r10 = move-exception
            defpackage.ws1.cancelConsumed(r9, r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.minWith(bad, java.util.Comparator, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object none(bad badVar, uy2 uy2Var) {
        a0 a0Var;
        if (uy2Var instanceof a0) {
            a0Var = (a0) uy2Var;
            int i2 = a0Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a0Var.c = i2 - Integer.MIN_VALUE;
            } else {
                a0Var = new a0(uy2Var);
            }
        } else {
            a0Var = new a0(uy2Var);
        }
        Object objHasNext = a0Var.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = a0Var.c;
        try {
            if (i3 == 0) {
                opd.throwOnFailure(objHasNext);
                ls1 it = badVar.iterator();
                a0Var.a = badVar;
                a0Var.c = 1;
                objHasNext = it.hasNext(a0Var);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                badVar = (bad) a0Var.a;
                opd.throwOnFailure(objHasNext);
            }
            Boolean boolBoxBoolean = fb1.boxBoolean(!((Boolean) objHasNext).booleanValue());
            ws1.cancelConsumed(badVar, null);
            return boolBoxBoolean;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ws1.cancelConsumed(badVar, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object single(bad badVar, uy2 uy2Var) {
        c0 c0Var;
        bad badVar2;
        Throwable th;
        ls1 ls1Var;
        Object next;
        Object objHasNext;
        bad badVar3;
        Object obj;
        if (uy2Var instanceof c0) {
            c0Var = (c0) uy2Var;
            int i2 = c0Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0Var.d = i2 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(uy2Var);
            }
        } else {
            c0Var = new c0(uy2Var);
        }
        Object obj2 = c0Var.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = c0Var.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj2);
            try {
                ls1 it = badVar.iterator();
                c0Var.a = badVar;
                c0Var.b = it;
                c0Var.d = 1;
                Object objHasNext2 = it.hasNext(c0Var);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                badVar2 = badVar;
                ls1Var = it;
                obj2 = objHasNext2;
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                next = ls1Var.next();
                c0Var.a = badVar2;
                c0Var.b = next;
                c0Var.d = 2;
                objHasNext = ls1Var.hasNext(c0Var);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                badVar3 = badVar2;
                obj2 = objHasNext;
                obj = next;
            } catch (Throwable th2) {
                badVar2 = badVar;
                th = th2;
                throw th;
            }
        } else if (i3 == 1) {
            ls1Var = (ls1) c0Var.b;
            badVar2 = (bad) c0Var.a;
            try {
                opd.throwOnFailure(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                next = ls1Var.next();
                c0Var.a = badVar2;
                c0Var.b = next;
                c0Var.d = 2;
                objHasNext = ls1Var.hasNext(c0Var);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                badVar3 = badVar2;
                obj2 = objHasNext;
                obj = next;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c0Var.b;
            badVar3 = (bad) c0Var.a;
            try {
                opd.throwOnFailure(obj2);
            } catch (Throwable th4) {
                th = th4;
                badVar2 = badVar3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    ws1.cancelConsumed(badVar2, th);
                    throw th5;
                }
            }
        }
        if (((Boolean) obj2).booleanValue()) {
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        ws1.cancelConsumed(badVar3, null);
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ Object singleOrNull(bad badVar, uy2 uy2Var) {
        d0 d0Var;
        bad badVar2;
        Throwable th;
        ls1 ls1Var;
        bad badVar3;
        Object obj;
        if (uy2Var instanceof d0) {
            d0Var = (d0) uy2Var;
            int i2 = d0Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d0Var.d = i2 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(uy2Var);
            }
        } else {
            d0Var = new d0(uy2Var);
        }
        Object obj2 = d0Var.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = d0Var.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj2);
            try {
                ls1 it = badVar.iterator();
                d0Var.a = badVar;
                d0Var.b = it;
                d0Var.d = 1;
                Object objHasNext = it.hasNext(d0Var);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                badVar2 = badVar;
                ls1Var = it;
                obj2 = objHasNext;
            } catch (Throwable th2) {
                badVar2 = badVar;
                th = th2;
                throw th;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = d0Var.b;
                badVar3 = (bad) d0Var.a;
                try {
                    opd.throwOnFailure(obj2);
                    if (((Boolean) obj2).booleanValue()) {
                        ws1.cancelConsumed(badVar3, null);
                        return null;
                    }
                    ws1.cancelConsumed(badVar3, null);
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    badVar2 = badVar3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        ws1.cancelConsumed(badVar2, th);
                        throw th4;
                    }
                }
            }
            ls1Var = (ls1) d0Var.b;
            badVar2 = (bad) d0Var.a;
            try {
                opd.throwOnFailure(obj2);
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        }
        if (!((Boolean) obj2).booleanValue()) {
            ws1.cancelConsumed(badVar2, null);
            return null;
        }
        Object next = ls1Var.next();
        d0Var.a = badVar2;
        d0Var.b = next;
        d0Var.d = 2;
        Object objHasNext2 = ls1Var.hasNext(d0Var);
        if (objHasNext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        badVar3 = badVar2;
        obj2 = objHasNext2;
        obj = next;
        if (((Boolean) obj2).booleanValue()) {
            ws1.cancelConsumed(badVar3, null);
            return null;
        }
        ws1.cancelConsumed(badVar3, null);
        return obj;
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad take(bad badVar, int i2, y03 y03Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new e0(i2, badVar, null), 6, null);
    }

    public static /* synthetic */ bad take$default(bad badVar, int i2, y03 y03Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            y03Var = g84.getUnconfined();
        }
        return take(badVar, i2, y03Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad takeWhile(bad badVar, y03 y03Var, wm6 wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new f0(badVar, wm6Var, null), 6, null);
    }

    public static /* synthetic */ bad takeWhile$default(bad badVar, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return takeWhile(badVar, y03Var, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:20:0x0051), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, pfe] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends pfe<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [bad] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [bad, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    @defpackage.o1d
    public static final <E, C extends defpackage.pfe<? super E>> java.lang.Object toChannel(@defpackage.dza defpackage.bad<? extends E> r6, @defpackage.dza C r7, @defpackage.dza defpackage.uy2<? super C> r8) {
        /*
            boolean r0 = r8 instanceof ct1.g0
            if (r0 == 0) goto L13
            r0 = r8
            ct1$g0 r0 = (ct1.g0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$g0 r0 = new ct1$g0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L55
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            pfe r2 = (defpackage.pfe) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3b
        L37:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L5c
        L3b:
            r6 = move-exception
            goto L96
        L3d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L45:
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            pfe r2 = (defpackage.pfe) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3b
            goto L70
        L55:
            defpackage.opd.throwOnFailure(r8)
            ls1 r8 = r6.iterator()     // Catch: java.lang.Throwable -> L92
        L5c:
            r0.a = r7     // Catch: java.lang.Throwable -> L92
            r0.b = r6     // Catch: java.lang.Throwable -> L92
            r0.c = r8     // Catch: java.lang.Throwable -> L92
            r0.e = r4     // Catch: java.lang.Throwable -> L92
            java.lang.Object r2 = r8.hasNext(r0)     // Catch: java.lang.Throwable -> L92
            if (r2 != r1) goto L6b
            return r1
        L6b:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L70:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L3b
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L3b
            r0.a = r2     // Catch: java.lang.Throwable -> L3b
            r0.b = r7     // Catch: java.lang.Throwable -> L3b
            r0.c = r6     // Catch: java.lang.Throwable -> L3b
            r0.e = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r8 = r2.send(r8, r0)     // Catch: java.lang.Throwable -> L3b
            if (r8 != r1) goto L37
            return r1
        L8b:
            u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L3b
            r6 = 0
            defpackage.ws1.cancelConsumed(r7, r6)
            return r2
        L92:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L96:
            throw r6     // Catch: java.lang.Throwable -> L97
        L97:
            r8 = move-exception
            defpackage.ws1.cancelConsumed(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.toChannel(bad, pfe, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    @defpackage.o1d
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object toCollection(@defpackage.dza defpackage.bad<? extends E> r5, @defpackage.dza C r6, @defpackage.dza defpackage.uy2<? super C> r7) {
        /*
            boolean r0 = r7 instanceof ct1.h0
            if (r0 == 0) goto L13
            r0 = r7
            ct1$h0 r0 = (ct1.h0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$h0 r0 = new ct1$h0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.c
            ls1 r5 = (defpackage.ls1) r5
            java.lang.Object r6 = r0.b
            bad r6 = (defpackage.bad) r6
            java.lang.Object r2 = r0.a
            java.util.Collection r2 = (java.util.Collection) r2
            defpackage.opd.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r5 = move-exception
            goto L78
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            defpackage.opd.throwOnFailure(r7)
            ls1 r7 = r5.iterator()     // Catch: java.lang.Throwable -> L74
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4a:
            r0.a = r7     // Catch: java.lang.Throwable -> L35
            r0.b = r6     // Catch: java.lang.Throwable -> L35
            r0.c = r5     // Catch: java.lang.Throwable -> L35
            r0.e = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r5.hasNext(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r4 = r2
            r2 = r7
            r7 = r4
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L35
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L35
            r2.add(r7)     // Catch: java.lang.Throwable -> L35
            r7 = r2
            goto L4a
        L6d:
            u1h r5 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L35
            r5 = 0
            defpackage.ws1.cancelConsumed(r6, r5)
            return r2
        L74:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L78:
            throw r5     // Catch: java.lang.Throwable -> L79
        L79:
            r7 = move-exception
            defpackage.ws1.cancelConsumed(r6, r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.toCollection(bad, java.util.Collection, uy2):java.lang.Object");
    }

    @k1b
    @o1d
    public static final <E> Object toMutableSet(@dza bad<? extends E> badVar, @dza uy2<? super Set<E>> uy2Var) {
        return ws1.toCollection(badVar, new LinkedHashSet(), uy2Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ bad withIndex(bad badVar, y03 y03Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumes(badVar), new j0(badVar, null), 6, null);
    }

    public static /* synthetic */ bad withIndex$default(bad badVar, y03 y03Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = g84.getUnconfined();
        }
        return withIndex(badVar, y03Var);
    }

    public static /* synthetic */ bad zip$default(bad badVar, bad badVar2, y03 y03Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            y03Var = g84.getUnconfined();
        }
        return ws1.zip(badVar, badVar2, y03Var, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    @defpackage.o1d
    public static final <K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object toMap(@defpackage.dza defpackage.bad<? extends defpackage.zvb<? extends K, ? extends V>> r6, @defpackage.dza M r7, @defpackage.dza defpackage.uy2<? super M> r8) {
        /*
            boolean r0 = r8 instanceof ct1.i0
            if (r0 == 0) goto L13
            r0 = r8
            ct1$i0 r0 = (ct1.i0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$i0 r0 = new ct1$i0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            java.util.Map r2 = (java.util.Map) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L35
            goto L5c
        L35:
            r6 = move-exception
            goto L82
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            defpackage.opd.throwOnFailure(r8)
            ls1 r8 = r6.iterator()     // Catch: java.lang.Throwable -> L7e
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L4a:
            r0.a = r8     // Catch: java.lang.Throwable -> L35
            r0.b = r7     // Catch: java.lang.Throwable -> L35
            r0.c = r6     // Catch: java.lang.Throwable -> L35
            r0.e = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r6.hasNext(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L59
            return r1
        L59:
            r5 = r2
            r2 = r8
            r8 = r5
        L5c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L35
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r8 == 0) goto L77
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L35
            zvb r8 = (defpackage.zvb) r8     // Catch: java.lang.Throwable -> L35
            java.lang.Object r4 = r8.getFirst()     // Catch: java.lang.Throwable -> L35
            java.lang.Object r8 = r8.getSecond()     // Catch: java.lang.Throwable -> L35
            r2.put(r4, r8)     // Catch: java.lang.Throwable -> L35
            r8 = r2
            goto L4a
        L77:
            u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L35
            r6 = 0
            defpackage.ws1.cancelConsumed(r7, r6)
            return r2
        L7e:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L82:
            throw r6     // Catch: java.lang.Throwable -> L83
        L83:
            r8 = move-exception
            defpackage.ws1.cancelConsumed(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.toMap(bad, java.util.Map, uy2):java.lang.Object");
    }

    @dza
    @o1d
    public static final <E, R, V> bad<V> zip(@dza bad<? extends E> badVar, @dza bad<? extends R> badVar2, @dza y03 y03Var, @dza wm6<? super E, ? super R, ? extends V> wm6Var) {
        return uvc.produce$default(ev6.a, y03Var, 0, null, ws1.consumesAll(badVar, badVar2), new k0(badVar2, badVar, wm6Var, null), 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0034, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:36:0x008f, B:20:0x004f), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0034, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:36:0x008f, B:20:0x004f), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x008f A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0034, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:36:0x008f, B:20:0x004f), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, pfe] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v0, types: [bad] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [pfe] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [bad] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [bad, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007a -> B:35:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0088 -> B:35:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.qz3(level = defpackage.uz3.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ java.lang.Object filterNotNullTo(defpackage.bad r6, defpackage.pfe r7, defpackage.uy2 r8) {
        /*
            boolean r0 = r8 instanceof ct1.o
            if (r0 == 0) goto L13
            r0 = r8
            ct1$o r0 = (ct1.o) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            ct1$o r0 = new ct1$o
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.d
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            pfe r2 = (defpackage.pfe) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L38
            goto L8b
        L38:
            r6 = move-exception
            goto L9a
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            java.lang.Object r6 = r0.c
            ls1 r6 = (defpackage.ls1) r6
            java.lang.Object r7 = r0.b
            bad r7 = (defpackage.bad) r7
            java.lang.Object r2 = r0.a
            pfe r2 = (defpackage.pfe) r2
            defpackage.opd.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L38
            goto L6e
        L53:
            defpackage.opd.throwOnFailure(r8)
            ls1 r8 = r6.iterator()     // Catch: java.lang.Throwable -> L96
        L5a:
            r0.a = r7     // Catch: java.lang.Throwable -> L96
            r0.b = r6     // Catch: java.lang.Throwable -> L96
            r0.c = r8     // Catch: java.lang.Throwable -> L96
            r0.e = r4     // Catch: java.lang.Throwable -> L96
            java.lang.Object r2 = r8.hasNext(r0)     // Catch: java.lang.Throwable -> L96
            if (r2 != r1) goto L69
            return r1
        L69:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L6e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L38
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r8 == 0) goto L8f
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L38
            if (r8 == 0) goto L8b
            r0.a = r2     // Catch: java.lang.Throwable -> L38
            r0.b = r7     // Catch: java.lang.Throwable -> L38
            r0.c = r6     // Catch: java.lang.Throwable -> L38
            r0.e = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r8 = r2.send(r8, r0)     // Catch: java.lang.Throwable -> L38
            if (r8 != r1) goto L8b
            return r1
        L8b:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L5a
        L8f:
            u1h r6 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L38
            r6 = 0
            defpackage.ws1.cancelConsumed(r7, r6)
            return r2
        L96:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L9a:
            throw r6     // Catch: java.lang.Throwable -> L9b
        L9b:
            r8 = move-exception
            defpackage.ws1.cancelConsumed(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.filterNotNullTo(bad, pfe, uy2):java.lang.Object");
    }
}
