package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import com.google.auto.value.AutoValue;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class g59 {
    public static final String a = "LogResponseInternal";

    public static g59 a(long j) {
        return new sj0(j);
    }

    @kya
    public static g59 fromJson(@kya Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        g59 g59VarA = a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return g59VarA;
                    }
                    g59 g59VarA2 = a(jsonReader.nextLong());
                    jsonReader.close();
                    return g59VarA2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public abstract long getNextRequestWaitMillis();
}
