package defpackage;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,1133:1\n314#2,6:1134\n323#2:1155\n314#2,6:1156\n323#2:1177\n314#2,6:1178\n323#2:1199\n261#3,15:1140\n261#3,15:1162\n261#3,15:1184\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n*L\n366#1:1134,6\n366#1:1155\n385#1:1156,6\n385#1:1177\n98#1:1178,6\n98#1:1199\n366#1:1140,15\n385#1:1162,15\n98#1:1184,15\n*E\n"})
@smd(34)
public final class x37 {

    @dza
    public static final x37 a = new x37();
    public static final int b = 0;

    public static final class a extends ah8 implements gm6<mi9, CharSequence> {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ gdd.f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.f fVar, gdd.f fVar2) {
            super(1);
            this.a = fVar;
            this.b = fVar2;
        }

        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(@dza mi9 mi9Var) {
            gdd.f fVar = this.a;
            if (fVar.a == -1) {
                fVar.a = mi9Var.getRange().getFirst();
            }
            this.b.a = mi9Var.getRange().getLast() + 1;
            return "";
        }
    }

    public static final class b extends ah8 implements gm6<mi9, CharSequence> {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ gdd.f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.f fVar, gdd.f fVar2) {
            super(1);
            this.a = fVar;
            this.b = fVar2;
        }

        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(@dza mi9 mi9Var) {
            gdd.f fVar = this.a;
            if (fVar.a == -1) {
                fVar.a = mi9Var.getRange().getFirst();
            }
            this.b.a = mi9Var.getRange().getLast() + 1;
            return "";
        }
    }

    private x37() {
    }

    @la4
    private final int fallback(sng sngVar, HandwritingGesture handwritingGesture) {
        s3g s3gVar = sngVar.a;
        nr7 nr7Var = sngVar.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        s3gVar.getMainBuffer$foundation_release().clearHighlight();
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        sng.replaceSelectedText$default(sngVar, fallbackText, true, null, 4, null);
        return 5;
    }

    @la4
    private final int fallbackOnLegacyTextField(HandwritingGesture handwritingGesture, gm6<? super go4, u1h> gm6Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        gm6Var.invoke(new ec2(fallbackText, 1));
        return 5;
    }

    /* JADX INFO: renamed from: highlightRange-XJREzCE, reason: not valid java name */
    private final void m5164highlightRangeXJREzCE(sng sngVar, long j, int i) {
        if (!e6g.m1547getCollapsedimpl(j)) {
            sngVar.m4411highlightCharsIn7RAjNK8(i, j);
            return;
        }
        s3g s3gVar = sngVar.a;
        nr7 nr7Var = sngVar.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        s3gVar.getMainBuffer$foundation_release().clearHighlight();
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    @la4
    private final int performDeleteGesture(sng sngVar, DeleteGesture deleteGesture, h5g h5gVar) {
        int iM5168toTextGranularityNUwxegE = m5168toTextGranularityNUwxegE(deleteGesture.getGranularity());
        long jM5375getRangeForScreenRectOH9lIzo = y37.m5375getRangeForScreenRectOH9lIzo(h5gVar, scd.toComposeRect(deleteGesture.getDeletionArea()), iM5168toTextGranularityNUwxegE, i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5375getRangeForScreenRectOH9lIzo)) {
            return a.fallback(sngVar, s37.a(deleteGesture));
        }
        m5165performDeletionSbBc2M(sngVar, jM5375getRangeForScreenRectOH9lIzo, d4g.m1235equalsimpl0(iM5168toTextGranularityNUwxegE, d4g.b.m1240getWordDRrd7Zo()));
        return 1;
    }

    @la4
    private final int performDeleteRangeGesture(sng sngVar, DeleteRangeGesture deleteRangeGesture, h5g h5gVar) {
        int iM5168toTextGranularityNUwxegE = m5168toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
        long jM5377getRangeForScreenRectsO048IG0 = y37.m5377getRangeForScreenRectsO048IG0(h5gVar, scd.toComposeRect(deleteRangeGesture.getDeletionStartArea()), scd.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM5168toTextGranularityNUwxegE, i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5377getRangeForScreenRectsO048IG0)) {
            return a.fallback(sngVar, s37.a(deleteRangeGesture));
        }
        m5165performDeletionSbBc2M(sngVar, jM5377getRangeForScreenRectsO048IG0, d4g.m1235equalsimpl0(iM5168toTextGranularityNUwxegE, d4g.b.m1240getWordDRrd7Zo()));
        return 1;
    }

    @la4
    /* JADX INFO: renamed from: performDeletion-Sb-Bc2M, reason: not valid java name */
    private final void m5165performDeletionSbBc2M(sng sngVar, long j, boolean z) {
        if (z) {
            j = y37.m5366adjustHandwritingDeleteGestureRange72CqOWE(j, sngVar.getVisualText());
        }
        sng.m4410replaceTextM8tDOmk$default(sngVar, "", j, null, false, 12, null);
    }

    @la4
    /* JADX INFO: renamed from: performDeletionOnLegacyTextField-vJH6DeI, reason: not valid java name */
    private final void m5166performDeletionOnLegacyTextFieldvJH6DeI(long j, iz izVar, boolean z, gm6<? super go4, u1h> gm6Var) {
        if (z) {
            j = y37.m5366adjustHandwritingDeleteGestureRange72CqOWE(j, izVar);
        }
        gm6Var.invoke(y37.compoundEditCommand(new rne(e6g.m1548getEndimpl(j), e6g.m1548getEndimpl(j)), new gy3(e6g.m1549getLengthimpl(j), 0)));
    }

    @la4
    private final int performInsertGesture(sng sngVar, InsertGesture insertGesture, h5g h5gVar, bgh bghVar) {
        int iM5370getOffsetForHandwritingGestured4ec7I = y37.m5370getOffsetForHandwritingGestured4ec7I(h5gVar, y37.toOffset(insertGesture.getInsertionPoint()), bghVar);
        if (iM5370getOffsetForHandwritingGestured4ec7I == -1) {
            return fallback(sngVar, s37.a(insertGesture));
        }
        sng.m4410replaceTextM8tDOmk$default(sngVar, insertGesture.getTextToInsert(), f6g.TextRange(iM5370getOffsetForHandwritingGestured4ec7I), null, false, 12, null);
        return 1;
    }

    @la4
    private final void performInsertionOnLegacyTextField(int i, String str, gm6<? super go4, u1h> gm6Var) {
        gm6Var.invoke(y37.compoundEditCommand(new rne(i, i), new ec2(str, 1)));
    }

    @la4
    private final int performJoinOrSplitGesture(sng sngVar, JoinOrSplitGesture joinOrSplitGesture, h5g h5gVar, bgh bghVar) {
        d5g layoutResult;
        if (sngVar.getOutputText() != sngVar.getUntransformedText()) {
            return 3;
        }
        int iM5370getOffsetForHandwritingGestured4ec7I = y37.m5370getOffsetForHandwritingGestured4ec7I(h5gVar, y37.toOffset(joinOrSplitGesture.getJoinOrSplitPoint()), bghVar);
        if (iM5370getOffsetForHandwritingGestured4ec7I == -1 || ((layoutResult = h5gVar.getLayoutResult()) != null && y37.isBiDiBoundary(layoutResult, iM5370getOffsetForHandwritingGestured4ec7I))) {
            return fallback(sngVar, s37.a(joinOrSplitGesture));
        }
        long jRangeOfWhitespaces = y37.rangeOfWhitespaces(sngVar.getVisualText(), iM5370getOffsetForHandwritingGestured4ec7I);
        if (e6g.m1547getCollapsedimpl(jRangeOfWhitespaces)) {
            sng.m4410replaceTextM8tDOmk$default(sngVar, f.z, jRangeOfWhitespaces, null, false, 12, null);
        } else {
            m5165performDeletionSbBc2M(sngVar, jRangeOfWhitespaces, false);
        }
        return 1;
    }

    @la4
    private final int performRemoveSpaceGesture(sng sngVar, RemoveSpaceGesture removeSpaceGesture, h5g h5gVar, bgh bghVar) {
        long jM5372getRangeForRemoveSpaceGesture5iVPX68 = y37.m5372getRangeForRemoveSpaceGesture5iVPX68(h5gVar.getLayoutResult(), y37.toOffset(removeSpaceGesture.getStartPoint()), y37.toOffset(removeSpaceGesture.getEndPoint()), h5gVar.getTextLayoutNodeCoordinates(), bghVar);
        if (e6g.m1547getCollapsedimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68)) {
            return a.fallback(sngVar, s37.a(removeSpaceGesture));
        }
        gdd.f fVar = new gdd.f();
        fVar.a = -1;
        gdd.f fVar2 = new gdd.f();
        fVar2.a = -1;
        String strReplace = new med("\\s+").replace(f6g.m1769substringFDrldGo(sngVar.getVisualText(), jM5372getRangeForRemoveSpaceGesture5iVPX68), new a(fVar, fVar2));
        if (fVar.a == -1 || fVar2.a == -1) {
            return fallback(sngVar, s37.a(removeSpaceGesture));
        }
        long jTextRange = f6g.TextRange(e6g.m1553getStartimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) + fVar.a, e6g.m1553getStartimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) + fVar2.a);
        String strSubstring = strReplace.substring(fVar.a, strReplace.length() - (e6g.m1549getLengthimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) - fVar2.a));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sng.m4410replaceTextM8tDOmk$default(sngVar, strSubstring, jTextRange, null, false, 12, null);
        return 1;
    }

    @la4
    private final int performSelectGesture(sng sngVar, SelectGesture selectGesture, h5g h5gVar) {
        long jM5375getRangeForScreenRectOH9lIzo = y37.m5375getRangeForScreenRectOH9lIzo(h5gVar, scd.toComposeRect(selectGesture.getSelectionArea()), m5168toTextGranularityNUwxegE(selectGesture.getGranularity()), i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5375getRangeForScreenRectOH9lIzo)) {
            return a.fallback(sngVar, s37.a(selectGesture));
        }
        sngVar.m4417selectCharsIn5zctL8(jM5375getRangeForScreenRectOH9lIzo);
        return 1;
    }

    @la4
    private final int performSelectRangeGesture(sng sngVar, SelectRangeGesture selectRangeGesture, h5g h5gVar) {
        long jM5377getRangeForScreenRectsO048IG0 = y37.m5377getRangeForScreenRectsO048IG0(h5gVar, scd.toComposeRect(selectRangeGesture.getSelectionStartArea()), scd.toComposeRect(selectRangeGesture.getSelectionEndArea()), m5168toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5377getRangeForScreenRectsO048IG0)) {
            return a.fallback(sngVar, s37.a(selectRangeGesture));
        }
        sngVar.m4417selectCharsIn5zctL8(jM5377getRangeForScreenRectsO048IG0);
        return 1;
    }

    @la4
    /* JADX INFO: renamed from: performSelectionOnLegacyTextField-8ffj60Q, reason: not valid java name */
    private final void m5167performSelectionOnLegacyTextField8ffj60Q(long j, k3g k3gVar, gm6<? super go4, u1h> gm6Var) {
        gm6Var.invoke(new rne(e6g.m1553getStartimpl(j), e6g.m1548getEndimpl(j)));
        if (k3gVar != null) {
            k3gVar.enterSelectionMode$foundation_release(true);
        }
    }

    @la4
    private final void previewDeleteGesture(sng sngVar, DeleteGesture deleteGesture, h5g h5gVar) {
        m5164highlightRangeXJREzCE(sngVar, y37.m5375getRangeForScreenRectOH9lIzo(h5gVar, scd.toComposeRect(deleteGesture.getDeletionArea()), m5168toTextGranularityNUwxegE(deleteGesture.getGranularity()), i4g.a.getContainsCenter()), e4g.b.m1529getHandwritingDeletePreviewsxJuwY());
    }

    @la4
    private final void previewDeleteRangeGesture(sng sngVar, DeleteRangeGesture deleteRangeGesture, h5g h5gVar) {
        m5164highlightRangeXJREzCE(sngVar, y37.m5377getRangeForScreenRectsO048IG0(h5gVar, scd.toComposeRect(deleteRangeGesture.getDeletionStartArea()), scd.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m5168toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), i4g.a.getContainsCenter()), e4g.b.m1529getHandwritingDeletePreviewsxJuwY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$1(sng sngVar) {
        s3g s3gVar = sngVar.a;
        nr7 nr7Var = sngVar.b;
        q2g q2gVar = q2g.MergeIfPossible;
        s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        s3gVar.getMainBuffer$foundation_release().clearHighlight();
        s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewHandwritingGesture$lambda$9(k3g k3gVar) {
        if (k3gVar != null) {
            k3gVar.clearPreviewHighlight$foundation_release();
        }
    }

    @la4
    private final void previewSelectGesture(sng sngVar, SelectGesture selectGesture, h5g h5gVar) {
        m5164highlightRangeXJREzCE(sngVar, y37.m5375getRangeForScreenRectOH9lIzo(h5gVar, scd.toComposeRect(selectGesture.getSelectionArea()), m5168toTextGranularityNUwxegE(selectGesture.getGranularity()), i4g.a.getContainsCenter()), e4g.b.m1530getHandwritingSelectPreviewsxJuwY());
    }

    @la4
    private final void previewSelectRangeGesture(sng sngVar, SelectRangeGesture selectRangeGesture, h5g h5gVar) {
        m5164highlightRangeXJREzCE(sngVar, y37.m5377getRangeForScreenRectsO048IG0(h5gVar, scd.toComposeRect(selectRangeGesture.getSelectionStartArea()), scd.toComposeRect(selectRangeGesture.getSelectionEndArea()), m5168toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), i4g.a.getContainsCenter()), e4g.b.m1530getHandwritingSelectPreviewsxJuwY());
    }

    @la4
    /* JADX INFO: renamed from: toTextGranularity-NUwxegE, reason: not valid java name */
    private final int m5168toTextGranularityNUwxegE(int i) {
        if (i != 1) {
            return i != 2 ? d4g.b.m1239getCharacterDRrd7Zo() : d4g.b.m1239getCharacterDRrd7Zo();
        }
        return d4g.b.m1240getWordDRrd7Zo();
    }

    @la4
    public final int performHandwritingGesture$foundation_release(@dza sng sngVar, @dza HandwritingGesture handwritingGesture, @dza h5g h5gVar, @k1b bgh bghVar) {
        if (t37.a(handwritingGesture)) {
            return performSelectGesture(sngVar, u37.a(handwritingGesture), h5gVar);
        }
        if (r27.a(handwritingGesture)) {
            return performDeleteGesture(sngVar, s27.a(handwritingGesture), h5gVar);
        }
        if (t27.a(handwritingGesture)) {
            return performSelectRangeGesture(sngVar, u27.a(handwritingGesture), h5gVar);
        }
        if (v27.a(handwritingGesture)) {
            return performDeleteRangeGesture(sngVar, w27.a(handwritingGesture), h5gVar);
        }
        if (e37.a(handwritingGesture)) {
            return performJoinOrSplitGesture(sngVar, f37.a(handwritingGesture), h5gVar, bghVar);
        }
        if (z27.a(handwritingGesture)) {
            return performInsertGesture(sngVar, a37.a(handwritingGesture), h5gVar, bghVar);
        }
        if (c37.a(handwritingGesture)) {
            return performRemoveSpaceGesture(sngVar, d37.a(handwritingGesture), h5gVar, bghVar);
        }
        return 2;
    }

    @la4
    public final boolean previewHandwritingGesture$foundation_release(@dza final sng sngVar, @dza PreviewableHandwritingGesture previewableHandwritingGesture, @dza h5g h5gVar, @k1b CancellationSignal cancellationSignal) {
        if (t37.a(previewableHandwritingGesture)) {
            previewSelectGesture(sngVar, u37.a(previewableHandwritingGesture), h5gVar);
        } else if (r27.a(previewableHandwritingGesture)) {
            previewDeleteGesture(sngVar, s27.a(previewableHandwritingGesture), h5gVar);
        } else if (t27.a(previewableHandwritingGesture)) {
            previewSelectRangeGesture(sngVar, u27.a(previewableHandwritingGesture), h5gVar);
        } else {
            if (!v27.a(previewableHandwritingGesture)) {
                return false;
            }
            previewDeleteRangeGesture(sngVar, w27.a(previewableHandwritingGesture), h5gVar);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: w37
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                x37.previewHandwritingGesture$lambda$1(sngVar);
            }
        });
        return true;
    }

    @la4
    private final int performInsertGesture(dr8 dr8Var, InsertGesture insertGesture, bgh bghVar, gm6<? super go4, u1h> gm6Var) {
        e5g layoutResult;
        d5g value;
        if (bghVar != null) {
            int iM5369getOffsetForHandwritingGestured4ec7I = y37.m5369getOffsetForHandwritingGestured4ec7I(dr8Var, y37.toOffset(insertGesture.getInsertionPoint()), bghVar);
            if (iM5369getOffsetForHandwritingGestured4ec7I != -1 && ((layoutResult = dr8Var.getLayoutResult()) == null || (value = layoutResult.getValue()) == null || !y37.isBiDiBoundary(value, iM5369getOffsetForHandwritingGestured4ec7I))) {
                performInsertionOnLegacyTextField(iM5369getOffsetForHandwritingGestured4ec7I, insertGesture.getTextToInsert(), gm6Var);
                return 1;
            }
            return fallbackOnLegacyTextField(s37.a(insertGesture), gm6Var);
        }
        return fallbackOnLegacyTextField(s37.a(insertGesture), gm6Var);
    }

    @la4
    public final boolean previewHandwritingGesture$foundation_release(@dza dr8 dr8Var, @dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b final k3g k3gVar, @k1b CancellationSignal cancellationSignal) {
        d5g value;
        c5g layoutInput;
        iz untransformedText = dr8Var.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        e5g layoutResult = dr8Var.getLayoutResult();
        if (!t08.areEqual(untransformedText, (layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (t37.a(previewableHandwritingGesture)) {
            previewSelectGesture(dr8Var, u37.a(previewableHandwritingGesture), k3gVar);
        } else if (r27.a(previewableHandwritingGesture)) {
            previewDeleteGesture(dr8Var, s27.a(previewableHandwritingGesture), k3gVar);
        } else if (t27.a(previewableHandwritingGesture)) {
            previewSelectRangeGesture(dr8Var, u27.a(previewableHandwritingGesture), k3gVar);
        } else {
            if (!v27.a(previewableHandwritingGesture)) {
                return false;
            }
            previewDeleteRangeGesture(dr8Var, w27.a(previewableHandwritingGesture), k3gVar);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: v37
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                x37.previewHandwritingGesture$lambda$9(k3gVar);
            }
        });
        return true;
    }

    @la4
    private final int performSelectGesture(dr8 dr8Var, SelectGesture selectGesture, k3g k3gVar, gm6<? super go4, u1h> gm6Var) {
        long jM5374getRangeForScreenRectOH9lIzo = y37.m5374getRangeForScreenRectOH9lIzo(dr8Var, scd.toComposeRect(selectGesture.getSelectionArea()), m5168toTextGranularityNUwxegE(selectGesture.getGranularity()), i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5374getRangeForScreenRectOH9lIzo)) {
            return a.fallbackOnLegacyTextField(s37.a(selectGesture), gm6Var);
        }
        m5167performSelectionOnLegacyTextField8ffj60Q(jM5374getRangeForScreenRectOH9lIzo, k3gVar, gm6Var);
        return 1;
    }

    @la4
    private final void previewDeleteGesture(dr8 dr8Var, DeleteGesture deleteGesture, k3g k3gVar) {
        if (k3gVar != null) {
            k3gVar.m2552setDeletionPreviewHighlight5zctL8$foundation_release(y37.m5374getRangeForScreenRectOH9lIzo(dr8Var, scd.toComposeRect(deleteGesture.getDeletionArea()), m5168toTextGranularityNUwxegE(deleteGesture.getGranularity()), i4g.a.getContainsCenter()));
        }
    }

    @la4
    private final void previewSelectGesture(dr8 dr8Var, SelectGesture selectGesture, k3g k3gVar) {
        if (k3gVar != null) {
            k3gVar.m2553setSelectionPreviewHighlight5zctL8$foundation_release(y37.m5374getRangeForScreenRectOH9lIzo(dr8Var, scd.toComposeRect(selectGesture.getSelectionArea()), m5168toTextGranularityNUwxegE(selectGesture.getGranularity()), i4g.a.getContainsCenter()));
        }
    }

    @la4
    private final int performDeleteGesture(dr8 dr8Var, DeleteGesture deleteGesture, iz izVar, gm6<? super go4, u1h> gm6Var) {
        int iM5168toTextGranularityNUwxegE = m5168toTextGranularityNUwxegE(deleteGesture.getGranularity());
        long jM5374getRangeForScreenRectOH9lIzo = y37.m5374getRangeForScreenRectOH9lIzo(dr8Var, scd.toComposeRect(deleteGesture.getDeletionArea()), iM5168toTextGranularityNUwxegE, i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5374getRangeForScreenRectOH9lIzo)) {
            return a.fallbackOnLegacyTextField(s37.a(deleteGesture), gm6Var);
        }
        m5166performDeletionOnLegacyTextFieldvJH6DeI(jM5374getRangeForScreenRectOH9lIzo, izVar, d4g.m1235equalsimpl0(iM5168toTextGranularityNUwxegE, d4g.b.m1240getWordDRrd7Zo()), gm6Var);
        return 1;
    }

    @la4
    private final int performSelectRangeGesture(dr8 dr8Var, SelectRangeGesture selectRangeGesture, k3g k3gVar, gm6<? super go4, u1h> gm6Var) {
        long jM5376getRangeForScreenRectsO048IG0 = y37.m5376getRangeForScreenRectsO048IG0(dr8Var, scd.toComposeRect(selectRangeGesture.getSelectionStartArea()), scd.toComposeRect(selectRangeGesture.getSelectionEndArea()), m5168toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5376getRangeForScreenRectsO048IG0)) {
            return a.fallbackOnLegacyTextField(s37.a(selectRangeGesture), gm6Var);
        }
        m5167performSelectionOnLegacyTextField8ffj60Q(jM5376getRangeForScreenRectsO048IG0, k3gVar, gm6Var);
        return 1;
    }

    @la4
    private final void previewDeleteRangeGesture(dr8 dr8Var, DeleteRangeGesture deleteRangeGesture, k3g k3gVar) {
        if (k3gVar != null) {
            k3gVar.m2552setDeletionPreviewHighlight5zctL8$foundation_release(y37.m5376getRangeForScreenRectsO048IG0(dr8Var, scd.toComposeRect(deleteRangeGesture.getDeletionStartArea()), scd.toComposeRect(deleteRangeGesture.getDeletionEndArea()), m5168toTextGranularityNUwxegE(deleteRangeGesture.getGranularity()), i4g.a.getContainsCenter()));
        }
    }

    @la4
    private final void previewSelectRangeGesture(dr8 dr8Var, SelectRangeGesture selectRangeGesture, k3g k3gVar) {
        if (k3gVar != null) {
            k3gVar.m2553setSelectionPreviewHighlight5zctL8$foundation_release(y37.m5376getRangeForScreenRectsO048IG0(dr8Var, scd.toComposeRect(selectRangeGesture.getSelectionStartArea()), scd.toComposeRect(selectRangeGesture.getSelectionEndArea()), m5168toTextGranularityNUwxegE(selectRangeGesture.getGranularity()), i4g.a.getContainsCenter()));
        }
    }

    @la4
    private final int performDeleteRangeGesture(dr8 dr8Var, DeleteRangeGesture deleteRangeGesture, iz izVar, gm6<? super go4, u1h> gm6Var) {
        int iM5168toTextGranularityNUwxegE = m5168toTextGranularityNUwxegE(deleteRangeGesture.getGranularity());
        long jM5376getRangeForScreenRectsO048IG0 = y37.m5376getRangeForScreenRectsO048IG0(dr8Var, scd.toComposeRect(deleteRangeGesture.getDeletionStartArea()), scd.toComposeRect(deleteRangeGesture.getDeletionEndArea()), iM5168toTextGranularityNUwxegE, i4g.a.getContainsCenter());
        if (e6g.m1547getCollapsedimpl(jM5376getRangeForScreenRectsO048IG0)) {
            return a.fallbackOnLegacyTextField(s37.a(deleteRangeGesture), gm6Var);
        }
        m5166performDeletionOnLegacyTextFieldvJH6DeI(jM5376getRangeForScreenRectsO048IG0, izVar, d4g.m1235equalsimpl0(iM5168toTextGranularityNUwxegE, d4g.b.m1240getWordDRrd7Zo()), gm6Var);
        return 1;
    }

    @la4
    private final int performJoinOrSplitGesture(dr8 dr8Var, JoinOrSplitGesture joinOrSplitGesture, iz izVar, bgh bghVar, gm6<? super go4, u1h> gm6Var) {
        e5g layoutResult;
        d5g value;
        if (bghVar != null) {
            int iM5369getOffsetForHandwritingGestured4ec7I = y37.m5369getOffsetForHandwritingGestured4ec7I(dr8Var, y37.toOffset(joinOrSplitGesture.getJoinOrSplitPoint()), bghVar);
            if (iM5369getOffsetForHandwritingGestured4ec7I != -1 && ((layoutResult = dr8Var.getLayoutResult()) == null || (value = layoutResult.getValue()) == null || !y37.isBiDiBoundary(value, iM5369getOffsetForHandwritingGestured4ec7I))) {
                long jRangeOfWhitespaces = y37.rangeOfWhitespaces(izVar, iM5369getOffsetForHandwritingGestured4ec7I);
                if (e6g.m1547getCollapsedimpl(jRangeOfWhitespaces)) {
                    performInsertionOnLegacyTextField(e6g.m1553getStartimpl(jRangeOfWhitespaces), f.z, gm6Var);
                } else {
                    m5166performDeletionOnLegacyTextFieldvJH6DeI(jRangeOfWhitespaces, izVar, false, gm6Var);
                }
                return 1;
            }
            return fallbackOnLegacyTextField(s37.a(joinOrSplitGesture), gm6Var);
        }
        return fallbackOnLegacyTextField(s37.a(joinOrSplitGesture), gm6Var);
    }

    @la4
    public final int performHandwritingGesture$foundation_release(@dza dr8 dr8Var, @dza HandwritingGesture handwritingGesture, @k1b k3g k3gVar, @k1b bgh bghVar, @dza gm6<? super go4, u1h> gm6Var) {
        d5g value;
        c5g layoutInput;
        iz untransformedText = dr8Var.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        e5g layoutResult = dr8Var.getLayoutResult();
        if (!t08.areEqual(untransformedText, (layoutResult == null || (value = layoutResult.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (t37.a(handwritingGesture)) {
            return performSelectGesture(dr8Var, u37.a(handwritingGesture), k3gVar, gm6Var);
        }
        if (r27.a(handwritingGesture)) {
            return performDeleteGesture(dr8Var, s27.a(handwritingGesture), untransformedText, gm6Var);
        }
        if (t27.a(handwritingGesture)) {
            return performSelectRangeGesture(dr8Var, u27.a(handwritingGesture), k3gVar, gm6Var);
        }
        if (v27.a(handwritingGesture)) {
            return performDeleteRangeGesture(dr8Var, w27.a(handwritingGesture), untransformedText, gm6Var);
        }
        if (e37.a(handwritingGesture)) {
            return performJoinOrSplitGesture(dr8Var, f37.a(handwritingGesture), untransformedText, bghVar, gm6Var);
        }
        if (z27.a(handwritingGesture)) {
            return performInsertGesture(dr8Var, a37.a(handwritingGesture), bghVar, gm6Var);
        }
        if (c37.a(handwritingGesture)) {
            return performRemoveSpaceGesture(dr8Var, d37.a(handwritingGesture), untransformedText, bghVar, gm6Var);
        }
        return 2;
    }

    @la4
    private final int performRemoveSpaceGesture(dr8 dr8Var, RemoveSpaceGesture removeSpaceGesture, iz izVar, bgh bghVar, gm6<? super go4, u1h> gm6Var) {
        e5g layoutResult = dr8Var.getLayoutResult();
        long jM5372getRangeForRemoveSpaceGesture5iVPX68 = y37.m5372getRangeForRemoveSpaceGesture5iVPX68(layoutResult != null ? layoutResult.getValue() : null, y37.toOffset(removeSpaceGesture.getStartPoint()), y37.toOffset(removeSpaceGesture.getEndPoint()), dr8Var.getLayoutCoordinates(), bghVar);
        if (e6g.m1547getCollapsedimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68)) {
            return a.fallbackOnLegacyTextField(s37.a(removeSpaceGesture), gm6Var);
        }
        gdd.f fVar = new gdd.f();
        fVar.a = -1;
        gdd.f fVar2 = new gdd.f();
        fVar2.a = -1;
        String strReplace = new med("\\s+").replace(f6g.m1769substringFDrldGo(izVar, jM5372getRangeForRemoveSpaceGesture5iVPX68), new b(fVar, fVar2));
        if (fVar.a != -1 && fVar2.a != -1) {
            int iM1553getStartimpl = e6g.m1553getStartimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) + fVar.a;
            int iM1553getStartimpl2 = e6g.m1553getStartimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) + fVar2.a;
            String strSubstring = strReplace.substring(fVar.a, strReplace.length() - (e6g.m1549getLengthimpl(jM5372getRangeForRemoveSpaceGesture5iVPX68) - fVar2.a));
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            gm6Var.invoke(y37.compoundEditCommand(new rne(iM1553getStartimpl, iM1553getStartimpl2), new ec2(strSubstring, 1)));
            return 1;
        }
        return fallbackOnLegacyTextField(s37.a(removeSpaceGesture), gm6Var);
    }
}
