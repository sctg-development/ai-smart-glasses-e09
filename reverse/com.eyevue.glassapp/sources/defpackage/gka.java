package defpackage;

import com.zlw.main.recorderlib.recorder.RecordService;
import com.zlw.main.recorderlib.recorder.mp3.Mp3Encoder;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class gka extends Thread {
    public static final String C = "gka";
    public File b;
    public FileOutputStream c;
    public byte[] d;
    public b e;
    public List<a> a = Collections.synchronizedList(new LinkedList());
    public volatile boolean f = false;
    public volatile boolean m = true;

    public static class a {
        public short[] a;
        public int b;

        public a(short[] sArr, int i) {
            this.a = (short[]) sArr.clone();
            this.b = i;
        }

        public short[] a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    public interface b {
        void onFinish();
    }

    public gka(File file, int i) {
        this.b = file;
        this.d = new byte[(int) ((((double) (i * 2)) * 1.25d) + 7200.0d)];
        com.zlw.main.recorderlib.recorder.a currentConfig = RecordService.getCurrentConfig();
        int sampleRate = currentConfig.getSampleRate();
        a69.w(C, "in_sampleRate:%s，getChannelCount:%s ，out_sampleRate：%s 位宽： %s,", Integer.valueOf(sampleRate), Integer.valueOf(currentConfig.getChannelCount()), Integer.valueOf(sampleRate), Integer.valueOf(currentConfig.getRealEncoding()));
        Mp3Encoder.init(sampleRate, currentConfig.getChannelCount(), sampleRate, currentConfig.getRealEncoding());
    }

    private void finish() {
        this.m = false;
        int iFlush = Mp3Encoder.flush(this.d);
        if (iFlush > 0) {
            try {
                this.c.write(this.d, 0, iFlush);
                this.c.close();
            } catch (IOException e) {
                a69.e(C, e.getMessage(), new Object[0]);
            }
        }
        a69.d(C, "转换结束 :%s", Long.valueOf(this.b.length()));
        b bVar = this.e;
        if (bVar != null) {
            bVar.onFinish();
        }
    }

    private void lameData(a aVar) {
        if (aVar == null) {
            return;
        }
        short[] sArrA = aVar.a();
        int iB = aVar.b();
        if (iB > 0) {
            int iEncode = Mp3Encoder.encode(sArrA, sArrA, iB, this.d);
            if (iEncode < 0) {
                a69.e(C, "Lame encoded size: " + iEncode, new Object[0]);
            }
            try {
                this.c.write(this.d, 0, iEncode);
            } catch (IOException e) {
                a69.e(e, C, "Unable to write to file", new Object[0]);
            }
        }
    }

    private a next() {
        while (true) {
            List<a> list = this.a;
            if (list != null && list.size() != 0) {
                return this.a.remove(0);
            }
            try {
                if (this.f) {
                    finish();
                }
                synchronized (this) {
                    try {
                        wait();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                a69.e(e, C, e.getMessage(), new Object[0]);
            }
        }
    }

    public void addChangeBuffer(a aVar) {
        if (aVar != null) {
            this.a.add(aVar);
            synchronized (this) {
                notify();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.c = new FileOutputStream(this.b);
            while (this.m) {
                a next = next();
                a69.v(C, "处理数据：%s", next == null ? "null" : Integer.valueOf(next.b()));
                lameData(next);
            }
        } catch (FileNotFoundException e) {
            a69.e(e, C, e.getMessage(), new Object[0]);
        }
    }

    public void stopSafe(b bVar) {
        this.e = bVar;
        this.f = true;
        synchronized (this) {
            notify();
        }
    }
}
