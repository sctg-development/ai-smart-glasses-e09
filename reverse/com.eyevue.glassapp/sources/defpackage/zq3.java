package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zq3 implements oz9.b {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final String j = "DMCodecAdapterFactory";

    @l1b
    public final Context b;

    @l1b
    public final qqf<HandlerThread> c;

    @l1b
    public final qqf<HandlerThread> d;
    public int e;
    public boolean f;

    @Deprecated
    public zq3() {
        this.e = 0;
        this.f = false;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    private boolean shouldUseAsynchronousAdapterInDefaultMode() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            return true;
        }
        Context context = this.b;
        return context != null && i2 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // oz9.b
    public oz9 createAdapter(oz9.a aVar) throws IOException {
        qqf<HandlerThread> qqfVar;
        int i2 = this.e;
        if (i2 != 1 && (i2 != 0 || !shouldUseAsynchronousAdapterInDefaultMode())) {
            return new ptf.b().createAdapter(aVar);
        }
        int trackType = hfa.getTrackType(aVar.c.o);
        q49.i(j, "Creating an asynchronous MediaCodec adapter for track type " + x8h.getTrackTypeString(trackType));
        qqf<HandlerThread> qqfVar2 = this.c;
        pa0.b bVar = (qqfVar2 == null || (qqfVar = this.d) == null) ? new pa0.b(trackType) : new pa0.b(qqfVar2, qqfVar);
        bVar.experimentalSetAsyncCryptoFlagEnabled(this.f);
        return bVar.createAdapter(aVar);
    }

    @vn1
    public zq3 experimentalSetAsyncCryptoFlagEnabled(boolean z) {
        this.f = z;
        return this;
    }

    @vn1
    public zq3 forceDisableAsynchronous() {
        this.e = 2;
        return this;
    }

    @vn1
    public zq3 forceEnableAsynchronous() {
        this.e = 1;
        return this;
    }

    public zq3(Context context) {
        this(context, null, null);
    }

    public zq3(Context context, @l1b qqf<HandlerThread> qqfVar, @l1b qqf<HandlerThread> qqfVar2) {
        this.b = context;
        this.e = 0;
        this.f = false;
        this.c = qqfVar;
        this.d = qqfVar2;
    }
}
