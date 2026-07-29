package defpackage;

import android.content.pm.PackageManager;
import android.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ceg {
    public static final String b = "Token";

    @kya
    public final eeg a;

    private ceg(@kya eeg eegVar) {
        this.a = eegVar;
    }

    @l1b
    public static ceg create(@kya String str, @kya PackageManager packageManager) {
        List<byte[]> listB = rtb.b(str, packageManager);
        if (listB == null) {
            return null;
        }
        try {
            return new ceg(eeg.b(str, listB));
        } catch (IOException e) {
            Log.e(b, "Exception when creating token.", e);
            return null;
        }
    }

    @kya
    public static ceg deserialize(@kya byte[] bArr) {
        return new ceg(eeg.c(bArr));
    }

    public boolean matches(@kya String str, @kya PackageManager packageManager) {
        return rtb.c(str, packageManager, this.a);
    }

    @kya
    public byte[] serialize() {
        return this.a.serialize();
    }
}
