package okhttp3;

import defpackage.dza;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface Callback {
    void onFailure(@dza Call call, @dza IOException iOException);

    void onResponse(@dza Call call, @dza Response response) throws IOException;
}
