package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public interface rk {

    public interface a extends kr0<b> {
        void refreshData(Context context, String content, String language, String filePath);
    }

    public interface b extends us0 {
        void loadAudioFail();

        void loadAudioListSuccess(File responseData);
    }

    public interface c extends kr0<b> {
        void refreshData(Context context, String content, String language, String sourceLanguage);
    }

    public interface d extends us0 {
        void transFail();

        void transSuccess(String responseData, boolean hasMore, boolean isCache, boolean isRefresh, int postion);
    }
}
