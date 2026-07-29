package androidx.media;

import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(bdh bdhVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = bdhVar.readInt(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = bdhVar.readInt(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = bdhVar.readInt(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = bdhVar.readInt(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, bdh bdhVar) {
        bdhVar.setSerializationFlags(false, false);
        bdhVar.writeInt(audioAttributesImplBase.a, 1);
        bdhVar.writeInt(audioAttributesImplBase.b, 2);
        bdhVar.writeInt(audioAttributesImplBase.c, 3);
        bdhVar.writeInt(audioAttributesImplBase.d, 4);
    }
}
