package defpackage;

import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public enum zhb {
    BASE("base", R.string.res_name_base),
    CN("cn", R.string.res_name_cn),
    EN(dpg.c, R.string.res_name_en),
    JA(dpg.d, R.string.res_name_ja),
    KO(dpg.e, R.string.res_name_ko),
    ES(dpg.g, R.string.res_name_es),
    PT(dpg.l, R.string.res_name_pt),
    FR(dpg.f, R.string.res_name_fr),
    AR("ar", R.string.res_name_ar),
    DE(dpg.i, R.string.res_name_de),
    RU(dpg.h, R.string.res_name_ru),
    TH(dpg.k, R.string.res_name_th),
    VI(dpg.j, R.string.res_name_vi),
    HI(dpg.n, R.string.res_name_hi);

    public String a;
    public int b;

    zhb(String resourceCode, int resNameId) {
        this.a = resourceCode;
        this.b = resNameId;
    }

    public int getResNameId() {
        return this.b;
    }

    public String getResourceCode() {
        return this.a;
    }
}
