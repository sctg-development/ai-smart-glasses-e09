package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.watchfun.voicenotes.CommonWebViewActivity;

/* JADX INFO: loaded from: classes6.dex */
public class rlh {
    public static void toVoiceNoteDetailPage(Context context, String str, String str2, byte[] bArr) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) CommonWebViewActivity.class);
        bundle.putString(CommonWebViewActivity.N, "");
        bundle.putString("url", plh.a + str2 + "?path=" + (plh.b + str));
        bundle.putString("id", str2);
        bundle.putBoolean(CommonWebViewActivity.Q, false);
        bundle.putString("file_id", str);
        bundle.putString(CommonWebViewActivity.k1, CommonWebViewActivity.i1);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}
