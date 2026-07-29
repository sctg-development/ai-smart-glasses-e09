package defpackage;

import com.google.firebase.auth.AuthCredential;

/* JADX INFO: loaded from: classes5.dex */
public final class dm5 extends vl5 {

    @l1b
    public AuthCredential b;

    @l1b
    public String c;

    public dm5(@kya String str, @kya String str2) {
        super(str, str2);
    }

    @l1b
    public final String getEmail() {
        return this.c;
    }

    @l1b
    public final AuthCredential getUpdatedCredential() {
        return this.b;
    }

    @kya
    public final dm5 zza(@kya AuthCredential authCredential) {
        this.b = authCredential;
        return this;
    }

    @kya
    public final dm5 zza(@kya String str) {
        this.c = str;
        return this;
    }
}
