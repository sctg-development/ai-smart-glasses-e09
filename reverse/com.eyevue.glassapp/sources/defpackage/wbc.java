package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class wbc {

    @kya
    public static final String a = "phone";

    @kya
    public static vbc getAssertion(@kya PhoneAuthCredential phoneAuthCredential) {
        Preconditions.checkNotNull(phoneAuthCredential);
        return new vbc(phoneAuthCredential);
    }
}
