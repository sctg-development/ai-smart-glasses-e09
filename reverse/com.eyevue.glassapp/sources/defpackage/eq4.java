package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class eq4 {

    @kya
    public static final String a = "password";

    @kya
    public static final String b = "emailLink";

    @kya
    public static final String c = "password";

    private eq4() {
    }

    @kya
    public static AuthCredential getCredential(@kya String str, @kya String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return new EmailAuthCredential(str, str2);
    }

    @kya
    public static AuthCredential getCredentialWithLink(@kya String str, @kya String str2) {
        if (EmailAuthCredential.zza(str2)) {
            return new EmailAuthCredential(str, null, str2, null, false);
        }
        throw new IllegalArgumentException("Given link is not a valid email link. Please use FirebaseAuth#isSignInWithEmailLink(String) to determine this before calling this function");
    }
}
