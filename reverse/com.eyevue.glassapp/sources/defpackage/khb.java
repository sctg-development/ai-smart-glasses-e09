package defpackage;

import android.media.AudioRecord;
import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class khb {
    public static final int i = 1;
    public static final int j = 16000;
    public static final int k = 16;
    public static final int l = 2;
    public final String a;
    public int b;
    public AudioRecord c;
    public AtomicReference<d> d;
    public final List<String> e;
    public Future<?> f;
    public String g;
    public c h;

    public static class b {
        public static final khb a = new khb();

        private b() {
        }
    }

    public interface c {
        void recordOfByte(byte[] bArr, int i, int i2);
    }

    public enum d {
        STATUS_NO_READY,
        STATUS_READY,
        STATUS_START,
        STATUS_PAUSE,
        STATUS_STOP
    }

    public static khb getInstance() {
        return b.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$0(c cVar) {
        lambda$startRecord$1(this.g, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$2() {
        readAudioData(this.h);
    }

    private byte[] normalizeAndConvertBuffer(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            return new byte[0];
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        float f = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            float fAbs = Math.abs(fArr2[i2]);
            if (fAbs > f) {
                f = fAbs;
            }
        }
        if (f > 1.0f) {
            float f2 = 1.0f / f;
            for (int i3 = 0; i3 < length; i3++) {
                fArr2[i3] = fArr2[i3] * f2;
            }
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length * 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.asFloatBuffer().put(fArr2);
        return byteBufferAllocate.array();
    }

    private void readAudioData(c cVar) {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        this.d.set(d.STATUS_START);
        f.d("AudioRecorder", "===readAudioData Status.STATUS_START===");
        while (this.d.get() == d.STATUS_START) {
            try {
                int i3 = this.c.read(bArr, 0, this.b);
                f.d("AudioRecorder", "===audioRecord read data===" + this.d);
                if (-3 != i3 && cVar != null) {
                    cVar.recordOfByte(bArr, 0, i2);
                }
            } catch (Exception unused) {
                f.e("AudioRecorder", "audioRecord.read error");
            }
        }
    }

    public void cancel() {
        this.e.clear();
        AudioRecord audioRecord = this.c;
        if (audioRecord != null) {
            audioRecord.release();
            this.c = null;
        }
        this.d.set(d.STATUS_NO_READY);
    }

    @nrf({"MissingPermission"})
    public void createAudio(int i2, int i3, int i4, int i5) {
        this.b = AudioRecord.getMinBufferSize(i3, i4, i4);
        this.c = new AudioRecord(i2, i3, i4, i5, this.b);
    }

    @nrf({"MissingPermission"})
    public void createDefaultAudio() {
        this.b = AudioRecord.getMinBufferSize(16000, 16, 2);
        StringBuilder sb = new StringBuilder();
        sb.append("bufferSizeInBytes = ");
        sb.append(this.b);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("testBufferSize = ");
        sb2.append(1280);
        this.c = new AudioRecord(1, 16000, 16, 2, this.b);
        this.d.set(d.STATUS_READY);
    }

    public int getBufferSizeInBytes() {
        return this.b;
    }

    public int getPcmFilesCount() {
        return this.e.size();
    }

    public d getStatus() {
        return this.d.get();
    }

    public void pauseRecord() {
        f.d("AudioRecorder", "===pauseRecord===");
        if (this.d.get() != d.STATUS_START) {
            throw new IllegalStateException("没有在录音");
        }
        this.c.stop();
        this.d.set(d.STATUS_PAUSE);
    }

    public void release() {
        f.d("AudioRecorder", "===release===");
        AudioRecord audioRecord = this.c;
        if (audioRecord != null) {
            audioRecord.release();
            this.c = null;
        }
        this.d.set(d.STATUS_NO_READY);
    }

    public void startRecord(final c cVar) {
        try {
            AudioRecord audioRecord = this.c;
            if (audioRecord == null || audioRecord.getState() == 0) {
                Log.e("AudioRecorder", "录音器未初始化");
                createDefaultAudio();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.d.get() == d.STATUS_NO_READY) {
            Log.e("AudioRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
            return;
        }
        if (this.d.get() == d.STATUS_START) {
            Log.e("AudioRecorder", "正在录音");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("===startRecord===");
        sb.append(this.c.getState());
        try {
            this.c.startRecording();
            this.h = cVar;
            this.f = gib.postOnBackgroundThread(new Runnable() { // from class: ihb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startRecord$0(cVar);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String stopRecord() {
        f.d("AudioRecorder", "===stopRecord===");
        if (this.d.get() == d.STATUS_NO_READY || this.d.get() == d.STATUS_READY) {
            f.e("AudioRecorder", "录音尚未开始");
        } else {
            this.d.set(d.STATUS_STOP);
            AudioRecord audioRecord = this.c;
            if (audioRecord != null) {
                try {
                    audioRecord.stop();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            f.d("AudioRecorder", "===stopRecord===" + this.d);
        }
        return this.g;
    }

    private khb() {
        this.a = "AudioRecorder";
        this.b = 1280;
        this.d = new AtomicReference<>(d.STATUS_NO_READY);
        this.e = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: readAudioData, reason: merged with bridge method [inline-methods] */
    public void lambda$startRecord$1(String str, c cVar) {
        FileOutputStream fileOutputStream;
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        if (TextUtils.isEmpty(str)) {
            fileOutputStream = null;
        } else {
            try {
                fileOutputStream = new FileOutputStream(new File(str), true);
            } catch (FileNotFoundException e) {
                f.e("AudioRecorder", e.getMessage());
                fileOutputStream = null;
            } catch (IllegalStateException e2) {
                f.e("AudioRecorder", e2.getMessage());
                throw new IllegalStateException(e2.getMessage());
            }
        }
        this.d.set(d.STATUS_START);
        while (this.d.get() == d.STATUS_START) {
            try {
                int i3 = this.c.read(bArr, 0, this.b, 0);
                f.d("AudioRecorder", "===audioRecord read data===" + this.c.getState());
                if (-3 != i3) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    byte[] bArrLinearResample = hf0.linearResample(bArr, 16000, 44100);
                    StringBuilder sb = new StringBuilder();
                    sb.append("linearResample: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArrLinearResample);
                    }
                    if (cVar != null) {
                        cVar.recordOfByte(bArr, 0, i2);
                    }
                }
            } catch (Exception unused) {
                f.e("AudioRecorder", "audioRecord.read error");
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                f.e("AudioRecorder", e3.getMessage());
            }
        }
    }

    public void startRecord(final String str, final c cVar) {
        try {
            AudioRecord audioRecord = this.c;
            if (audioRecord == null || audioRecord.getState() == 0) {
                f.e("AudioRecorder", "录音器未初始化");
                createDefaultAudio();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.d.get() == d.STATUS_NO_READY) {
            f.e("AudioRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
            return;
        }
        if (this.d.get() == d.STATUS_START) {
            f.e("AudioRecorder", "正在录音");
            return;
        }
        f.d("AudioRecorder", "===startRecord===" + this.c.getState());
        this.g = str;
        try {
            this.c.startRecording();
            this.h = cVar;
            gib.postOnBackgroundThread(new Runnable() { // from class: jhb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startRecord$1(str, cVar);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void startRecord() {
        try {
            AudioRecord audioRecord = this.c;
            if (audioRecord == null || audioRecord.getState() == 0) {
                Log.e("AudioRecorder", "录音器未初始化");
                createDefaultAudio();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.d.get() == d.STATUS_NO_READY) {
            Log.e("AudioRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
            return;
        }
        if (this.d.get() == d.STATUS_START) {
            Log.e("AudioRecorder", "正在录音");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("===startRecord===");
        sb.append(this.c.getState());
        try {
            this.c.startRecording();
            gib.postOnBackgroundThread(new Runnable() { // from class: hhb
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startRecord$2();
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
