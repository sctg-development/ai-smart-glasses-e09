package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class y49 {
    public static final String c = "userlog";
    public static final b d = new b();
    public static final int e = 65536;
    public final mi5 a;
    public zh5 b;

    public static final class b implements zh5 {
        private b() {
        }

        @Override // defpackage.zh5
        public void closeLogFile() {
        }

        @Override // defpackage.zh5
        public void deleteLogFile() {
        }

        @Override // defpackage.zh5
        public byte[] getLogAsBytes() {
            return null;
        }

        @Override // defpackage.zh5
        public String getLogAsString() {
            return null;
        }

        @Override // defpackage.zh5
        public void writeToLog(long j, String str) {
        }
    }

    public y49(mi5 mi5Var) {
        this.a = mi5Var;
        this.b = d;
    }

    private File getWorkingFileForSession(String str) {
        return this.a.getSessionFile(str, c);
    }

    public void a(File file, int i) {
        this.b = new k5d(file, i);
    }

    public void clearLog() {
        this.b.deleteLogFile();
    }

    public byte[] getBytesForLog() {
        return this.b.getLogAsBytes();
    }

    @l1b
    public String getLogString() {
        return this.b.getLogAsString();
    }

    public final void setCurrentSession(String str) {
        this.b.closeLogFile();
        this.b = d;
        if (str == null) {
            return;
        }
        a(getWorkingFileForSession(str), 65536);
    }

    public void writeToLog(long j, String str) {
        this.b.writeToLog(j, str);
    }

    public y49(mi5 mi5Var, String str) {
        this(mi5Var);
        setCurrentSession(str);
    }
}
