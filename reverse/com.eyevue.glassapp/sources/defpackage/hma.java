package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n*L\n1#1,1145:1\n1001#1,16:1146\n1001#1,16:1162\n1001#1,16:1178\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n*L\n936#1:1146,16\n957#1:1162,16\n991#1:1178,16\n*E\n"})
public final class hma {
    private static final <T> int fastBinarySearch(List<? extends T> list, gm6<? super T, Integer> gm6Var) {
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iIntValue = gm6Var.invoke(list.get(i2)).intValue();
            if (iIntValue < 0) {
                i = i2 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final int findParagraphByIndex(@dza List<kwb> list, int i) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            kwb kwbVar = list.get(i3);
            if (kwbVar.getStartIndex() > i) {
                b = 1;
            } else {
                b = kwbVar.getEndIndex() <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByLineIndex(@dza List<kwb> list, int i) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            kwb kwbVar = list.get(i3);
            if (kwbVar.getStartLineIndex() > i) {
                b = 1;
            } else {
                b = kwbVar.getEndLineIndex() <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int findParagraphByY(@dza List<kwb> list, float f) {
        byte b;
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((kwb) d92.last((List) list)).getBottom()) {
            return t82.getLastIndex(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            kwb kwbVar = list.get(i2);
            if (kwbVar.getTop() > f) {
                b = 1;
            } else {
                b = kwbVar.getBottom() <= f ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i = i2 + 1;
            } else {
                if (b <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: findParagraphsByRange-Sb-Bc2M, reason: not valid java name */
    public static final void m2206findParagraphsByRangeSbBc2M(@dza List<kwb> list, long j, @dza gm6<? super kwb, u1h> gm6Var) {
        int size = list.size();
        for (int iFindParagraphByIndex = findParagraphByIndex(list, e6g.m1551getMinimpl(j)); iFindParagraphByIndex < size; iFindParagraphByIndex++) {
            kwb kwbVar = list.get(iFindParagraphByIndex);
            if (kwbVar.getStartIndex() >= e6g.m1550getMaximpl(j)) {
                return;
            }
            if (kwbVar.getStartIndex() != kwbVar.getEndIndex()) {
                gm6Var.invoke(kwbVar);
            }
        }
    }
}
