package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: loaded from: classes5.dex */
public final class yn5 {
    public static final String h = "google_api_key";
    public static final String i = "google_app_id";
    public static final String j = "firebase_database_url";
    public static final String k = "ga_trackingId";
    public static final String l = "gcm_defaultSenderId";
    public static final String m = "google_storage_bucket";
    public static final String n = "project_id";
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public static final class b {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        public b() {
        }

        @kya
        public yn5 build() {
            return new yn5(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
        }

        @kya
        public b setApiKey(@kya String str) {
            this.a = Preconditions.checkNotEmpty(str, "ApiKey must be set.");
            return this;
        }

        @kya
        public b setApplicationId(@kya String str) {
            this.b = Preconditions.checkNotEmpty(str, "ApplicationId must be set.");
            return this;
        }

        @kya
        public b setDatabaseUrl(@l1b String str) {
            this.c = str;
            return this;
        }

        @kya
        @KeepForSdk
        public b setGaTrackingId(@l1b String str) {
            this.d = str;
            return this;
        }

        @kya
        public b setGcmSenderId(@l1b String str) {
            this.e = str;
            return this;
        }

        @kya
        public b setProjectId(@l1b String str) {
            this.g = str;
            return this;
        }

        @kya
        public b setStorageBucket(@l1b String str) {
            this.f = str;
            return this;
        }

        public b(@kya yn5 yn5Var) {
            this.b = yn5Var.b;
            this.a = yn5Var.a;
            this.c = yn5Var.c;
            this.d = yn5Var.d;
            this.e = yn5Var.e;
            this.f = yn5Var.f;
            this.g = yn5Var.g;
        }
    }

    @l1b
    public static yn5 fromResource(@kya Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString(i);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new yn5(string, stringResourceValueReader.getString(h), stringResourceValueReader.getString(j), stringResourceValueReader.getString(k), stringResourceValueReader.getString(l), stringResourceValueReader.getString(m), stringResourceValueReader.getString(n));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof yn5)) {
            return false;
        }
        yn5 yn5Var = (yn5) obj;
        return Objects.equal(this.b, yn5Var.b) && Objects.equal(this.a, yn5Var.a) && Objects.equal(this.c, yn5Var.c) && Objects.equal(this.d, yn5Var.d) && Objects.equal(this.e, yn5Var.e) && Objects.equal(this.f, yn5Var.f) && Objects.equal(this.g, yn5Var.g);
    }

    @kya
    public String getApiKey() {
        return this.a;
    }

    @kya
    public String getApplicationId() {
        return this.b;
    }

    @l1b
    public String getDatabaseUrl() {
        return this.c;
    }

    @KeepForSdk
    @l1b
    public String getGaTrackingId() {
        return this.d;
    }

    @l1b
    public String getGcmSenderId() {
        return this.e;
    }

    @l1b
    public String getProjectId() {
        return this.g;
    }

    @l1b
    public String getStorageBucket() {
        return this.f;
    }

    public int hashCode() {
        return Objects.hashCode(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.b).add("apiKey", this.a).add("databaseUrl", this.c).add("gcmSenderId", this.e).add("storageBucket", this.f).add("projectId", this.g).toString();
    }

    private yn5(@kya String str, @kya String str2, @l1b String str3, @l1b String str4, @l1b String str5, @l1b String str6, @l1b String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }
}
