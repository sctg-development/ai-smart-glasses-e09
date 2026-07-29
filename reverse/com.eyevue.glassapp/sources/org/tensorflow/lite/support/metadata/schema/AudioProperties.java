package org.tensorflow.lite.support.metadata.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioProperties extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AudioProperties get(int i) {
            return get(new AudioProperties(), i);
        }

        public AudioProperties get(AudioProperties audioProperties, int i) {
            return audioProperties.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static void addChannels(vr5 vr5Var, long j) {
        vr5Var.addInt(1, (int) j, 0);
    }

    public static void addSampleRate(vr5 vr5Var, long j) {
        vr5Var.addInt(0, (int) j, 0);
    }

    public static int createAudioProperties(vr5 vr5Var, long j, long j2) {
        vr5Var.startTable(2);
        addChannels(vr5Var, j2);
        addSampleRate(vr5Var, j);
        return endAudioProperties(vr5Var);
    }

    public static int endAudioProperties(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AudioProperties getRootAsAudioProperties(ByteBuffer byteBuffer) {
        return getRootAsAudioProperties(byteBuffer, new AudioProperties());
    }

    public static int pack(vr5 vr5Var, AudioPropertiesT audioPropertiesT) {
        if (audioPropertiesT == null) {
            return 0;
        }
        return createAudioProperties(vr5Var, audioPropertiesT.getSampleRate(), audioPropertiesT.getChannels());
    }

    public static void startAudioProperties(vr5 vr5Var) {
        vr5Var.startTable(2);
    }

    public AudioProperties __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public long channels() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public long sampleRate() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public AudioPropertiesT unpack() {
        AudioPropertiesT audioPropertiesT = new AudioPropertiesT();
        unpackTo(audioPropertiesT);
        return audioPropertiesT;
    }

    public void unpackTo(AudioPropertiesT audioPropertiesT) {
        audioPropertiesT.setSampleRate(sampleRate());
        audioPropertiesT.setChannels(channels());
    }

    public static AudioProperties getRootAsAudioProperties(ByteBuffer byteBuffer, AudioProperties audioProperties) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return audioProperties.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
