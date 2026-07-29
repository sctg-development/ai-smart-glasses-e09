package defpackage;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cx6 extends zw6 {
    public static final int f = 8;

    @dza
    public final CharSequence d;
    public final BreakIterator e;

    public cx6(@dza CharSequence charSequence) {
        this.d = charSequence;
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.e = characterInstance;
    }

    @Override // defpackage.zw6
    public int next(int i) {
        return this.e.following(i);
    }

    @Override // defpackage.zw6
    public int previous(int i) {
        return this.e.preceding(i);
    }
}
