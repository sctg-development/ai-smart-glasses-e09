package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o6g {
    public static final float getHorizontalPosition(@dza d5g d5gVar, int i, boolean z, boolean z2) {
        return d5gVar.getHorizontalPosition(i, d5gVar.getBidiRunDirection(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == d5gVar.getParagraphDirection(i));
    }

    public static final long getSelectionHandleCoordinates(@dza d5g d5gVar, int i, boolean z, boolean z2) {
        int lineForOffset = d5gVar.getLineForOffset(i);
        return lineForOffset >= d5gVar.getLineCount() ? kib.b.m2914getUnspecifiedF1C5BW0() : oib.Offset(y6d.coerceIn(getHorizontalPosition(d5gVar, i, z, z2), 0.0f, xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g())), y6d.coerceIn(d5gVar.getLineBottom(lineForOffset), 0.0f, xu7.m5247getHeightimpl(d5gVar.m1244getSizeYbymL2g())));
    }
}
