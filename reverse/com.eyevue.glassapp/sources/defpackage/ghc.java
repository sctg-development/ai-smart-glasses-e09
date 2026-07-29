package defpackage;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PlayGamesAuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public class ghc {

    @kya
    public static final String a = "playgames.google.com";

    @kya
    public static final String b = "playgames.google.com";

    private ghc() {
    }

    @kya
    public static AuthCredential getCredential(@kya String str) {
        return new PlayGamesAuthCredential(str);
    }
}
