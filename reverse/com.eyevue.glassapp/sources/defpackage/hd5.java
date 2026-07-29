package defpackage;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FacebookAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class hd5 {

    @kya
    public static final String a = "facebook.com";

    @kya
    public static final String b = "facebook.com";

    private hd5() {
    }

    @kya
    public static AuthCredential getCredential(@kya String str) {
        return new FacebookAuthCredential(str);
    }
}
