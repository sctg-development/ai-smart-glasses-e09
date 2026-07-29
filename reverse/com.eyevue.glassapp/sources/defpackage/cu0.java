package defpackage;

import android.view.KeyEvent;
import com.watchfun.voicenotes.manager.voicenotes.RecordingService;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,343:1\n1223#2,6:344\n1223#2,6:350\n1223#2,6:356\n1223#2,6:362\n1223#2,6:369\n77#3:368\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt\n*L\n133#1:344,6\n134#1:350,6\n145#1:356,6\n151#1:362,6\n313#1:369,6\n312#1:368\n*E\n"})
public final class cu0 {
    public static final long a = 1500;
    public static final char b = 8226;

    @si3(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1", f = "BasicSecureTextField.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ hbe b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(hbe hbeVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = hbeVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                hbe hbeVar = this.b;
                this.a = 1;
                if (hbeVar.observeHideEvents(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", f = "BasicSecureTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ hbe c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, hbe hbeVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.b = z;
            this.c = hbeVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            if (!this.b) {
                this.c.getPasswordInputTransformation().hide();
            }
            return u1h.a;
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ ef8 C;
        public final /* synthetic */ ye8 F;
        public final /* synthetic */ wm6<cz3, dm6<d5g>, u1h> H;
        public final /* synthetic */ voa L;
        public final /* synthetic */ qc1 M;
        public final /* synthetic */ w42 N;
        public final /* synthetic */ k2g Q;
        public final /* synthetic */ s3g a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ nr7 e;
        public final /* synthetic */ hbe f;
        public final /* synthetic */ s6g m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(s3g s3gVar, androidx.compose.ui.e eVar, boolean z, boolean z2, nr7 nr7Var, hbe hbeVar, s6g s6gVar, ef8 ef8Var, ye8 ye8Var, wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var, voa voaVar, qc1 qc1Var, w42 w42Var, k2g k2gVar) {
            super(2);
            this.a = s3gVar;
            this.b = eVar;
            this.c = z;
            this.d = z2;
            this.e = nr7Var;
            this.f = hbeVar;
            this.m = s6gVar;
            this.C = ef8Var;
            this.F = ye8Var;
            this.H = wm6Var;
            this.L = voaVar;
            this.M = qc1Var;
            this.N = w42Var;
            this.Q = k2gVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2023988909, i, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:177)");
            }
            eu0.BasicTextField(this.a, this.b, this.c, false, this.d ? cu0.then(this.e, this.f.getPasswordInputTransformation()) : this.e, this.m, this.C, this.F, a3g.c.b, this.H, this.L, this.M, this.N, null, this.Q, null, true, jm2Var, 100666368, 1572864, 40960);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ wm6<cz3, dm6<d5g>, u1h> C;
        public final /* synthetic */ voa F;
        public final /* synthetic */ qc1 H;
        public final /* synthetic */ k2g L;
        public final /* synthetic */ int M;
        public final /* synthetic */ char N;
        public final /* synthetic */ int Q;
        public final /* synthetic */ int X;
        public final /* synthetic */ int Y;
        public final /* synthetic */ s3g a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ nr7 d;
        public final /* synthetic */ s6g e;
        public final /* synthetic */ ef8 f;
        public final /* synthetic */ ye8 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(s3g s3gVar, androidx.compose.ui.e eVar, boolean z, nr7 nr7Var, s6g s6gVar, ef8 ef8Var, ye8 ye8Var, wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var, voa voaVar, qc1 qc1Var, k2g k2gVar, int i, char c, int i2, int i3, int i4) {
            super(2);
            this.a = s3gVar;
            this.b = eVar;
            this.c = z;
            this.d = nr7Var;
            this.e = s6gVar;
            this.f = ef8Var;
            this.m = ye8Var;
            this.C = wm6Var;
            this.F = voaVar;
            this.H = qc1Var;
            this.L = k2gVar;
            this.M = i;
            this.N = c;
            this.Q = i2;
            this.X = i3;
            this.Y = i4;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cu0.m1093BasicSecureTextFieldJb9bMDk(this.a, this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, jm2Var, oad.updateChangedFlags(this.Q | 1), oad.updateChangedFlags(this.X), this.Y);
        }
    }

    public static final class e extends ah8 implements gm6<dfe, u1h> {
        public static final e a = new e();

        public static final class a extends ah8 implements dm6<Boolean> {
            public static final a a = new a();

            public a() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        }

        public static final class b extends ah8 implements dm6<Boolean> {
            public static final b a = new b();

            public b() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        }

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.password(dfeVar);
            afe.copyText$default(dfeVar, null, a.a, 1, null);
            afe.cutText$default(dfeVar, null, b.a, 1, null);
        }
    }

    @p9f({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,343:1\n71#2:344\n68#2,6:345\n74#2:379\n78#2:383\n78#3,6:351\n85#3,4:366\n89#3,2:376\n93#3:382\n368#4,9:357\n377#4:378\n378#4,2:380\n4032#5,6:370\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt$DisableCutCopy$1\n*L\n333#1:344\n333#1:345,6\n333#1:379\n333#1:383\n333#1:351,6\n333#1:366,4\n333#1:376,2\n333#1:382\n333#1:357,9\n333#1:378\n333#1:380,2\n333#1:370,6\n*E\n"})
    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ wm6<jm2, Integer, u1h> a;

        public static final class a extends ah8 implements gm6<sd8, Boolean> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
                return m1094invokeZmokQxo(sd8Var.m4330unboximpl());
            }

            @dza
            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m1094invokeZmokQxo(@dza KeyEvent keyEvent) {
                pd8 pd8VarMo2168mapZmokQxo = je8.getPlatformDefaultKeyMapping().mo2168mapZmokQxo(keyEvent);
                return Boolean.valueOf(pd8VarMo2168mapZmokQxo == pd8.COPY || pd8VarMo2168mapZmokQxo == pd8.CUT);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(2);
            this.a = wm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1448819882, i, -1, "androidx.compose.foundation.text.DisableCutCopy.<anonymous> (BasicSecureTextField.kt:332)");
            }
            androidx.compose.ui.e eVarOnPreviewKeyEvent = androidx.compose.ui.input.key.a.onPreviewKeyEvent(androidx.compose.ui.e.m0, a.a);
            wm6<jm2, Integer, u1h> wm6Var = this.a;
            iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
            wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVarOnPreviewKeyEvent);
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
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
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.e.a;
            wm6Var.invoke(jm2Var, 0);
            jm2Var.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ wm6<jm2, Integer, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = wm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cu0.DisableCutCopy(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class h implements u6g {
        public final /* synthetic */ u6g a;
        public final /* synthetic */ u6g b;

        public h(u6g u6gVar) {
            this.b = u6gVar;
            this.a = u6gVar;
        }

        @Override // defpackage.u6g
        @dza
        public x6g getStatus() {
            return this.a.getStatus();
        }

        @Override // defpackage.u6g
        public void hide() {
            this.a.hide();
        }

        @Override // defpackage.u6g
        public void showMenu(@dza ocd ocdVar, @k1b dm6<u1h> dm6Var, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b dm6<u1h> dm6Var4) {
            this.b.showMenu(ocdVar, null, dm6Var2, null, dm6Var4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:118:0x0153  */
    /* JADX WARN: Code duplicated, block: B:120:0x0158  */
    /* JADX WARN: Code duplicated, block: B:123:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0163  */
    /* JADX WARN: Code duplicated, block: B:127:0x0169  */
    /* JADX WARN: Code duplicated, block: B:129:0x016f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0172  */
    /* JADX WARN: Code duplicated, block: B:134:0x017b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0180  */
    /* JADX WARN: Code duplicated, block: B:138:0x0184  */
    /* JADX WARN: Code duplicated, block: B:141:0x018d  */
    /* JADX WARN: Code duplicated, block: B:145:0x019b  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:174:0x0203  */
    /* JADX WARN: Code duplicated, block: B:175:0x0205  */
    /* JADX WARN: Code duplicated, block: B:177:0x0209  */
    /* JADX WARN: Code duplicated, block: B:178:0x0217  */
    /* JADX WARN: Code duplicated, block: B:180:0x021d  */
    /* JADX WARN: Code duplicated, block: B:181:0x021f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0223  */
    /* JADX WARN: Code duplicated, block: B:184:0x022a  */
    /* JADX WARN: Code duplicated, block: B:186:0x022e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0231  */
    /* JADX WARN: Code duplicated, block: B:190:0x0239  */
    /* JADX WARN: Code duplicated, block: B:193:0x0259  */
    /* JADX WARN: Code duplicated, block: B:196:0x026f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0275  */
    /* JADX WARN: Code duplicated, block: B:201:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:208:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:211:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:213:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:215:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:216:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:218:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:223:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:224:0x0304  */
    /* JADX WARN: Code duplicated, block: B:227:0x033d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0355  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @rk2
    /* JADX INFO: renamed from: BasicSecureTextField-Jb9bMDk, reason: not valid java name */
    public static final void m1093BasicSecureTextFieldJb9bMDk(@dza s3g s3gVar, @k1b androidx.compose.ui.e eVar, boolean z, @k1b nr7 nr7Var, @k1b s6g s6gVar, @k1b ef8 ef8Var, @k1b ye8 ye8Var, @k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var, @k1b voa voaVar, @k1b qc1 qc1Var, @k1b k2g k2gVar, int i, char c2, @k1b jm2 jm2Var, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean zChangedInstance;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        androidx.compose.ui.e eVar2;
        boolean z2;
        nr7 nr7Var2;
        s6g s6gVar2;
        ef8 secureTextField$foundation_release;
        ye8 ye8Var2;
        wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var2;
        voa voaVar2;
        qc1 p8fVar;
        k2g k2gVar2;
        int iM4632getRevealLastTypedvTwcZD0;
        char c3;
        final bff bffVarRememberUpdatedState;
        Object objRememberedValue;
        jm2.a aVar;
        hbe hbeVar;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        u5g.a aVar2;
        boolean zM4627equalsimpl0;
        boolean zChanged;
        Object objRememberedValue3;
        boolean z3;
        Object objRememberedValue4;
        w42 codepointTransformation;
        androidx.compose.ui.e focusChangeModifier;
        char c4;
        int i29;
        wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var3;
        voa voaVar3;
        qc1 qc1Var2;
        k2g k2gVar3;
        nr7 nr7Var3;
        s6g s6gVar3;
        ef8 ef8Var2;
        boolean z4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1399310985);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (jm2VarStartRestartGroup.changed(s3gVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i30 = i4 & 2;
        if (i30 == 0) {
            if ((i2 & 48) == 0) {
                i5 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i2 & 384) == 0) {
                    if (jm2VarStartRestartGroup.changed(z)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        if (jm2VarStartRestartGroup.changed(nr7Var)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            if (jm2VarStartRestartGroup.changed(s6gVar)) {
                                i11 = 16384;
                            } else {
                                i11 = 8192;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 32;
                        if (i12 != 0) {
                            i5 |= androidx.profileinstaller.d.c.k;
                        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(ef8Var)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        i14 = i4 & 64;
                        if (i14 != 0) {
                            i5 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changed(ye8Var)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i5 |= i15;
                        }
                        i16 = i4 & 128;
                        if (i16 != 0) {
                            i5 |= RecordingService.f;
                        } else if ((i2 & RecordingService.f) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i5 |= i17;
                        }
                        i18 = i4 & 256;
                        if (i18 != 0) {
                            i5 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (jm2VarStartRestartGroup.changed(voaVar)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i5 |= i19;
                        }
                        i20 = i4 & 512;
                        if (i20 != 0) {
                            i5 |= 805306368;
                        } else if ((i2 & 805306368) == 0) {
                            if (jm2VarStartRestartGroup.changed(qc1Var)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i5 |= i21;
                        }
                        i22 = i4 & 1024;
                        if (i22 != 0) {
                            i23 = i3 | 6;
                        } else if ((i3 & 6) == 0) {
                            if ((i3 & 8) == 0) {
                                zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                            } else {
                                zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                            }
                            if (zChangedInstance) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i3 | i24;
                        } else {
                            i23 = i3;
                        }
                        i25 = i4 & 2048;
                        if (i25 != 0) {
                            i23 |= 48;
                        } else if ((i3 & 48) == 0) {
                            if (jm2VarStartRestartGroup.changed(i)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                        i27 = i23;
                        i28 = i4 & 4096;
                        if (i28 != 0) {
                            if ((i3 & 384) == 0) {
                                i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                            }
                            if ((i5 & 306783379) != 306783378 && (i27 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
                                jm2VarStartRestartGroup.skipToGroupEnd();
                                eVar2 = eVar;
                                z4 = z;
                                nr7Var3 = nr7Var;
                                s6gVar3 = s6gVar;
                                ef8Var2 = ef8Var;
                                ye8Var2 = ye8Var;
                                wm6Var3 = wm6Var;
                                voaVar3 = voaVar;
                                qc1Var2 = qc1Var;
                                k2gVar3 = k2gVar;
                                i29 = i;
                                c4 = c2;
                            } else {
                                if (i30 != 0) {
                                    eVar2 = androidx.compose.ui.e.m0;
                                } else {
                                    eVar2 = eVar;
                                }
                                if (i6 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = z;
                                }
                                if (i8 != 0) {
                                    nr7Var2 = null;
                                } else {
                                    nr7Var2 = nr7Var;
                                }
                                if (i10 != 0) {
                                    s6gVar2 = s6g.d.getDefault();
                                } else {
                                    s6gVar2 = s6gVar;
                                }
                                if (i12 != 0) {
                                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                                } else {
                                    secureTextField$foundation_release = ef8Var;
                                }
                                if (i14 != 0) {
                                    ye8Var2 = null;
                                } else {
                                    ye8Var2 = ye8Var;
                                }
                                if (i16 != 0) {
                                    wm6Var2 = null;
                                } else {
                                    wm6Var2 = wm6Var;
                                }
                                if (i18 != 0) {
                                    voaVar2 = null;
                                } else {
                                    voaVar2 = voaVar;
                                }
                                if (i20 != 0) {
                                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                                } else {
                                    p8fVar = qc1Var;
                                }
                                if (i22 != 0) {
                                    k2gVar2 = null;
                                } else {
                                    k2gVar2 = k2gVar;
                                }
                                if (i25 != 0) {
                                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                                } else {
                                    iM4632getRevealLastTypedvTwcZD0 = i;
                                }
                                if (i28 != 0) {
                                    c3 = 8226;
                                } else {
                                    c3 = c2;
                                }
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                                }
                                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                                aVar = jm2.a;
                                if (objRememberedValue == aVar.getEmpty()) {
                                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                hbeVar = (hbe) objRememberedValue;
                                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                                char c5 = c3;
                                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue2 == aVar.getEmpty()) {
                                    objRememberedValue2 = new a(hbeVar, null);
                                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                                aVar2 = u5g.b;
                                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                                Boolean boolValueOf = Boolean.valueOf(zM4627equalsimpl0);
                                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                                if (zChanged || objRememberedValue3 == aVar.getEmpty()) {
                                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                dp4.LaunchedEffect(boolValueOf, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                                z3 = (i27 & 112) == 32;
                                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                                if (z3 || objRememberedValue4 == aVar.getEmpty()) {
                                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                        codepointTransformation = hbeVar.getCodepointTransformation();
                                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                        codepointTransformation = new w42() { // from class: bu0
                                            @Override // defpackage.w42
                                            public final int transform(int i31, int i32) {
                                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                            }
                                        };
                                    } else {
                                        codepointTransformation = null;
                                    }
                                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                    objRememberedValue4 = codepointTransformation;
                                }
                                w42 w42Var = (w42) objRememberedValue4;
                                androidx.compose.ui.e eVarSemantics = pee.semantics(eVar2, true, e.a);
                                if (zM4627equalsimpl0) {
                                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                                } else {
                                    focusChangeModifier = androidx.compose.ui.e.m0;
                                }
                                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                                if (qm2.isTraceInProgress()) {
                                    qm2.traceEventEnd();
                                }
                                c4 = c5;
                                i29 = iM4632getRevealLastTypedvTwcZD0;
                                wm6Var3 = wm6Var2;
                                voaVar3 = voaVar2;
                                qc1Var2 = p8fVar;
                                k2gVar3 = k2gVar2;
                                nr7Var3 = nr7Var2;
                                s6gVar3 = s6gVar2;
                                ef8Var2 = secureTextField$foundation_release;
                                z4 = z2;
                            }
                            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                            if (i8eVarEndRestartGroup != null) {
                                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                            }
                        }
                        i27 |= 384;
                        if ((i5 & 306783379) != 306783378) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c6 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf2 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf2, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var2 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics2 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics2.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var2, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c6;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c7 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf3 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf3, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var3 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics3 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics3.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var3, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c7;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                        }
                    }
                    i5 |= CpioConstants.C_ISBLK;
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(ef8Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(ye8Var)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 128;
                    if (i16 != 0) {
                        i5 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 256;
                    if (i18 != 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(voaVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if ((i3 & 8) == 0) {
                            zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                        } else {
                            zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                        }
                        if (zChangedInstance) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        if ((i3 & 384) == 0) {
                            i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c8 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf4 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf4, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var4 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics4 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics4.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var4, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c8;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c9 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf5 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf5, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var5 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics5 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics5.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var5, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c9;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                        }
                    }
                    i27 |= 384;
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c10 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf6 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf6, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var6 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics6 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics6.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var6, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c10;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c11 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf7 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf7, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var7 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics7 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics7.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var7, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c11;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i5 |= gu1.l;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(s6gVar)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(ef8Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(ye8Var)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 128;
                    if (i16 != 0) {
                        i5 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 256;
                    if (i18 != 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(voaVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if ((i3 & 8) == 0) {
                            zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                        } else {
                            zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                        }
                        if (zChangedInstance) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        if ((i3 & 384) == 0) {
                            i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c12 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf8 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf8, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var8 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics8 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics8.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var8, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c12;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c13 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf9 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf9, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var9 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics9 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics9.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var9, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c13;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                        }
                    }
                    i27 |= 384;
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c14 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf10 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf10, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var10 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics10 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics10.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var10, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c14;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c15 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf11 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf11, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var11 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics11 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c15;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i5 |= CpioConstants.C_ISBLK;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c16 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf12 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf12, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var12 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics12 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics12.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var12, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c16;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c17 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf13 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf13, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var13 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics13 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics13.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var13, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c17;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c18 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf14 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf14, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var14 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics14 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics14.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var14, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c18;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c19 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf15 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf15, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var15 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics15 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics15.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var15, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c19;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= 384;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & gu1.l) == 0) {
                    if (jm2VarStartRestartGroup.changed(nr7Var)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(s6gVar)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(ef8Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(ye8Var)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 128;
                    if (i16 != 0) {
                        i5 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 256;
                    if (i18 != 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(voaVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if ((i3 & 8) == 0) {
                            zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                        } else {
                            zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                        }
                        if (zChangedInstance) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        if ((i3 & 384) == 0) {
                            i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c110 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf16 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf16, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var16 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics16 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics16.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var16, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c110;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c111 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf17 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf17, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var17 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics17 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics17.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var17, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c111;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                        }
                    }
                    i27 |= 384;
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c112 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf18 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf18, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var18 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics18 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics18.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var18, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c112;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c113 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf19 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf19, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var19 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics19 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics19.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var19, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c113;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i5 |= CpioConstants.C_ISBLK;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c114 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf110 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf110, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var110 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics110 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics110.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var110, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c114;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c115 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf111 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf111, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var111 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics111 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c115;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c116 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf112 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf112, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var112 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics112 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics112.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var112, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c116;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c117 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf113 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf113, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var113 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics113 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics113.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var113, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c117;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= gu1.l;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(s6gVar)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c118 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf114 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf114, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var114 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics114 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics114.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var114, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c118;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c119 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf115 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf115, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var115 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics115 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics115.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var115, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c119;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1110 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf116 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf116, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var116 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics116 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics116.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var116, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1110;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1111 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf117 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf117, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var117 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics117 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics117.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var117, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1111;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= CpioConstants.C_ISBLK;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(ef8Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(ye8Var)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(voaVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i5 |= i19;
            }
            i20 = i4 & 512;
            if (i20 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i5 |= i21;
            }
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if ((i3 & 8) == 0) {
                    zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                } else {
                    zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                }
                if (zChangedInstance) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                if ((i3 & 384) == 0) {
                    i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                }
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1112 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf118 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf118, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var118 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics118 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics118.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var118, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1112;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1113 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf119 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf119, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var119 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics119 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics119.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var119, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1113;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i27 |= 384;
            if ((i5 & 306783379) != 306783378) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1114 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf1110 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf1110, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var1110 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics1110 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1110.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1110, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1114;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1115 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf1111 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf1111, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var1111 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics1111 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1111.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1111, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1115;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i2 & 384) == 0) {
                if (jm2VarStartRestartGroup.changed(z)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i2 & gu1.l) == 0) {
                    if (jm2VarStartRestartGroup.changed(nr7Var)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changed(s6gVar)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= androidx.profileinstaller.d.c.k;
                    } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(ef8Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    i14 = i4 & 64;
                    if (i14 != 0) {
                        i5 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changed(ye8Var)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i5 |= i15;
                    }
                    i16 = i4 & 128;
                    if (i16 != 0) {
                        i5 |= RecordingService.f;
                    } else if ((i2 & RecordingService.f) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i5 |= i17;
                    }
                    i18 = i4 & 256;
                    if (i18 != 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (jm2VarStartRestartGroup.changed(voaVar)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i5 |= i19;
                    }
                    i20 = i4 & 512;
                    if (i20 != 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (jm2VarStartRestartGroup.changed(qc1Var)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i5 |= i21;
                    }
                    i22 = i4 & 1024;
                    if (i22 != 0) {
                        i23 = i3 | 6;
                    } else if ((i3 & 6) == 0) {
                        if ((i3 & 8) == 0) {
                            zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                        } else {
                            zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                        }
                        if (zChangedInstance) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i3 | i24;
                    } else {
                        i23 = i3;
                    }
                    i25 = i4 & 2048;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i3 & 48) == 0) {
                        if (jm2VarStartRestartGroup.changed(i)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i4 & 4096;
                    if (i28 != 0) {
                        if ((i3 & 384) == 0) {
                            i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                        }
                        if ((i5 & 306783379) != 306783378) {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c1116 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf1112 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf1112, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var1112 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics1112 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1112.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1112, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c1116;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        } else {
                            if (i30 != 0) {
                                eVar2 = androidx.compose.ui.e.m0;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i6 != 0) {
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (i8 != 0) {
                                nr7Var2 = null;
                            } else {
                                nr7Var2 = nr7Var;
                            }
                            if (i10 != 0) {
                                s6gVar2 = s6g.d.getDefault();
                            } else {
                                s6gVar2 = s6gVar;
                            }
                            if (i12 != 0) {
                                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                            } else {
                                secureTextField$foundation_release = ef8Var;
                            }
                            if (i14 != 0) {
                                ye8Var2 = null;
                            } else {
                                ye8Var2 = ye8Var;
                            }
                            if (i16 != 0) {
                                wm6Var2 = null;
                            } else {
                                wm6Var2 = wm6Var;
                            }
                            if (i18 != 0) {
                                voaVar2 = null;
                            } else {
                                voaVar2 = voaVar;
                            }
                            if (i20 != 0) {
                                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                            } else {
                                p8fVar = qc1Var;
                            }
                            if (i22 != 0) {
                                k2gVar2 = null;
                            } else {
                                k2gVar2 = k2gVar;
                            }
                            if (i25 != 0) {
                                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                            } else {
                                iM4632getRevealLastTypedvTwcZD0 = i;
                            }
                            if (i28 != 0) {
                                c3 = 8226;
                            } else {
                                c3 = c2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                            }
                            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            hbeVar = (hbe) objRememberedValue;
                            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                            char c1117 = c3;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new a(hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                            aVar2 = u5g.b;
                            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                            Boolean boolValueOf1113 = Boolean.valueOf(zM4627equalsimpl0);
                            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged) {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            dp4.LaunchedEffect(boolValueOf1113, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                            if ((i27 & 112) == 32) {
                            }
                            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                            if (z3) {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            } else {
                                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                    codepointTransformation = hbeVar.getCodepointTransformation();
                                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                    codepointTransformation = new w42() { // from class: bu0
                                        @Override // defpackage.w42
                                        public final int transform(int i31, int i32) {
                                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                        }
                                    };
                                } else {
                                    codepointTransformation = null;
                                }
                                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                                objRememberedValue4 = codepointTransformation;
                            }
                            w42 w42Var1113 = (w42) objRememberedValue4;
                            androidx.compose.ui.e eVarSemantics1113 = pee.semantics(eVar2, true, e.a);
                            if (zM4627equalsimpl0) {
                                focusChangeModifier = hbeVar.getFocusChangeModifier();
                            } else {
                                focusChangeModifier = androidx.compose.ui.e.m0;
                            }
                            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1113.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1113, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            c4 = c1117;
                            i29 = iM4632getRevealLastTypedvTwcZD0;
                            wm6Var3 = wm6Var2;
                            voaVar3 = voaVar2;
                            qc1Var2 = p8fVar;
                            k2gVar3 = k2gVar2;
                            nr7Var3 = nr7Var2;
                            s6gVar3 = s6gVar2;
                            ef8Var2 = secureTextField$foundation_release;
                            z4 = z2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                        }
                    }
                    i27 |= 384;
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c1118 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf1114 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf1114, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var1114 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics1114 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1114.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1114, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c1118;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c1119 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf1115 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf1115, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var1115 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics1115 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1115.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1115, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c1119;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i5 |= CpioConstants.C_ISBLK;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c11110 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf1116 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf1116, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var1116 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics1116 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1116.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1116, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c11110;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c11111 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf1117 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf1117, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var1117 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics1117 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1117.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1117, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c11111;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11112 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf1118 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf1118, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var1118 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics1118 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1118.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1118, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11112;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11113 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf1119 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf1119, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var1119 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics1119 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1119.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1119, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11113;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= gu1.l;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(s6gVar)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c11114 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf11110 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf11110, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var11110 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics11110 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11110.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11110, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c11114;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c11115 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf11111 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf11111, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var11111 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics11111 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11111.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11111, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c11115;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11116 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf11112 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf11112, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var11112 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics11112 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11112.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11112, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11116;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11117 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf11113 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf11113, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var11113 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics11113 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11113.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11113, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11117;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= CpioConstants.C_ISBLK;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(ef8Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(ye8Var)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(voaVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i5 |= i19;
            }
            i20 = i4 & 512;
            if (i20 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i5 |= i21;
            }
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if ((i3 & 8) == 0) {
                    zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                } else {
                    zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                }
                if (zChangedInstance) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                if ((i3 & 384) == 0) {
                    i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                }
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11118 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf11114 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf11114, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var11114 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics11114 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11114.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11114, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11118;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c11119 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf11115 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf11115, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var11115 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics11115 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11115.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11115, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c11119;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i27 |= 384;
            if ((i5 & 306783379) != 306783378) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c111110 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf11116 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf11116, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var11116 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics11116 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11116.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11116, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c111110;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c111111 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf11117 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf11117, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var11117 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics11117 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11117.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11117, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c111111;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
            }
        }
        i5 |= 384;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i2 & gu1.l) == 0) {
                if (jm2VarStartRestartGroup.changed(nr7Var)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changed(s6gVar)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= androidx.profileinstaller.d.c.k;
                } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(ef8Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 64;
                if (i14 != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changed(ye8Var)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 128;
                if (i16 != 0) {
                    i5 |= RecordingService.f;
                } else if ((i2 & RecordingService.f) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i5 |= i17;
                }
                i18 = i4 & 256;
                if (i18 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (jm2VarStartRestartGroup.changed(voaVar)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i5 |= i19;
                }
                i20 = i4 & 512;
                if (i20 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (jm2VarStartRestartGroup.changed(qc1Var)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i5 |= i21;
                }
                i22 = i4 & 1024;
                if (i22 != 0) {
                    i23 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if ((i3 & 8) == 0) {
                        zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                    } else {
                        zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                    }
                    if (zChangedInstance) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i3 | i24;
                } else {
                    i23 = i3;
                }
                i25 = i4 & 2048;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i3 & 48) == 0) {
                    if (jm2VarStartRestartGroup.changed(i)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i4 & 4096;
                if (i28 != 0) {
                    if ((i3 & 384) == 0) {
                        i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c111112 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf11118 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf11118, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var11118 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics11118 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11118.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11118, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c111112;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    } else {
                        if (i30 != 0) {
                            eVar2 = androidx.compose.ui.e.m0;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i6 != 0) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (i8 != 0) {
                            nr7Var2 = null;
                        } else {
                            nr7Var2 = nr7Var;
                        }
                        if (i10 != 0) {
                            s6gVar2 = s6g.d.getDefault();
                        } else {
                            s6gVar2 = s6gVar;
                        }
                        if (i12 != 0) {
                            secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                        } else {
                            secureTextField$foundation_release = ef8Var;
                        }
                        if (i14 != 0) {
                            ye8Var2 = null;
                        } else {
                            ye8Var2 = ye8Var;
                        }
                        if (i16 != 0) {
                            wm6Var2 = null;
                        } else {
                            wm6Var2 = wm6Var;
                        }
                        if (i18 != 0) {
                            voaVar2 = null;
                        } else {
                            voaVar2 = voaVar;
                        }
                        if (i20 != 0) {
                            p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                        } else {
                            p8fVar = qc1Var;
                        }
                        if (i22 != 0) {
                            k2gVar2 = null;
                        } else {
                            k2gVar2 = k2gVar;
                        }
                        if (i25 != 0) {
                            iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                        } else {
                            iM4632getRevealLastTypedvTwcZD0 = i;
                        }
                        if (i28 != 0) {
                            c3 = 8226;
                        } else {
                            c3 = c2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                        }
                        bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            objRememberedValue = new hbe(bffVarRememberUpdatedState);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        hbeVar = (hbe) objRememberedValue;
                        zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                        char c111113 = c3;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChangedInstance2) {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                        aVar2 = u5g.b;
                        zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                        Boolean boolValueOf11119 = Boolean.valueOf(zM4627equalsimpl0);
                        zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        dp4.LaunchedEffect(boolValueOf11119, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                        if ((i27 & 112) == 32) {
                        }
                        objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                        if (z3) {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        } else {
                            if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                                codepointTransformation = hbeVar.getCodepointTransformation();
                            } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                                codepointTransformation = new w42() { // from class: bu0
                                    @Override // defpackage.w42
                                    public final int transform(int i31, int i32) {
                                        return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                    }
                                };
                            } else {
                                codepointTransformation = null;
                            }
                            jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                            objRememberedValue4 = codepointTransformation;
                        }
                        w42 w42Var11119 = (w42) objRememberedValue4;
                        androidx.compose.ui.e eVarSemantics11119 = pee.semantics(eVar2, true, e.a);
                        if (zM4627equalsimpl0) {
                            focusChangeModifier = hbeVar.getFocusChangeModifier();
                        } else {
                            focusChangeModifier = androidx.compose.ui.e.m0;
                        }
                        DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics11119.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var11119, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        c4 = c111113;
                        i29 = iM4632getRevealLastTypedvTwcZD0;
                        wm6Var3 = wm6Var2;
                        voaVar3 = voaVar2;
                        qc1Var2 = p8fVar;
                        k2gVar3 = k2gVar2;
                        nr7Var3 = nr7Var2;
                        s6gVar3 = s6gVar2;
                        ef8Var2 = secureTextField$foundation_release;
                        z4 = z2;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                    }
                }
                i27 |= 384;
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c111114 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111110 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111110, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111110 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111110 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111110.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111110, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c111114;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c111115 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111111 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111111, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111111 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111111 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111111.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111111, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c111115;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i5 |= CpioConstants.C_ISBLK;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(ef8Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(ye8Var)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(voaVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i5 |= i19;
            }
            i20 = i4 & 512;
            if (i20 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i5 |= i21;
            }
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if ((i3 & 8) == 0) {
                    zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                } else {
                    zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                }
                if (zChangedInstance) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                if ((i3 & 384) == 0) {
                    i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                }
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c111116 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111112 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111112, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111112 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111112 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111112.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111112, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c111116;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c111117 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111113 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111113, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111113 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111113 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111113.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111113, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c111117;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i27 |= 384;
            if ((i5 & 306783379) != 306783378) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c111118 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf111114 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf111114, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var111114 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics111114 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111114.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111114, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c111118;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c111119 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf111115 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf111115, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var111115 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics111115 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111115.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111115, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c111119;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
            }
        }
        i5 |= gu1.l;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changed(s6gVar)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= androidx.profileinstaller.d.c.k;
            } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(ef8Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            i14 = i4 & 64;
            if (i14 != 0) {
                i5 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changed(ye8Var)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i5 |= i15;
            }
            i16 = i4 & 128;
            if (i16 != 0) {
                i5 |= RecordingService.f;
            } else if ((i2 & RecordingService.f) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i5 |= i17;
            }
            i18 = i4 & 256;
            if (i18 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (jm2VarStartRestartGroup.changed(voaVar)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i5 |= i19;
            }
            i20 = i4 & 512;
            if (i20 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (jm2VarStartRestartGroup.changed(qc1Var)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i5 |= i21;
            }
            i22 = i4 & 1024;
            if (i22 != 0) {
                i23 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if ((i3 & 8) == 0) {
                    zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
                } else {
                    zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
                }
                if (zChangedInstance) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i3 | i24;
            } else {
                i23 = i3;
            }
            i25 = i4 & 2048;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i3 & 48) == 0) {
                if (jm2VarStartRestartGroup.changed(i)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i4 & 4096;
            if (i28 != 0) {
                if ((i3 & 384) == 0) {
                    i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
                }
                if ((i5 & 306783379) != 306783378) {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1111110 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111116 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111116, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111116 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111116 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111116.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111116, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1111110;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                } else {
                    if (i30 != 0) {
                        eVar2 = androidx.compose.ui.e.m0;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (i8 != 0) {
                        nr7Var2 = null;
                    } else {
                        nr7Var2 = nr7Var;
                    }
                    if (i10 != 0) {
                        s6gVar2 = s6g.d.getDefault();
                    } else {
                        s6gVar2 = s6gVar;
                    }
                    if (i12 != 0) {
                        secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                    } else {
                        secureTextField$foundation_release = ef8Var;
                    }
                    if (i14 != 0) {
                        ye8Var2 = null;
                    } else {
                        ye8Var2 = ye8Var;
                    }
                    if (i16 != 0) {
                        wm6Var2 = null;
                    } else {
                        wm6Var2 = wm6Var;
                    }
                    if (i18 != 0) {
                        voaVar2 = null;
                    } else {
                        voaVar2 = voaVar;
                    }
                    if (i20 != 0) {
                        p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                    } else {
                        p8fVar = qc1Var;
                    }
                    if (i22 != 0) {
                        k2gVar2 = null;
                    } else {
                        k2gVar2 = k2gVar;
                    }
                    if (i25 != 0) {
                        iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                    } else {
                        iM4632getRevealLastTypedvTwcZD0 = i;
                    }
                    if (i28 != 0) {
                        c3 = 8226;
                    } else {
                        c3 = c2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                    }
                    bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        objRememberedValue = new hbe(bffVarRememberUpdatedState);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    hbeVar = (hbe) objRememberedValue;
                    zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                    char c1111111 = c3;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                    aVar2 = u5g.b;
                    zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                    Boolean boolValueOf111117 = Boolean.valueOf(zM4627equalsimpl0);
                    zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    dp4.LaunchedEffect(boolValueOf111117, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                    if ((i27 & 112) == 32) {
                    }
                    objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                    if (z3) {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    } else {
                        if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                            codepointTransformation = hbeVar.getCodepointTransformation();
                        } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                            codepointTransformation = new w42() { // from class: bu0
                                @Override // defpackage.w42
                                public final int transform(int i31, int i32) {
                                    return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                                }
                            };
                        } else {
                            codepointTransformation = null;
                        }
                        jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                        objRememberedValue4 = codepointTransformation;
                    }
                    w42 w42Var111117 = (w42) objRememberedValue4;
                    androidx.compose.ui.e eVarSemantics111117 = pee.semantics(eVar2, true, e.a);
                    if (zM4627equalsimpl0) {
                        focusChangeModifier = hbeVar.getFocusChangeModifier();
                    } else {
                        focusChangeModifier = androidx.compose.ui.e.m0;
                    }
                    DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111117.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111117, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    c4 = c1111111;
                    i29 = iM4632getRevealLastTypedvTwcZD0;
                    wm6Var3 = wm6Var2;
                    voaVar3 = voaVar2;
                    qc1Var2 = p8fVar;
                    k2gVar3 = k2gVar2;
                    nr7Var3 = nr7Var2;
                    s6gVar3 = s6gVar2;
                    ef8Var2 = secureTextField$foundation_release;
                    z4 = z2;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
                }
            }
            i27 |= 384;
            if ((i5 & 306783379) != 306783378) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1111112 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf111118 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf111118, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var111118 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics111118 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111118.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111118, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1111112;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1111113 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf111119 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf111119, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var111119 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics111119 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics111119.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var111119, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1111113;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
            }
        }
        i5 |= CpioConstants.C_ISBLK;
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= androidx.profileinstaller.d.c.k;
        } else if ((i2 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(ef8Var)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i5 |= i13;
        }
        i14 = i4 & 64;
        if (i14 != 0) {
            i5 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changed(ye8Var)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i5 |= i15;
        }
        i16 = i4 & 128;
        if (i16 != 0) {
            i5 |= RecordingService.f;
        } else if ((i2 & RecordingService.f) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i5 |= i17;
        }
        i18 = i4 & 256;
        if (i18 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (jm2VarStartRestartGroup.changed(voaVar)) {
                i19 = 67108864;
            } else {
                i19 = 33554432;
            }
            i5 |= i19;
        }
        i20 = i4 & 512;
        if (i20 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (jm2VarStartRestartGroup.changed(qc1Var)) {
                i21 = 536870912;
            } else {
                i21 = 268435456;
            }
            i5 |= i21;
        }
        i22 = i4 & 1024;
        if (i22 != 0) {
            i23 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if ((i3 & 8) == 0) {
                zChangedInstance = jm2VarStartRestartGroup.changed(k2gVar);
            } else {
                zChangedInstance = jm2VarStartRestartGroup.changedInstance(k2gVar);
            }
            if (zChangedInstance) {
                i24 = 4;
            } else {
                i24 = 2;
            }
            i23 = i3 | i24;
        } else {
            i23 = i3;
        }
        i25 = i4 & 2048;
        if (i25 != 0) {
            i23 |= 48;
        } else if ((i3 & 48) == 0) {
            if (jm2VarStartRestartGroup.changed(i)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i23 |= i26;
        }
        i27 = i23;
        i28 = i4 & 4096;
        if (i28 != 0) {
            if ((i3 & 384) == 0) {
                i27 |= jm2VarStartRestartGroup.changed(c2) ? 256 : 128;
            }
            if ((i5 & 306783379) != 306783378) {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1111114 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf1111110 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf1111110, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var1111110 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics1111110 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1111110.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1111110, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1111114;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            } else {
                if (i30 != 0) {
                    eVar2 = androidx.compose.ui.e.m0;
                } else {
                    eVar2 = eVar;
                }
                if (i6 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (i8 != 0) {
                    nr7Var2 = null;
                } else {
                    nr7Var2 = nr7Var;
                }
                if (i10 != 0) {
                    s6gVar2 = s6g.d.getDefault();
                } else {
                    s6gVar2 = s6gVar;
                }
                if (i12 != 0) {
                    secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
                } else {
                    secureTextField$foundation_release = ef8Var;
                }
                if (i14 != 0) {
                    ye8Var2 = null;
                } else {
                    ye8Var2 = ye8Var;
                }
                if (i16 != 0) {
                    wm6Var2 = null;
                } else {
                    wm6Var2 = wm6Var;
                }
                if (i18 != 0) {
                    voaVar2 = null;
                } else {
                    voaVar2 = voaVar;
                }
                if (i20 != 0) {
                    p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
                } else {
                    p8fVar = qc1Var;
                }
                if (i22 != 0) {
                    k2gVar2 = null;
                } else {
                    k2gVar2 = k2gVar;
                }
                if (i25 != 0) {
                    iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
                } else {
                    iM4632getRevealLastTypedvTwcZD0 = i;
                }
                if (i28 != 0) {
                    c3 = 8226;
                } else {
                    c3 = c2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
                }
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = new hbe(bffVarRememberUpdatedState);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                hbeVar = (hbe) objRememberedValue;
                zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
                char c1111115 = c3;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
                aVar2 = u5g.b;
                zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
                Boolean boolValueOf1111111 = Boolean.valueOf(zM4627equalsimpl0);
                zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                dp4.LaunchedEffect(boolValueOf1111111, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
                if ((i27 & 112) == 32) {
                }
                objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
                if (z3) {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                } else {
                    if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                        codepointTransformation = hbeVar.getCodepointTransformation();
                    } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                        codepointTransformation = new w42() { // from class: bu0
                            @Override // defpackage.w42
                            public final int transform(int i31, int i32) {
                                return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                            }
                        };
                    } else {
                        codepointTransformation = null;
                    }
                    jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                    objRememberedValue4 = codepointTransformation;
                }
                w42 w42Var1111111 = (w42) objRememberedValue4;
                androidx.compose.ui.e eVarSemantics1111111 = pee.semantics(eVar2, true, e.a);
                if (zM4627equalsimpl0) {
                    focusChangeModifier = hbeVar.getFocusChangeModifier();
                } else {
                    focusChangeModifier = androidx.compose.ui.e.m0;
                }
                DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1111111.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1111111, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                c4 = c1111115;
                i29 = iM4632getRevealLastTypedvTwcZD0;
                wm6Var3 = wm6Var2;
                voaVar3 = voaVar2;
                qc1Var2 = p8fVar;
                k2gVar3 = k2gVar2;
                nr7Var3 = nr7Var2;
                s6gVar3 = s6gVar2;
                ef8Var2 = secureTextField$foundation_release;
                z4 = z2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
            }
        }
        i27 |= 384;
        if ((i5 & 306783379) != 306783378) {
            if (i30 != 0) {
                eVar2 = androidx.compose.ui.e.m0;
            } else {
                eVar2 = eVar;
            }
            if (i6 != 0) {
                z2 = true;
            } else {
                z2 = z;
            }
            if (i8 != 0) {
                nr7Var2 = null;
            } else {
                nr7Var2 = nr7Var;
            }
            if (i10 != 0) {
                s6gVar2 = s6g.d.getDefault();
            } else {
                s6gVar2 = s6gVar;
            }
            if (i12 != 0) {
                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
            } else {
                secureTextField$foundation_release = ef8Var;
            }
            if (i14 != 0) {
                ye8Var2 = null;
            } else {
                ye8Var2 = ye8Var;
            }
            if (i16 != 0) {
                wm6Var2 = null;
            } else {
                wm6Var2 = wm6Var;
            }
            if (i18 != 0) {
                voaVar2 = null;
            } else {
                voaVar2 = voaVar;
            }
            if (i20 != 0) {
                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
            } else {
                p8fVar = qc1Var;
            }
            if (i22 != 0) {
                k2gVar2 = null;
            } else {
                k2gVar2 = k2gVar;
            }
            if (i25 != 0) {
                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
            } else {
                iM4632getRevealLastTypedvTwcZD0 = i;
            }
            if (i28 != 0) {
                c3 = 8226;
            } else {
                c3 = c2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
            }
            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            hbeVar = (hbe) objRememberedValue;
            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
            char c1111116 = c3;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue2 = new a(hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new a(hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
            aVar2 = u5g.b;
            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
            Boolean boolValueOf1111112 = Boolean.valueOf(zM4627equalsimpl0);
            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            dp4.LaunchedEffect(boolValueOf1111112, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
            if ((i27 & 112) == 32) {
            }
            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
            if (z3) {
                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                    codepointTransformation = hbeVar.getCodepointTransformation();
                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                    codepointTransformation = new w42() { // from class: bu0
                        @Override // defpackage.w42
                        public final int transform(int i31, int i32) {
                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                objRememberedValue4 = codepointTransformation;
            } else {
                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                    codepointTransformation = hbeVar.getCodepointTransformation();
                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                    codepointTransformation = new w42() { // from class: bu0
                        @Override // defpackage.w42
                        public final int transform(int i31, int i32) {
                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                objRememberedValue4 = codepointTransformation;
            }
            w42 w42Var1111112 = (w42) objRememberedValue4;
            androidx.compose.ui.e eVarSemantics1111112 = pee.semantics(eVar2, true, e.a);
            if (zM4627equalsimpl0) {
                focusChangeModifier = hbeVar.getFocusChangeModifier();
            } else {
                focusChangeModifier = androidx.compose.ui.e.m0;
            }
            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1111112.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1111112, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            c4 = c1111116;
            i29 = iM4632getRevealLastTypedvTwcZD0;
            wm6Var3 = wm6Var2;
            voaVar3 = voaVar2;
            qc1Var2 = p8fVar;
            k2gVar3 = k2gVar2;
            nr7Var3 = nr7Var2;
            s6gVar3 = s6gVar2;
            ef8Var2 = secureTextField$foundation_release;
            z4 = z2;
        } else {
            if (i30 != 0) {
                eVar2 = androidx.compose.ui.e.m0;
            } else {
                eVar2 = eVar;
            }
            if (i6 != 0) {
                z2 = true;
            } else {
                z2 = z;
            }
            if (i8 != 0) {
                nr7Var2 = null;
            } else {
                nr7Var2 = nr7Var;
            }
            if (i10 != 0) {
                s6gVar2 = s6g.d.getDefault();
            } else {
                s6gVar2 = s6gVar;
            }
            if (i12 != 0) {
                secureTextField$foundation_release = ef8.h.getSecureTextField$foundation_release();
            } else {
                secureTextField$foundation_release = ef8Var;
            }
            if (i14 != 0) {
                ye8Var2 = null;
            } else {
                ye8Var2 = ye8Var;
            }
            if (i16 != 0) {
                wm6Var2 = null;
            } else {
                wm6Var2 = wm6Var;
            }
            if (i18 != 0) {
                voaVar2 = null;
            } else {
                voaVar2 = voaVar;
            }
            if (i20 != 0) {
                p8fVar = new p8f(e92.b.m1610getBlack0d7_KjU(), null);
            } else {
                p8fVar = qc1Var;
            }
            if (i22 != 0) {
                k2gVar2 = null;
            } else {
                k2gVar2 = k2gVar;
            }
            if (i25 != 0) {
                iM4632getRevealLastTypedvTwcZD0 = u5g.b.m4632getRevealLastTypedvTwcZD0();
            } else {
                iM4632getRevealLastTypedvTwcZD0 = i;
            }
            if (i28 != 0) {
                c3 = 8226;
            } else {
                c3 = c2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1399310985, i5, i27, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)");
            }
            bffVarRememberUpdatedState = j7f.rememberUpdatedState(Character.valueOf(c3), jm2VarStartRestartGroup, (i27 >> 6) & 14);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new hbe(bffVarRememberUpdatedState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            hbeVar = (hbe) objRememberedValue;
            zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(hbeVar);
            char c1111117 = c3;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue2 = new a(hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new a(hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.LaunchedEffect(hbeVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, 0);
            aVar2 = u5g.b;
            zM4627equalsimpl0 = u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0());
            Boolean boolValueOf1111113 = Boolean.valueOf(zM4627equalsimpl0);
            zChanged = jm2VarStartRestartGroup.changed(zM4627equalsimpl0) | jm2VarStartRestartGroup.changedInstance(hbeVar);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new b(zM4627equalsimpl0, hbeVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            dp4.LaunchedEffect(boolValueOf1111113, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3, jm2VarStartRestartGroup, 0);
            if ((i27 & 112) == 32) {
            }
            objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
            if (z3) {
                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                    codepointTransformation = hbeVar.getCodepointTransformation();
                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                    codepointTransformation = new w42() { // from class: bu0
                        @Override // defpackage.w42
                        public final int transform(int i31, int i32) {
                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                objRememberedValue4 = codepointTransformation;
            } else {
                if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4632getRevealLastTypedvTwcZD0())) {
                    codepointTransformation = hbeVar.getCodepointTransformation();
                } else if (u5g.m4627equalsimpl0(iM4632getRevealLastTypedvTwcZD0, aVar2.m4631getHiddenvTwcZD0())) {
                    codepointTransformation = new w42() { // from class: bu0
                        @Override // defpackage.w42
                        public final int transform(int i31, int i32) {
                            return cu0.BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bffVarRememberUpdatedState, i31, i32);
                        }
                    };
                } else {
                    codepointTransformation = null;
                }
                jm2VarStartRestartGroup.updateRememberedValue(codepointTransformation);
                objRememberedValue4 = codepointTransformation;
            }
            w42 w42Var1111113 = (w42) objRememberedValue4;
            androidx.compose.ui.e eVarSemantics1111113 = pee.semantics(eVar2, true, e.a);
            if (zM4627equalsimpl0) {
                focusChangeModifier = hbeVar.getFocusChangeModifier();
            } else {
                focusChangeModifier = androidx.compose.ui.e.m0;
            }
            DisableCutCopy(wk2.rememberComposableLambda(2023988909, true, new c(s3gVar, eVarSemantics1111113.then(focusChangeModifier), z2, zM4627equalsimpl0, nr7Var2, hbeVar, s6gVar2, secureTextField$foundation_release, ye8Var2, wm6Var2, voaVar2, p8fVar, w42Var1111113, k2gVar2), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            c4 = c1111117;
            i29 = iM4632getRevealLastTypedvTwcZD0;
            wm6Var3 = wm6Var2;
            voaVar3 = voaVar2;
            qc1Var2 = p8fVar;
            k2gVar3 = k2gVar2;
            nr7Var3 = nr7Var2;
            s6gVar3 = s6gVar2;
            ef8Var2 = secureTextField$foundation_release;
            z4 = z2;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(s3gVar, eVar2, z4, nr7Var3, s6gVar3, ef8Var2, ye8Var2, wm6Var3, voaVar3, qc1Var2, k2gVar3, i29, c4, i2, i3, i4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(bff bffVar, int i, int i2) {
        return ((Character) bffVar.getValue()).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void DisableCutCopy(wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1085555050);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(wm6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1085555050, i2, -1, "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:310)");
            }
            u6g u6gVar = (u6g) jm2VarStartRestartGroup.consume(yn2.getLocalTextToolbar());
            boolean zChanged = jm2VarStartRestartGroup.changed(u6gVar);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new h(u6gVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            vn2.CompositionLocalProvider(yn2.getLocalTextToolbar().provides((h) objRememberedValue), wk2.rememberComposableLambda(-1448819882, true, new f(wm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, yzc.i | 48);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new g(wm6Var, i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nr7 then(nr7 nr7Var, nr7 nr7Var2) {
        if (nr7Var == null) {
            return nr7Var2;
        }
        return nr7Var2 == null ? nr7Var : pr7.then(nr7Var, nr7Var2);
    }
}
