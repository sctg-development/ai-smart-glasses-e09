package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class kxd {
    public static Context c;
    public final SharedPreferences a;
    public final SharedPreferences.Editor b;

    public static class b {
        public static final String A = "SP_PRODUCT_TIME";
        public static final String A0 = "SP_KEY_EQUALIZER_MODEL_NUM";
        public static final String B = "SP_SLEEP_REQUEST_INTERVAL";
        public static final String B0 = "SP_KEY_SHOW_CUSTOM_EQ";
        public static final String C = "SP_HOME_REQUEST_INTERVAL";
        public static final String C0 = "SP_KEY_EXCEPTION_CODE";
        public static final String D = "SP_TOOL_REQUEST_INTERVAL";
        public static final String D0 = "SP_KEY_EXCEPTION_MSG";
        public static final String E = "SP_PRODUCT_REQUEST_INTERVAL";
        public static final String E0 = "KEY_LOGIN_EMAIL";
        public static final String F = "SP_MINE_REQUEST_INTERVAL";
        public static final String F0 = "SP_KEY_REGISTER_EMAIL";
        public static final String G = "iat_vadbos_preference";
        public static final String G0 = "SP_KEY_LOGIN_SKIP";
        public static final String H = "iat_vadeos_preference";
        public static final String H0 = "SP_KEY_TRANS_LOGIN_SKIP";
        public static final String I = "iat_punc_preference";
        public static final String I0 = "SP_KEY_REFRESH_TOKEN";
        public static final String J = "iat_language_preference";
        public static final String J0 = "KEY_LOGIN_STATE";
        public static final String K = "speed_preference";
        public static final String K0 = "KEY_LOGIN_MOBILE";
        public static final String L = "pitch_preference";
        public static final String L0 = "SP_KEY_LEFT_ONE_FUNCTION";
        public static final String M = "volume_preference";
        public static final String M0 = "SP_KEY_RIGHT_ONE_FUNCTION";
        public static final String N = "stream_preference";
        public static final String N0 = "SP_KEY_LX_LEFT_ONE_FUNCTION";
        public static final String O = "woke_language_to_new";
        public static final String O0 = "SP_KEY_LX_RIGHT_ONE_FUNCTION";
        public static final String P = "woke_language_from_new";
        public static final String P0 = "SP_KEY_GET_LX_KEY_FIRST";
        public static final String Q = "woke_language_to_two_ear_news";
        public static final String Q0 = "SP_KEY_GET_LX_EQ_VALUE";
        public static final String R = "woke_language_from_two_ear_news";
        public static final String R0 = "SP_KEY_GET_BOX_DEFAULT_MAC";
        public static final String S = "woke_language_to_free_news";
        public static final String S0 = "SP_KEY_GET_BOX_DEFAULT_MAC_ADDRESS";
        public static final String T = "woke_language_from_free_news";
        public static final String T0 = "SP_KEY_SUPPORT_TRANS_STATUS";
        public static final String U = "language_to_mahine_new";
        public static final String U0 = "SP_KEY_LOCATION_LATITUDE";
        public static final String V = "language_from_mahine_new";
        public static final String V0 = "SP_KEY_LOCATION_LONGITUDE";
        public static final String W = "woke_language_to_freedom_talk_news";
        public static final String W0 = "language_voice_notes";
        public static final String X = "woke_language_from_freedom_talk_news";
        public static final String X0 = "SP_KEY_DEVICE_MANAGE_CLICK_DISCONNECT";
        public static final String Y = "woke_language_to_face_to_face_talk_news";
        public static final String Y0 = "SP_KEY_CLASSIC_ADDRESS";
        public static final String Z = "language_from_face_to_face_talk_news";
        public static final String Z0 = "SP_KEY_CLASSIC_NAME";
        public static final String a = "api_host";
        public static final String a0 = "woke_language_from_chatgptnew";
        public static final String a1 = "SP_KEY_SPP_SCAN_TIME";
        public static final String b = "KEY_POP_SWITCH";
        public static final String b0 = "SP_UPDATE_TIME";
        public static final String b1 = "SP_KEY_SLEEP_TIME_CHECK";
        public static final String c = "KEY_POP_SWITCH_TIME";
        public static final String c0 = "SP_UPDATE_DATA";
        public static final String c1 = "SP_KEY_QR_CODE";
        public static final String d = "KEY_DEVICE_LOCATION";
        public static final String d0 = "SP_KEY_REGISTER_TOURIST";
        public static final String d1 = "SP_KEY_SHOW_GUIDE_FIRST";
        public static final String e = "KEY_DEVICE_PRIVACY_POLICY";
        public static final String e0 = "SP_UPDATE_GET";
        public static final String e1 = "SP_KEY_SHOW_GUIDE_DIALOG";
        public static final String f = "KEY_RETRY_CONNECT_FIRST";
        public static final String f0 = "SP_KEY_IS_FIRST";
        public static final String f1 = "language_photo_from";
        public static final String g = "CURRENT_LANGUAGE";
        public static final String g0 = "KEY_TOKEN";
        public static final String g1 = "language_photo";
        public static final String h = "CURRENT_COUNTRY";
        public static final String h0 = "SP_KEY_SUPPORT_DOUBLE_HEADSET";
        public static final String h1 = "SP_KEY_AI_CHAT_ONLINE_SEARCH";
        public static final String i = "IS_FOLLOW_SYSTEM";
        public static final String i0 = "SP_KEY_SUPPORT_TRANSLATION";
        public static final String i1 = "SP_KEY_AI_CHAT_AI_MODEL";
        public static final String j = "THEMES";
        public static final String j0 = "SP_KEY_SUPPORT_FREEDOM_TALK";
        public static final String j1 = "SP_KEY_AI_CHAT_AI_MODEL_NAME";
        public static final String k = "THEME_DARK";
        public static final String k0 = "SP_KEY_SUPPORT_VOICE_NOTES";
        public static final String k1 = "language_from_video_audio";
        public static final String l = "KEY_DEVICE_PROJECT";
        public static final String l0 = "SP_KEY_SUPPORT_AI";
        public static final String l1 = "language_to_video_audio";
        public static final String m = "KEY_UID";
        public static final String m0 = "SP_KEY_SUPPORT_HEADSET_MOBILE";
        public static final String m1 = "language_from_offline";
        public static final String n = "KEY_MAC_ADDRESS";
        public static final String n0 = "SP_KEY_IS_SHOW_AI_FIRST";
        public static final String n1 = "language_to_offline";
        public static final String o = "SP_USER_ID";
        public static final String o0 = "SP_KEY_SUPPORT_SIMULTANEOUS_INTERPRETATION";
        public static final String o1 = "current_theme";
        public static final String p = "SP_LANGUAGE";
        public static final String p0 = "SP_KEY_PHONE_MODEL_TIP";
        public static final String p1 = "SP_KEY_AI_CHAT_SAVE_DATA";
        public static final String q = "SP_KEY_INTERSTITIAL_CONFIG";
        public static final String q0 = "SP_KEY_TWO_EAR_TIP";
        public static final String q1 = "sp_key_offline_switch";
        public static final String r = "SP_SLEEP_CLICK_COUNT";
        public static final String r0 = "SP_KEY_FREEDOM_TALK_TIP";
        public static final String r1 = "language_voice_note_is_default";
        public static final String s = "SP_HOME_CLICK_COUNT";
        public static final String s0 = "SP_KEY_FACE_TO_FACE_TALK_TIP";
        public static final String t = "SP_TOOL_CLICK_COUNT";
        public static final String t0 = "SP_KEY_PHONE_EAR_MODEL_TIP";
        public static final String u = "SP_PRODUCT_CLICK_COUNT";
        public static final String u0 = "SP_KEY_PHONE_EAR_FACE_TO_FACE_MODEL_TIP";
        public static final String v = "SP_MINE_CLICK_COUNT";
        public static final String v0 = "SP_KEY_PHONE_GLASSES_MODEL_TIP";
        public static final String w = "SP_SLEEP_TIME";
        public static final String w0 = "SP_KEY_PHONE_GLASSES_FACE_TO_FACE_MODEL_TIP";
        public static final String x = "SP_HOME_TIME";
        public static final String x0 = "SP_KEY_PROJECT_TYPE";
        public static final String y = "SP_TOOL_TIME";
        public static final String y0 = "SP_KEY_PERMISSIONSGRANTED";
        public static final String z = "SP_PRODUCT_TIME";
        public static final String z0 = "SP_KEY_USE_DEVICE_EQ";
    }

    public static class c {
        public static final kxd a = new kxd();

        private c() {
        }
    }

    public static kxd getInstance() {
        return c.a;
    }

    public void clear() {
        this.b.clear();
        this.b.commit();
    }

    public boolean contains(String str) {
        return this.a.contains(str);
    }

    public boolean getBoolean(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }

    public float getFloat(String str, long j) {
        return this.a.getFloat(str, j);
    }

    public int getInt(String str, int i) {
        return this.a.getInt(str, i);
    }

    public long getLong(String str, long j) {
        return this.a.getLong(str, j);
    }

    public String getString(String str, String str2) {
        return this.a.getString(str, str2);
    }

    public void putBoolean(String str, boolean z) {
        this.b.putBoolean(str, z);
        this.b.commit();
    }

    public void putFloat(String str, float f) {
        this.b.putFloat(str, f);
        this.b.commit();
    }

    public void putInt(String str, int i) {
        this.b.putInt(str, i);
        this.b.commit();
    }

    public void putLong(String str, long j) {
        this.b.putLong(str, j);
        this.b.commit();
    }

    public void putString(String str, String str2) {
        this.b.putString(str, str2);
        this.b.commit();
    }

    public void remove(String str) {
        this.b.remove(str);
        this.b.commit();
    }

    private kxd() {
        SharedPreferences sharedPreferences = dy2.getAppContext().getSharedPreferences("sp_wq", 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public String getString(String str) {
        return this.a.getString(str, "");
    }
}
