package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1073:1\n33#2,6:1074\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n*L\n945#1:1074,6\n*E\n"})
public final class zde {

    @dza
    public static final ocd a = new ocd(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s17.values().length];
            try {
                iArr[s17.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s17.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s17.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m5609calculateSelectionMagnifierCenterAndroidO0kMr_c(@dza yde ydeVar, long j) {
        fde selection = ydeVar.getSelection();
        if (selection == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        s17 draggingHandle = ydeVar.getDraggingHandle();
        int i = draggingHandle == null ? -1 : a.a[draggingHandle.ordinal()];
        if (i == -1) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        if (i == 1) {
            return m5611getMagnifierCenterJVtK1S4(ydeVar, j, selection.getStart());
        }
        if (i == 2) {
            return m5611getMagnifierCenterJVtK1S4(ydeVar, j, selection.getEnd());
        }
        if (i != 3) {
            throw new ixa();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m5610containsInclusiveUv8p0NA(@dza ocd ocdVar, long j) {
        float left = ocdVar.getLeft();
        float right = ocdVar.getRight();
        float fM2899getXimpl = kib.m2899getXimpl(j);
        if (left <= fM2899getXimpl && fM2899getXimpl <= right) {
            float top = ocdVar.getTop();
            float bottom = ocdVar.getBottom();
            float fM2900getYimpl = kib.m2900getYimpl(j);
            if (top <= fM2900getYimpl && fM2900getYimpl <= bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> firstAndLast(List<? extends T> list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : t82.listOf(d92.first((List) list), d92.last((List) list));
    }

    /* JADX INFO: renamed from: getMagnifierCenter-JVtK1S4, reason: not valid java name */
    private static final long m5611getMagnifierCenterJVtK1S4(yde ydeVar, long j, fde.a aVar) {
        ri8 containerLayoutCoordinates;
        ri8 layoutCoordinates;
        int offset;
        float fCoerceIn;
        bde anchorSelectable$foundation_release = ydeVar.getAnchorSelectable$foundation_release(aVar);
        if (anchorSelectable$foundation_release != null && (containerLayoutCoordinates = ydeVar.getContainerLayoutCoordinates()) != null && (layoutCoordinates = anchorSelectable$foundation_release.getLayoutCoordinates()) != null && (offset = aVar.getOffset()) <= anchorSelectable$foundation_release.getLastVisibleOffset()) {
            kib kibVarM5410getCurrentDragPosition_m7T9E = ydeVar.m5410getCurrentDragPosition_m7T9E();
            t08.checkNotNull(kibVarM5410getCurrentDragPosition_m7T9E);
            float fM2899getXimpl = kib.m2899getXimpl(layoutCoordinates.mo1627localPositionOfR5De75A(containerLayoutCoordinates, kibVarM5410getCurrentDragPosition_m7T9E.m2909unboximpl()));
            long jMo881getRangeOfLineContainingjx7JFs = anchorSelectable$foundation_release.mo881getRangeOfLineContainingjx7JFs(offset);
            if (e6g.m1547getCollapsedimpl(jMo881getRangeOfLineContainingjx7JFs)) {
                fCoerceIn = anchorSelectable$foundation_release.getLineLeft(offset);
            } else {
                float lineLeft = anchorSelectable$foundation_release.getLineLeft(e6g.m1553getStartimpl(jMo881getRangeOfLineContainingjx7JFs));
                float lineRight = anchorSelectable$foundation_release.getLineRight(e6g.m1548getEndimpl(jMo881getRangeOfLineContainingjx7JFs) - 1);
                fCoerceIn = y6d.coerceIn(fM2899getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
            }
            if (fCoerceIn == -1.0f) {
                return kib.b.m2914getUnspecifiedF1C5BW0();
            }
            if (!xu7.m5246equalsimpl0(j, xu7.b.m5253getZeroYbymL2g()) && Math.abs(fM2899getXimpl - fCoerceIn) > xu7.m5248getWidthimpl(j) / 2) {
                return kib.b.m2914getUnspecifiedF1C5BW0();
            }
            float centerYForOffset = anchorSelectable$foundation_release.getCenterYForOffset(offset);
            return centerYForOffset == -1.0f ? kib.b.m2914getUnspecifiedF1C5BW0() : containerLayoutCoordinates.mo1627localPositionOfR5De75A(layoutCoordinates, oib.Offset(fCoerceIn, centerYForOffset));
        }
        return kib.b.m2914getUnspecifiedF1C5BW0();
    }

    @dza
    @mkh
    public static final ocd getSelectedRegionRect(@dza List<? extends zvb<? extends bde, fde>> list, @dza ri8 ri8Var) {
        ri8 layoutCoordinates;
        int[] iArr;
        if (list.isEmpty()) {
            return a;
        }
        ocd ocdVar = a;
        float fComponent1 = ocdVar.component1();
        float fComponent2 = ocdVar.component2();
        float fComponent3 = ocdVar.component3();
        float fComponent4 = ocdVar.component4();
        int size = list.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            zvb<? extends bde, fde> zvbVar = list.get(i);
            bde bdeVarComponent1 = zvbVar.component1();
            fde fdeVarComponent2 = zvbVar.component2();
            int offset = fdeVarComponent2.getStart().getOffset();
            int offset2 = fdeVarComponent2.getEnd().getOffset();
            if (offset != offset2 && (layoutCoordinates = bdeVarComponent1.getLayoutCoordinates()) != null) {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                ocd ocdVar2 = a;
                float fComponent5 = ocdVar2.component1();
                float fComponent6 = ocdVar2.component2();
                float fComponent7 = ocdVar2.component3();
                float fComponent8 = ocdVar2.component4();
                int length = iArr.length;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = length;
                    ocd boundingBox = bdeVarComponent1.getBoundingBox(iArr[i2]);
                    fComponent5 = Math.min(fComponent5, boundingBox.getLeft());
                    fComponent6 = Math.min(fComponent6, boundingBox.getTop());
                    fComponent7 = Math.max(fComponent7, boundingBox.getRight());
                    fComponent8 = Math.max(fComponent8, boundingBox.getBottom());
                    i2++;
                    length = i3;
                }
                long jOffset = oib.Offset(fComponent5, fComponent6);
                long jOffset2 = oib.Offset(fComponent7, fComponent8);
                long jMo1627localPositionOfR5De75A = ri8Var.mo1627localPositionOfR5De75A(layoutCoordinates, jOffset);
                long jMo1627localPositionOfR5De75A2 = ri8Var.mo1627localPositionOfR5De75A(layoutCoordinates, jOffset2);
                fComponent1 = Math.min(fComponent1, kib.m2899getXimpl(jMo1627localPositionOfR5De75A));
                fComponent2 = Math.min(fComponent2, kib.m2900getYimpl(jMo1627localPositionOfR5De75A));
                fComponent3 = Math.max(fComponent3, kib.m2899getXimpl(jMo1627localPositionOfR5De75A2));
                fComponent4 = Math.max(fComponent4, kib.m2900getYimpl(jMo1627localPositionOfR5De75A2));
            }
            i++;
            size = size;
            c = 0;
        }
        return new ocd(fComponent1, fComponent2, fComponent3, fComponent4);
    }

    @k1b
    public static final fde merge(@k1b fde fdeVar, @k1b fde fdeVar2) {
        fde fdeVarMerge;
        return (fdeVar == null || (fdeVarMerge = fdeVar.merge(fdeVar2)) == null) ? fdeVar2 : fdeVarMerge;
    }

    @dza
    public static final ocd visibleBounds(@dza ri8 ri8Var) {
        ocd ocdVarBoundsInWindow = si8.boundsInWindow(ri8Var);
        return ucd.m4649Rect0a9Yr6o(ri8Var.mo1635windowToLocalMKHz9U(ocdVarBoundsInWindow.m3562getTopLeftF1C5BW0()), ri8Var.mo1635windowToLocalMKHz9U(ocdVarBoundsInWindow.m3556getBottomRightF1C5BW0()));
    }
}
