package defpackage;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class lua {

    @kya
    public final hb9 a;

    public lua(@kya hb9 hb9Var) {
        this.a = hb9Var;
    }

    private static String filenameForUrl(String str, vh5 vh5Var, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? vh5Var.tempExtension() : vh5Var.a);
        return sb.toString();
    }

    @l1b
    private File getCachedFile(String str) throws FileNotFoundException {
        File file = new File(parentDir(), filenameForUrl(str, vh5.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(parentDir(), filenameForUrl(str, vh5.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    private File parentDir() {
        File cacheDir = this.a.getCacheDir();
        if (cacheDir.isFile()) {
            cacheDir.delete();
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        return cacheDir;
    }

    @l1b
    @ayh
    public Pair<vh5, InputStream> a(String str) {
        try {
            File cachedFile = getCachedFile(str);
            if (cachedFile == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(cachedFile);
            vh5 vh5Var = cachedFile.getAbsolutePath().endsWith(bib.h) ? vh5.ZIP : vh5.JSON;
            v59.debug("Cache hit for " + str + " at " + cachedFile.getAbsolutePath());
            return new Pair<>(vh5Var, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public void b(String str, vh5 vh5Var) {
        File file = new File(parentDir(), filenameForUrl(str, vh5Var, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        v59.debug("Copying temp file to real file (" + file2 + wja.d);
        if (zRenameTo) {
            return;
        }
        v59.warning("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    public File c(String str, InputStream inputStream, vh5 vh5Var) throws IOException {
        File file = new File(parentDir(), filenameForUrl(str, vh5Var, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public void clear() {
        File fileParentDir = parentDir();
        if (fileParentDir.exists()) {
            File[] fileArrListFiles = fileParentDir.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileParentDir.listFiles()) {
                    file.delete();
                }
            }
            fileParentDir.delete();
        }
    }
}
