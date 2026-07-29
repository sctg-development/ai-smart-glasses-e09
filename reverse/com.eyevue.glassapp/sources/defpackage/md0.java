package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class md0 {
    public static final float a = -1.0f;
    public static final float b = 1.0f;

    private md0() {
    }

    public static boolean canMix(ie0.a aVar) {
        if (aVar.a == -1 || aVar.b == -1) {
            return false;
        }
        int i = aVar.c;
        return i == 2 || i == 4;
    }

    private static float floatSampleToInt16Pcm(float f) {
        return x8h.constrainValue(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
    }

    private static float getPcmSample(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            return z ? byteBuffer.getShort() : floatSampleToInt16Pcm(byteBuffer.getFloat());
        }
        return z ? int16SampleToFloatPcm(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    private static float int16SampleToFloatPcm(short s) {
        return s / (s < 0 ? 32768 : 32767);
    }

    public static ByteBuffer mix(ByteBuffer byteBuffer, ie0.a aVar, ByteBuffer byteBuffer2, ie0.a aVar2, ss1 ss1Var, int i, boolean z, boolean z2) {
        boolean z3 = aVar.c == 2;
        boolean z4 = aVar2.c == 2;
        int inputChannelCount = ss1Var.getInputChannelCount();
        int outputChannelCount = ss1Var.getOutputChannelCount();
        float[] fArr = new float[inputChannelCount];
        float[] fArr2 = new float[outputChannelCount];
        for (int i2 = 0; i2 < i; i2++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i3 = 0; i3 < outputChannelCount; i3++) {
                    fArr2[i3] = getPcmSample(byteBuffer2, z4, z4);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i4 = 0; i4 < inputChannelCount; i4++) {
                fArr[i4] = getPcmSample(byteBuffer, z3, z4);
            }
            for (int i5 = 0; i5 < outputChannelCount; i5++) {
                for (int i6 = 0; i6 < inputChannelCount; i6++) {
                    fArr2[i5] = fArr2[i5] + (fArr[i6] * ss1Var.getMixingCoefficient(i6, i5));
                }
                if (z4) {
                    byteBuffer2.putShort((short) x8h.constrainValue(fArr2[i5], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z2 ? x8h.constrainValue(fArr2[i5], -1.0f, 1.0f) : fArr2[i5]);
                }
                fArr2[i5] = 0.0f;
            }
        }
        return byteBuffer2;
    }

    public static boolean canMix(ie0.a aVar, ie0.a aVar2) {
        return aVar.a == aVar2.a && canMix(aVar) && canMix(aVar2);
    }
}
