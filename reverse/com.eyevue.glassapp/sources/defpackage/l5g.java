package defpackage;

import androidx.mediarouter.media.j;
import java.util.Arrays;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextLinkScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,284:1\n33#2,6:285\n33#2,4:295\n38#2:318\n33#2,6:320\n81#3:291\n107#3,2:292\n81#3:332\n81#3:333\n81#3:334\n77#4:294\n1#5:299\n1223#6,6:300\n1223#6,6:306\n1223#6,6:312\n1223#6,6:326\n1240#7:319\n*S KotlinDebug\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope\n*L\n73#1:285,6\n157#1:295,4\n157#1:318\n228#1:320,6\n67#1:291\n67#1:292,2\n174#1:332\n175#1:333\n176#1:334\n154#1:294\n160#1:300,6\n170#1:306,6\n186#1:312,6\n239#1:326,6\n225#1:319\n*E\n"})
public final class l5g {
    public static final int e = 8;

    @dza
    public final iz a;

    @dza
    public final jqa b = o7f.mutableStateOf$default(null, null, 2, null);

    @dza
    public iz c;

    @dza
    public final p7f<gm6<f1g, u1h>> d;

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ iz.c<eu8> b;
        public final /* synthetic */ f6h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(iz.c<eu8> cVar, f6h f6hVar) {
            super(0);
            this.b = cVar;
            this.c = f6hVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            l5g.this.handleLink(this.b.getItem(), this.c);
        }
    }

    public static final class b extends ah8 implements gm6<f1g, u1h> {
        public final /* synthetic */ iz.c<eu8> b;
        public final /* synthetic */ bff<Boolean> c;
        public final /* synthetic */ bff<Boolean> d;
        public final /* synthetic */ bff<Boolean> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(iz.c<eu8> cVar, bff<Boolean> bffVar, bff<Boolean> bffVar2, bff<Boolean> bffVar3) {
            super(1);
            this.b = cVar;
            this.c = bffVar;
            this.d = bffVar2;
            this.e = bffVar3;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(f1g f1gVar) {
            invoke2(f1gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza f1g f1gVar) {
            n5g styles;
            n5g styles2;
            n5g styles3;
            l5g l5gVar = l5g.this;
            n5g styles4 = this.b.getItem().getStyles();
            eaf pressedStyle = null;
            eaf eafVarMergeOrUse = l5gVar.mergeOrUse(l5gVar.mergeOrUse(styles4 != null ? styles4.getStyle() : null, (!l5g.LinksComposables$lambda$13$lambda$10(this.c) || (styles3 = this.b.getItem().getStyles()) == null) ? null : styles3.getFocusedStyle()), (!l5g.LinksComposables$lambda$13$lambda$9(this.d) || (styles2 = this.b.getItem().getStyles()) == null) ? null : styles2.getHoveredStyle());
            if (l5g.LinksComposables$lambda$13$lambda$11(this.e) && (styles = this.b.getItem().getStyles()) != null) {
                pressedStyle = styles.getPressedStyle();
            }
            eaf eafVarMergeOrUse2 = l5gVar.mergeOrUse(eafVarMergeOrUse, pressedStyle);
            if (eafVarMergeOrUse2 != null) {
                iz.c<eu8> cVar = this.b;
                f1gVar.replaceStyle(eafVarMergeOrUse2, cVar.getStart(), cVar.getEnd());
            }
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(2);
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            l5g.this.LinksComposables(jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    @p9f({"SMAP\nTextLinkScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope$StyleAnnotation$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,284:1\n64#2,5:285\n*S KotlinDebug\n*F\n+ 1 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope$StyleAnnotation$1$1\n*L\n241#1:285,5\n*E\n"})
    public static final class d extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ gm6<f1g, u1h> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextLinkScope.kt\nandroidx/compose/foundation/text/TextLinkScope$StyleAnnotation$1$1\n*L\n1#1,497:1\n242#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ l5g a;
            public final /* synthetic */ gm6 b;

            public a(l5g l5gVar, gm6 gm6Var) {
                this.a = l5gVar;
                this.b = gm6Var;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.d.remove(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super f1g, u1h> gm6Var) {
            super(1);
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            l5g.this.d.add(this.b);
            return new a(l5g.this, this.b);
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ Object[] b;
        public final /* synthetic */ gm6<f1g, u1h> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Object[] objArr, gm6<? super f1g, u1h> gm6Var, int i) {
            super(2);
            this.b = objArr;
            this.c = gm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            l5g l5gVar = l5g.this;
            Object[] objArr = this.b;
            l5gVar.StyleAnnotation(Arrays.copyOf(objArr, objArr.length), this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public static final class f implements lpe {
        public final /* synthetic */ w1c a;

        public f(w1c w1cVar) {
            this.a = w1cVar;
        }

        @Override // defpackage.lpe
        @dza
        /* JADX INFO: renamed from: createOutline-Pq9zytI, reason: not valid java name */
        public vrb mo3047createOutlinePq9zytI(long j, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            return new vrb.a(this.a);
        }
    }

    public static final class g extends ah8 implements dm6<Boolean> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            c5g layoutInput;
            iz text$foundation_release = l5g.this.getText$foundation_release();
            d5g textLayoutResult = l5g.this.getTextLayoutResult();
            return Boolean.valueOf(t08.areEqual(text$foundation_release, (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null) ? null : layoutInput.getText()));
        }
    }

    public static final class h extends ah8 implements dm6<gu7> {
        public final /* synthetic */ ru7 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ru7 ru7Var) {
            super(0);
            this.a = ru7Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ gu7 invoke() {
            return gu7.m2070boximpl(m3048invokenOccac());
        }

        /* JADX INFO: renamed from: invoke-nOcc-ac, reason: not valid java name */
        public final long m3048invokenOccac() {
            return this.a.m4208getTopLeftnOccac();
        }
    }

    public static final class i extends ah8 implements dm6<gu7> {
        public static final i a = new i();

        public i() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ gu7 invoke() {
            return gu7.m2070boximpl(m3049invokenOccac());
        }

        /* JADX INFO: renamed from: invoke-nOcc-ac, reason: not valid java name */
        public final long m3049invokenOccac() {
            return gu7.b.m2089getZeronOccac();
        }
    }

    public l5g(@dza iz izVar) {
        eaf style;
        this.a = izVar;
        iz.a aVar = new iz.a(izVar);
        List<iz.c<eu8>> linkAnnotations = izVar.getLinkAnnotations(0, izVar.length());
        int size = linkAnnotations.size();
        for (int i2 = 0; i2 < size; i2++) {
            iz.c<eu8> cVar = linkAnnotations.get(i2);
            n5g styles = cVar.getItem().getStyles();
            if (styles != null && (style = styles.getStyle()) != null) {
                aVar.addStyle(style, cVar.getStart(), cVar.getEnd());
            }
        }
        this.c = aVar.toAnnotatedString();
        this.d = j7f.mutableStateListOf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinksComposables$lambda$13$lambda$10(bff<Boolean> bffVar) {
        return bffVar.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinksComposables$lambda$13$lambda$11(bff<Boolean> bffVar) {
        return bffVar.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LinksComposables$lambda$13$lambda$9(bff<Boolean> bffVar) {
        return bffVar.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @rk2
    public final void StyleAnnotation(Object[] objArr, gm6<? super f1g, u1h> gm6Var, jm2 jm2Var, int i2) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2083052099);
        int i3 = (i2 & 48) == 0 ? (jm2VarStartRestartGroup.changedInstance(gm6Var) ? 32 : 16) | i2 : i2;
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        jm2VarStartRestartGroup.startMovableGroup(-416717687, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i3 |= jm2VarStartRestartGroup.changedInstance(obj) ? 4 : 0;
        }
        jm2VarStartRestartGroup.endMovableGroup();
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2083052099, i3, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:237)");
            }
            icf icfVar = new icf(2);
            icfVar.add(gm6Var);
            icfVar.addSpread(objArr);
            Object[] array = icfVar.toArray(new Object[icfVar.size()]);
            boolean zChangedInstance = ((i3 & 112) == 32) | jm2VarStartRestartGroup.changedInstance(this);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new d(gm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            dp4.DisposableEffect(array, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new e(objArr, gm6Var, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLink(eu8 eu8Var, f6h f6hVar) {
        hu8 linkInteractionListener;
        u1h u1hVar;
        if (!(eu8Var instanceof eu8.b)) {
            if (!(eu8Var instanceof eu8.a) || (linkInteractionListener = eu8Var.getLinkInteractionListener()) == null) {
                return;
            }
            linkInteractionListener.onClick(eu8Var);
            return;
        }
        hu8 linkInteractionListener2 = eu8Var.getLinkInteractionListener();
        if (linkInteractionListener2 != null) {
            linkInteractionListener2.onClick(eu8Var);
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            try {
                f6hVar.openUri(((eu8.b) eu8Var).getUrl());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final eaf mergeOrUse(eaf eafVar, eaf eafVar2) {
        eaf eafVarMerge;
        return (eafVar == null || (eafVarMerge = eafVar.merge(eafVar2)) == null) ? eafVar2 : eafVarMerge;
    }

    private final w1c pathForRangeInRangeCoordinates(iz.c<eu8> cVar) {
        d5g textLayoutResult;
        if (!getShouldMeasureLinks().invoke().booleanValue() || (textLayoutResult = getTextLayoutResult()) == null) {
            return null;
        }
        w1c pathForRange = textLayoutResult.getPathForRange(cVar.getStart(), cVar.getEnd());
        ocd boundingBox = textLayoutResult.getBoundingBox(cVar.getStart());
        pathForRange.mo785translatek4lQ0M(kib.m2908unaryMinusF1C5BW0(oib.Offset(textLayoutResult.getLineForOffset(cVar.getStart()) == textLayoutResult.getLineForOffset(cVar.getEnd()) ? Math.min(textLayoutResult.getBoundingBox(cVar.getEnd() - 1).getLeft(), boundingBox.getLeft()) : 0.0f, boundingBox.getTop())));
        return pathForRange;
    }

    private final lpe shapeForRange(iz.c<eu8> cVar) {
        w1c w1cVarPathForRangeInRangeCoordinates = pathForRangeInRangeCoordinates(cVar);
        if (w1cVarPathForRangeInRangeCoordinates != null) {
            return new f(w1cVarPathForRangeInRangeCoordinates);
        }
        return null;
    }

    private final androidx.compose.ui.e textRange(androidx.compose.ui.e eVar, final int i2, final int i3) {
        return eVar.then(new i6g(new j6g() { // from class: k5g
            @Override // defpackage.j6g
            public final g6g measure(h6g h6gVar) {
                return l5g.textRange$lambda$3(this.a, i2, i3, h6gVar);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g6g textRange$lambda$3(l5g l5gVar, int i2, int i3, h6g h6gVar) {
        d5g textLayoutResult = l5gVar.getTextLayoutResult();
        if (textLayoutResult == null) {
            return h6gVar.layout(0, 0, i.a);
        }
        ru7 ru7VarRoundToIntRect = su7.roundToIntRect(textLayoutResult.getPathForRange(i2, i3).getBounds());
        return h6gVar.layout(ru7VarRoundToIntRect.getWidth(), ru7VarRoundToIntRect.getHeight(), new h(ru7VarRoundToIntRect));
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public final void LinksComposables(@k1b jm2 jm2Var, int i2) {
        int i3;
        androidx.compose.ui.e eVarClip;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1154651354);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1154651354, i3, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:152)");
            }
            f6h f6hVar = (f6h) jm2VarStartRestartGroup.consume(yn2.getLocalUriHandler());
            iz izVar = this.c;
            ?? r12 = 0;
            List<iz.c<eu8>> linkAnnotations = izVar.getLinkAnnotations(0, izVar.length());
            int size = linkAnnotations.size();
            int i5 = 0;
            while (i5 < size) {
                iz.c<eu8> cVar = linkAnnotations.get(i5);
                lpe lpeVarShapeForRange = shapeForRange(cVar);
                if (lpeVarShapeForRange == null || (eVarClip = k22.clip(androidx.compose.ui.e.m0, lpeVarShapeForRange)) == null) {
                    eVarClip = androidx.compose.ui.e.m0;
                }
                Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                jm2.a aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                voa voaVar = (voa) objRememberedValue;
                androidx.compose.ui.e eVarPointerHoverIcon$default = jkc.pointerHoverIcon$default(androidx.compose.foundation.f.hoverable$default(textRange(eVarClip, cVar.getStart(), cVar.getEnd()), voaVar, r12, i4, null), hkc.a.getHand(), r12, i4, null);
                boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(this) | jm2VarStartRestartGroup.changed(cVar) | jm2VarStartRestartGroup.changedInstance(f6hVar);
                Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = new a(cVar, f6hVar);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                wa1.Box(androidx.compose.foundation.d.m262combinedClickableXVZzFYc(eVarPointerHoverIcon$default, voaVar, null, (252 & 4) != 0, (252 & 8) != 0 ? null : null, (252 & 16) != 0 ? null : null, (252 & 32) != 0 ? null : null, (252 & 64) != 0 ? null : null, (252 & 128) != 0 ? null : null, (dm6) objRememberedValue2), jm2VarStartRestartGroup, r12);
                bff<Boolean> bffVarCollectIsHoveredAsState = h97.collectIsHoveredAsState(voaVar, jm2VarStartRestartGroup, 6);
                bff<Boolean> bffVarCollectIsFocusedAsState = ab6.collectIsFocusedAsState(voaVar, jm2VarStartRestartGroup, 6);
                bff<Boolean> bffVarCollectIsPressedAsState = ysc.collectIsPressedAsState(voaVar, jm2VarStartRestartGroup, 6);
                Boolean boolValueOf = Boolean.valueOf(LinksComposables$lambda$13$lambda$9(bffVarCollectIsHoveredAsState));
                Boolean boolValueOf2 = Boolean.valueOf(LinksComposables$lambda$13$lambda$10(bffVarCollectIsFocusedAsState));
                Boolean boolValueOf3 = Boolean.valueOf(LinksComposables$lambda$13$lambda$11(bffVarCollectIsPressedAsState));
                n5g styles = cVar.getItem().getStyles();
                eaf style = styles != null ? styles.getStyle() : null;
                n5g styles2 = cVar.getItem().getStyles();
                eaf focusedStyle = styles2 != null ? styles2.getFocusedStyle() : null;
                n5g styles3 = cVar.getItem().getStyles();
                eaf hoveredStyle = styles3 != null ? styles3.getHoveredStyle() : null;
                n5g styles4 = cVar.getItem().getStyles();
                Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, style, focusedStyle, hoveredStyle, styles4 != null ? styles4.getPressedStyle() : null};
                boolean zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(this) | jm2VarStartRestartGroup.changed(cVar) | jm2VarStartRestartGroup.changed(bffVarCollectIsFocusedAsState) | jm2VarStartRestartGroup.changed(bffVarCollectIsHoveredAsState) | jm2VarStartRestartGroup.changed(bffVarCollectIsPressedAsState);
                Object objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == aVar.getEmpty()) {
                    Object bVar = new b(cVar, bffVarCollectIsFocusedAsState, bffVarCollectIsHoveredAsState, bffVarCollectIsPressedAsState);
                    jm2VarStartRestartGroup.updateRememberedValue(bVar);
                    objRememberedValue3 = bVar;
                }
                StyleAnnotation(objArr, (gm6) objRememberedValue3, jm2VarStartRestartGroup, (i3 << 6) & j.b);
                i5++;
                i4 = 2;
                r12 = 0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(i2));
        }
    }

    @dza
    public final iz applyAnnotators$foundation_release() {
        iz annotatedString;
        if (this.d.isEmpty()) {
            annotatedString = this.c;
        } else {
            iz.a aVar = new iz.a(0, 1, null);
            aVar.append(this.a);
            f1g f1gVar = new f1g(aVar);
            p7f<gm6<f1g, u1h>> p7fVar = this.d;
            int size = p7fVar.size();
            for (int i2 = 0; i2 < size; i2++) {
                p7fVar.get(i2).invoke(f1gVar);
            }
            annotatedString = aVar.toAnnotatedString();
        }
        this.c = annotatedString;
        return annotatedString;
    }

    @dza
    public final iz getInitialText$foundation_release() {
        return this.a;
    }

    @dza
    public final dm6<Boolean> getShouldMeasureLinks() {
        return new g();
    }

    @dza
    public final iz getText$foundation_release() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final d5g getTextLayoutResult() {
        return (d5g) this.b.getValue();
    }

    public final void setText$foundation_release(@dza iz izVar) {
        this.c = izVar;
    }

    public final void setTextLayoutResult(@k1b d5g d5gVar) {
        this.b.setValue(d5gVar);
    }
}
