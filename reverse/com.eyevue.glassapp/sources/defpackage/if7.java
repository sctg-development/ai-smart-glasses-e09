package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.stats.CodePackage;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class if7 {
    public static final String c = "com.google.android.gms.appid";
    public static final String d = "|S||P|";
    public static final String e = "|S|id";
    public static final String f = "|T|";
    public static final String g = "|";
    public static final String h = "token";
    public static final String i = "{";
    public static final String[] j = {"*", "FCM", CodePackage.GCM, ""};

    @k07("iidPrefs")
    public final SharedPreferences a;
    public final String b;

    public if7(@kya jl5 jl5Var) {
        this.a = jl5Var.getApplicationContext().getSharedPreferences(c, 0);
        this.b = getDefaultSenderId(jl5Var);
    }

    private String createTokenKey(@kya String str, @kya String str2) {
        return f + str + g + str2;
    }

    private static String getDefaultSenderId(jl5 jl5Var) {
        String gcmSenderId = jl5Var.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = jl5Var.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:") && !applicationId.startsWith("2:")) {
            return applicationId;
        }
        String[] strArrSplit = applicationId.split(j9h.c);
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    @l1b
    private static String getIdFromPublicKey(@kya PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private String parseIidTokenFromJson(String str) {
        try {
            return new JSONObject(str).getString(h);
        } catch (JSONException unused) {
            return null;
        }
    }

    @l1b
    private PublicKey parseKey(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e2) {
            Log.w("ContentValues", "Invalid key stored " + e2);
            return null;
        }
    }

    @l1b
    private String readInstanceIdFromLocalStorage() {
        String string;
        synchronized (this.a) {
            string = this.a.getString(e, null);
        }
        return string;
    }

    @l1b
    private String readPublicKeyFromLocalStorageAndCalculateInstanceId() {
        synchronized (this.a) {
            try {
                String string = this.a.getString(d, null);
                if (string == null) {
                    return null;
                }
                PublicKey key = parseKey(string);
                if (key == null) {
                    return null;
                }
                return getIdFromPublicKey(key);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    public String readIid() {
        synchronized (this.a) {
            try {
                String instanceIdFromLocalStorage = readInstanceIdFromLocalStorage();
                if (instanceIdFromLocalStorage != null) {
                    return instanceIdFromLocalStorage;
                }
                return readPublicKeyFromLocalStorageAndCalculateInstanceId();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    public String readToken() {
        synchronized (this.a) {
            try {
                for (String str : j) {
                    String string = this.a.getString(createTokenKey(this.b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = parseIidTokenFromJson(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @mkh
    public if7(@kya SharedPreferences sharedPreferences, @l1b String str) {
        this.a = sharedPreferences;
        this.b = str;
    }
}
