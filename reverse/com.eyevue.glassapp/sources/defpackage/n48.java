package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class n48 {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static int f = 1;
    public static long g = 314572800;
    public static final String h = "ota:";
    public static final String i = "logcat";
    public static boolean j = true;
    public static boolean k = false;
    public static boolean l = false;
    public static String m;

    @nrf({"ConstantLocale"})
    public static final SimpleDateFormat n = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.getDefault());

    @nrf({"StaticFieldLeak"})
    public static b o;

    @nrf({"StaticFieldLeak"})
    public static Context p;
    public static a q;

    public interface a {
        void output(String str);
    }

    public static void addLogOutput(String str) {
        if (l) {
            if (o == null) {
                a(p);
                SystemClock.sleep(20L);
            }
            b bVar = o;
            if (bVar != null) {
                bVar.addLog(str.getBytes());
            }
        }
    }

    private static void c(int i2, String str, String str2) {
        String strA = a(a(i2), str, str2);
        a aVar = q;
        if (aVar != null) {
            aVar.output(strA);
        } else {
            if (i2 < f) {
                return;
            }
            addLogOutput(strA);
        }
    }

    public static void d(String str, String str2) {
        a(2, str, str2);
    }

    public static boolean getSaveLogFile() {
        return l;
    }

    public static String getSaveLogPath(Context context) {
        return b(context, "logcat");
    }

    public static void i(String str, String str2) {
        a(3, str, str2);
    }

    public static boolean isIsLog() {
        return j;
    }

    public static void setIsSaveLogFile(Context context, boolean z) {
        l = z;
        if (z) {
            a(context);
        } else {
            c();
        }
    }

    public static void setIsTest(boolean z) {
        k = z;
    }

    public static void setLog(boolean z) {
        j = z;
    }

    public static void setLogOutput(a aVar) {
        q = aVar;
    }

    public static void v(String str, String str2) {
        a(1, str, str2);
    }

    public static void w(String str, String str2) {
        a(4, str, str2);
    }

    private static String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(d());
        sb.append(fw8.c);
        sb.append(str);
        sb.append(fw8.c);
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(" :  ");
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append("\n");
        return sb.toString();
    }

    private static String b(String str) {
        return h + str;
    }

    public static void d(String str, String str2, String str3) {
        d(str, a(str2, str3));
    }

    public static void e(String str, String str2) {
        a(5, str, str2);
    }

    public static void i(String str, String str2, String str3) {
        i(str, a(str2, str3));
    }

    public static void v(String str, String str2, String str3) {
        v(str, a(str2, str3));
    }

    public static void w(String str, String str2, String str3) {
        w(str, a(str2, str3));
    }

    private static String a(String str, String str2) {
        return String.format(Locale.ENGLISH, "[%s]\t%s", str, str2);
    }

    private static void b(int i2, String str, String str2) {
        System.out.printf(Locale.ENGLISH, "%s\t%s\t%s%n", a(i2), str, str2);
    }

    public static void e(String str, String str2, String str3) {
        e(str, a(str2, str3));
    }

    private static String a(int i2) {
        if (i2 == 1) {
            return "v";
        }
        if (i2 == 2) {
            return "d";
        }
        if (i2 == 3) {
            return "i";
        }
        if (i2 == 4) {
            return "w";
        }
        if (i2 != 5) {
            return "";
        }
        return "e";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d() {
        return n.format(Calendar.getInstance().getTime());
    }

    public static class b extends Thread {
        public final LinkedBlockingQueue<byte[]> a;
        public final Context b;
        public volatile boolean c;
        public volatile boolean d;
        public long e;
        public FileOutputStream f;

        public b(Context context) {
            super("SaveLogFileThread");
            this.a = new LinkedBlockingQueue<>();
            this.b = context;
        }

        private void a() {
            if (this.c) {
                synchronized (this.a) {
                    this.a.notify();
                }
            }
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.a.put(bArr);
                    a();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.d = false;
            a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.d = a(this.b);
            synchronized (this.a) {
                while (this.d) {
                    if (this.a.isEmpty()) {
                        this.c = true;
                        try {
                            this.a.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        this.c = false;
                        byte[] bArrPoll = this.a.poll();
                        if (bArrPoll != null && (fileOutputStream = this.f) != null) {
                            try {
                                fileOutputStream.write(bArrPoll);
                                this.e += (long) bArrPoll.length;
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            if (this.e >= n48.g) {
                                try {
                                    this.f.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                this.d = a(this.b);
                            }
                        }
                    }
                }
            }
            this.d = false;
            this.c = false;
            this.a.clear();
            FileOutputStream fileOutputStream2 = this.f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            b unused = n48.o = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.e = 0L;
            this.d = this.b != null;
            super.start();
        }

        private boolean a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(n48.m)) {
                String unused = n48.m = n48.b(context, "logcat");
            }
            try {
                this.f = new FileOutputStream(n48.m + "/ota_log_app_" + n48.d() + z49.c, true);
                this.e = 0L;
                return true;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(externalFilesDir.getPath());
        if (sb.toString().endsWith(rc4.b)) {
            sb = new StringBuilder(sb.substring(0, sb.lastIndexOf(rc4.b)));
        }
        for (String str : strArr) {
            sb.append(rc4.b);
            sb.append(str);
            File file = new File(sb.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                w("jieli", "createFilePath", "create dir failed. filePath = " + ((Object) sb));
                break;
            }
        }
        return sb.toString();
    }

    private static void c() {
        b bVar = o;
        if (bVar != null) {
            bVar.closeSaveFile();
            o = null;
        }
        p = null;
    }

    private static void a(int i2, String str, String str2) {
        String strB = b(str);
        if (j) {
            if (k) {
                b(i2, strB, str2);
            } else if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    Log.i(strB, str2);
                } else if (i2 == 4) {
                    Log.w(strB, str2);
                } else if (i2 != 5) {
                    return;
                } else {
                    Log.e(strB, str2);
                }
            }
        }
        c(i2, strB, str2);
    }

    private static void a(Context context) {
        b bVar = o;
        if (bVar == null || !bVar.d) {
            if (p == null) {
                if (context == null) {
                    context = oc2.getMainContext();
                }
                p = context;
            }
            b bVar2 = new b(p);
            o = bVar2;
            bVar2.start();
        }
    }
}
