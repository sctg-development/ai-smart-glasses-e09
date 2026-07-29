package com.iflytek.aikit.core;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.blankj.utilcode.util.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import dalvik.system.PathClassLoader;
import defpackage.dr1;
import defpackage.i8d;
import defpackage.jo7;
import defpackage.lv1;
import defpackage.m14;
import defpackage.q1i;
import defpackage.tqh;
import defpackage.u33;
import defpackage.wi1;
import defpackage.yk;
import defpackage.zk;
import java.io.File;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class JniCallback extends m14 {
    public static final String a = "dir_empty";
    public static final String b = "d";
    public static final String c = "protocol_sp";
    public static final String d = "extension";

    public class JniAuthTimer {
        public int a;
        public long b;
        public long c;

        public JniAuthTimer() {
        }
    }

    public class JniOutput {
        public byte[] a;
        public int b;

        public JniOutput() {
        }

        public List<yk> formatData() {
            return JniCallback.collectData(this.a, false);
        }
    }

    public static void authFormatFilt(String str) {
        String string;
        String string2;
        if (m14.a() == null) {
            return;
        }
        SharedPreferences sharedPreferences = m14.a().getSharedPreferences(str, 0);
        String strEncodeAuthInfo = "";
        if (sharedPreferences.getString(d, "").isEmpty()) {
            if (!sharedPreferences.getString(FirebaseAnalytics.d.t, "").isEmpty()) {
                String string3 = sharedPreferences.getString(FirebaseAnalytics.d.t, "");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(FirebaseAnalytics.d.t, string3);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                String strEncodeAuthInfo2 = encodeAuthInfo(jSONObject.toString());
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(d, strEncodeAuthInfo2);
                editorEdit.remove(FirebaseAnalytics.d.t);
                editorEdit.apply();
            }
            if (sharedPreferences.getString(c, "").isEmpty()) {
                return;
            }
            String strDecodeAuthInfoMd5 = decodeAuthInfoMd5(sharedPreferences.getString(c, ""));
            if (strDecodeAuthInfoMd5.isEmpty()) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strDecodeAuthInfoMd5);
                string = jSONObject2.getString("license");
                try {
                    string2 = jSONObject2.getString(dr1.w);
                    try {
                        String string4 = jSONObject2.getString(FirebaseAnalytics.d.t);
                        if (!string4.isEmpty()) {
                            try {
                                new JSONObject().put(FirebaseAnalytics.d.t, string4);
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                            strEncodeAuthInfo = encodeAuthInfo(jSONObject2.toString());
                        }
                    } catch (JSONException unused) {
                        q1i.e("Auth", "authFormatFilt rawStr imperfect");
                    }
                } catch (JSONException unused2) {
                    string2 = "";
                }
            } catch (JSONException unused3) {
                string = "";
                string2 = string;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            if (!string.isEmpty()) {
                editorEdit2.putString("license", string);
            }
            if (!string2.isEmpty()) {
                editorEdit2.putString(dr1.w, string2);
            }
            if (!strEncodeAuthInfo.isEmpty()) {
                editorEdit2.putString(d, strEncodeAuthInfo);
            }
            editorEdit2.remove(c);
            editorEdit2.apply();
        }
    }

    private static byte charToByte(char c2) {
        return (byte) "0123456789ABCDEF".indexOf(c2);
    }

    public static boolean chatOnError(int i, String str, int i2, int i3, String str2) {
        lv1 chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        chatListener.onChatError(new defpackage.b(AiHelper.getInst().g(i), str, i2), i3, str2);
        return true;
    }

    public static boolean chatOnOutput(int i, String str, int i2, String str2, String str3, int i3) {
        lv1 chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        chatListener.onChatOutput(new defpackage.b(AiHelper.getInst().g(i), str, i2), str2, str3, i3);
        return true;
    }

    public static boolean chatTokenCount(int i, String str, int i2, int i3, int i4, int i5) {
        lv1 chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        chatListener.onChatToken(new defpackage.b(AiHelper.getInst().g(i), str, i2), i3, i4, i5);
        return true;
    }

    public static void clearKey(String str, String str2) {
        if (!str2.equals(a)) {
            doReflex(str2);
        }
        String strReplace = str.replace(tqh.j, jo7.c);
        Context contextA = m14.a();
        if (contextA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = contextA.getSharedPreferences(strReplace, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0049 A[EDGE_INSN: B:32:0x0049->B:25:0x0049 BREAK  A[LOOP:0: B:3:0x0008->B:27:0x0058], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0049 A[EDGE_INSN: B:33:0x0049->B:25:0x0049 BREAK  A[LOOP:0: B:3:0x0008->B:27:0x0058], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0058 A[SYNTHETIC] */
    private static List<yk> collectData(byte[] bArr, List<byte[]> list) {
        int iByteArrayToInt;
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            yk ykVar = new yk();
            int i3 = i + 4;
            if (i3 <= length) {
                ykVar.setType(wi1.byteArrayToInt(bArr, i));
                int i4 = i + 8;
                if (i4 <= length) {
                    ykVar.setStatus(wi1.byteArrayToInt(bArr, i3));
                    int i5 = i + 12;
                    if (i5 > length) {
                        break;
                    }
                    int iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i4);
                    if (iByteArrayToInt2 > 0) {
                        i4 = i5 + iByteArrayToInt2;
                        if (i4 <= length) {
                            ykVar.setKey(bArr, i5, iByteArrayToInt2);
                            i = i4 + 4;
                            if (i <= length) {
                                break;
                                break;
                            }
                            iByteArrayToInt = wi1.byteArrayToInt(bArr, i4);
                            if (iByteArrayToInt <= 0) {
                                if (i2 >= list.size()) {
                                    break;
                                    break;
                                }
                                ykVar.setValue(list.get(i2));
                                ykVar.setLen(iByteArrayToInt);
                                i2++;
                            }
                            arrayList.add(ykVar);
                        } else {
                            break;
                        }
                    } else {
                        i = i4 + 4;
                        if (i <= length) {
                            break;
                        }
                        iByteArrayToInt = wi1.byteArrayToInt(bArr, i4);
                        if (iByteArrayToInt <= 0) {
                            if (i2 >= list.size()) {
                                break;
                            }
                            ykVar.setValue(list.get(i2));
                            ykVar.setLen(iByteArrayToInt);
                            i2++;
                        }
                        arrayList.add(ykVar);
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x003a A[EDGE_INSN: B:28:0x003a->B:22:0x003a BREAK  A[LOOP:0: B:3:0x0007->B:24:0x0042], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x003a A[EDGE_INSN: B:29:0x003a->B:22:0x003a BREAK  A[LOOP:0: B:3:0x0007->B:24:0x0042], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0042 A[SYNTHETIC] */
    private static List<yk> collectDataEvent(byte[] bArr) {
        int iByteArrayToInt;
        int i;
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i2 = 0;
        while (true) {
            yk ykVar = new yk();
            int i3 = i2 + 4;
            if (i3 <= length) {
                ykVar.setType(wi1.byteArrayToInt(bArr, i2));
                int i4 = i2 + 8;
                if (i4 > length) {
                    break;
                }
                int iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i3);
                if (iByteArrayToInt2 > 0) {
                    i3 = i4 + iByteArrayToInt2;
                    if (i3 <= length) {
                        ykVar.setKey(bArr, i4, iByteArrayToInt2);
                        i2 = i3 + 4;
                        if (i2 <= length) {
                            break;
                            break;
                        }
                        iByteArrayToInt = wi1.byteArrayToInt(bArr, i3);
                        if (iByteArrayToInt <= 0) {
                            i = i2 + iByteArrayToInt;
                            if (i > length) {
                                break;
                                break;
                            }
                            ykVar.setValue(bArr, i2, iByteArrayToInt);
                            ykVar.setLen(iByteArrayToInt);
                            i2 = i;
                        }
                        arrayList.add(ykVar);
                    } else {
                        break;
                    }
                } else {
                    i2 = i3 + 4;
                    if (i2 <= length) {
                        break;
                    }
                    iByteArrayToInt = wi1.byteArrayToInt(bArr, i3);
                    if (iByteArrayToInt <= 0) {
                        i = i2 + iByteArrayToInt;
                        if (i > length) {
                            break;
                        }
                        ykVar.setValue(bArr, i2, iByteArrayToInt);
                        ykVar.setLen(iByteArrayToInt);
                        i2 = i;
                    }
                    arrayList.add(ykVar);
                }
            } else {
                break;
            }
        }
        return arrayList;
    }

    public static String decodeAuthInfo(String str) {
        if (str.isEmpty()) {
            return "";
        }
        String strHexStringToString = hexStringToString(str);
        return (strHexStringToString.isEmpty() || !strHexStringToString.substring(0, 1).equals("d")) ? "" : strHexStringToString.substring(1);
    }

    public static String decodeAuthInfoMd5(String str) {
        if (str.isEmpty()) {
            return "";
        }
        String strHexStringToString = hexStringToString(str);
        return (strHexStringToString.substring(0, 1).equals("d") && getEnMD5String(strHexStringToString.substring(33)).equals(strHexStringToString.substring(1, 33))) ? strHexStringToString.substring(33) : "";
    }

    private static String delExtValueFromStr(String str, String str2) {
        JSONObject jSONObject;
        if (str.isEmpty()) {
            return "";
        }
        String strDecodeAuthInfo = decodeAuthInfo(str);
        if (strDecodeAuthInfo.isEmpty()) {
            return "";
        }
        try {
            jSONObject = new JSONObject(strDecodeAuthInfo);
            try {
                jSONObject.remove(str2);
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject = null;
        }
        return jSONObject == null ? "" : encodeAuthInfo(jSONObject.toString());
    }

    public static void delKey(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit;
        if (!str2.equals(a)) {
            doReflex(str2);
        }
        String strReplace = str.replace(tqh.j, jo7.c);
        Context contextA = m14.a();
        if (contextA == null) {
            return;
        }
        SharedPreferences sharedPreferences = contextA.getSharedPreferences(strReplace, 0);
        if (isExtensionKey(str3)) {
            String strDelExtValueFromStr = delExtValueFromStr(sharedPreferences.getString(d, ""), str3);
            if (strDelExtValueFromStr.isEmpty()) {
                return;
            }
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(d, strDelExtValueFromStr);
        } else {
            editorEdit = sharedPreferences.edit();
            editorEdit.remove(str3);
        }
        editorEdit.apply();
    }

    private static void doReflex(String str) {
        try {
            Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
            declaredField.setAccessible(true);
            Context contextA = m14.a();
            if (contextA == null) {
                return;
            }
            Object obj = declaredField.get(contextA.getApplicationContext());
            Field declaredField2 = obj.getClass().getDeclaredField("mPreferencesDir");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, new File(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String encodeAuthInfo(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("d");
        stringBuffer.append(str);
        return stringToHexString(stringBuffer.toString());
    }

    public static String encodeAuthInfoMd5(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("d");
        stringBuffer.append(getEnMD5String(str));
        stringBuffer.append(str);
        return stringToHexString(stringBuffer.toString());
    }

    private static String findNativeLibraryPath(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return ((PathClassLoader) context.getClassLoader()).findLibrary(str);
    }

    public static String getEnMD5String(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.reset();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    hexString = u33.l + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String getExtValueFromStr(String str, String str2) {
        String strDecodeAuthInfo = decodeAuthInfo(str);
        if (strDecodeAuthInfo.isEmpty()) {
            return "";
        }
        try {
            return new JSONObject(strDecodeAuthInfo).getString(str2);
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String getKey(String str, String str2, String str3) {
        if (!str2.equals(a)) {
            doReflex(str2);
        }
        if (m14.a() == null) {
            return "";
        }
        String strReplace = str.replace(tqh.j, jo7.c);
        authFormatFilt(strReplace);
        SharedPreferences sharedPreferences = m14.a().getSharedPreferences(strReplace, 0);
        return isExtensionKey(str3) ? getExtValueFromStr(sharedPreferences.getString(d, ""), str3) : sharedPreferences.getString(str3, "");
    }

    public static String gp(String str) {
        if (str.startsWith(i8d.g)) {
            str = str.substring(3);
        }
        if (str.endsWith(".so")) {
            str = str.substring(0, str.length() - 3);
        }
        Context contextA = m14.a();
        return contextA == null ? "" : findNativeLibraryPath(contextA.getApplicationContext(), str);
    }

    private static byte[] hexStrToBytes(String str) {
        if (TextUtils.isEmpty(str) || str.length() == 0) {
            return null;
        }
        if (str.length() % 2 == 1) {
            str = u33.l + str;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toCharArray();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            bArr[i] = (byte) ((charToByte(charArray[i]) << 4) | charToByte(charArray[i2]));
            i = i2;
        }
        return bArr;
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public static String hexStringToString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String strReplace = str.replace(f.z, "");
        int length = strReplace.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) (Integer.parseInt(strReplace.substring(i2, i2 + 2), 16) & 255);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            return new String(bArr, "gbk");
        } catch (Exception e2) {
            e2.printStackTrace();
            return strReplace;
        }
    }

    public static boolean isExtensionKey(String str) {
        return (str.isEmpty() || str.equals(dr1.w) || str.equals("license")) ? false : true;
    }

    public static void onError(String str, int i, int i2, int i3, String str2) {
        zk listener = AiHelper.getInst().getListener();
        if (listener != null) {
            listener.onError(str, i, i3, str2, AiHelper.getInst().g(i2));
        }
    }

    public static boolean onEvent(String str, int i, int i2, int i3, byte[] bArr) {
        zk listener = AiHelper.getInst().getListener();
        if (listener == null) {
            return false;
        }
        listener.onEvent(str, i, i3, collectData(bArr, true), AiHelper.getInst().g(i2));
        return true;
    }

    public static boolean onResult(String str, int i, int i2, byte[] bArr, List<byte[]> list) {
        zk listener = AiHelper.getInst().getListener();
        if (listener == null) {
            q1i.e("JniCallback", "onResult：listener == null");
            return false;
        }
        List<yk> listCollectData = collectData(bArr, list);
        if (listCollectData.isEmpty()) {
            q1i.b("JniCallback", "outputs null in jni!");
            return true;
        }
        listener.onResult(str, i, listCollectData, AiHelper.getInst().g(i2));
        return true;
    }

    public static void sdkStateChange(int i, int i2) {
        Auth.d().a(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private static String setExtValueToStr(String str, String str2, String str3) {
        JSONObject jSONObject;
        if (str.isEmpty()) {
            jSONObject = null;
        } else {
            String strDecodeAuthInfo = decodeAuthInfo(str);
            if (strDecodeAuthInfo.isEmpty()) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(strDecodeAuthInfo);
                } catch (JSONException e) {
                    e.printStackTrace();
                    jSONObject = null;
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(str2, str3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return encodeAuthInfo(jSONObject.toString());
    }

    public static void setKey(String str, String str2, String str3, String str4) {
        SharedPreferences.Editor editorEdit;
        if (!str2.equals(a)) {
            doReflex(str2);
        }
        Context contextA = m14.a();
        if (contextA == null) {
            return;
        }
        SharedPreferences sharedPreferences = contextA.getSharedPreferences(str, 0);
        if (isExtensionKey(str3)) {
            String extValueToStr = setExtValueToStr(sharedPreferences.getString(d, ""), str3, str4);
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(d, extValueToStr);
        } else {
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(str3, str4);
        }
        editorEdit.apply();
    }

    public static String stringToHexString(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            stringBuffer.append(Integer.toHexString(str.charAt(i)));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a A[PHI: r4
      0x003a: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:16:0x0030, B:20:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0049 A[EDGE_INSN: B:33:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0051], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0049 A[EDGE_INSN: B:34:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0051], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0049 A[EDGE_INSN: B:35:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0051], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0049 A[EDGE_INSN: B:36:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0051], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0051 A[SYNTHETIC] */
    public static List<yk> collectData(byte[] bArr, boolean z) {
        int i;
        int iByteArrayToInt;
        int iByteArrayToInt2;
        int i2;
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i3 = 0;
        while (true) {
            yk ykVar = new yk();
            int i4 = i3 + 4;
            if (i4 <= length) {
                ykVar.setType(wi1.byteArrayToInt(bArr, i3));
                if (!z) {
                    int i5 = i3 + 8;
                    if (i5 <= length) {
                        ykVar.setStatus(wi1.byteArrayToInt(bArr, i4));
                        i4 = i5;
                        i = i4 + 4;
                        if (i <= length) {
                            break;
                            break;
                        }
                        iByteArrayToInt = wi1.byteArrayToInt(bArr, i4);
                        if (iByteArrayToInt <= 0) {
                            i4 = i + iByteArrayToInt;
                            if (i4 > length) {
                                ykVar.setKey(bArr, i, iByteArrayToInt);
                                i3 = i4 + 4;
                                if (i3 <= length) {
                                    break;
                                    break;
                                }
                                iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i4);
                                if (iByteArrayToInt2 <= 0) {
                                    i2 = i3 + iByteArrayToInt2;
                                    if (i2 > length) {
                                        break;
                                        break;
                                    }
                                    ykVar.setValue(bArr, i3, iByteArrayToInt2);
                                    ykVar.setLen(iByteArrayToInt2);
                                    i3 = i2;
                                }
                                arrayList.add(ykVar);
                            } else {
                                break;
                                break;
                            }
                        } else {
                            i3 = i4 + 4;
                            if (i3 <= length) {
                                break;
                                break;
                            }
                            iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i4);
                            if (iByteArrayToInt2 <= 0) {
                                i2 = i3 + iByteArrayToInt2;
                                if (i2 > length) {
                                    break;
                                    break;
                                }
                                ykVar.setValue(bArr, i3, iByteArrayToInt2);
                                ykVar.setLen(iByteArrayToInt2);
                                i3 = i2;
                            }
                            arrayList.add(ykVar);
                        }
                    } else {
                        break;
                    }
                } else {
                    i = i4 + 4;
                    if (i <= length) {
                        break;
                    }
                    iByteArrayToInt = wi1.byteArrayToInt(bArr, i4);
                    if (iByteArrayToInt <= 0) {
                        i4 = i + iByteArrayToInt;
                        if (i4 > length) {
                            ykVar.setKey(bArr, i, iByteArrayToInt);
                            i3 = i4 + 4;
                            if (i3 <= length) {
                                break;
                                break;
                            }
                            iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i4);
                            if (iByteArrayToInt2 <= 0) {
                                i2 = i3 + iByteArrayToInt2;
                                if (i2 > length) {
                                    break;
                                    break;
                                }
                                ykVar.setValue(bArr, i3, iByteArrayToInt2);
                                ykVar.setLen(iByteArrayToInt2);
                                i3 = i2;
                            }
                            arrayList.add(ykVar);
                        } else {
                            break;
                        }
                    } else {
                        i3 = i4 + 4;
                        if (i3 <= length) {
                            break;
                        }
                        iByteArrayToInt2 = wi1.byteArrayToInt(bArr, i4);
                        if (iByteArrayToInt2 <= 0) {
                            i2 = i3 + iByteArrayToInt2;
                            if (i2 > length) {
                                break;
                            }
                            ykVar.setValue(bArr, i3, iByteArrayToInt2);
                            ykVar.setLen(iByteArrayToInt2);
                            i3 = i2;
                        }
                        arrayList.add(ykVar);
                    }
                }
            } else {
                break;
            }
        }
        return arrayList;
    }
}
