package defpackage;

import androidx.media3.common.a;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class qf0 extends uwf {
    public static final int e = 2;
    public static final int f = 7;
    public static final int g = 8;
    public static final int h = 10;
    public static final int i = 0;
    public static final int j = 1;
    public static final int[] k = {5512, 11025, 22050, 44100};
    public boolean b;
    public boolean c;
    public int d;

    public qf0(rgg rggVar) {
        super(rggVar);
    }

    @Override // defpackage.uwf
    public boolean a(o0c o0cVar) throws uwf.a {
        if (this.b) {
            o0cVar.skipBytes(1);
        } else {
            int unsignedByte = o0cVar.readUnsignedByte();
            int i2 = (unsignedByte >> 4) & 15;
            this.d = i2;
            if (i2 == 2) {
                this.a.format(new a.b().setContainerMimeType(hfa.w).setSampleMimeType(hfa.K).setChannelCount(1).setSampleRate(k[(unsignedByte >> 2) & 3]).build());
                this.c = true;
            } else if (i2 == 7 || i2 == 8) {
                this.a.format(new a.b().setContainerMimeType(hfa.w).setSampleMimeType(i2 == 7 ? hfa.Q : hfa.R).setChannelCount(1).setSampleRate(8000).build());
                this.c = true;
            } else if (i2 != 10) {
                throw new uwf.a("Audio format not supported: " + this.d);
            }
            this.b = true;
        }
        return true;
    }

    @Override // defpackage.uwf
    public boolean b(o0c o0cVar, long j2) throws b1c {
        if (this.d == 2) {
            int iBytesLeft = o0cVar.bytesLeft();
            this.a.sampleData(o0cVar, iBytesLeft);
            this.a.sampleMetadata(j2, 1, iBytesLeft, 0, null);
            return true;
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        if (unsignedByte != 0 || this.c) {
            if (this.d == 10 && unsignedByte != 1) {
                return false;
            }
            int iBytesLeft2 = o0cVar.bytesLeft();
            this.a.sampleData(o0cVar, iBytesLeft2);
            this.a.sampleMetadata(j2, 1, iBytesLeft2, 0, null);
            return true;
        }
        int iBytesLeft3 = o0cVar.bytesLeft();
        byte[] bArr = new byte[iBytesLeft3];
        o0cVar.readBytes(bArr, 0, iBytesLeft3);
        j.c audioSpecificConfig = j.parseAudioSpecificConfig(bArr);
        this.a.format(new a.b().setContainerMimeType(hfa.w).setSampleMimeType(hfa.H).setCodecs(audioSpecificConfig.c).setChannelCount(audioSpecificConfig.b).setSampleRate(audioSpecificConfig.a).setInitializationData(Collections.singletonList(bArr)).build());
        this.c = true;
        return false;
    }

    @Override // defpackage.uwf
    public void seek() {
    }
}
