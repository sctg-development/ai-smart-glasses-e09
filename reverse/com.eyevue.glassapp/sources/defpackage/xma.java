package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMultiWidgetSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
public final class xma {
    /* JADX INFO: renamed from: appendSelectableInfo-Parwq6A, reason: not valid java name */
    public static final void m5226appendSelectableInfoParwq6A(@dza vde vdeVar, @dza d5g d5gVar, long j, long j2, long j3) {
        s64 s64VarAppendSelectableInfo_Parwq6A$otherDirection;
        s64 s64Var;
        s64 s64Var2;
        s64 s64Var3;
        s64 s64Var4;
        int previousAdjustedOffset;
        int previousAdjustedOffset2;
        fde.a start;
        fde.a end;
        ocd ocdVar = new ocd(0.0f, 0.0f, xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g()));
        s64 s64VarM5228getXDirection3MmeM6k = m5228getXDirection3MmeM6k(j, ocdVar);
        s64 s64VarM5229getYDirection3MmeM6k = m5229getYDirection3MmeM6k(j, ocdVar);
        if (vdeVar.isStartHandle()) {
            fde previousSelection = vdeVar.getPreviousSelection();
            s64VarAppendSelectableInfo_Parwq6A$otherDirection = appendSelectableInfo_Parwq6A$otherDirection(s64VarM5228getXDirection3MmeM6k, s64VarM5229getYDirection3MmeM6k, vdeVar, j3, previousSelection != null ? previousSelection.getEnd() : null);
            s64Var3 = s64VarAppendSelectableInfo_Parwq6A$otherDirection;
            s64Var4 = s64Var3;
            s64Var = s64VarM5228getXDirection3MmeM6k;
            s64Var2 = s64VarM5229getYDirection3MmeM6k;
        } else {
            fde previousSelection2 = vdeVar.getPreviousSelection();
            s64VarAppendSelectableInfo_Parwq6A$otherDirection = appendSelectableInfo_Parwq6A$otherDirection(s64VarM5228getXDirection3MmeM6k, s64VarM5229getYDirection3MmeM6k, vdeVar, j3, previousSelection2 != null ? previousSelection2.getStart() : null);
            s64Var = s64VarAppendSelectableInfo_Parwq6A$otherDirection;
            s64Var2 = s64Var;
            s64Var3 = s64VarM5228getXDirection3MmeM6k;
            s64Var4 = s64VarM5229getYDirection3MmeM6k;
        }
        if (isSelected(wde.resolve2dDirection(s64VarM5228getXDirection3MmeM6k, s64VarM5229getYDirection3MmeM6k), s64VarAppendSelectableInfo_Parwq6A$otherDirection)) {
            int length = d5gVar.getLayoutInput().getText().length();
            if (vdeVar.isStartHandle()) {
                int iM5227getOffsetForPosition3MmeM6k = m5227getOffsetForPosition3MmeM6k(j, d5gVar);
                fde previousSelection3 = vdeVar.getPreviousSelection();
                previousAdjustedOffset2 = iM5227getOffsetForPosition3MmeM6k;
                previousAdjustedOffset = (previousSelection3 == null || (end = previousSelection3.getEnd()) == null) ? iM5227getOffsetForPosition3MmeM6k : getPreviousAdjustedOffset(end, vdeVar.getSelectableIdOrderingComparator(), j3, length);
            } else {
                int iM5227getOffsetForPosition3MmeM6k2 = m5227getOffsetForPosition3MmeM6k(j, d5gVar);
                fde previousSelection4 = vdeVar.getPreviousSelection();
                previousAdjustedOffset = iM5227getOffsetForPosition3MmeM6k2;
                previousAdjustedOffset2 = (previousSelection4 == null || (start = previousSelection4.getStart()) == null) ? iM5227getOffsetForPosition3MmeM6k2 : getPreviousAdjustedOffset(start, vdeVar.getSelectableIdOrderingComparator(), j3, length);
            }
            vdeVar.appendInfo(j3, previousAdjustedOffset2, s64Var, s64Var2, previousAdjustedOffset, s64Var3, s64Var4, oib.m3588isUnspecifiedk4lQ0M(j2) ? -1 : m5227getOffsetForPosition3MmeM6k(j2, d5gVar), d5gVar);
        }
    }

    private static final s64 appendSelectableInfo_Parwq6A$otherDirection(s64 s64Var, s64 s64Var2, vde vdeVar, long j, fde.a aVar) {
        s64 directionById;
        return (aVar == null || (directionById = getDirectionById(vdeVar, aVar.getSelectableId(), j)) == null) ? wde.resolve2dDirection(s64Var, s64Var2) : directionById;
    }

    private static final s64 getDirectionById(vde vdeVar, long j, long j2) {
        int iCompare = vdeVar.getSelectableIdOrderingComparator().compare(Long.valueOf(j), Long.valueOf(j2));
        if (iCompare < 0) {
            return s64.BEFORE;
        }
        return iCompare > 0 ? s64.AFTER : s64.ON;
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    private static final int m5227getOffsetForPosition3MmeM6k(long j, d5g d5gVar) {
        if (kib.m2900getYimpl(j) <= 0.0f) {
            return 0;
        }
        return kib.m2900getYimpl(j) >= d5gVar.getMultiParagraph().getHeight() ? d5gVar.getLayoutInput().getText().length() : d5gVar.m1243getOffsetForPositionk4lQ0M(j);
    }

    private static final int getPreviousAdjustedOffset(fde.a aVar, Comparator<Long> comparator, long j, int i) {
        int iCompare = comparator.compare(Long.valueOf(aVar.getSelectableId()), Long.valueOf(j));
        if (iCompare < 0) {
            return 0;
        }
        return iCompare > 0 ? i : aVar.getOffset();
    }

    /* JADX INFO: renamed from: getXDirection-3MmeM6k, reason: not valid java name */
    private static final s64 m5228getXDirection3MmeM6k(long j, ocd ocdVar) {
        if (kib.m2899getXimpl(j) < ocdVar.getLeft()) {
            return s64.BEFORE;
        }
        return kib.m2899getXimpl(j) > ocdVar.getRight() ? s64.AFTER : s64.ON;
    }

    /* JADX INFO: renamed from: getYDirection-3MmeM6k, reason: not valid java name */
    private static final s64 m5229getYDirection3MmeM6k(long j, ocd ocdVar) {
        if (kib.m2900getYimpl(j) < ocdVar.getTop()) {
            return s64.BEFORE;
        }
        return kib.m2900getYimpl(j) > ocdVar.getBottom() ? s64.AFTER : s64.ON;
    }

    private static final boolean isSelected(s64 s64Var, s64 s64Var2) {
        return s64Var == s64.ON || s64Var != s64Var2;
    }
}
