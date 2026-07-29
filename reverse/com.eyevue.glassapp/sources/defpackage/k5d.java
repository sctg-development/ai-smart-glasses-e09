package defpackage;

import com.blankj.utilcode.util.f;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class k5d implements zh5 {
    public static final Charset d = Charset.forName("UTF-8");
    public final File a;
    public final int b;
    public j5d c;

    public class a implements j5d.d {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int[] b;

        public a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // j5d.d
        public void read(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.a, this.b[0], i);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    public static class b {
        public final byte[] a;
        public final int b;

        public b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    public k5d(File file, int i) {
        this.a = file;
        this.b = i;
    }

    private void doWriteToLog(long j, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.b / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.c.add(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll(wg9.d, f.z).replaceAll("\n", f.z)).getBytes(d));
            while (!this.c.isEmpty() && this.c.usedBytes() > this.b) {
                this.c.remove();
            }
        } catch (IOException e) {
            w59.getLogger().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    private b getLogBytes() {
        if (!this.a.exists()) {
            return null;
        }
        openLogFile();
        j5d j5dVar = this.c;
        if (j5dVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[j5dVar.usedBytes()];
        try {
            this.c.forEach(new a(bArr, iArr));
        } catch (IOException e) {
            w59.getLogger().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    private void openLogFile() {
        if (this.c == null) {
            try {
                this.c = new j5d(this.a);
            } catch (IOException e) {
                w59.getLogger().e("Could not open log file: " + this.a, e);
            }
        }
    }

    @Override // defpackage.zh5
    public void closeLogFile() {
        pc2.closeOrLog(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // defpackage.zh5
    public void deleteLogFile() {
        closeLogFile();
        this.a.delete();
    }

    @Override // defpackage.zh5
    public byte[] getLogAsBytes() {
        b logBytes = getLogBytes();
        if (logBytes == null) {
            return null;
        }
        int i = logBytes.b;
        byte[] bArr = new byte[i];
        System.arraycopy(logBytes.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // defpackage.zh5
    public String getLogAsString() {
        byte[] logAsBytes = getLogAsBytes();
        if (logAsBytes != null) {
            return new String(logAsBytes, d);
        }
        return null;
    }

    @Override // defpackage.zh5
    public void writeToLog(long j, String str) {
        openLogFile();
        doWriteToLog(j, str);
    }
}
