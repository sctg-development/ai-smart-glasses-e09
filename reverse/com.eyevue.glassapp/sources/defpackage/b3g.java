package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldMagnifier.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
public final class b3g {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s17.values().length];
            try {
                iArr[s17.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s17.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s17.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-hUlJWOE, reason: not valid java name */
    public static final long m856calculateSelectionMagnifierCenterAndroidhUlJWOE(@dza sng sngVar, @dza n3g n3gVar, @dza h5g h5gVar, long j) {
        int iM1553getStartimpl;
        long jM3346getHandleDragPositionF1C5BW0 = n3gVar.m3346getHandleDragPositionF1C5BW0();
        if (oib.m3588isUnspecifiedk4lQ0M(jM3346getHandleDragPositionF1C5BW0) || sngVar.getVisualText().length() == 0) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        long jM1756getSelectiond9O1mEE = sngVar.getVisualText().m1756getSelectiond9O1mEE();
        s17 draggingHandle = n3gVar.getDraggingHandle();
        int i = draggingHandle == null ? -1 : a.a[draggingHandle.ordinal()];
        if (i == -1) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        if (i == 1 || i == 2) {
            iM1553getStartimpl = e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE);
        } else {
            if (i != 3) {
                throw new ixa();
            }
            iM1553getStartimpl = e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE);
        }
        d5g layoutResult = h5gVar.getLayoutResult();
        if (layoutResult == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        float fM2899getXimpl = kib.m2899getXimpl(jM3346getHandleDragPositionF1C5BW0);
        int lineForOffset = layoutResult.getLineForOffset(iM1553getStartimpl);
        float lineLeft = layoutResult.getLineLeft(lineForOffset);
        float lineRight = layoutResult.getLineRight(lineForOffset);
        float fCoerceIn = y6d.coerceIn(fM2899getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        if (!xu7.m5246equalsimpl0(j, xu7.b.m5253getZeroYbymL2g()) && Math.abs(fM2899getXimpl - fCoerceIn) > xu7.m5248getWidthimpl(j) / 2) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        float lineTop = layoutResult.getLineTop(lineForOffset);
        long jOffset = oib.Offset(fCoerceIn, ((layoutResult.getLineBottom(lineForOffset) - lineTop) / 2) + lineTop);
        ri8 textLayoutNodeCoordinates = h5gVar.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            if (!textLayoutNodeCoordinates.isAttached()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null) {
                jOffset = i5g.m2257coerceIn3MmeM6k(jOffset, zde.visibleBounds(textLayoutNodeCoordinates));
            }
        }
        return i5g.m2259fromTextLayoutToCoreUv8p0NA(h5gVar, jOffset);
    }
}
