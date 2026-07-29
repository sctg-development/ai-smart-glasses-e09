package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextLayoutState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutState.kt\nandroidx/compose/foundation/text/input/internal/TextLayoutStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public final class i5g {
    /* JADX INFO: renamed from: coerceIn-3MmeM6k, reason: not valid java name */
    public static final long m2257coerceIn3MmeM6k(long j, @dza ocd ocdVar) {
        float right;
        float bottom;
        if (kib.m2899getXimpl(j) < ocdVar.getLeft()) {
            right = ocdVar.getLeft();
        } else {
            right = kib.m2899getXimpl(j) > ocdVar.getRight() ? ocdVar.getRight() : kib.m2899getXimpl(j);
        }
        if (kib.m2900getYimpl(j) < ocdVar.getTop()) {
            bottom = ocdVar.getTop();
        } else {
            bottom = kib.m2900getYimpl(j) > ocdVar.getBottom() ? ocdVar.getBottom() : kib.m2900getYimpl(j);
        }
        return oib.Offset(right, bottom);
    }

    /* JADX INFO: renamed from: fromDecorationToTextLayout-Uv8p0NA, reason: not valid java name */
    public static final long m2258fromDecorationToTextLayoutUv8p0NA(@dza h5g h5gVar, long j) {
        kib kibVarM2888boximpl;
        ri8 textLayoutNodeCoordinates = h5gVar.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null) {
            return j;
        }
        ri8 decoratorNodeCoordinates = h5gVar.getDecoratorNodeCoordinates();
        if (decoratorNodeCoordinates != null) {
            kibVarM2888boximpl = kib.m2888boximpl((textLayoutNodeCoordinates.isAttached() && decoratorNodeCoordinates.isAttached()) ? textLayoutNodeCoordinates.mo1627localPositionOfR5De75A(decoratorNodeCoordinates, j) : j);
        } else {
            kibVarM2888boximpl = null;
        }
        return kibVarM2888boximpl != null ? kibVarM2888boximpl.m2909unboximpl() : j;
    }

    /* JADX INFO: renamed from: fromTextLayoutToCore-Uv8p0NA, reason: not valid java name */
    public static final long m2259fromTextLayoutToCoreUv8p0NA(@dza h5g h5gVar, long j) {
        ri8 textLayoutNodeCoordinates = h5gVar.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null) {
            return j;
        }
        kib kibVarM2888boximpl = null;
        if (!textLayoutNodeCoordinates.isAttached()) {
            textLayoutNodeCoordinates = null;
        }
        if (textLayoutNodeCoordinates == null) {
            return j;
        }
        ri8 coreNodeCoordinates = h5gVar.getCoreNodeCoordinates();
        if (coreNodeCoordinates != null) {
            if (!coreNodeCoordinates.isAttached()) {
                coreNodeCoordinates = null;
            }
            if (coreNodeCoordinates != null) {
                kibVarM2888boximpl = kib.m2888boximpl(coreNodeCoordinates.mo1627localPositionOfR5De75A(textLayoutNodeCoordinates, j));
            }
        }
        return kibVarM2888boximpl != null ? kibVarM2888boximpl.m2909unboximpl() : j;
    }

    /* JADX INFO: renamed from: fromWindowToDecoration-Uv8p0NA, reason: not valid java name */
    public static final long m2260fromWindowToDecorationUv8p0NA(@dza h5g h5gVar, long j) {
        ri8 decoratorNodeCoordinates = h5gVar.getDecoratorNodeCoordinates();
        return (decoratorNodeCoordinates == null || !decoratorNodeCoordinates.isAttached()) ? j : decoratorNodeCoordinates.mo1635windowToLocalMKHz9U(j);
    }
}
