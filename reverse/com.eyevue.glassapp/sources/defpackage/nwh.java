package defpackage;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nwh {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;
    public static final int g = 50;

    @dza
    public final CharSequence a;
    public final int b;
    public final int c;

    @dza
    public final BreakIterator d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean isPunctuation$ui_text_release(int i) {
            int type = Character.getType(i);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        private a() {
        }
    }

    public nwh(@dza CharSequence charSequence, int i, int i2, @k1b Locale locale) {
        this.a = charSequence;
        if (i < 0 || i > charSequence.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i2 < 0 || i2 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.d = wordInstance;
        this.b = Math.max(0, i - 50);
        this.c = Math.min(charSequence.length(), i2 + 50);
        wordInstance.setText(new yt1(charSequence, i, i2));
    }

    private final void checkOffsetIsValid(int i) {
        int i2 = this.b;
        if (i > this.c || i2 > i) {
            throw new IllegalArgumentException(("Invalid offset: " + i + ". Valid range is [" + this.b + " , " + this.c + g2.l).toString());
        }
    }

    private final int getBeginning(int i, boolean z) {
        checkOffsetIsValid(i);
        if (isOnLetterOrDigit(i)) {
            return (!this.d.isBoundary(i) || (isAfterLetterOrDigit(i) && z)) ? this.d.preceding(i) : i;
        }
        if (isAfterLetterOrDigit(i)) {
            return this.d.preceding(i);
        }
        return -1;
    }

    private final int getEnd(int i, boolean z) {
        checkOffsetIsValid(i);
        if (isAfterLetterOrDigit(i)) {
            return (!this.d.isBoundary(i) || (isOnLetterOrDigit(i) && z)) ? this.d.following(i) : i;
        }
        if (isOnLetterOrDigit(i)) {
            return this.d.following(i);
        }
        return -1;
    }

    private final boolean isAfterLetterOrDigit(int i) {
        return i <= this.c && this.b + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore(this.a, i));
    }

    private final boolean isOnLetterOrDigit(int i) {
        return i < this.c && this.b <= i && Character.isLetterOrDigit(Character.codePointAt(this.a, i));
    }

    private final boolean isPunctuationEndBoundary(int i) {
        return !isOnPunctuation(i) && isAfterPunctuation(i);
    }

    private final boolean isPunctuationStartBoundary(int i) {
        return isOnPunctuation(i) && !isAfterPunctuation(i);
    }

    public final int getNextWordEndOnTwoWordBoundary(int i) {
        return getEnd(i, true);
    }

    public final int getPrevWordBeginningOnTwoWordsBoundary(int i) {
        return getBeginning(i, true);
    }

    public final int getPunctuationBeginning(int i) {
        checkOffsetIsValid(i);
        while (i != -1 && !isPunctuationStartBoundary(i)) {
            i = prevBoundary(i);
        }
        return i;
    }

    public final int getPunctuationEnd(int i) {
        checkOffsetIsValid(i);
        while (i != -1 && !isPunctuationEndBoundary(i)) {
            i = nextBoundary(i);
        }
        return i;
    }

    public final boolean isAfterPunctuation(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return e.isPunctuation$ui_text_release(Character.codePointBefore(this.a, i));
    }

    public final boolean isOnPunctuation(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return e.isPunctuation$ui_text_release(Character.codePointAt(this.a, i));
    }

    public final int nextBoundary(int i) {
        checkOffsetIsValid(i);
        return this.d.following(i);
    }

    public final int prevBoundary(int i) {
        checkOffsetIsValid(i);
        return this.d.preceding(i);
    }
}
