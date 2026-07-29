package defpackage;

import android.os.AsyncTask;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class v64 {
    public static final String e = "DirectoryCopier";
    public static final int f = 8192;
    public final File a;
    public final File b;
    public final WeakReference<b> c;
    public c d;

    public interface b {
        void onCopyComplete();

        void onCopyError(String str);

        void onCopyProgress(int i);

        void onCopyStart();
    }

    public class c extends AsyncTask<Void, Integer, Boolean> {
        public String a;
        public int b;
        public int c;

        private c() {
        }

        private void copyFile(File file, File file2) throws IOException {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            fileInputStream.close();
                            fileOutputStream.close();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        try {
                            fileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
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
                fileInputStream.close();
                throw th4;
            }
        }

        private int countFiles(File file) {
            File[] fileArrListFiles;
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return 0;
            }
            int iCountFiles = 0;
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    iCountFiles += countFiles(file2);
                }
                iCountFiles++;
            }
            return iCountFiles;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            try {
                copyDirectoryRecursive(v64.this.a, v64.this.b);
                return Boolean.TRUE;
            } catch (IOException e) {
                String str = "复制失败: " + e.getMessage();
                this.a = str;
                Log.e(v64.e, str, e);
                return Boolean.FALSE;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            b bVar = (b) v64.this.c.get();
            if (bVar == null) {
                return;
            }
            if (bool.booleanValue()) {
                bVar.onCopyComplete();
            } else {
                bVar.onCopyError(this.a);
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onProgressUpdate(Integer... numArr) {
            super.onProgressUpdate(numArr);
            b bVar = (b) v64.this.c.get();
            if (bVar != null) {
                bVar.onCopyProgress(numArr[0].intValue());
            }
        }

        public void copyDirectoryRecursive(File file, File file2) throws IOException {
            if (isCancelled()) {
                return;
            }
            if (!file2.exists() && !file2.mkdirs()) {
                throw new IOException("无法创建目录: " + file2.getAbsolutePath());
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    if (isCancelled()) {
                        return;
                    }
                    File file4 = new File(file2, file3.getName());
                    if (file3.isDirectory()) {
                        copyDirectoryRecursive(file3, file4);
                    } else {
                        copyFile(file3, file4);
                        int i = this.c + 1;
                        this.c = i;
                        publishProgress(Integer.valueOf((int) ((i * 100.0f) / this.b)));
                    }
                }
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            b bVar = (b) v64.this.c.get();
            if (bVar != null) {
                bVar.onCopyError("复制已取消");
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            this.b = countFiles(v64.this.a);
            this.c = 0;
            b bVar = (b) v64.this.c.get();
            if (bVar != null) {
                bVar.onCopyStart();
            }
        }
    }

    public v64(File file, File file2, b bVar) {
        this.a = file;
        this.b = file2;
        this.c = new WeakReference<>(bVar);
    }

    public void cancelCopy() {
        c cVar = this.d;
        if (cVar != null) {
            cVar.cancel(true);
        }
    }

    public void startCopy() {
        c cVar = this.d;
        if (cVar != null && cVar.getStatus() != AsyncTask.Status.FINISHED) {
            Log.w(e, "复制任务已在运行中");
            return;
        }
        c cVar2 = new c();
        this.d = cVar2;
        try {
            cVar2.copyDirectoryRecursive(this.a, this.b);
            if (this.c.get() != null) {
                this.c.get().onCopyComplete();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.c.get() != null) {
                this.c.get().onCopyError(e2.getMessage());
            }
        }
    }
}
