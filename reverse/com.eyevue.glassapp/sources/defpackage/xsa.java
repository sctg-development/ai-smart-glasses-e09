package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class xsa {
    public static void a(File file, List<wsa> list) {
        for (wsa wsaVar : list) {
            InputStream stream = null;
            try {
                stream = wsaVar.getStream();
                if (stream != null) {
                    gzipInputStream(stream, new File(file, wsaVar.getReportsEndpointFilename()));
                }
            } catch (IOException unused) {
            } finally {
                pc2.closeQuietly(null);
            }
        }
    }

    private static void gzipInputStream(@l1b InputStream inputStream, @kya File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        gZIPOutputStream2.finish();
                        pc2.closeQuietly(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    pc2.closeQuietly(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
