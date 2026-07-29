package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class j2i {

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Context d;

        public a(String str, String str2, String str3, Context context) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = this.a + rc4.b + this.b;
                String str2 = this.c + rc4.b + this.b;
                if (this.d.getAssets().list(str).length > 0) {
                    new File(str2).mkdirs();
                    j2i.this.a(this.d, str, str2);
                    return;
                }
                File file = new File(str2);
                if (file.exists()) {
                    return;
                }
                InputStream inputStreamOpen = this.d.getAssets().open(str);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[1024000];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        inputStreamOpen.close();
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void a(Context context, String str, String str2) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        try {
            String[] list = context.getAssets().list(str);
            if (list != null) {
                for (String str3 : list) {
                    executorServiceNewFixedThreadPool.submit(new a(str, str3, str2, context));
                }
            }
            executorServiceNewFixedThreadPool.shutdown();
            try {
                executorServiceNewFixedThreadPool.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
}
