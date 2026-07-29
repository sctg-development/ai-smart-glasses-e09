package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.dza;
import defpackage.k1b;
import defpackage.pg9;
import defpackage.rtg;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzii implements zzih {

    @dza
    private final Context zza;

    @dza
    private final Map zzb = pg9.mapOf(rtg.to(2, Context.ACTIVITY_SERVICE), rtg.to(3, Context.TELEPHONY_SERVICE), rtg.to(4, Context.INPUT_METHOD_SERVICE), rtg.to(5, Context.AUDIO_SERVICE));

    public zzii(@dza Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzie.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    @k1b
    public final Object zza(@dza Object... objArr) throws zzce {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            throw new zzce(4, 5, null);
        }
        Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
        if (obj2 != null) {
            return this.zza.getSystemService((String) obj2);
        }
        throw new zzce(4, 4, null);
    }
}
