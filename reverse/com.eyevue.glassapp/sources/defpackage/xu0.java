package defpackage;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@us4
@AutoValue
public abstract class xu0 {
    @kya
    public static xu0 create(@kya List<f59> list) {
        return new uh0(list);
    }

    @kya
    public static jf3 createDataEncoder() {
        return new u78().configureWith(xg0.b).ignoreNullValues(true).build();
    }

    @kya
    @us4.a(name = "logRequest")
    public abstract List<f59> getLogRequests();
}
