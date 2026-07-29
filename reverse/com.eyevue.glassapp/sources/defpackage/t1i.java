package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.os.MemoryFile;
import com.blankj.utilcode.util.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class t1i {
    public static final int y = 100;
    public int g;
    public ArrayList<a> h;
    public Context i;
    public int j;
    public volatile long k;
    public volatile long m;
    public String q;
    public int u;
    public final int a = 2;
    public final int b = 1;
    public final int c = 16000;
    public final int d = 60;
    public final int e = 500;
    public final int f = 1920000;
    public MemoryFile l = null;
    public volatile int n = 0;
    public a o = null;
    public String p = "";
    public byte[] r = null;
    public int s = 0;
    public int t = 0;
    public final float v = 0.95f;
    public boolean w = true;
    public int x = 0;

    public class a {
        public int a;
        public long b;
        public long c;
        public int d;

        public a(long j, long j2, int i, int i2) {
            this.b = j;
            this.c = j2;
            this.d = i;
            this.a = i2;
        }
    }

    public t1i(Context context, int i, int i2, String str, int i3) {
        this.g = 1920000;
        this.h = null;
        this.i = null;
        this.j = 16000;
        this.k = 0L;
        this.m = 0L;
        this.q = null;
        this.u = 100;
        this.i = context;
        this.k = 0L;
        this.h = new ArrayList<>();
        this.m = 0L;
        this.j = i;
        this.q = str;
        this.u = i3;
        this.g = (i * 2 * i2) + 1920000;
        p59.d("min audio seconds: " + i2 + ", max audio buf size: " + this.g);
    }

    private String genFileName() {
        return ti5.getUserPath(this.i) + System.currentTimeMillis() + "tts.pcm";
    }

    private void readAudio(int i) throws IOException {
        if (this.r == null) {
            this.r = new byte[i * 10];
        }
        int length = this.r.length;
        int i2 = (int) (this.m - ((long) this.n));
        if (i2 < length) {
            length = i2;
        }
        this.l.readBytes(this.r, this.n, 0, length);
        this.n += length;
        this.s = 0;
        this.t = length;
        p59.d("readAudio leave, dataSize=" + length + ", bufLen=" + i2);
    }

    private void writeToFile(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.l == null) {
            this.p = genFileName();
            try {
                MemoryFile memoryFile = new MemoryFile(this.p, this.g);
                this.l = memoryFile;
                memoryFile.allowPurging(false);
            } catch (Exception e) {
                q1i.b("AEE", "PcmBuffer:writeToFile:" + e.toString());
                return;
            }
        }
        this.l.writeBytes(bArr, 0, (int) this.m, bArr.length);
        this.m += (long) bArr.length;
        q1i.a("TAG", "mTotalSize : " + this.m);
    }

    public void beginRead() throws IOException {
        this.n = 0;
        this.o = null;
        if (this.h.size() > 0) {
            this.o = this.h.get(0);
        }
    }

    public void deleteFile() {
        p59.d("deleteFile");
        try {
            MemoryFile memoryFile = this.l;
            if (memoryFile != null) {
                memoryFile.close();
                this.l = null;
            }
        } catch (Exception e) {
            p59.e(e);
        }
    }

    public void finalize() throws Throwable {
        deleteFile();
        super.finalize();
    }

    public boolean getEndWithNull() {
        return this.w;
    }

    public int getMemFileLenth() {
        MemoryFile memoryFile = this.l;
        if (memoryFile != null) {
            return memoryFile.length();
        }
        return 0;
    }

    public a getPalyAudioInfo() {
        if (this.o == null) {
            return null;
        }
        long j = this.n - (this.t - this.s);
        a aVar = this.o;
        if (j >= aVar.b && j <= aVar.c) {
            return aVar;
        }
        synchronized (this.h) {
            try {
                for (a aVar2 : this.h) {
                    this.o = aVar2;
                    if (j >= aVar2.b && j <= aVar2.c) {
                        return aVar2;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getPlayPercent() {
        if (this.m <= 0) {
            return 0;
        }
        return (int) ((((long) (this.n - (this.t - this.s))) * this.k) / this.m);
    }

    public int getRate() {
        return this.j;
    }

    public long getTotalSize() {
        return this.m;
    }

    public boolean hasMoreBuffer(int i) {
        return ((long) i) <= ((this.m - ((long) this.n)) + ((long) this.t)) - ((long) this.s);
    }

    public boolean isBufferingFinished() {
        return ((long) this.u) == this.k;
    }

    public boolean isOver() {
        return ((long) this.u) == this.k && ((long) this.n) >= this.m && this.s >= this.t;
    }

    public boolean playAble() {
        return ((long) this.n) < this.m || this.s < this.t;
    }

    public boolean readyToPlay(int i) {
        if (this.k > this.u * 0.95f) {
            return true;
        }
        return this.m / 32 >= ((long) i) && 0 < this.m;
    }

    public boolean renameToLocal(String str) {
        p59.d("save to local: format = " + str + " totalSize = " + this.m + " maxSize=" + this.g);
        if (ti5.saveFile(this.l, this.m, this.q)) {
            return ti5.formatPcm(str, this.q, getRate());
        }
        return false;
    }

    public void reset(Context context, int i, int i2, String str, int i3) {
        this.i = context;
        this.k = 0L;
        this.h = new ArrayList<>();
        this.m = 0L;
        this.j = i;
        this.q = str;
        this.u = i3;
        this.n = 0;
        this.s = 0;
        this.t = 0;
        this.g = (this.j * 2 * i2) + 1920000;
        p59.d("min audio seconds: " + i2 + ", max audio buf size: " + this.g);
    }

    public void setAudioTrackBuffSize(int i) {
        this.x = i;
    }

    public void setEndWithNull(boolean z) {
        this.w = z;
    }

    public void setMaxFileSize(int i) {
        this.g = i;
    }

    public void setPercent(int i) {
        if (i < 0 || i > this.u) {
            return;
        }
        this.k = i;
    }

    public void writeBuffer(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue) throws IOException {
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator<byte[]> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            writeToFile(it.next());
        }
    }

    public boolean writeStream(ArrayList<byte[]> arrayList, int i, int i2, int i3) {
        boolean z = false;
        try {
            p59.i("buffer percent = " + i + ", beg=" + i2 + ", end=" + i3);
            a aVar = new a(this.m, this.m, i2, i3);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                writeToFile(arrayList.get(i4));
            }
            aVar.c = this.m;
            this.k = i;
            synchronized (this.h) {
                this.h.add(aVar);
            }
            z = true;
        } catch (IOException e) {
            p59.i(e.getMessage() + f.z);
            e.printStackTrace();
        }
        p59.i("allSize = " + this.m + " maxSize=" + this.g);
        return z;
    }

    public void writeTrack(AudioTrack audioTrack, int i) throws IOException {
        if (this.s >= this.t) {
            readAudio(i);
        }
        int i2 = i * 2;
        int i3 = this.t;
        int i4 = this.s;
        int i5 = i3 - i4;
        if (i2 <= i5) {
            i5 = i;
        }
        audioTrack.write(this.r, i4, i5);
        this.s += i5;
        if (isOver() && getEndWithNull()) {
            writeTrackBlankBlock(audioTrack, i);
        }
    }

    public void writeTrackBlankBlock(AudioTrack audioTrack, int i) {
        long j = this.m;
        long j2 = this.x;
        if (j < j2) {
            int i2 = (int) (j2 - this.m);
            p59.i("mBuffer.writeTrack writeTrackBlankBlock size: " + i2);
            audioTrack.write(new byte[i2], 0, i2);
        }
    }
}
