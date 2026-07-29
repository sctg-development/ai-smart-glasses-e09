package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.PendingIntentCompat;

/* JADX INFO: loaded from: classes.dex */
public class m5c {
    public final Context a;
    public final int b;

    @kya
    public final Intent c;
    public final int d;

    @l1b
    public final Bundle e;

    @l1b
    public final PendingIntent f;
    public final boolean g;

    public m5c(@kya Context context, int i, @kya Intent intent, int i2, boolean z) {
        this(context, i, intent, i2, null, z);
    }

    @l1b
    private PendingIntent createPendingIntent() {
        Bundle bundle = this.e;
        return bundle == null ? PendingIntentCompat.getActivity(this.a, this.b, this.c, this.d, this.g) : PendingIntentCompat.getActivity(this.a, this.b, this.c, this.d, bundle, this.g);
    }

    @kya
    public Context getContext() {
        return this.a;
    }

    public int getFlags() {
        return this.d;
    }

    @kya
    public Intent getIntent() {
        return this.c;
    }

    @kya
    public Bundle getOptions() {
        return this.e;
    }

    @l1b
    public PendingIntent getPendingIntent() {
        return this.f;
    }

    public int getRequestCode() {
        return this.b;
    }

    public boolean isMutable() {
        return this.g;
    }

    public m5c(@kya Context context, int i, @kya Intent intent, int i2, @l1b Bundle bundle, boolean z) {
        this.a = context;
        this.b = i;
        this.c = intent;
        this.d = i2;
        this.e = bundle;
        this.g = z;
        this.f = createPendingIntent();
    }
}
