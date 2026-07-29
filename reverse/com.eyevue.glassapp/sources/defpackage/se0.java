package defpackage;

import android.media.AudioRecord;
import android.text.TextUtils;
import com.blankj.utilcode.util.f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class se0 {
    public static final int f = 1;
    public static final int g = 44100;
    public static final int h = 16;
    public static final int i = 2;
    public final String a;
    public int b;
    public AudioRecord c;
    public d d;
    public final List<String> e;

    public static class b {
        public static final se0 a = new se0();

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

    public static se0 getInstance() {
        return b.a;
    }

    private byte[] normalizeAndConvertBuffer(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            return new byte[0];
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        float f2 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            float fAbs = Math.abs(fArr2[i2]);
            if (fAbs > f2) {
                f2 = fAbs;
            }
        }
        if (f2 > 1.0f) {
            float f3 = 1.0f / f2;
            for (int i3 = 0; i3 < length; i3++) {
                fArr2[i3] = fArr2[i3] * f3;
            }
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length * 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.asFloatBuffer().put(fArr2);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: readAudioData, reason: merged with bridge method [inline-methods] */
    public void lambda$startRecord$0(c cVar) {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        this.d = d.STATUS_START;
        while (this.d == d.STATUS_START) {
            try {
                if (-3 != this.c.read(bArr, 0, this.b) && cVar != null) {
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
        this.d = d.STATUS_NO_READY;
    }

    @nrf({"MissingPermission"})
    public void createAudio(int i2, int i3, int i4, int i5) {
        this.b = AudioRecord.getMinBufferSize(i3, i4, i4);
        this.c = new AudioRecord(i2, i3, i4, i5, this.b);
    }

    @nrf({"MissingPermission"})
    public void createDefaultAudio() {
        f.d("AudioRecorder", "bufferSizeInBytes = " + this.b);
        this.c = new AudioRecord(1, 44100, 16, 2, this.b);
        this.d = d.STATUS_READY;
    }

    public int getPcmFilesCount() {
        return this.e.size();
    }

    public d getStatus() {
        return this.d;
    }

    public void pauseRecord() {
        f.d("AudioRecorder", "===pauseRecord===");
        if (this.d != d.STATUS_START) {
            throw new IllegalStateException("没有在录音");
        }
        this.c.stop();
        this.d = d.STATUS_PAUSE;
    }

    public void release() {
        f.d("AudioRecorder", "===release===");
        AudioRecord audioRecord = this.c;
        if (audioRecord != null) {
            audioRecord.release();
            this.c = null;
        }
        this.d = d.STATUS_NO_READY;
    }

    public void startRecord(final c cVar) {
        try {
            AudioRecord audioRecord = this.c;
            if (audioRecord == null || audioRecord.getState() == 0) {
                f.e("AudioRecorder", "录音器未初始化");
                createDefaultAudio();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        d dVar = this.d;
        if (dVar == d.STATUS_NO_READY) {
            f.e("AudioRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
            return;
        }
        if (dVar == d.STATUS_START) {
            f.e("AudioRecorder", "正在录音");
            return;
        }
        f.d("AudioRecorder", "===startRecord===" + this.c.getState());
        try {
            this.c.startRecording();
            l9g.postOnBackgroundThread(new Runnable() { // from class: oe0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startRecord$0(cVar);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void stopRecord() {
        f.d("AudioRecorder", "===stopRecord===");
        d dVar = this.d;
        if (dVar == d.STATUS_NO_READY || dVar == d.STATUS_READY) {
            f.e("AudioRecorder", "录音尚未开始");
            return;
        }
        AudioRecord audioRecord = this.c;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.d = d.STATUS_STOP;
    }

    private se0() {
        this.a = "AudioRecorder";
        this.b = 1024;
        this.d = d.STATUS_NO_READY;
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
        this.d = d.STATUS_START;
        while (this.d == d.STATUS_START) {
            try {
                if (-3 != this.c.read(bArr, 0, this.b, 0)) {
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArr);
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
        d dVar = this.d;
        if (dVar == d.STATUS_NO_READY) {
            f.e("AudioRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
            return;
        }
        if (dVar == d.STATUS_START) {
            f.e("AudioRecorder", "正在录音");
            return;
        }
        f.d("AudioRecorder", "===startRecord===" + this.c.getState());
        try {
            this.c.startRecording();
            l9g.postOnBackgroundThread(new Runnable() { // from class: ke0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startRecord$1(str, cVar);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
