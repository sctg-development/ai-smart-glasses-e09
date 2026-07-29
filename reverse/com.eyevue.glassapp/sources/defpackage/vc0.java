package defpackage;

import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.blankj.utilcode.util.f;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class vc0 {
    public static final String a = "AudioConverter";

    public class a implements vgb<Boolean> {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.onAudioConverted(false);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
        }

        @Override // defpackage.vgb
        public void onNext(Boolean bool) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.onAudioConverted(bool.booleanValue());
            }
        }
    }

    public interface b {
        void onAudioConverted(boolean z);
    }

    public static Boolean convertPCMToMP3(String str, String str2, int i, int i2, int i3, String str3) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                Log.e(a, "Error: Input file $pcmFilePath not found!");
                return Boolean.FALSE;
            }
            double length = file.length();
            StringBuilder sb = new StringBuilder();
            sb.append("  Estimated duration: ");
            sb.append(String.format("%.2f", Float.valueOf((float) (length / (((double) (i * i2)) * (((double) i3) / 8.0d))))));
            sb.append(" seconds");
            File parentFile = new File(str2).getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                Log.e(a, "Failed to create output directory: " + parentFile.getAbsolutePath());
                return Boolean.FALSE;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("-y");
            arrayList.add("-f");
            arrayList.add("s16le");
            arrayList.add("-ar");
            arrayList.add(String.valueOf(i));
            arrayList.add("-ac");
            arrayList.add(String.valueOf(i2));
            arrayList.add("-i");
            arrayList.add(str);
            arrayList.add("-codec:a");
            arrayList.add(e5c.w);
            arrayList.add("-b:a");
            arrayList.add(str3);
            arrayList.add("-id3v2_version");
            arrayList.add(b15.Z4);
            arrayList.add("-write_id3v1");
            arrayList.add("1");
            arrayList.add(str2);
            if (!executeFFmpegCommand(arrayList).booleanValue()) {
                Log.e(a, "✗ Error during conversion");
                return Boolean.FALSE;
            }
            File file2 = new File(str2);
            if (!file2.exists()) {
                Log.e(a, "✗ Output file was not created");
                return Boolean.FALSE;
            }
            double length2 = file2.length();
            float f = (float) ((1.0d - (length2 / length)) * 100.0d);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("✓ Output size: ");
            sb2.append(String.format("%.1f", Double.valueOf(length2 / 1024.0d)));
            sb2.append(" KB");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("✓ Compression ratio: ");
            sb3.append(String.format("%.1f", Float.valueOf(f)));
            sb3.append(bj7.a);
            return Boolean.TRUE;
        } catch (Exception e) {
            Log.e(a, "Error converting file: " + e.getMessage(), e);
            return Boolean.FALSE;
        }
    }

    private static Boolean executeFFmpegCommand(List<String> list) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                if (i == list.size() - 1) {
                    sb.append(str);
                } else {
                    sb.append(str);
                    sb.append(f.z);
                }
            }
            return Boolean.valueOf(ReturnCode.isSuccess(FFmpegKit.execute(sb.toString()).getReturnCode()));
        } catch (Exception e) {
            Log.e(a, "Error executing FFmpeg command: " + e.getMessage(), e);
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pcm2mp3$0(String str, String str2, t7b t7bVar) throws Exception {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (!file.exists()) {
            file.createNewFile();
        }
        Boolean boolConvertPCMToMP3 = convertPCMToMP3(str2, str, 44100, 1, 16, "128k");
        if (boolConvertPCMToMP3.booleanValue()) {
            File file2 = new File(str2);
            if (file2.exists()) {
                file2.delete();
            }
        }
        t7bVar.onNext(boolConvertPCMToMP3);
        t7bVar.onComplete();
    }

    public static void pcm2mp3(final String str, final String str2, b bVar) {
        Observable.create(new kbb() { // from class: uc0
            @Override // defpackage.kbb
            public final void subscribe(t7b t7bVar) throws Exception {
                vc0.lambda$pcm2mp3$0(str2, str, t7bVar);
            }
        }).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a(bVar));
    }
}
