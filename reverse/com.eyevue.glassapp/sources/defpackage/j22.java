package defpackage;

import android.content.ClipData;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class j22 {
    public static final int b = 8;

    @dza
    public final ClipData a;

    public j22(@dza ClipData clipData) {
        this.a = clipData;
    }

    @dza
    public final ClipData getClipData() {
        return this.a;
    }

    @dza
    public final l22 getClipMetadata() {
        return fq.toClipMetadata(this.a.getDescription());
    }
}
