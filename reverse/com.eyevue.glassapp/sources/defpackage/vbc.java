package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class vbc extends ula {
    public final PhoneAuthCredential a;

    public vbc(@kya PhoneAuthCredential phoneAuthCredential) {
        Preconditions.checkNotNull(phoneAuthCredential);
        this.a = phoneAuthCredential;
    }

    @Override // defpackage.ula
    @kya
    public String getFactorId() {
        return "phone";
    }

    @kya
    public final PhoneAuthCredential zza() {
        return this.a;
    }
}
