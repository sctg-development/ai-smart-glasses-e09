package defpackage;

import android.util.Base64;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class mqg {

    @AutoValue.Builder
    public static abstract class a {
        public abstract mqg build();

        public abstract a setBackendName(String str);

        public abstract a setExtras(@l1b byte[] bArr);

        @fpd({fpd.a.LIBRARY_GROUP})
        public abstract a setPriority(guc gucVar);
    }

    public static a builder() {
        return new nk0.b().setPriority(guc.DEFAULT);
    }

    public abstract String getBackendName();

    @l1b
    public abstract byte[] getExtras();

    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract guc getPriority();

    public boolean shouldUploadClientHealthMetrics() {
        return getExtras() != null;
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", getBackendName(), getPriority(), getExtras() == null ? "" : Base64.encodeToString(getExtras(), 2));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public mqg withPriority(guc gucVar) {
        return builder().setBackendName(getBackendName()).setPriority(gucVar).setExtras(getExtras()).build();
    }
}
