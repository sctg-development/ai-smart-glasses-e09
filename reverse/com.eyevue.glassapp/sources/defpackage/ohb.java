package defpackage;

import com.watchfun.transcommon.R;

/* JADX INFO: loaded from: classes6.dex */
public enum ohb {
    ZH("zh_name", R.string.ai_trans_zh, phb.CN),
    EN("en_name", R.string.ai_trans_en, phb.EN),
    JA("ja_name", R.string.ai_trans_ja, phb.JA),
    KO("ko_name", R.string.ai_trans_kr, phb.KO),
    ES("es_name", R.string.ai_trans_es, phb.ES),
    PT("pt_name", R.string.ai_trans_pt, phb.PT),
    FR("fr_name", R.string.ai_trans_fr, phb.FR),
    AR("ar_name", R.string.ai_trans_ar, phb.AR),
    DE("de_name", R.string.ai_trans_de, phb.DE),
    RU("ru_name", R.string.ai_trans_ru, phb.RU),
    TH("th_name", R.string.ai_trans_ti, phb.TH),
    VI("vi_name", R.string.ai_vi, phb.VI),
    HI("hi_name", R.string.ai_trans_hi, phb.HI);

    public String a;
    public int b;
    public phb c;

    ohb(String code, int languageId, phb offlineLanguageType) {
        this.a = code;
        this.b = languageId;
        this.c = offlineLanguageType;
    }

    public static ohb fromCode(String code) {
        for (ohb ohbVar : values()) {
            if (ohbVar.getCode().equals(code)) {
                return ohbVar;
            }
        }
        return null;
    }

    public String getCode() {
        return this.a;
    }

    public int getLanguageId() {
        return this.b;
    }

    public phb getOfflineLanguageType() {
        return this.c;
    }
}
