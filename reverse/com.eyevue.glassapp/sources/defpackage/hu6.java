package defpackage;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.GithubAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class hu6 {

    @kya
    public static final String a = "github.com";

    @kya
    public static final String b = "github.com";

    private hu6() {
    }

    @kya
    public static AuthCredential getCredential(@kya String str) {
        return new GithubAuthCredential(str);
    }
}
