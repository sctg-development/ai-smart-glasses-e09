package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i9c {
    public static final String c = "PersistedInstallation";
    public static final String d = "Fid";
    public static final String e = "AuthToken";
    public static final String f = "RefreshToken";
    public static final String g = "TokenCreationEpochInSecs";
    public static final String h = "ExpiresInSecs";
    public static final String i = "Status";
    public static final String j = "FisError";
    public File a;

    @kya
    public final jl5 b;

    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public i9c(@kya jl5 jl5Var) {
        this.b = jl5Var;
    }

    private File getDataFile() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = new File(this.b.getApplicationContext().getFilesDir(), "PersistedInstallation." + this.b.getPersistenceKey() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    private JSONObject readJSONFromFile() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(getDataFile());
            while (true) {
                try {
                    int i2 = fileInputStream.read(bArr, 0, 16384);
                    if (i2 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    public void clearForTesting() {
        getDataFile().delete();
    }

    @kya
    public j9c insertOrUpdatePersistedInstallationEntry(@kya j9c j9cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d, j9cVar.getFirebaseInstallationId());
            jSONObject.put(i, j9cVar.getRegistrationStatus().ordinal());
            jSONObject.put(e, j9cVar.getAuthToken());
            jSONObject.put(f, j9cVar.getRefreshToken());
            jSONObject.put(g, j9cVar.getTokenCreationEpochInSecs());
            jSONObject.put(h, j9cVar.getExpiresInSecs());
            jSONObject.put(j, j9cVar.getFisError());
            File fileCreateTempFile = File.createTempFile(c, "tmp", this.b.getApplicationContext().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(getDataFile())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return j9cVar;
    }

    @kya
    public j9c readPersistedInstallationEntryValue() {
        JSONObject jSONFromFile = readJSONFromFile();
        String strOptString = jSONFromFile.optString(d, null);
        int iOptInt = jSONFromFile.optInt(i, a.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONFromFile.optString(e, null);
        String strOptString3 = jSONFromFile.optString(f, null);
        long jOptLong = jSONFromFile.optLong(g, 0L);
        long jOptLong2 = jSONFromFile.optLong(h, 0L);
        return j9c.builder().setFirebaseInstallationId(strOptString).setRegistrationStatus(a.values()[iOptInt]).setAuthToken(strOptString2).setRefreshToken(strOptString3).setTokenCreationEpochInSecs(jOptLong).setExpiresInSecs(jOptLong2).setFisError(jSONFromFile.optString(j, null)).build();
    }
}
