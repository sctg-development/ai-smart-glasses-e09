package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mwh {
    public static final int getWordEnd(@dza nwh nwhVar, int i) {
        int punctuationEnd = nwhVar.isAfterPunctuation(nwhVar.nextBoundary(i)) ? nwhVar.getPunctuationEnd(i) : nwhVar.getNextWordEndOnTwoWordBoundary(i);
        return punctuationEnd == -1 ? i : punctuationEnd;
    }

    public static final int getWordStart(@dza nwh nwhVar, int i) {
        int punctuationBeginning = nwhVar.isOnPunctuation(nwhVar.prevBoundary(i)) ? nwhVar.getPunctuationBeginning(i) : nwhVar.getPrevWordBeginningOnTwoWordsBoundary(i);
        return punctuationBeginning == -1 ? i : punctuationBeginning;
    }
}
