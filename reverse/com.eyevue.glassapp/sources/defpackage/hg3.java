package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface hg3 extends eg3 {

    public interface a {
        @f4h
        hg3 createDataSource();
    }

    @f4h
    void addTransferListener(zmg zmgVar);

    @f4h
    void close() throws IOException;

    @f4h
    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }

    @l1b
    @f4h
    Uri getUri();

    @f4h
    long open(qg3 qg3Var) throws IOException;
}
