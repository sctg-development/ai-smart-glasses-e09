package defpackage;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes7.dex */
public class g0g extends ks0 {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public qpd f;

    public g0g() {
        this(System.out);
    }

    public static void main(String[] strArr) {
        try {
            if (!new g0g().start(strArr).wasSuccessful()) {
                System.exit(1);
            }
            System.exit(0);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(2);
        }
    }

    public static void run(Class<? extends pzf> cls) {
        run(new m0g(cls));
    }

    public static void runAndWait(ozf ozfVar) {
        new g0g().doRun(ozfVar, true);
    }

    public d0g doRun(ozf ozfVar) {
        return doRun(ozfVar, false);
    }

    @Override // defpackage.ks0
    public void f(String str) {
        System.err.println(str);
        System.exit(1);
    }

    public d0g j() {
        return new d0g();
    }

    public void k(boolean z) {
        if (z) {
            this.f.j();
            try {
                System.in.read();
            } catch (Exception unused) {
            }
        }
    }

    public d0g l(String str, String str2, boolean z) throws Exception {
        return doRun(m0g.createTest(d(str).asSubclass(pzf.class), str2), z);
    }

    public void setPrinter(qpd qpdVar) {
        this.f = qpdVar;
    }

    public d0g start(String[] strArr) throws Exception {
        String strExtractClassName = "";
        String strSubstring = strExtractClassName;
        int i2 = 0;
        boolean z = false;
        while (i2 < strArr.length) {
            if (strArr[i2].equals("-wait")) {
                z = true;
            } else if (strArr[i2].equals("-c")) {
                i2++;
                strExtractClassName = extractClassName(strArr[i2]);
            } else if (strArr[i2].equals("-m")) {
                i2++;
                String str = strArr[i2];
                int iLastIndexOf = str.lastIndexOf(46);
                String strSubstring2 = str.substring(0, iLastIndexOf);
                strSubstring = str.substring(iLastIndexOf + 1);
                strExtractClassName = strSubstring2;
            } else if (strArr[i2].equals("-v")) {
                System.err.println("JUnit " + xch.id() + " by Kent Beck and Erich Gamma");
            } else {
                strExtractClassName = strArr[i2];
            }
            i2++;
        }
        if (strExtractClassName.equals("")) {
            throw new Exception("Usage: TestRunner [-wait] testCaseName, where name is the name of the TestCase class");
        }
        try {
            return !strSubstring.equals("") ? l(strExtractClassName, strSubstring, z) : doRun(getTest(strExtractClassName), z);
        } catch (Exception e) {
            throw new Exception("Could not create and run test suite: " + e);
        }
    }

    @Override // defpackage.ks0
    public void testEnded(String str) {
    }

    @Override // defpackage.ks0
    public void testFailed(int i2, ozf ozfVar, Throwable th) {
    }

    @Override // defpackage.ks0
    public void testStarted(String str) {
    }

    public g0g(PrintStream printStream) {
        this(new qpd(printStream));
    }

    public static d0g run(ozf ozfVar) {
        return new g0g().doRun(ozfVar);
    }

    public d0g doRun(ozf ozfVar, boolean z) {
        d0g d0gVarJ = j();
        d0gVarJ.addListener(this.f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ozfVar.run(d0gVarJ);
        this.f.b(d0gVarJ, System.currentTimeMillis() - jCurrentTimeMillis);
        k(z);
        return d0gVarJ;
    }

    public g0g(qpd qpdVar) {
        this.f = qpdVar;
    }
}
