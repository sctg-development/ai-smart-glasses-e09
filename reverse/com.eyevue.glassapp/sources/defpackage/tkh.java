package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class tkh {
    public static Map<String, Integer> a = new ConcurrentHashMap();
    public static VoiceNotesDao b = null;
    public static final String c = "VoiceConvertUtils";

    public class a implements FFmpegSessionCompleteCallback {
        public final /* synthetic */ c a;
        public final /* synthetic */ String b;

        public a(c cVar, String str) {
            this.a = cVar;
            this.b = str;
        }

        @Override // com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
        public void apply(FFmpegSession fFmpegSession) {
            if (fFmpegSession.getReturnCode().isValueSuccess()) {
                c cVar = this.a;
                if (cVar != null) {
                    cVar.onSuccess(this.b);
                    return;
                }
                return;
            }
            c cVar2 = this.a;
            if (cVar2 != null) {
                cVar2.onFail();
            }
        }
    }

    public class b implements FFmpegSessionCompleteCallback {
        public final /* synthetic */ String a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;
        public final /* synthetic */ c d;

        public b(String str, long j, String str2, c cVar) {
            this.a = str;
            this.b = j;
            this.c = str2;
            this.d = cVar;
        }

        @Override // com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
        public void apply(FFmpegSession fFmpegSession) {
            if (!fFmpegSession.getReturnCode().isValueSuccess()) {
                tkh.a.put(this.a, 2);
                c cVar = this.d;
                if (cVar != null) {
                    cVar.onFail();
                    return;
                }
                return;
            }
            tkh.a.put(this.a, 1);
            VoiceNotesBean voiceNotesBeanFindByMid = tkh.b.findByMid(this.b);
            voiceNotesBeanFindByMid.setRecordPath(this.c);
            tkh.b.updateMeetInfo(voiceNotesBeanFindByMid);
            c cVar2 = this.d;
            if (cVar2 != null) {
                cVar2.onSuccess(this.c);
            }
        }
    }

    public interface c {
        void onFail();

        void onSuccess(String str);
    }

    public static void convertPCMToMP3(Context context, long j, String str, String str2, int i, c cVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isFile() && file.length() != 0) {
            File file2 = new File(str2);
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            b = VoiceNotesDatabase.getDatabase(context).messageDao();
            a.put(str, -1);
            FFmpegKit.executeAsync(String.format("-y -f s16le -ar %d -ac 1 -i %s %s", Integer.valueOf(i), str, str2), new b(str, j, str2, cVar));
        }
    }

    public static void convertWavToMp3(String str, String str2, c cVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isFile() && file.length() != 0) {
            File file2 = new File(str2);
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            FFmpegKit.executeAsync(String.format(Locale.US, "-i \"%s\" -b:a 64k \"%s\"", str.replace("\" ", "\\\" "), str2.replace("\" ", "\\\" ")), new a(cVar, str2));
        }
    }

    public static boolean isConverting(String str) {
        Integer num = a.get(str);
        return num != null && num.intValue() == -1;
    }
}
