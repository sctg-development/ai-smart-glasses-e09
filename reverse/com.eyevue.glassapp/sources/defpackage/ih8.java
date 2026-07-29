package defpackage;

import android.content.Context;
import com.eyevue.common.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class ih8 {
    public static final ih8 C;
    public static final ih8 F;
    public static final ih8 H;
    public static final ih8 L;
    public static final ih8 M;
    public static final ih8 N;
    public static final ih8 Q;
    public static final ih8 X;
    public static final ih8 Y;
    public static final ih8 Z;
    public static final ih8 d;
    public static final ih8 e;
    public static final ih8 f;
    public static final ih8 g1;
    public static final ih8 h1;
    public static final ih8 i1;
    public static final ih8 j1;
    public static final ih8 k1;
    public static final ih8 l1;
    public static final ih8 m;
    public static final /* synthetic */ ih8[] m1;
    public final String a;
    public final int b;
    public final int c;

    private static /* synthetic */ ih8[] $values() {
        return new ih8[]{d, e, f, m, C, F, H, L, M, N, Q, X, Y, Z, g1, h1, i1, j1, k1, l1};
    }

    static {
        int i = R.string.is_follow_system;
        d = new ih8("DEFAULT", 0, "default", i, i);
        e = new ih8("EN", 1, dpg.c, R.string.eyevue_language_english, R.string.language_default_english);
        f = new ih8("ZH", 2, "zh", R.string.eyevue_language_chinese, R.string.language_default_chinese);
        m = new ih8("JA", 3, dpg.d, R.string.ai_trans_ja, R.string.ai_trans_default_ja);
        C = new ih8("KO", 4, dpg.e, R.string.ai_trans_kr, R.string.ai_trans_default_kr);
        F = new ih8("ES", 5, dpg.g, R.string.ai_trans_es, R.string.ai_trans_default_es);
        H = new ih8("PT", 6, dpg.l, R.string.ai_trans_pt, R.string.ai_trans_default_pt);
        L = new ih8("FR", 7, dpg.f, R.string.ai_trans_fr, R.string.ai_trans_default_fr);
        M = new ih8("ZH_TW", 8, "zh_TW", R.string.eyevue_language_traditional, R.string.language_default_traditional);
        N = new ih8("AR", 9, "ar", R.string.ai_trans_ar, R.string.ai_trans_default_ar);
        Q = new ih8("DE", 10, dpg.i, R.string.ai_trans_de, R.string.ai_trans_default_de);
        X = new ih8("IT", 11, "it", R.string.ai_trans_it, R.string.ai_trans_default_it);
        Y = new ih8("RU", 12, dpg.h, R.string.ai_trans_ru, R.string.ai_trans_default_ru);
        Z = new ih8("TH", 13, dpg.k, R.string.ai_trans_ti, R.string.ai_trans_default_ti);
        g1 = new ih8("VI", 14, dpg.j, R.string.ai_vi, R.string.ai_default_vi);
        h1 = new ih8("IN", 15, "in", R.string.ai_in, R.string.ai_default_in);
        i1 = new ih8("MN", 16, "mn", R.string.mn_name, R.string.ai_default_mn);
        j1 = new ih8("MS", 17, "ms_MY", R.string.ai_trans_ms, R.string.ai_default_ms);
        k1 = new ih8("FIL", 18, "fil", R.string.ai_trans_fil, R.string.ai_default_fil);
        l1 = new ih8("UR", 19, "ur", R.string.ai_trans_ur, R.string.ai_default_ur);
        m1 = $values();
    }

    private ih8(String $enum$name, int $enum$ordinal, String code, int stringResId, int stringDefaultResId) {
        super($enum$name, $enum$ordinal);
        this.a = code;
        this.b = stringResId;
        this.c = stringDefaultResId;
    }

    public static String getLanguageString(String langCode, Context context) {
        for (ih8 ih8Var : values()) {
            if (ih8Var.getCode().equals(langCode)) {
                return context.getString(ih8Var.getStringResId());
            }
        }
        return langCode;
    }

    public static ih8 valueOf(String name) {
        return (ih8) Enum.valueOf(ih8.class, name);
    }

    public static ih8[] values() {
        return (ih8[]) m1.clone();
    }

    public String getCode() {
        return this.a;
    }

    public int getStringDefaultResId() {
        return this.c;
    }

    public int getStringResId() {
        return this.b;
    }
}
