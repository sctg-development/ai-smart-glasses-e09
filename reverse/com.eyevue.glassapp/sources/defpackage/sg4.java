package defpackage;

import android.content.ClipData;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class sg4 {
    public static final int d = 8;

    @dza
    public final ClipData a;

    @k1b
    public final Object b;
    public final int c;

    public sg4(@dza ClipData clipData, @k1b Object obj, int i) {
        this.a = clipData;
        this.b = obj;
        this.c = i;
    }

    @dza
    public final ClipData getClipData() {
        return this.a;
    }

    public final int getFlags() {
        return this.c;
    }

    @k1b
    public final Object getLocalState() {
        return this.b;
    }

    public /* synthetic */ sg4(ClipData clipData, Object obj, int i, int i2, oo3 oo3Var) {
        this(clipData, (i2 & 2) != 0 ? null : obj, (i2 & 4) != 0 ? 0 : i);
    }
}
