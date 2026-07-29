package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class erb {
    public final String a = getClass().getSimpleName();
    public ExecutorService b;
    public byte[] c;
    public RandomAccessFile d;

    public class a implements qc7<byte[]> {
        public final /* synthetic */ qc7 a;

        public a(qc7 qc7Var) {
            this.a = qc7Var;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            oc2.callbackError(erb.this.a, "readFile", this.a, ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(byte[] bArr) {
            erb.this.c = bArr;
            String str = erb.this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("onSuccess, length = ");
            sb.append(bArr == null ? 0 : bArr.length);
            n48.i(str, "readFile", sb.toString());
            qc7 qc7Var = this.a;
            if (qc7Var != null) {
                qc7Var.onSuccess(Boolean.TRUE);
            }
        }
    }

    public void init(s71 s71Var, qc7<Boolean> qc7Var) {
        if (s71Var == null) {
            oc2.callbackError(this.a, "init", qc7Var, q2b.buildError(4097, "BluetoothOTAConfigure is null."));
            return;
        }
        String firmwareFilePath = s71Var.getFirmwareFilePath();
        n48.d(this.a, "init", "ota file path : " + firmwareFilePath);
        if (ui5.checkFileExist(firmwareFilePath)) {
            a(firmwareFilePath, qc7Var);
            return;
        }
        byte[] firmwareFileData = s71Var.getFirmwareFileData();
        if (firmwareFileData == null || firmwareFileData.length <= 0) {
            oc2.callbackError(this.a, "init", qc7Var, q2b.buildError(pw4.P));
            return;
        }
        this.c = firmwareFileData;
        n48.d(this.a, "init", "ota data size : " + firmwareFileData.length);
        if (qc7Var != null) {
            qc7Var.onSuccess(Boolean.TRUE);
        }
    }

    public void readOtaData(final int i, final int i2, final qc7<byte[]> qc7Var) {
        ExecutorService executorService;
        if (i >= 0 && i2 >= 0) {
            byte[] bArr = this.c;
            if (bArr != null && bArr.length > 0) {
                byte[] bArr2 = new byte[i2];
                if (i + i2 > bArr.length) {
                    oc2.callbackError(this.a, "readOtaData", qc7Var, q2b.buildError(pw4.v, oc2.formatString("Can not read file data by Buffer. offset = %d, len = %d, file data length = %d.", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.c.length))));
                    return;
                }
                System.arraycopy(bArr, i, bArr2, 0, i2);
                if (qc7Var != null) {
                    qc7Var.onSuccess(bArr2);
                    return;
                }
                return;
            }
            if (this.d != null && (executorService = this.b) != null && !executorService.isShutdown()) {
                this.b.execute(new Runnable() { // from class: crb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(i2, i, qc7Var);
                    }
                });
                return;
            }
        }
        oc2.callbackError(this.a, "readOtaData", qc7Var, q2b.buildError(4097, oc2.formatString("Can not read file data. offset = %d, len = %d.", Integer.valueOf(i), Integer.valueOf(i2))));
    }

    public void release() {
        ExecutorService executorService = this.b;
        if (executorService != null && !executorService.isShutdown()) {
            this.b.shutdownNow();
            this.b = null;
        }
        if (this.c != null) {
            this.c = null;
            System.gc();
        }
        RandomAccessFile randomAccessFile = this.d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                this.d = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2, qc7 qc7Var) {
        try {
            byte[] bArr = new byte[i];
            this.d.seek(i2);
            int i3 = this.d.read(bArr);
            if (i3 != i) {
                oc2.callbackError(this.a, "readOtaData", qc7Var, q2b.buildError(pw4.v, oc2.formatString("Can not read file data by RandomAccessFile. offset = %d, len = %d, read data size = %d, file data length = %d.", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3), Long.valueOf(this.d.length()))));
            } else if (qc7Var != null) {
                qc7Var.onSuccess(Arrays.copyOfRange(bArr, 0, i3));
            }
        } catch (IOException e) {
            oc2.callbackError(this.a, "readOtaData", qc7Var, q2b.buildError(pw4.Q, "Failed to read data. " + e.getMessage()));
        }
    }

    private void a(String str, final qc7<Boolean> qc7Var) {
        final File file = new File(str);
        if (file.exists() && file.isFile()) {
            ExecutorService executorService = this.b;
            if (executorService == null || executorService.isShutdown()) {
                this.b = Executors.newSingleThreadExecutor();
            }
            if (file.length() <= a81.y) {
                this.b.execute(new p8d(str, new a(qc7Var)));
                return;
            } else {
                this.b.execute(new Runnable() { // from class: drb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(file, qc7Var);
                    }
                });
                return;
            }
        }
        oc2.callbackError(this.a, "readFile", qc7Var, q2b.buildError(pw4.O));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(File file, qc7 qc7Var) {
        try {
            this.d = new RandomAccessFile(file, "r");
            if (qc7Var != null) {
                qc7Var.onSuccess(Boolean.TRUE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            oc2.callbackError(this.a, "readFile", qc7Var, q2b.buildError(pw4.O));
        }
    }
}
