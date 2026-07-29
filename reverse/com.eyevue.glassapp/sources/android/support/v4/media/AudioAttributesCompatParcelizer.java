package android.support.v4.media;

import androidx.media.AudioAttributesCompat;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(bdh bdhVar) {
        return androidx.media.AudioAttributesCompatParcelizer.read(bdhVar);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, bdh bdhVar) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, bdhVar);
    }
}
