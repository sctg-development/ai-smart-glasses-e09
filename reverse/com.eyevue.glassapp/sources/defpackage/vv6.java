package defpackage;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.GoogleAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class vv6 {

    @kya
    public static final String a = "google.com";

    @kya
    public static final String b = "google.com";

    private vv6() {
    }

    @kya
    public static AuthCredential getCredential(@l1b String str, @l1b String str2) {
        return new GoogleAuthCredential(str, str2);
    }
}
