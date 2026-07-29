package org.tensorflow.lite.support.audio;

import android.media.AudioFormat;
import android.media.AudioRecord;
import com.google.auto.value.AutoValue;
import defpackage.smd;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class TensorAudio {
    private static final String TAG = "TensorAudio";
    private final FloatRingBuffer buffer;
    private final TensorAudioFormat format;

    public static class FloatRingBuffer {
        private final float[] buffer;
        private int nextIndex = 0;

        public FloatRingBuffer(int flatSize) {
            this.buffer = new float[flatSize];
        }

        public ByteBuffer getBuffer() {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(DataType.FLOAT32.byteSize() * this.buffer.length);
            byteBufferAllocate.order(ByteOrder.nativeOrder());
            FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocate.asFloatBuffer();
            float[] fArr = this.buffer;
            int i = this.nextIndex;
            floatBufferAsFloatBuffer.put(fArr, i, fArr.length - i);
            floatBufferAsFloatBuffer.put(this.buffer, 0, this.nextIndex);
            byteBufferAllocate.rewind();
            return byteBufferAllocate;
        }

        public int getCapacity() {
            return this.buffer.length;
        }

        public void load(float[] newData) {
            load(newData, 0, newData.length);
        }

        public void load(float[] newData, int offset, int size) {
            SupportPreconditions.checkArgument(offset + size <= newData.length, String.format("Index out of range. offset (%d) + size (%d) should <= newData.length (%d)", Integer.valueOf(offset), Integer.valueOf(size), Integer.valueOf(newData.length)));
            float[] fArr = this.buffer;
            if (size > fArr.length) {
                offset += size - fArr.length;
                size = fArr.length;
            }
            int i = this.nextIndex;
            if (i + size < fArr.length) {
                System.arraycopy(newData, offset, fArr, i, size);
            } else {
                int length = fArr.length - i;
                System.arraycopy(newData, offset, fArr, i, length);
                System.arraycopy(newData, offset + length, this.buffer, 0, size - length);
            }
            this.nextIndex = (this.nextIndex + size) % this.buffer.length;
        }
    }

    @AutoValue
    public static abstract class TensorAudioFormat {
        private static final int DEFAULT_CHANNELS = 1;

        @AutoValue.Builder
        public static abstract class Builder {
            public abstract TensorAudioFormat autoBuild();

            public TensorAudioFormat build() {
                TensorAudioFormat tensorAudioFormatAutoBuild = autoBuild();
                SupportPreconditions.checkArgument(tensorAudioFormatAutoBuild.getChannels() > 0, "Number of channels should be greater than 0");
                SupportPreconditions.checkArgument(tensorAudioFormatAutoBuild.getSampleRate() > 0, "Sample rate should be greater than 0");
                return tensorAudioFormatAutoBuild;
            }

            public abstract Builder setChannels(int value);

            public abstract Builder setSampleRate(int value);
        }

        public static Builder builder() {
            return new AutoValue_TensorAudio_TensorAudioFormat.Builder().setChannels(1);
        }

        @smd(23)
        public static TensorAudioFormat create(AudioFormat format) {
            return builder().setChannels(format.getChannelCount()).setSampleRate(format.getSampleRate()).build();
        }

        public abstract int getChannels();

        public abstract int getSampleRate();
    }

    private TensorAudio(TensorAudioFormat format, int sampleCounts) {
        this.format = format;
        this.buffer = new FloatRingBuffer(sampleCounts * format.getChannels());
    }

    public static TensorAudio create(TensorAudioFormat format, int sampleCounts) {
        return new TensorAudio(format, sampleCounts);
    }

    public TensorAudioFormat getFormat() {
        return this.format;
    }

    public TensorBuffer getTensorBuffer() {
        ByteBuffer buffer = this.buffer.getBuffer();
        TensorBuffer tensorBufferCreateFixedSize = TensorBuffer.createFixedSize(new int[]{1, buffer.asFloatBuffer().limit()}, DataType.FLOAT32);
        tensorBufferCreateFixedSize.loadBuffer(buffer);
        return tensorBufferCreateFixedSize;
    }

    public void load(float[] src) {
        load(src, 0, src.length);
    }

    public static TensorAudio create(AudioFormat format, int sampleCounts) {
        return new TensorAudio(TensorAudioFormat.create(format), sampleCounts);
    }

    public void load(float[] src, int offsetInFloat, int sizeInFloat) {
        SupportPreconditions.checkArgument(sizeInFloat % this.format.getChannels() == 0, String.format("Size (%d) needs to be a multiplier of the number of channels (%d)", Integer.valueOf(sizeInFloat), Integer.valueOf(this.format.getChannels())));
        this.buffer.load(src, offsetInFloat, sizeInFloat);
    }

    public void load(short[] src) {
        load(src, 0, src.length);
    }

    public void load(short[] src, int offsetInShort, int sizeInShort) {
        SupportPreconditions.checkArgument(offsetInShort + sizeInShort <= src.length, String.format("Index out of range. offset (%d) + size (%d) should <= newData.length (%d)", Integer.valueOf(offsetInShort), Integer.valueOf(sizeInShort), Integer.valueOf(src.length)));
        float[] fArr = new float[sizeInShort];
        for (int i = 0; i < sizeInShort; i++) {
            fArr[i] = (src[i + offsetInShort] * 1.0f) / 32767.0f;
        }
        load(fArr);
    }

    @smd(23)
    public int load(AudioRecord record) {
        int i;
        SupportPreconditions.checkArgument(this.format.equals(TensorAudioFormat.create(record.getFormat())), "Incompatible audio format.");
        if (record.getAudioFormat() == 4) {
            int channelCount = record.getChannelCount() * record.getBufferSizeInFrames();
            float[] fArr = new float[channelCount];
            i = record.read(fArr, 0, channelCount, 1);
            if (i > 0) {
                load(fArr, 0, i);
                return i;
            }
        } else if (record.getAudioFormat() == 2) {
            int channelCount2 = record.getChannelCount() * record.getBufferSizeInFrames();
            short[] sArr = new short[channelCount2];
            i = record.read(sArr, 0, channelCount2, 1);
            if (i > 0) {
                load(sArr, 0, i);
                return i;
            }
        } else {
            throw new IllegalArgumentException("Unsupported encoding. Requires ENCODING_PCM_16BIT or ENCODING_PCM_FLOAT.");
        }
        if (i == -6) {
            throw new IllegalStateException("AudioRecord.ERROR_DEAD_OBJECT");
        }
        if (i == -3) {
            throw new IllegalStateException("AudioRecord.ERROR_INVALID_OPERATION");
        }
        if (i == -2) {
            throw new IllegalStateException("AudioRecord.ERROR_BAD_VALUE");
        }
        if (i != -1) {
            return 0;
        }
        throw new IllegalStateException("AudioRecord.ERROR");
    }
}
