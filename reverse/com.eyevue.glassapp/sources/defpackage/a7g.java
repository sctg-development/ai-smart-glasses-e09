package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a7g {
    public static final int a = 100;

    private static final boolean isNewLineInsert(b7g b7gVar) {
        return t08.areEqual(b7gVar.getPostText(), "\n") || t08.areEqual(b7gVar.getPostText(), "\r\n");
    }

    @k1b
    public static final b7g merge(@dza b7g b7gVar, @dza b7g b7gVar2) {
        if (!b7gVar.getCanMerge() || !b7gVar2.getCanMerge() || b7gVar2.getTimeInMillis() < b7gVar.getTimeInMillis() || b7gVar2.getTimeInMillis() - b7gVar.getTimeInMillis() >= c1h.getSNAPSHOTS_INTERVAL_MILLIS() || isNewLineInsert(b7gVar) || isNewLineInsert(b7gVar2) || b7gVar.getTextEditType() != b7gVar2.getTextEditType()) {
            return null;
        }
        if (b7gVar.getTextEditType() == a2g.Insert && b7gVar.getIndex() + b7gVar.getPostText().length() == b7gVar2.getIndex()) {
            return new b7g(b7gVar.getIndex(), "", b7gVar.getPostText() + b7gVar2.getPostText(), b7gVar.m875getPreSelectiond9O1mEE(), b7gVar2.m874getPostSelectiond9O1mEE(), b7gVar.getTimeInMillis(), false, 64, null);
        }
        if (b7gVar.getTextEditType() == a2g.Delete && b7gVar.getDeletionType() == b7gVar2.getDeletionType() && (b7gVar.getDeletionType() == t1g.Start || b7gVar.getDeletionType() == t1g.End)) {
            if (b7gVar.getIndex() == b7gVar2.getIndex() + b7gVar2.getPreText().length()) {
                return new b7g(b7gVar2.getIndex(), b7gVar2.getPreText() + b7gVar.getPreText(), "", b7gVar.m875getPreSelectiond9O1mEE(), b7gVar2.m874getPostSelectiond9O1mEE(), b7gVar.getTimeInMillis(), false, 64, null);
            }
            if (b7gVar.getIndex() == b7gVar2.getIndex()) {
                return new b7g(b7gVar.getIndex(), b7gVar.getPreText() + b7gVar2.getPreText(), "", b7gVar.m875getPreSelectiond9O1mEE(), b7gVar2.m874getPostSelectiond9O1mEE(), b7gVar.getTimeInMillis(), false, 64, null);
            }
        }
        return null;
    }

    public static final void recordChanges(@dza z6g z6gVar, @dza f2g f2gVar, @dza f2g f2gVar2, @dza d2g.a aVar, boolean z) {
        if (aVar.getChangeCount() > 1) {
            z6gVar.record(new b7g(0, f2gVar.toString(), f2gVar2.toString(), f2gVar.m1756getSelectiond9O1mEE(), f2gVar2.m1756getSelectiond9O1mEE(), 0L, false, 32, null));
            return;
        }
        if (aVar.getChangeCount() == 1) {
            long jMo1211getOriginalRangejx7JFs = aVar.mo1211getOriginalRangejx7JFs(0);
            long jMo1212getRangejx7JFs = aVar.mo1212getRangejx7JFs(0);
            if (e6g.m1547getCollapsedimpl(jMo1211getOriginalRangejx7JFs) && e6g.m1547getCollapsedimpl(jMo1212getRangejx7JFs)) {
                return;
            }
            z6gVar.record(new b7g(e6g.m1551getMinimpl(jMo1211getOriginalRangejx7JFs), f6g.m1769substringFDrldGo(f2gVar, jMo1211getOriginalRangejx7JFs), f6g.m1769substringFDrldGo(f2gVar2, jMo1212getRangejx7JFs), f2gVar.m1756getSelectiond9O1mEE(), f2gVar2.m1756getSelectiond9O1mEE(), 0L, z, 32, null));
        }
    }

    public static /* synthetic */ void recordChanges$default(z6g z6gVar, f2g f2gVar, f2g f2gVar2, d2g.a aVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        recordChanges(z6gVar, f2gVar, f2gVar2, aVar, z);
    }
}
