package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class tr8 {
    public static tr8 a(String str, String str2) {
        return new pj0(str, str2);
    }

    @tya
    public abstract String getLibraryName();

    @tya
    public abstract String getVersion();
}
