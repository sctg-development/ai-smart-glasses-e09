package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@ayh
@f4h
public interface xyh extends se4 {
    void putDownload(be4 be4Var) throws IOException;

    void removeDownload(String str) throws IOException;

    void setDownloadingStatesToQueued() throws IOException;

    void setStatesToRemoving() throws IOException;

    void setStopReason(int i) throws IOException;

    void setStopReason(String str, int i) throws IOException;
}
