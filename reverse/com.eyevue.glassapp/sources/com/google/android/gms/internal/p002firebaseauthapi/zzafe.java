package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import defpackage.jl5;
import defpackage.l1b;
import defpackage.ln5;
import defpackage.mb7;
import defpackage.nz7;
import defpackage.o67;
import defpackage.u10;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzafe {
    private Context zza;
    private zzafx zzb;
    private String zzc;
    private final jl5 zzd;
    private boolean zze;
    private String zzf;

    public zzafe(jl5 jl5Var, String str) {
        this(jl5Var.getApplicationContext(), jl5Var, str);
    }

    @l1b
    private static String zza(jl5 jl5Var) {
        nz7 nz7Var = FirebaseAuth.getInstance(jl5Var).zzc().get();
        if (nz7Var == null) {
            return null;
        }
        try {
            u10 u10Var = (u10) Tasks.await(nz7Var.getToken(false));
            if (u10Var.getError() != null) {
                Log.w("LocalRequestInterceptor", "Error getting App Check token; using placeholder token instead. Error: " + String.valueOf(u10Var.getError()));
            }
            return u10Var.getToken();
        } catch (InterruptedException e) {
            e = e;
            Log.e("LocalRequestInterceptor", "Unexpected error getting App Check token: " + e.getMessage());
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            Log.e("LocalRequestInterceptor", "Unexpected error getting App Check token: " + e.getMessage());
            return null;
        }
    }

    @l1b
    private static String zzb(jl5 jl5Var) {
        o67 o67Var = FirebaseAuth.getInstance(jl5Var).zzd().get();
        if (o67Var != null) {
            try {
                return (String) Tasks.await(o67Var.getHeartBeatsHeader());
            } catch (InterruptedException | ExecutionException e) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e.getMessage());
            }
        }
        return null;
    }

    public zzafe(Context context, jl5 jl5Var, String str) {
        this.zze = false;
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzd = (jl5) Preconditions.checkNotNull(jl5Var);
        this.zzc = String.format("Android/%s/%s", "Fallback", str);
    }

    public final void zzb(String str) {
        this.zzf = str;
    }

    public final void zza(URLConnection uRLConnection) {
        String str;
        if (this.zze) {
            str = this.zzc + "/FirebaseUI-Android";
        } else {
            str = this.zzc + "/FirebaseCore-Android";
        }
        if (this.zzb == null) {
            this.zzb = new zzafx(this.zza);
        }
        uRLConnection.setRequestProperty(ln5.x, this.zzb.zzb());
        uRLConnection.setRequestProperty(ln5.y, this.zzb.zza());
        uRLConnection.setRequestProperty(mb7.k, zzafd.zza());
        uRLConnection.setRequestProperty("X-Client-Version", str);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        uRLConnection.setRequestProperty("X-Firebase-GMPID", this.zzd.getOptions().getApplicationId());
        uRLConnection.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String strZza = zza(this.zzd);
        if (!TextUtils.isEmpty(strZza)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", strZza);
        }
        this.zzf = null;
    }

    public final void zza(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }
}
