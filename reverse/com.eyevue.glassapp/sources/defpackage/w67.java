package defpackage;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class w67 {
    public static w67 create(String str, List<String> list) {
        return new kj0(str, list);
    }

    public abstract List<String> getUsedDates();

    public abstract String getUserAgent();
}
