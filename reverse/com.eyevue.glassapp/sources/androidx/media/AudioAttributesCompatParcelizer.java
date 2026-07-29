package androidx.media;

import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(bdh bdhVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.a = (AudioAttributesImpl) bdhVar.readVersionedParcelable(audioAttributesCompat.a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, bdh bdhVar) {
        bdhVar.setSerializationFlags(false, false);
        bdhVar.writeVersionedParcelable(audioAttributesCompat.a, 1);
    }
}
