package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface zzg extends HasApiKey {
    Task zza(zzbw zzbwVar);

    Task zzb(@kya AccountChangeEventsRequest accountChangeEventsRequest);

    Task zzc(@kya Account account, @kya String str, Bundle bundle);

    Task zzd(@kya Account account);

    Task zze(@kya String str);
}
