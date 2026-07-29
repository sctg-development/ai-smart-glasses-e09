package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.d2i;
import defpackage.h9i;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.s3i;
import defpackage.w2i;
import defpackage.z1i;
import defpackage.z8i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class aj {

    @l1b
    @mkh
    final z1i a;
    private final z8i b;
    private final String c;
    private final at d;
    private final k e;

    public aj(Context context, z8i z8iVar, at atVar, k kVar) {
        this.c = context.getPackageName();
        this.b = z8iVar;
        this.d = atVar;
        this.e = kVar;
        if (d2i.b(context)) {
            this.a = new z1i(context, z8iVar, "IntegrityService", ak.a, new h9i() { // from class: com.google.android.play.core.integrity.ae
                @Override // defpackage.h9i
                public final Object a(IBinder iBinder) {
                    return s3i.b(iBinder);
                }
            }, null);
        } else {
            z8iVar.b("Phonesky is not installed.", new Object[0]);
            this.a = null;
        }
    }

    public static /* bridge */ /* synthetic */ Bundle a(aj ajVar, byte[] bArr, Long l, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", ajVar.c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList arrayList = new ArrayList();
        w2i.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(w2i.a(arrayList)));
        return bundle;
    }

    @mkh
    public final Task b(Activity activity, Bundle bundle) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i = bundle.getInt("dialog.intent.type");
        this.b.d("requestAndShowDialog(%s, %s)", this.c, Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.t(new ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof ao) {
            }
            this.b.d("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.a.t(new af(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, e));
        }
    }
}
