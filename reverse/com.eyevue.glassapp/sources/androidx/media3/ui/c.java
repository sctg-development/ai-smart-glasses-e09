package androidx.media3.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import defpackage.f4h;
import defpackage.hfa;
import defpackage.ij1;
import defpackage.qgg;
import defpackage.r80;
import defpackage.x8h;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class c implements qgg {
    public final Resources a;

    public c(Resources resources) {
        this.a = (Resources) r80.checkNotNull(resources);
    }

    private String buildAudioChannelString(androidx.media3.common.a aVar) {
        int i = aVar.G;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.a.getString(R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.a.getString(R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.a.getString(R.string.exo_track_surround_5_point_1);
        }
        return i != 8 ? this.a.getString(R.string.exo_track_surround) : this.a.getString(R.string.exo_track_surround_7_point_1);
    }

    private String buildBitrateString(androidx.media3.common.a aVar) {
        int i = aVar.j;
        return i == -1 ? "" : this.a.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    private String buildLabelString(androidx.media3.common.a aVar) {
        return TextUtils.isEmpty(aVar.b) ? "" : aVar.b;
    }

    private String buildLanguageOrLabelString(androidx.media3.common.a aVar) {
        String strJoinWithSeparator = joinWithSeparator(buildLanguageString(aVar), buildRoleString(aVar));
        return TextUtils.isEmpty(strJoinWithSeparator) ? buildLabelString(aVar) : strJoinWithSeparator;
    }

    private String buildLanguageString(androidx.media3.common.a aVar) {
        String str = aVar.d;
        if (TextUtils.isEmpty(str) || ij1.n1.equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale defaultDisplayLocale = x8h.getDefaultDisplayLocale();
        String displayName = localeForLanguageTag.getDisplayName(defaultDisplayLocale);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(defaultDisplayLocale) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String buildResolutionString(androidx.media3.common.a aVar) {
        int i = aVar.v;
        int i2 = aVar.w;
        return (i == -1 || i2 == -1) ? "" : this.a.getString(R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    private String buildRoleString(androidx.media3.common.a aVar) {
        String string = (aVar.f & 2) != 0 ? this.a.getString(R.string.exo_track_role_alternate) : "";
        if ((aVar.f & 4) != 0) {
            string = joinWithSeparator(string, this.a.getString(R.string.exo_track_role_supplementary));
        }
        if ((aVar.f & 8) != 0) {
            string = joinWithSeparator(string, this.a.getString(R.string.exo_track_role_commentary));
        }
        return (aVar.f & 1088) != 0 ? joinWithSeparator(string, this.a.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    private static int inferPrimaryTrackType(androidx.media3.common.a aVar) {
        int trackType = hfa.getTrackType(aVar.o);
        if (trackType != -1) {
            return trackType;
        }
        if (hfa.getVideoMediaMimeType(aVar.k) != null) {
            return 2;
        }
        if (hfa.getAudioMediaMimeType(aVar.k) != null) {
            return 1;
        }
        if (aVar.v == -1 && aVar.w == -1) {
            return (aVar.G == -1 && aVar.H == -1) ? -1 : 1;
        }
        return 2;
    }

    private String joinWithSeparator(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.a.getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // defpackage.qgg
    public String getTrackName(androidx.media3.common.a aVar) {
        String strJoinWithSeparator;
        int iInferPrimaryTrackType = inferPrimaryTrackType(aVar);
        if (iInferPrimaryTrackType == 2) {
            strJoinWithSeparator = joinWithSeparator(buildRoleString(aVar), buildResolutionString(aVar), buildBitrateString(aVar));
        } else {
            strJoinWithSeparator = iInferPrimaryTrackType == 1 ? joinWithSeparator(buildLanguageOrLabelString(aVar), buildAudioChannelString(aVar), buildBitrateString(aVar)) : buildLanguageOrLabelString(aVar);
        }
        if (!strJoinWithSeparator.isEmpty()) {
            return strJoinWithSeparator;
        }
        String str = aVar.d;
        return (str == null || str.trim().isEmpty()) ? this.a.getString(R.string.exo_track_unknown) : this.a.getString(R.string.exo_track_unknown_name, str);
    }
}
