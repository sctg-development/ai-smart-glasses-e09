package defpackage;

import androidx.compose.foundation.gestures.g;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,371:1\n135#2:372\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n61#1:372\n*E\n"})
public final class i3g {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[xqb.values().length];
            try {
                iArr[xqb.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xqb.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n1#1,178:1\n62#2,5:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ j3g a;
        public final /* synthetic */ voa b;
        public final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j3g j3gVar, voa voaVar, boolean z) {
            super(1);
            this.a = j3gVar;
            this.b = voaVar;
            this.c = z;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("textFieldScrollable");
            ms7Var.getProperties().set("scrollerPosition", this.a);
            ms7Var.getProperties().set("interactionSource", this.b);
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.c));
        }
    }

    @p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,371:1\n77#2:372\n1223#3,6:373\n1223#3,6:379\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n*L\n69#1:372\n71#1:373,6\n84#1:379,6\n*E\n"})
    public static final class c extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ j3g a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ voa c;

        public static final class a extends ah8 implements gm6<Float, Float> {
            public final /* synthetic */ j3g a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j3g j3gVar) {
                super(1);
                this.a = j3gVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ Float invoke(Float f) {
                return invoke(f.floatValue());
            }

            @dza
            public final Float invoke(float f) {
                float offset = this.a.getOffset() + f;
                if (offset > this.a.getMaximum()) {
                    f = this.a.getMaximum() - this.a.getOffset();
                } else if (offset < 0.0f) {
                    f = -this.a.getOffset();
                }
                j3g j3gVar = this.a;
                j3gVar.setOffset(j3gVar.getOffset() + f);
                return Float.valueOf(f);
            }
        }

        @p9f({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,371:1\n81#2:372\n81#2:373\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n*L\n86#1:372\n89#1:373\n*E\n"})
        public static final class b implements h9e {
            public final /* synthetic */ h9e a;

            @dza
            public final bff b;

            @dza
            public final bff c;

            public static final class a extends ah8 implements dm6<Boolean> {
                public final /* synthetic */ j3g a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(j3g j3gVar) {
                    super(0);
                    this.a = j3gVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // defpackage.dm6
                @dza
                public final Boolean invoke() {
                    return Boolean.valueOf(this.a.getOffset() > 0.0f);
                }
            }

            /* JADX INFO: renamed from: i3g$c$b$b, reason: collision with other inner class name */
            public static final class C0418b extends ah8 implements dm6<Boolean> {
                public final /* synthetic */ j3g a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0418b(j3g j3gVar) {
                    super(0);
                    this.a = j3gVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // defpackage.dm6
                @dza
                public final Boolean invoke() {
                    return Boolean.valueOf(this.a.getOffset() < this.a.getMaximum());
                }
            }

            public b(h9e h9eVar, j3g j3gVar) {
                this.a = h9eVar;
                this.b = j7f.derivedStateOf(new C0418b(j3gVar));
                this.c = j7f.derivedStateOf(new a(j3gVar));
            }

            @Override // defpackage.h9e
            public float dispatchRawDelta(float f) {
                return this.a.dispatchRawDelta(f);
            }

            @Override // defpackage.h9e
            public boolean getCanScrollBackward() {
                return ((Boolean) this.c.getValue()).booleanValue();
            }

            @Override // defpackage.h9e
            public boolean getCanScrollForward() {
                return ((Boolean) this.b.getValue()).booleanValue();
            }

            @Override // defpackage.h9e
            public boolean getLastScrolledBackward() {
                return this.a.getLastScrolledBackward();
            }

            @Override // defpackage.h9e
            public boolean getLastScrolledForward() {
                return this.a.getLastScrolledForward();
            }

            @Override // defpackage.h9e
            public boolean isScrollInProgress() {
                return this.a.isScrollInProgress();
            }

            @Override // defpackage.h9e
            @k1b
            public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
                return this.a.scroll(tqaVar, wm6Var, uy2Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(j3g j3gVar, boolean z, voa voaVar) {
            super(3);
            this.a = j3gVar;
            this.b = z;
            this.c = voaVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(805428266);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(805428266, i, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:68)");
            }
            boolean z = this.a.getOrientation() == xqb.Vertical || !(jm2Var.consume(yn2.getLocalLayoutDirection()) == ti8.Rtl);
            boolean zChanged = jm2Var.changed(this.a);
            j3g j3gVar = this.a;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(j3gVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            h9e h9eVarRememberScrollableState = i9e.rememberScrollableState((gm6) objRememberedValue, jm2Var, 0);
            boolean zChanged2 = jm2Var.changed(h9eVarRememberScrollableState) | jm2Var.changed(this.a);
            j3g j3gVar2 = this.a;
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = new b(h9eVarRememberScrollableState, j3gVar2);
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            e eVarScrollable$default = g.scrollable$default(e.m0, (b) objRememberedValue2, this.a.getOrientation(), this.b && this.a.getMaximum() != 0.0f, z, null, this.c, 16, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarScrollable$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ocd getCursorRectInScroller(cz3 cz3Var, int i, rng rngVar, d5g d5gVar, boolean z, int i2) {
        ocd zero;
        if (d5gVar == null || (zero = d5gVar.getCursorRect(rngVar.getOffsetMapping().originalToTransformed(i))) == null) {
            zero = ocd.e.getZero();
        }
        ocd ocdVar = zero;
        int iMo642roundToPx0680j_4 = cz3Var.mo642roundToPx0680j_4(j2g.getDefaultCursorThickness());
        return ocd.copy$default(ocdVar, z ? (i2 - ocdVar.getLeft()) - iMo642roundToPx0680j_4 : ocdVar.getLeft(), 0.0f, z ? i2 - ocdVar.getLeft() : ocdVar.getLeft() + iMo642roundToPx0680j_4, 0.0f, 10, null);
    }

    @dza
    public static final e textFieldScroll(@dza e eVar, @dza j3g j3gVar, @dza v3g v3gVar, @dza rkh rkhVar, @dza dm6<e5g> dm6Var) {
        e ldhVar;
        xqb orientation = j3gVar.getOrientation();
        int iM2412getOffsetToFollow5zctL8 = j3gVar.m2412getOffsetToFollow5zctL8(v3gVar.m4833getSelectiond9O1mEE());
        j3gVar.m2414setPreviousSelection5zctL8(v3gVar.m4833getSelectiond9O1mEE());
        rng rngVarFilterWithValidation = cah.filterWithValidation(rkhVar, v3gVar.getAnnotatedString());
        int i = a.a[orientation.ordinal()];
        if (i == 1) {
            ldhVar = new ldh(j3gVar, iM2412getOffsetToFollow5zctL8, rngVarFilterWithValidation, dm6Var);
        } else {
            if (i != 2) {
                throw new ixa();
            }
            ldhVar = new y87(j3gVar, iM2412getOffsetToFollow5zctL8, rngVarFilterWithValidation, dm6Var);
        }
        return k22.clipToBounds(eVar).then(ldhVar);
    }

    @dza
    public static final e textFieldScrollable(@dza e eVar, @dza j3g j3gVar, @k1b voa voaVar, boolean z) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new b(j3gVar, voaVar, z) : js7.getNoInspectorInfo(), new c(j3gVar, z, voaVar));
    }

    public static /* synthetic */ e textFieldScrollable$default(e eVar, j3g j3gVar, voa voaVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            voaVar = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return textFieldScrollable(eVar, j3gVar, voaVar, z);
    }
}
