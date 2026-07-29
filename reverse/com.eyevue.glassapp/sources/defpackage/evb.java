package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class evb {
    public static final int a = 30;
    public static final int b = 100;

    public static final long currentAbsoluteScrollOffset(@dza kvb kvbVar) {
        return (((long) kvbVar.getCurrentPage()) * ((long) kvbVar.getPageSizeWithSpacing$foundation_release())) + fq9.roundToLong(kvbVar.getCurrentPageOffsetFraction() * kvbVar.getPageSizeWithSpacing$foundation_release());
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }
}
