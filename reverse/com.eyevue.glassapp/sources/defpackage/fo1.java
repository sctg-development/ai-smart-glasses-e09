package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class fo1 extends i1g {
    public final Typeface a;
    public final a b;
    public boolean c;

    public interface a {
        void apply(Typeface typeface);
    }

    public fo1(a aVar, Typeface typeface) {
        this.a = typeface;
        this.b = aVar;
    }

    private void updateIfNotCancelled(Typeface typeface) {
        if (this.c) {
            return;
        }
        this.b.apply(typeface);
    }

    public void cancel() {
        this.c = true;
    }

    @Override // defpackage.i1g
    public void onFontRetrievalFailed(int i) {
        updateIfNotCancelled(this.a);
    }

    @Override // defpackage.i1g
    public void onFontRetrieved(Typeface typeface, boolean z) {
        updateIfNotCancelled(typeface);
    }
}
