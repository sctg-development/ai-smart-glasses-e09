package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class xq9 implements Serializable {
    private static final long serialVersionUID = 1;
    public final Map<String, Long> a = new HashMap();
    public final Map<String, Long> b = new HashMap();
    public final File c;

    public final class b extends qud {
        public long a;
        public Map<j04, Long> b;

        private b() {
            this.a = System.currentTimeMillis();
            this.b = new HashMap();
        }

        @Override // defpackage.qud
        public void testFailure(he5 he5Var) throws Exception {
            xq9.this.f(he5Var.getDescription(), this.a);
        }

        @Override // defpackage.qud
        public void testFinished(j04 j04Var) throws Exception {
            xq9.this.e(j04Var, System.nanoTime() - this.b.get(j04Var).longValue());
        }

        @Override // defpackage.qud
        public void testRunFinished(mpd mpdVar) throws Exception {
            xq9.this.save();
        }

        @Override // defpackage.qud
        public void testStarted(j04 j04Var) throws Exception {
            this.b.put(j04Var, Long.valueOf(System.nanoTime()));
        }
    }

    public class c implements Comparator<j04> {
        private c() {
        }

        private Long getFailure(j04 j04Var) {
            Long lB = xq9.this.b(j04Var);
            if (lB == null) {
                return 0L;
            }
            return lB;
        }

        @Override // java.util.Comparator
        public int compare(j04 j04Var, j04 j04Var2) {
            if (xq9.this.d(j04Var)) {
                return -1;
            }
            if (xq9.this.d(j04Var2)) {
                return 1;
            }
            int iCompareTo = getFailure(j04Var2).compareTo(getFailure(j04Var));
            return iCompareTo != 0 ? iCompareTo : xq9.this.c(j04Var).compareTo(xq9.this.c(j04Var2));
        }
    }

    private xq9(File file) {
        this.c = file;
    }

    public static xq9 forFolder(File file) {
        if (file.exists()) {
            try {
                return readHistory(file);
            } catch (z13 e) {
                e.printStackTrace();
                file.delete();
            }
        }
        return new xq9(file);
    }

    private static xq9 readHistory(File file) throws z13 {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    xq9 xq9Var = (xq9) objectInputStream.readObject();
                    objectInputStream.close();
                    fileInputStream.close();
                    return xq9Var;
                } catch (Throwable th) {
                    objectInputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                fileInputStream.close();
                throw th2;
            }
        } catch (Exception e) {
            throw new z13(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save() throws IOException {
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.c));
        objectOutputStream.writeObject(this);
        objectOutputStream.close();
    }

    public Long b(j04 j04Var) {
        return this.b.get(j04Var.toString());
    }

    public Long c(j04 j04Var) {
        return this.a.get(j04Var.toString());
    }

    public boolean d(j04 j04Var) {
        return !this.a.containsKey(j04Var.toString());
    }

    public void e(j04 j04Var, long j) {
        this.a.put(j04Var.toString(), Long.valueOf(j));
    }

    public void f(j04 j04Var, long j) {
        this.b.put(j04Var.toString(), Long.valueOf(j));
    }

    public qud listener() {
        return new b();
    }

    public Comparator<j04> testComparator() {
        return new c();
    }
}
