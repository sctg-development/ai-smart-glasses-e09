package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.dza;
import defpackage.k1b;
import defpackage.pg9;
import defpackage.rtg;
import defpackage.t08;
import defpackage.zvb;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbd extends Exception {
    public static final /* synthetic */ int zza = 0;

    @dza
    private static final Map zzb;

    @dza
    private final zzbb zzc;

    @dza
    private final zzba zzd;

    @k1b
    private final String zze;

    @dza
    private final Map zzf;

    static {
        zvb zvbVar = rtg.to(zztv.JS_NETWORK_ERROR, new zzbd(zzbb.zzc, zzba.zzd, null));
        zztv zztvVar = zztv.JS_INTERNAL_ERROR;
        zzbb zzbbVar = zzbb.zzb;
        zzb = pg9.mapOf(zvbVar, rtg.to(zztvVar, new zzbd(zzbbVar, zzba.zzc, null)), rtg.to(zztv.JS_INVALID_SITE_KEY, new zzbd(zzbb.zzd, zzba.zze, null)), rtg.to(zztv.JS_INVALID_SITE_KEY_TYPE, new zzbd(zzbb.zze, zzba.zzf, null)), rtg.to(zztv.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED, new zzbd(zzbb.zzf, zzba.zzg, null)), rtg.to(zztv.JS_INVALID_ACTION, new zzbd(zzbb.zzg, zzba.zzh, null)), rtg.to(zztv.JS_PROGRAM_ERROR, new zzbd(zzbbVar, zzba.zzj, null)));
    }

    public zzbd(@dza zzbb zzbbVar, @dza zzba zzbaVar, @k1b String str) {
        this.zzc = zzbbVar;
        this.zzd = zzbaVar;
        this.zze = str;
        zzbb zzbbVar2 = zzbb.zzc;
        RecaptchaErrorCode recaptchaErrorCode = RecaptchaErrorCode.NETWORK_ERROR;
        this.zzf = pg9.mapOf(rtg.to(zzbbVar2, new RecaptchaException(recaptchaErrorCode, null, 2, null)), rtg.to(zzbb.zzh, new RecaptchaException(recaptchaErrorCode, null, 2, null)), rtg.to(zzbb.zzi, new RecaptchaException(recaptchaErrorCode, null, 2, null)), rtg.to(zzbb.zzd, new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, null, 2, null)), rtg.to(zzbb.zze, new RecaptchaException(RecaptchaErrorCode.INVALID_KEYTYPE, null, 2, null)), rtg.to(zzbb.zzf, new RecaptchaException(RecaptchaErrorCode.INVALID_PACKAGE_NAME, null, 2, null)), rtg.to(zzbb.zzg, new RecaptchaException(RecaptchaErrorCode.INVALID_ACTION, null, 2, null)), rtg.to(zzbb.zzb, new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null)), rtg.to(zzbb.zzj, new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null)));
    }

    @dza
    public final zzba zza() {
        return this.zzd;
    }

    @dza
    public final zzbb zzb() {
        return this.zzc;
    }

    @dza
    public final RecaptchaException zzc() {
        zzba zzbaVar = this.zzd;
        if (t08.areEqual(zzbaVar, zzba.zzI)) {
            return new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null);
        }
        if (t08.areEqual(zzbaVar, zzba.zzao)) {
            return new RecaptchaException(RecaptchaErrorCode.NO_NETWORK_FOUND, null, 2, null);
        }
        RecaptchaException recaptchaException = (RecaptchaException) this.zzf.get(this.zzc);
        return recaptchaException == null ? new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null) : recaptchaException;
    }

    @k1b
    public final String zzd() {
        return this.zze;
    }
}
