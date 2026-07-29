package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class yv implements f6h {
    public static final int b = 8;

    @dza
    public final Context a;

    public yv(@dza Context context) {
        this.a = context;
    }

    @Override // defpackage.f6h
    public void openUri(@dza String str) {
        try {
            this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e) {
            throw new IllegalArgumentException("Can't open " + str + jo7.c, e);
        }
    }
}
