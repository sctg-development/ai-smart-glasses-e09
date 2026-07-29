package defpackage;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.TwitterAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class vtg {

    @kya
    public static final String a = "twitter.com";

    @kya
    public static final String b = "twitter.com";

    private vtg() {
    }

    @kya
    public static AuthCredential getCredential(@kya String str, @kya String str2) {
        return new TwitterAuthCredential(str, str2);
    }
}
