package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class p9e implements Comparable<p9e> {
    public static p9e create(String str, long j) {
        return new dk0(str, j);
    }

    public abstract long getMillis();

    public abstract String getSdkName();

    @Override // java.lang.Comparable
    public int compareTo(p9e p9eVar) {
        return getMillis() < p9eVar.getMillis() ? -1 : 1;
    }
}
