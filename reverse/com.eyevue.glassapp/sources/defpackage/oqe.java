package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import com.watchfun.voicenotes.CommonWebViewActivity;
import com.watchfun.voicenotes.R;
import io.reactivex.Observable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class oqe {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 7;
    public static final int g = 8;
    public static final int h = 1024;
    public static final int i = 10001;
    public static final String j = "VoiceNotes";
    public static byte[] k = null;
    public static String l = null;
    public static int m = 4;

    public class a implements vgb<Pair<Boolean, String>> {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            oqe.dismissSaveLoading(this.a);
            oqe.showToast(this.a, R.string.ai_voice_note_save_image_failed);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
        }

        @Override // defpackage.vgb
        public void onNext(Pair<Boolean, String> pair) {
            oqe.dismissSaveLoading(this.a);
            oqe.showToast(this.a, ((Boolean) pair.first).booleanValue() ? R.string.ai_voice_note_save_image_success : R.string.ai_voice_note_save_image_failed);
        }
    }

    private static String buildJpegFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(System.currentTimeMillis());
        }
        if (str.toLowerCase().endsWith(".png")) {
            return str;
        }
        return str + ".png";
    }

    private static File buildUniqueFile(File file, String str) {
        String strSubstring;
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return file2;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            String strSubstring2 = str.substring(0, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf);
            str = strSubstring2;
        } else {
            strSubstring = "";
        }
        int i2 = 1;
        while (file2.exists()) {
            file2 = new File(file, str + j43.m + i2 + strSubstring);
            i2++;
        }
        return file2;
    }

    public static void checkPermissionAndShareFile(Activity activity, int i2, byte[] bArr, String str) {
        if (Build.VERSION.SDK_INT < 33) {
            toShareFile(activity, i2, bArr, str);
        } else {
            toShareFile(activity, i2, bArr, str);
        }
    }

    private static void clearPendingSaveImage() {
        k = null;
        l = null;
        m = 4;
    }

    public static void dismissSaveLoading(final Activity activity) {
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: mqe
            @Override // java.lang.Runnable
            public final void run() {
                oqe.lambda$dismissSaveLoading$2(activity);
            }
        });
    }

    public static void doShare(Context context, int i2, String str, String str2, String str3, String str4) {
        shareFile(context, str2, i2, str3, str4);
    }

    private static String getAudioMimeType(String str) {
        if (str == null) {
            return "audio/*";
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.endsWith(".mp3")) {
            return hfa.K;
        }
        if (lowerCase.endsWith(".wav")) {
            return hfa.k0;
        }
        if (lowerCase.endsWith(".ogg")) {
            return hfa.j0;
        }
        if (lowerCase.endsWith(pi5.C)) {
            return "audio/aac";
        }
        if (lowerCase.endsWith(pi5.E)) {
            return hfa.g0;
        }
        return lowerCase.endsWith(".pcm") ? "audio/x-pcm" : "audio/*";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dismissSaveLoading$2(Activity activity) {
        if (activity instanceof CommonWebViewActivity) {
            ((CommonWebViewActivity) activity).dismissLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$saveJpegToGallery$0(String str, Activity activity, byte[] bArr, t7b t7bVar) throws Exception {
        String strBuildJpegFileName = buildJpegFileName(str);
        try {
            Pair<Boolean, String> pairSaveImageByMediaStore = Build.VERSION.SDK_INT >= 29 ? saveImageByMediaStore(activity, bArr, strBuildJpegFileName) : saveImageToPublicPictures(activity, bArr, strBuildJpegFileName);
            clearPendingSaveImage();
            t7bVar.onNext(pairSaveImageByMediaStore);
            t7bVar.onComplete();
        } catch (Exception e2) {
            e2.printStackTrace();
            clearPendingSaveImage();
            t7bVar.onError(e2);
            t7bVar.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showSaveLoading$1(Activity activity) {
        if (activity instanceof CommonWebViewActivity) {
            ((CommonWebViewActivity) activity).showLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showToast$3(Activity activity, int i2) {
        Toast.makeText(activity, i2, 0).show();
    }

    public static void onSaveImagePermissionResult(Activity activity, int i2, int[] iArr) {
        if (i2 != 10001) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            clearPendingSaveImage();
            showToast(activity, R.string.ai_voice_note_save_image_permission_retry);
            return;
        }
        byte[] bArr = k;
        String str = l;
        int i3 = m;
        clearPendingSaveImage();
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        saveJpegToGallery(activity, i3, bArr, str);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static Pair<Boolean, String> saveImageByMediaStore(Context context, byte[] bArr, String str) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.DIRECTORY_PICTURES);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(j);
        String string = sb.toString();
        contentValues.put("_display_name", str);
        contentValues.put(androidx.media3.exoplayer.offline.a.i, hfa.X0);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + str2 + j);
        boolean z = true;
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return new Pair<>(Boolean.FALSE, "");
        }
        OutputStream outputStream = null;
        try {
            try {
                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                try {
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.write(bArr);
                        outputStreamOpenOutputStream.flush();
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues2, null, null);
                        return new Pair<>(Boolean.valueOf(z), string);
                    }
                    Pair<Boolean, String> pair = new Pair<>(Boolean.FALSE, "");
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues3, null, null);
                    contentResolver.delete(uriInsert, null, null);
                    return pair;
                } catch (IOException e4) {
                    e = e4;
                    e.printStackTrace();
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues4, null, null);
                    contentResolver.delete(uriInsert, null, null);
                    z = false;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                ContentValues contentValues5 = new ContentValues();
                contentValues5.put("is_pending", (Integer) 0);
                contentResolver.update(uriInsert, contentValues5, null, null);
                contentResolver.delete(uriInsert, null, null);
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            outputStreamOpenOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                outputStream.close();
            }
            ContentValues contentValues6 = new ContentValues();
            contentValues6.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues6, null, null);
            contentResolver.delete(uriInsert, null, null);
            throw th;
        }
    }

    private static Pair<Boolean, String> saveImageToPublicPictures(Context context, byte[] bArr, String str) throws Throwable {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), j);
        if (!file.exists() && !file.mkdirs()) {
            return new Pair<>(Boolean.FALSE, "");
        }
        File fileBuildUniqueFile = buildUniqueFile(file, str);
        boolean zSaveToFileWithBuffer = wi5.saveToFileWithBuffer(fileBuildUniqueFile, bArr, 1024);
        if (zSaveToFileWithBuffer) {
            MediaScannerConnection.scanFile(context, new String[]{fileBuildUniqueFile.getAbsolutePath()}, new String[]{hfa.X0}, null);
        }
        return new Pair<>(Boolean.valueOf(zSaveToFileWithBuffer), fileBuildUniqueFile.getAbsolutePath());
    }

    public static void saveJpegToGallery(final Activity activity, int i2, final byte[] bArr, final String str) {
        if (activity == null || bArr == null || bArr.length == 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 || gx2.checkSelfPermission(activity, y6c.E) == 0) {
            showSaveLoading(activity);
            Observable.create(new kbb() { // from class: nqe
                @Override // defpackage.kbb
                public final void subscribe(t7b t7bVar) throws Exception {
                    oqe.lambda$saveJpegToGallery$0(str, activity, bArr, t7bVar);
                }
            }).subscribeOn(v6e.single()).observeOn(yu.mainThread()).subscribe(new a(activity));
            return;
        }
        k = bArr;
        l = str;
        m = i2;
        ActivityCompat.requestPermissions(activity, new String[]{y6c.E}, 10001);
        showToast(activity, R.string.ai_voice_note_save_image_permission_retry);
    }

    public static void shareFile(Context context, String str, int i2, String str2, String str3) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            Intent intent = new Intent("android.intent.action.SEND");
            if (i2 == 2) {
                intent.setType("application/octet-stream");
            } else if (i2 == 3) {
                intent.setType("application/msword");
            } else if (i2 == 1) {
                intent.setType("text/plain");
            } else if (i2 == 4) {
                intent.setType(hfa.V0);
            } else if (i2 == 5) {
                intent.setType(getAudioMimeType(str));
            } else if (i2 == 7) {
                intent.setType("application/pdf");
            } else if (i2 == 8) {
                intent.setType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            }
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file);
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            context.startActivity(Intent.createChooser(intent, str3));
        }
    }

    private static void shareText(String str, Context context, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        context.startActivity(Intent.createChooser(intent, str2));
    }

    public static void showSaveLoading(final Activity activity) {
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: lqe
            @Override // java.lang.Runnable
            public final void run() {
                oqe.lambda$showSaveLoading$1(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showToast(final Activity activity, final int i2) {
        activity.runOnUiThread(new Runnable() { // from class: kqe
            @Override // java.lang.Runnable
            public final void run() {
                oqe.lambda$showToast$3(activity, i2);
            }
        });
    }

    public static void toShareFile(Context context, int i2, byte[] bArr, String str) throws Throwable {
        String str2 = context.getExternalFilesDir("").getAbsolutePath() + File.separator;
        if (TextUtils.isEmpty(str)) {
            String str3 = System.currentTimeMillis() + "";
            if (i2 == 4) {
                str = str3 + pi5.c0;
            } else if (i2 == 2) {
                str = str3 + ".md";
            } else if (i2 == 3) {
                str = str3 + ".doc";
            } else if (i2 == 1) {
                str = str3 + z49.c;
            } else if (i2 == 5) {
                str = str3 + ".wav";
            } else {
                str = "";
            }
        }
        String str4 = str2 + str;
        wi5.saveToFileWithBuffer(new File(str4), bArr, 1024);
        doShare(context, i2, "", str4, context.getString(R.string.ai_voice_note_share_documemt), context.getString(R.string.ai_voice_note_choose_app_to_share));
    }

    public static void checkPermissionAndShareFile(Activity activity, int i2, File file, String str) {
        if (Build.VERSION.SDK_INT < 33) {
            toShareFile(activity, i2, file, str);
        } else {
            toShareFile(activity, i2, file, str);
        }
    }

    public static void toShareFile(Context context, int i2, File file, String str) {
        if (file != null && file.exists() && file.isFile()) {
            doShare(context, i2, "", file.getAbsolutePath(), context.getString(R.string.ai_voice_note_share_documemt), context.getString(R.string.ai_voice_note_choose_app_to_share));
        }
    }
}
