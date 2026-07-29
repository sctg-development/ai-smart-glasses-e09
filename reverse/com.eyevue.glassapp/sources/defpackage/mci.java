package defpackage;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;

/* JADX INFO: loaded from: classes5.dex */
public final class mci {
    public volatile int a;
    public final nai b;
    public volatile boolean c;

    public mci(jl5 jl5Var) {
        this(jl5Var.getApplicationContext(), new nai(jl5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzb() {
        return this.a > 0 && !this.c;
    }

    public final void zza() {
        this.b.zzb();
    }

    @mkh
    private mci(Context context, nai naiVar) {
        this.c = false;
        this.a = 0;
        this.b = naiVar;
        BackgroundDetector.initialize((Application) context.getApplicationContext());
        BackgroundDetector.getInstance().addListener(new pci(this));
    }

    public final void zza(int i) {
        if (i > 0 && this.a == 0) {
            this.a = i;
            if (zzb()) {
                this.b.zzc();
            }
        } else if (i == 0 && this.a != 0) {
            this.b.zzb();
        }
        this.a = i;
    }

    public final void zza(zzahv zzahvVar) {
        if (zzahvVar == null) {
            return;
        }
        long jZza = zzahvVar.zza();
        if (jZza <= 0) {
            jZza = 3600;
        }
        long jZzb = zzahvVar.zzb() + (jZza * 1000);
        nai naiVar = this.b;
        naiVar.b = jZzb;
        naiVar.c = -1L;
        if (zzb()) {
            this.b.zzc();
        }
    }
}
