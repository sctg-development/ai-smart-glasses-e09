package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes6.dex */
public class xoh {
    public static final String a = "xoh";

    public static class a {
        public int b;
        public short g;
        public int h;
        public int i;
        public short j;
        public short k;
        public int m;
        public final String a = "RIFF";
        public final String c = "WAVE";
        public final String d = "fmt ";
        public final int e = 16;
        public final short f = 1;
        public final String l = "data";

        public a(int i, int i2, short s, short s2) {
            this.b = i;
            this.g = s;
            this.h = i2;
            this.i = ((i2 * s2) / 8) * s;
            this.j = (short) ((s * s2) / 8);
            this.k = s2;
            this.m = i - 44;
        }

        public byte[] getHeader() {
            return yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.merger(yi1.toBytes("RIFF"), yi1.toBytes(this.b)), yi1.toBytes("WAVE")), yi1.toBytes("fmt ")), yi1.toBytes(16)), yi1.toBytes((short) 1)), yi1.toBytes(this.g)), yi1.toBytes(this.h)), yi1.toBytes(this.i)), yi1.toBytes(this.j)), yi1.toBytes(this.k)), yi1.toBytes("data")), yi1.toBytes(this.m));
        }
    }

    public static byte[] generateWavFileHeader(int i, int i2, int i3, int i4) {
        return new a(i, i2, (short) i3, (short) i4).getHeader();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e A[Catch: IOException -> 0x008a, TRY_LEAVE, TryCatch #0 {IOException -> 0x008a, blocks: (B:35:0x0086, B:39:0x008e), top: B:52:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8 A[Catch: IOException -> 0x00a4, TRY_LEAVE, TryCatch #4 {IOException -> 0x00a4, blocks: (B:44:0x00a0, B:48:0x00a8), top: B:55:0x00a0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.ByteArrayOutputStream] */
    private static byte[] getHeader(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray = null;
        if (!new File(str).isFile()) {
            return null;
        }
        ?? file = new File(str);
        try {
            try {
                fileInputStream = new FileInputStream((File) file);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(44);
                    try {
                        byte[] bArr = new byte[44];
                        int i = fileInputStream.read(bArr);
                        if (i != 44) {
                            a69.e(a, "读取失败 len: %s", Integer.valueOf(i));
                            try {
                                fileInputStream.close();
                                byteArrayOutputStream.close();
                            } catch (IOException e) {
                                a69.e(e, a, e.getMessage(), new Object[0]);
                            }
                            return null;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                        byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            fileInputStream.close();
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            a69.e(e2, a, e2.getMessage(), new Object[0]);
                        }
                        return byteArray;
                    } catch (Exception e3) {
                        e = e3;
                        a69.e(e, a, e.getMessage(), new Object[0]);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (IOException e4) {
                                a69.e(e4, a, e4.getMessage(), new Object[0]);
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    byteArrayOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    file = 0;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            if (file != 0) {
                                file.close();
                            }
                        } catch (IOException e6) {
                            a69.e(e6, a, e6.getMessage(), new Object[0]);
                            throw th;
                        }
                    } else if (file != 0) {
                        file.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e7) {
            e = e7;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            file = 0;
        }
    }

    public static long getWavDuration(String str) {
        if (str.endsWith(com.zlw.main.recorderlib.recorder.a.EnumC0292a.WAV.getExtension())) {
            return getWavDuration(getHeader(str));
        }
        return -1L;
    }

    public static String headerToString(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null || bArr.length < 44) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < 4; i3++) {
            sb.append((char) bArr[i3]);
        }
        sb.append(",");
        sb.append(yi1.toInt(bArr, 4));
        sb.append(",");
        int i4 = 8;
        while (true) {
            if (i4 >= 16) {
                break;
            }
            sb.append((char) bArr[i4]);
            i4++;
        }
        sb.append(",");
        for (i = 16; i < 24; i++) {
            sb.append((int) bArr[i]);
        }
        sb.append(",");
        sb.append(yi1.toInt(bArr, 24));
        sb.append(",");
        sb.append(yi1.toInt(bArr, 28));
        sb.append(",");
        int i5 = 32;
        while (true) {
            if (i5 >= 36) {
                break;
            }
            sb.append((int) bArr[i5]);
            i5++;
        }
        sb.append(",");
        for (i2 = 36; i2 < 40; i2++) {
            sb.append((char) bArr[i2]);
        }
        sb.append(",");
        sb.append(yi1.toInt(bArr, 40));
        return sb.toString();
    }

    public static void pcmToWav(File file, byte[] bArr) throws Throwable {
        if (zi5.isFile(file)) {
            String absolutePath = file.getAbsolutePath();
            writeHeader(new File(absolutePath.substring(0, absolutePath.length() - 4) + ".wav"), bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static void writeHeader(File file, byte[] bArr) throws Throwable {
        if (zi5.isFile(file)) {
            int i = 0;
            i = 0;
            i = 0;
            i = 0;
            i = 0;
            ?? r1 = 0;
            r1 = 0;
            RandomAccessFile randomAccessFile = null;
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    try {
                        randomAccessFile2.seek(0L);
                        randomAccessFile2.write(bArr);
                        randomAccessFile2.close();
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e) {
                            String str = a;
                            String message = e.getMessage();
                            Object[] objArr = new Object[0];
                            a69.e(e, str, message, objArr);
                            i = objArr;
                            r1 = message;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        randomAccessFile = randomAccessFile2;
                        a69.e(e, a, e.getMessage(), new Object[0]);
                        r1 = randomAccessFile;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                                r1 = randomAccessFile;
                            } catch (IOException e3) {
                                String str2 = a;
                                String message2 = e3.getMessage();
                                Object[] objArr2 = new Object[0];
                                a69.e(e3, str2, message2, objArr2);
                                i = objArr2;
                                r1 = message2;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r1 = randomAccessFile2;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (IOException e4) {
                                a69.e(e4, a, e4.getMessage(), new Object[i]);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
            }
        }
    }

    public static long getWavDuration(byte[] bArr) {
        if (bArr != null && bArr.length >= 44) {
            return (((long) yi1.toInt(bArr, 40)) * 1000) / ((long) yi1.toInt(bArr, 28));
        }
        a69.e(a, "header size有误", new Object[0]);
        return -1L;
    }
}
