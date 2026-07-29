package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.FileProvider;
import defpackage.eb0;
import defpackage.fnd;
import defpackage.fpd;
import defpackage.j43;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lx8;
import defpackage.xzg;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    public static final String h1 = "BrowserServiceFP";
    public static final String i1 = ".image_provider";
    public static final String j1 = "content";
    public static final String k1 = "image_provider";
    public static final String l1 = "image_provider_images/";
    public static final String m1 = ".png";
    public static final String n1 = "image_provider_uris";
    public static final String o1 = "last_cleanup_time";
    public static Object p1 = new Object();

    public class a implements Runnable {
        public final /* synthetic */ ContentResolver a;
        public final /* synthetic */ Uri b;
        public final /* synthetic */ fnd c;

        public a(ContentResolver contentResolver, Uri uri, fnd fndVar) {
            this.a = contentResolver;
            this.b = uri;
            this.c = fndVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.a.openFileDescriptor(this.b, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    this.c.setException(new FileNotFoundException());
                    return;
                }
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                if (bitmapDecodeFileDescriptor == null) {
                    this.c.setException(new IOException("File could not be decoded."));
                } else {
                    this.c.set(bitmapDecodeFileDescriptor);
                }
            } catch (IOException e) {
                this.c.setException(e);
            }
        }
    }

    public static class b extends AsyncTask<Void, Void, Void> {
        public static final long b;
        public static final long c;
        public static final long d;
        public final Context a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            b = timeUnit.toMillis(7L);
            c = timeUnit.toMillis(7L);
            d = timeUnit.toMillis(1L);
        }

        public b(Context context) {
            this.a = context.getApplicationContext();
        }

        private static boolean isImageFile(File file) {
            return file.getName().endsWith("..png");
        }

        private static boolean shouldCleanUp(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong(BrowserServiceFileProvider.o1, System.currentTimeMillis()) + c;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(this.a.getPackageName() + BrowserServiceFileProvider.i1, 0);
            if (!shouldCleanUp(sharedPreferences)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.p1) {
                try {
                    File file = new File(this.a.getFilesDir(), BrowserServiceFileProvider.k1);
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - b;
                    boolean z = true;
                    for (File file2 : fileArrListFiles) {
                        if (isImageFile(file2) && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Log.e(BrowserServiceFileProvider.h1, "Fail to delete image: " + file2.getAbsoluteFile());
                            z = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z ? System.currentTimeMillis() : (System.currentTimeMillis() - c) + d;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong(BrowserServiceFileProvider.o1, jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class c extends AsyncTask<String, Void, Void> {
        public final Context a;
        public final String b;
        public final Bitmap c;
        public final Uri d;
        public final fnd<Uri> e;

        public c(Context context, String str, Bitmap bitmap, Uri uri, fnd<Uri> fndVar) {
            this.a = context.getApplicationContext();
            this.b = str;
            this.c = bitmap;
            this.d = uri;
            this.e = fndVar;
        }

        private void saveFileBlocking(File file) {
            FileOutputStream fileOutputStreamStartWrite;
            eb0 eb0Var = new eb0(file);
            try {
                fileOutputStreamStartWrite = eb0Var.startWrite();
                try {
                    this.c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamStartWrite);
                    fileOutputStreamStartWrite.close();
                    eb0Var.finishWrite(fileOutputStreamStartWrite);
                    this.e.set(this.d);
                } catch (IOException e) {
                    e = e;
                    eb0Var.failWrite(fileOutputStreamStartWrite);
                    this.e.setException(e);
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStreamStartWrite = null;
            }
        }

        private void saveFileIfNeededBlocking() {
            File file = new File(this.a.getFilesDir(), BrowserServiceFileProvider.k1);
            synchronized (BrowserServiceFileProvider.p1) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.e.setException(new IOException("Could not create file directory."));
                        return;
                    }
                    File file2 = new File(file, this.b + ".png");
                    if (file2.exists()) {
                        this.e.set(this.d);
                    } else {
                        saveFileBlocking(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            saveFileIfNeededBlocking();
            return null;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r3) {
            new b(this.a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    private static Uri generateUri(Context context, String str) {
        return new Uri.Builder().scheme("content").authority(context.getPackageName() + i1).path(l1 + str + ".png").build();
    }

    public static void grantReadPermission(@kya Intent intent, @l1b List<Uri> list, @kya Context context) {
        if (list == null || list.size() == 0) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        intent.addFlags(1);
        ClipData clipDataNewUri = ClipData.newUri(contentResolver, n1, list.get(0));
        for (int i = 1; i < list.size(); i++) {
            clipDataNewUri.addItem(new ClipData.Item(list.get(i)));
        }
        intent.setClipData(clipDataNewUri);
    }

    @kya
    public static lx8<Bitmap> loadBitmap(@kya ContentResolver contentResolver, @kya Uri uri) {
        fnd fndVarCreate = fnd.create();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new a(contentResolver, uri, fndVarCreate));
        return fndVarCreate;
    }

    @kya
    @xzg
    public static fnd<Uri> saveBitmap(@kya Context context, @kya Bitmap bitmap, @kya String str, int i) {
        String str2 = str + j43.m + Integer.toString(i);
        Uri uriGenerateUri = generateUri(context, str2);
        fnd<Uri> fndVarCreate = fnd.create();
        new c(context, str2, bitmap, uriGenerateUri, fndVarCreate).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return fndVarCreate;
    }
}
