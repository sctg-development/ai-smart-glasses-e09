package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class p8d extends Thread {
    public static final String d = "ReadFileThread";
    public final String a;
    public final qc7<byte[]> b;
    public final Handler c;

    public p8d(String str, qc7<byte[]> qc7Var) {
        super(d);
        this.c = new Handler(Looper.getMainLooper());
        this.a = str;
        this.b = qc7Var;
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.c.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileNotFoundException e;
        Object obj;
        String str = d;
        n48.d(str, str, "file path : " + this.a);
        if (!ui5.checkFileExist(this.a)) {
            b(q2b.buildError(4097, "File path does not exist."));
            return;
        }
        Object obj2 = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream3 = new FileInputStream(this.a);
                    try {
                        byte[] bArr = new byte[fileInputStream3.available()];
                        int i = fileInputStream3.read(bArr);
                        if (i >= 0) {
                            byte[] bArr2 = new byte[i];
                            System.arraycopy(bArr, 0, bArr2, 0, i);
                            b(bArr2);
                            obj = bArr;
                        } else {
                            ep0 ep0VarBuildError = q2b.buildError(pw4.P);
                            b(ep0VarBuildError);
                            obj = ep0VarBuildError;
                        }
                        fileInputStream3.close();
                        obj2 = obj;
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        fileInputStream = fileInputStream3;
                        try {
                            e.printStackTrace();
                            b(q2b.buildError(pw4.O));
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        } catch (Throwable th2) {
                            FileInputStream fileInputStream4 = fileInputStream;
                            th = th2;
                            obj2 = fileInputStream4;
                            Throwable th3 = th;
                            r1 = obj2;
                            th = th3;
                            if (r1 == 0) {
                                throw th;
                            }
                            try {
                                r1.close();
                                throw th;
                            } catch (IOException e3) {
                                e3.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e4) {
                        e = e4;
                        fileInputStream2 = fileInputStream3;
                        e.printStackTrace();
                        b(q2b.buildError(pw4.Q, e.getMessage()));
                        obj2 = fileInputStream2;
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                            obj2 = fileInputStream2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r1 = fileInputStream3;
                        if (r1 == 0) {
                            throw th;
                        }
                        r1.close();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    Throwable th6 = th;
                    r1 = obj2;
                    th = th6;
                    if (r1 == 0) {
                        throw th;
                    }
                    r1.close();
                    throw th;
                }
            } catch (FileNotFoundException e5) {
                fileInputStream = null;
                e = e5;
            } catch (IOException e6) {
                e = e6;
            }
        } catch (IOException e7) {
            e7.printStackTrace();
            obj2 = e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(byte[] bArr) {
        qc7<byte[]> qc7Var = this.b;
        if (qc7Var != null) {
            qc7Var.onSuccess(bArr);
        }
    }

    private void b(final byte[] bArr) {
        this.c.post(new Runnable() { // from class: o8d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(bArr);
            }
        });
    }

    private void b(final ep0 ep0Var) {
        if (ep0Var == null) {
            return;
        }
        this.c.post(new Runnable() { // from class: n8d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(ep0Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ep0 ep0Var) {
        qc7<byte[]> qc7Var = this.b;
        if (qc7Var != null) {
            qc7Var.onError(ep0Var);
        }
    }
}
