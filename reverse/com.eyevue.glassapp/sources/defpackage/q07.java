package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.blankj.utilcode.util.k;
import com.eyevue.common.bean.GuideVideoBean;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
public class q07 {
    public static final String d = "guide_video_cache";
    public static final String e = "guide_video_cache_url_";
    public final File a;
    public final OkHttpClient b = new OkHttpClient();
    public final Set<String> c = new HashSet();

    public class a extends k.e<Boolean> {
        public final /* synthetic */ File X;
        public final /* synthetic */ String Y;

        public a(final File val$targetFile, final String val$videoUrl) {
            this.X = val$targetFile;
            this.Y = val$videoUrl;
        }

        @Override // com.blankj.utilcode.util.k.e, com.blankj.utilcode.util.k.g
        public void onFail(Throwable t) {
            synchronized (q07.this.c) {
                q07.this.c.remove(this.Y);
            }
        }

        /* JADX WARN: Code duplicated, block: B:89:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.blankj.utilcode.util.k.g
        public Boolean doInBackground() throws Throwable {
            File file = new File(this.X.getAbsolutePath() + ".tmp");
            if (file.exists()) {
                file.delete();
            }
            try {
                Response responseExecute = q07.this.b.newCall(new Request.Builder().url(this.Y).build()).execute();
                try {
                    if (!responseExecute.isSuccessful()) {
                        Boolean bool = Boolean.FALSE;
                        responseExecute.close();
                        synchronized (q07.this.c) {
                            q07.this.c.remove(this.Y);
                        }
                        return bool;
                    }
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        Boolean bool2 = Boolean.FALSE;
                        responseExecute.close();
                        synchronized (q07.this.c) {
                            q07.this.c.remove(this.Y);
                        }
                        return bool2;
                    }
                    if (this.X.exists()) {
                        this.X.delete();
                    }
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                    inputStreamByteStream.close();
                                    Boolean boolValueOf = Boolean.valueOf(file.renameTo(this.X));
                                    responseExecute.close();
                                    synchronized (q07.this.c) {
                                        q07.this.c.remove(this.Y);
                                    }
                                    return boolValueOf;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                if (inputStreamByteStream != null) {
                                    try {
                                        inputStreamByteStream.close();
                                    } catch (Throwable th) {
                                        th.addSuppressed(th);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        if (inputStreamByteStream != null) {
                            inputStreamByteStream.close();
                        }
                        throw th4;
                    }
                } catch (Throwable th5) {
                    if (responseExecute != null) {
                        try {
                            responseExecute.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                synchronized (q07.this.c) {
                    q07.this.c.remove(this.Y);
                    throw th7;
                }
            }
            synchronized (q07.this.c) {
                q07.this.c.remove(this.Y);
                throw th7;
            }
        }

        @Override // com.blankj.utilcode.util.k.g
        public void onSuccess(Boolean result) {
        }
    }

    public q07(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), d);
        this.a = file;
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private void clearVideoCache(GuideVideoBean bean) {
        String cacheKey = getCacheKey(bean);
        String string = kxd.getInstance().getString(cacheKey, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        deleteCacheFile(string);
        kxd.getInstance().putString(cacheKey, "");
    }

    private void deleteCacheFile(String videoUrl) {
        File cacheFile = getCacheFile(videoUrl);
        if (cacheFile.exists()) {
            cacheFile.delete();
        }
        File file = new File(cacheFile.getAbsolutePath() + ".tmp");
        if (file.exists()) {
            file.delete();
        }
    }

    private void downloadVideo(String videoUrl, File targetFile) {
        synchronized (this.c) {
            try {
                if (this.c.contains(videoUrl)) {
                    return;
                }
                this.c.add(videoUrl);
                k.executeByIo(new a(targetFile, videoUrl));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private File getCacheFile(String videoUrl) {
        return new File(this.a, String.format(Locale.getDefault(), "%s%s", rc2.md5Encrypt32(videoUrl), getFileExtension(videoUrl)));
    }

    private String getCacheKey(GuideVideoBean bean) {
        return e + getGuideIdentity(bean);
    }

    private String getFileExtension(String videoUrl) {
        int iLastIndexOf;
        try {
            String path = Uri.parse(videoUrl).getPath();
            return (TextUtils.isEmpty(path) || (iLastIndexOf = path.lastIndexOf(46)) < 0) ? ".mp4" : path.substring(iLastIndexOf);
        } catch (Exception unused) {
            return ".mp4";
        }
    }

    private String getGuideIdentity(GuideVideoBean bean) {
        if (bean == null) {
            return "unknown";
        }
        if (bean.getId() > 0) {
            return String.valueOf(bean.getId());
        }
        if (bean.getSortNum() > 0) {
            return "sort_" + bean.getSortNum();
        }
        return rc2.md5Encrypt32(bean.getTile() + j43.m + bean.getRemark());
    }

    private String getVideoUrl(GuideVideoBean bean) {
        return bean == null ? "" : bean.getVideoUrl();
    }

    private boolean isRemoteUrl(String videoUrl) {
        return !TextUtils.isEmpty(videoUrl) && (videoUrl.startsWith("http://") || videoUrl.startsWith("https://"));
    }

    public Uri getPlayableUri(GuideVideoBean bean) {
        String videoUrl = getVideoUrl(bean);
        if (TextUtils.isEmpty(videoUrl)) {
            return null;
        }
        if (!isRemoteUrl(videoUrl)) {
            return Uri.parse(videoUrl);
        }
        File cacheFile = getCacheFile(videoUrl);
        if (cacheFile.exists() && cacheFile.length() > 0) {
            return Uri.fromFile(cacheFile);
        }
        prepareVideo(bean);
        return Uri.parse(videoUrl);
    }

    public void prefetchVideos(List<GuideVideoBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<GuideVideoBean> it = list.iterator();
        while (it.hasNext()) {
            prepareVideo(it.next());
        }
    }

    public void prepareVideo(GuideVideoBean bean) {
        String videoUrl = getVideoUrl(bean);
        if (TextUtils.isEmpty(videoUrl)) {
            clearVideoCache(bean);
            return;
        }
        if (isRemoteUrl(videoUrl)) {
            String cacheKey = getCacheKey(bean);
            String string = kxd.getInstance().getString(cacheKey, "");
            if (!TextUtils.isEmpty(string) && !TextUtils.equals(string, videoUrl)) {
                deleteCacheFile(string);
            }
            kxd.getInstance().putString(cacheKey, videoUrl);
            File cacheFile = getCacheFile(videoUrl);
            if (!cacheFile.exists() || cacheFile.length() <= 0) {
                downloadVideo(videoUrl, cacheFile);
            }
        }
    }
}
