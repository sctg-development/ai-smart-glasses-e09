package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import defpackage.b15;
import defpackage.bj7;
import defpackage.g2;
import defpackage.j43;
import defpackage.j9h;
import defpackage.nu7;
import defpackage.qqh;
import defpackage.rc4;
import defpackage.rte;
import defpackage.smd;
import defpackage.t2c;
import defpackage.w32;
import defpackage.z49;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static SimpleDateFormat B = null;
    public static final int a = 2;
    public static final int b = 3;
    public static final int c = 4;
    public static final int d = 5;
    public static final int e = 6;
    public static final int f = 7;
    public static final int h = 16;
    public static final int i = 32;
    public static final int j = 48;
    public static final String m = "┌";
    public static final String n = "├";
    public static final String o = "│ ";
    public static final String p = "└";
    public static final String q = "────────────────────────────────────────────────────────";
    public static final String r = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
    public static final String s = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
    public static final String t = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";
    public static final String u = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
    public static final int v = 1100;
    public static final String w = "log nothing";
    public static final String x = "null";
    public static final String y = "args";
    public static final String z = " ";
    public static final char[] g = {t2c.j, 'D', 'I', 'W', 'E', t2c.t};
    public static final String k = System.getProperty("file.separator");
    public static final String l = System.getProperty("line.separator");
    public static final e A = new e(null);
    public static final ExecutorService C = Executors.newSingleThreadExecutor();
    public static final rte<Class, g> D = new rte<>();

    public static class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ l b;
        public final /* synthetic */ String c;

        public a(int i, l lVar, String str) {
            this.a = i;
            this.b = lVar;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.print2File(this.a, this.b.a, this.b.c + this.c);
        }
    }

    public static class b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return f.isMatchLogFileName(str);
        }
    }

    public static class c implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return f.isMatchLogFileName(str);
        }
    }

    public static class d implements Runnable {
        public final /* synthetic */ File a;

        public d(File file) {
            this.a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.delete()) {
                return;
            }
            Log.e("LogUtils", "delete " + this.a + " failed!");
        }
    }

    public static final class e {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e;
        public boolean f;
        public String g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public String r;
        public InterfaceC0227f s;
        public i t;
        public j u;
        public n.a v;

        public /* synthetic */ e(a aVar) {
            this();
        }

        public final e addFileExtraHead(Map<String, String> map) {
            this.v.c(map);
            return this;
        }

        public final <T> e addFormatter(g<T> gVar) {
            if (gVar != null) {
                f.D.put(f.getTypeClassFromParadigm(gVar), gVar);
            }
            return this;
        }

        public final char getConsoleFilter() {
            return f.g[this.m - 2];
        }

        public final String getDefaultDir() {
            return this.a;
        }

        public final String getDir() {
            String str = this.b;
            return str == null ? this.a : str;
        }

        public final String getFileExtension() {
            return this.d;
        }

        public final char getFileFilter() {
            return f.g[this.n - 2];
        }

        public final String getFilePrefix() {
            return this.c;
        }

        public final String getGlobalTag() {
            return n.C0(this.g) ? "" : this.g;
        }

        public final String getProcessName() {
            String str = this.r;
            return str == null ? "" : str.replace(j9h.c, j43.m);
        }

        public final int getSaveDays() {
            return this.q;
        }

        public final int getStackDeep() {
            return this.o;
        }

        public final int getStackOffset() {
            return this.p;
        }

        public final boolean haveSetOnConsoleOutputListener() {
            return this.t != null;
        }

        public final boolean haveSetOnFileOutputListener() {
            return this.u != null;
        }

        public final boolean isLog2ConsoleSwitch() {
            return this.f;
        }

        public final boolean isLog2FileSwitch() {
            return this.j;
        }

        public final boolean isLogBorderSwitch() {
            return this.k;
        }

        public final boolean isLogHeadSwitch() {
            return this.i;
        }

        public final boolean isLogSwitch() {
            return this.e;
        }

        public final boolean isSingleTagSwitch() {
            return this.l;
        }

        public final e setBorderSwitch(boolean z) {
            this.k = z;
            return this;
        }

        public final e setConsoleFilter(int i) {
            this.m = i;
            return this;
        }

        public final e setConsoleSwitch(boolean z) {
            this.f = z;
            return this;
        }

        public final e setDir(String str) {
            if (n.C0(str)) {
                this.b = null;
            } else {
                if (!str.endsWith(f.k)) {
                    str = str + f.k;
                }
                this.b = str;
            }
            return this;
        }

        public final e setFileExtension(String str) {
            if (n.C0(str)) {
                this.d = z49.c;
            } else if (str.startsWith(".")) {
                this.d = str;
            } else {
                this.d = "." + str;
            }
            return this;
        }

        public final e setFileFilter(int i) {
            this.n = i;
            return this;
        }

        public final e setFilePrefix(String str) {
            if (n.C0(str)) {
                this.c = "util";
            } else {
                this.c = str;
            }
            return this;
        }

        public final e setFileWriter(InterfaceC0227f interfaceC0227f) {
            this.s = interfaceC0227f;
            return this;
        }

        public final e setGlobalTag(String str) {
            if (n.C0(str)) {
                this.g = "";
                this.h = true;
            } else {
                this.g = str;
                this.h = false;
            }
            return this;
        }

        public final e setLog2FileSwitch(boolean z) {
            this.j = z;
            return this;
        }

        public final e setLogHeadSwitch(boolean z) {
            this.i = z;
            return this;
        }

        public final e setLogSwitch(boolean z) {
            this.e = z;
            return this;
        }

        public final e setOnConsoleOutputListener(i iVar) {
            this.t = iVar;
            return this;
        }

        public final e setOnFileOutputListener(j jVar) {
            this.u = jVar;
            return this;
        }

        public final e setSaveDays(@nu7(from = 1) int i) {
            this.q = i;
            return this;
        }

        public final e setSingleTagSwitch(boolean z) {
            this.l = z;
            return this;
        }

        public final e setStackDeep(@nu7(from = 1) int i) {
            this.o = i;
            return this;
        }

        public final e setStackOffset(@nu7(from = 0) int i) {
            this.p = i;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("process: ");
            sb.append(getProcessName());
            sb.append(f.l);
            sb.append("logSwitch: ");
            sb.append(isLogSwitch());
            sb.append(f.l);
            sb.append("consoleSwitch: ");
            sb.append(isLog2ConsoleSwitch());
            sb.append(f.l);
            sb.append("tag: ");
            sb.append(getGlobalTag().equals("") ? "null" : getGlobalTag());
            sb.append(f.l);
            sb.append("headSwitch: ");
            sb.append(isLogHeadSwitch());
            sb.append(f.l);
            sb.append("fileSwitch: ");
            sb.append(isLog2FileSwitch());
            sb.append(f.l);
            sb.append("dir: ");
            sb.append(getDir());
            sb.append(f.l);
            sb.append("filePrefix: ");
            sb.append(getFilePrefix());
            sb.append(f.l);
            sb.append("borderSwitch: ");
            sb.append(isLogBorderSwitch());
            sb.append(f.l);
            sb.append("singleTagSwitch: ");
            sb.append(isSingleTagSwitch());
            sb.append(f.l);
            sb.append("consoleFilter: ");
            sb.append(getConsoleFilter());
            sb.append(f.l);
            sb.append("fileFilter: ");
            sb.append(getFileFilter());
            sb.append(f.l);
            sb.append("stackDeep: ");
            sb.append(getStackDeep());
            sb.append(f.l);
            sb.append("stackOffset: ");
            sb.append(getStackOffset());
            sb.append(f.l);
            sb.append("saveDays: ");
            sb.append(getSaveDays());
            sb.append(f.l);
            sb.append("formatter: ");
            sb.append(f.D);
            sb.append(f.l);
            sb.append("fileWriter: ");
            sb.append(this.s);
            sb.append(f.l);
            sb.append("onConsoleOutputListener: ");
            sb.append(this.t);
            sb.append(f.l);
            sb.append("onFileOutputListener: ");
            sb.append(this.u);
            sb.append(f.l);
            sb.append("fileExtraHeader: ");
            sb.append(this.v.getAppended());
            return sb.toString();
        }

        private e() {
            this.c = "util";
            this.d = z49.c;
            this.e = true;
            this.f = true;
            this.g = "";
            this.h = true;
            this.i = true;
            this.j = false;
            this.k = true;
            this.l = true;
            this.m = 2;
            this.n = 2;
            this.o = 1;
            this.p = 0;
            this.q = -1;
            this.r = n.M();
            this.v = new n.a("Log");
            if (!n.z0() || com.blankj.utilcode.util.l.getApp().getExternalFilesDir(null) == null) {
                this.a = com.blankj.utilcode.util.l.getApp().getFilesDir() + f.k + "log" + f.k;
                return;
            }
            this.a = com.blankj.utilcode.util.l.getApp().getExternalFilesDir(null) + f.k + "log" + f.k;
        }

        public final e addFileExtraHead(String str, String str2) {
            this.v.b(str, str2);
            return this;
        }

        public final e setDir(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + f.k;
            }
            this.b = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.f$f, reason: collision with other inner class name */
    public interface InterfaceC0227f {
        void write(String str, String str2);
    }

    public static abstract class g<T> {
        public abstract String format(T t);
    }

    public static final class h {
        private h() {
        }

        public static String a(Object obj) {
            return b(obj, -1);
        }

        private static String array2String(Object obj) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }

        public static String b(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return array2String(obj);
            }
            if (obj instanceof Throwable) {
                return n.S((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return bundle2String((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return intent2String((Intent) obj);
            }
            if (i == 32) {
                return object2Json(obj);
            }
            return i == 48 ? formatXml(obj.toString()) : obj.toString();
        }

        private static String bundle2String(Bundle bundle) {
            Iterator<String> it = bundle.keySet().iterator();
            if (!it.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb = new StringBuilder(128);
            sb.append("Bundle { ");
            while (true) {
                String next = it.next();
                Object obj = bundle.get(next);
                sb.append(next);
                sb.append('=');
                if (obj instanceof Bundle) {
                    sb.append(obj == bundle ? "(this Bundle)" : bundle2String((Bundle) obj));
                } else {
                    sb.append(f.formatObject(obj));
                }
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(g2.g);
                sb.append(' ');
            }
        }

        @smd(api = 16)
        private static void clipData2String(ClipData clipData, StringBuilder sb) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb.append("ClipData.Item {}");
                return;
            }
            sb.append("ClipData.Item { ");
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                sb.append("H:");
                sb.append(htmlText);
                sb.append(qqh.e);
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append(qqh.e);
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append(qqh.e);
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent == null) {
                sb.append("NULL");
                sb.append(qqh.e);
            } else {
                sb.append("I:");
                sb.append(intent2String(intent));
                sb.append(qqh.e);
            }
        }

        private static String formatJson(String str) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '{') {
                        return new JSONObject(str).toString(2);
                    }
                    if (cCharAt == '[') {
                        return new JSONArray(str).toString(2);
                    }
                    if (!Character.isWhitespace(cCharAt)) {
                        return str;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return str;
        }

        private static String formatXml(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", b15.Y4);
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + f.l);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        private static String intent2String(Intent intent) {
            boolean z;
            StringBuilder sb = new StringBuilder(128);
            sb.append("Intent { ");
            String action = intent.getAction();
            boolean z2 = false;
            boolean z3 = true;
            if (action != null) {
                sb.append("act=");
                sb.append(action);
                z = false;
            } else {
                z = true;
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cat=[");
                for (String str : categories) {
                    if (!z3) {
                        sb.append(g2.g);
                    }
                    sb.append(str);
                    z3 = false;
                }
                sb.append("]");
                z = false;
            }
            Uri data = intent.getData();
            if (data != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("dat=");
                sb.append(data);
                z = false;
            }
            String type = intent.getType();
            if (type != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("typ=");
                sb.append(type);
                z = false;
            }
            int flags = intent.getFlags();
            if (flags != 0) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("flg=0x");
                sb.append(Integer.toHexString(flags));
                z = false;
            }
            String str2 = intent.getPackage();
            if (str2 != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("pkg=");
                sb.append(str2);
                z = false;
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cmp=");
                sb.append(component.flattenToShortString());
                z = false;
            }
            Rect sourceBounds = intent.getSourceBounds();
            if (sourceBounds != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("bnds=");
                sb.append(sourceBounds.toShortString());
                z = false;
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                if (!z) {
                    sb.append(' ');
                }
                clipData2String(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(bundle2String(extras));
                sb.append('}');
            } else {
                z2 = z;
            }
            Intent selector = intent.getSelector();
            if (selector != null) {
                if (!z2) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : intent2String(selector));
                sb.append(qqh.e);
            }
            sb.append(" }");
            return sb.toString();
        }

        private static String object2Json(Object obj) {
            if (obj instanceof CharSequence) {
                return n.F(obj.toString());
            }
            try {
                return n.T().toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }
    }

    public interface i {
        void onConsoleOutput(int i, String str, String str2);
    }

    public interface j {
        void onFileOutput(String str, String str2);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    public static final class l {
        public String a;
        public String[] b;
        public String c;

        public l(String str, String[] strArr, String str2) {
            this.a = str;
            this.b = strArr;
            this.c = str2;
        }
    }

    private f() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(Object... objArr) {
        log(7, A.getGlobalTag(), objArr);
    }

    public static void aTag(String str, Object... objArr) {
        log(7, str, objArr);
    }

    private static boolean createOrExistsFile(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!n.r(file.getParentFile())) {
            return false;
        }
        try {
            deleteDueLogs(str, str2);
            boolean zCreateNewFile = file.createNewFile();
            if (zCreateNewFile) {
                printDeviceInfo(str, str2);
            }
            return zCreateNewFile;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void dTag(String str, Object... objArr) {
        log(3, str, objArr);
    }

    private static void deleteDueLogs(String str, String str2) {
        File[] fileArrListFiles;
        e eVar = A;
        if (eVar.getSaveDays() > 0 && (fileArrListFiles = new File(str).getParentFile().listFiles(new c())) != null && fileArrListFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (((long) eVar.getSaveDays()) * 86400000);
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(findDate(name)).getTime() <= time) {
                        C.execute(new d(file));
                    }
                }
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void eTag(String str, Object... objArr) {
        log(6, str, objArr);
    }

    public static void file(Object obj) {
        log(19, A.getGlobalTag(), obj);
    }

    private static String findDate(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    private static String formatObject(int i2, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i2 == 32) {
            return h.b(obj, 32);
        }
        return i2 == 48 ? h.b(obj, 48) : formatObject(obj);
    }

    private static Class getClassFromObject(Object obj) {
        String string;
        Class<?> cls = obj.getClass();
        if (cls.isAnonymousClass() || cls.isSynthetic()) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces.length == 1) {
                Type rawType = genericInterfaces[0];
                while (rawType instanceof ParameterizedType) {
                    rawType = ((ParameterizedType) rawType).getRawType();
                }
                string = rawType.toString();
            } else {
                Type genericSuperclass = cls.getGenericSuperclass();
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
                string = genericSuperclass.toString();
            }
            if (string.startsWith("class ")) {
                string = string.substring(6);
            } else if (string.startsWith("interface ")) {
                string = string.substring(10);
            }
            try {
                return Class.forName(string);
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return cls;
    }

    public static e getConfig() {
        return A;
    }

    public static String getCurrentLogFilePath() {
        return getCurrentLogFilePath(new Date());
    }

    private static String getFileName(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] strArrSplit = className.split("\\.");
        if (strArrSplit.length > 0) {
            className = strArrSplit[strArrSplit.length - 1];
        }
        int iIndexOf = className.indexOf(36);
        if (iIndexOf != -1) {
            className = className.substring(0, iIndexOf);
        }
        return className + ".java";
    }

    public static List<File> getLogFiles() {
        File file = new File(A.getDir());
        if (!file.exists()) {
            return new ArrayList();
        }
        File[] fileArrListFiles = file.listFiles(new b());
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fileArrListFiles);
        return arrayList;
    }

    private static SimpleDateFormat getSdf() {
        if (B == null) {
            B = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> Class getTypeClassFromParadigm(g<T> gVar) {
        Type[] genericInterfaces = gVar.getClass().getGenericInterfaces();
        Type rawType = ((ParameterizedType) (genericInterfaces.length == 1 ? genericInterfaces[0] : gVar.getClass().getGenericSuperclass())).getActualTypeArguments()[0];
        while (rawType instanceof ParameterizedType) {
            rawType = ((ParameterizedType) rawType).getRawType();
        }
        String string = rawType.toString();
        if (string.startsWith("class ")) {
            string = string.substring(6);
        } else if (string.startsWith("interface ")) {
            string = string.substring(10);
        }
        try {
            return Class.forName(string);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void iTag(String str, Object... objArr) {
        log(4, str, objArr);
    }

    private static void input2File(String str, String str2) {
        e eVar = A;
        if (eVar.s == null) {
            n.g1(str, str2, true);
        } else {
            eVar.s.write(str, str2);
        }
        if (eVar.u != null) {
            eVar.u.onFileOutput(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMatchLogFileName(String str) {
        return str.matches("^" + A.getFilePrefix() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    public static void json(Object obj) {
        log(35, A.getGlobalTag(), obj);
    }

    public static void log(int i2, String str, Object... objArr) {
        e eVar = A;
        if (eVar.isLogSwitch()) {
            int i3 = i2 & 15;
            int i4 = i2 & 240;
            if (eVar.isLog2ConsoleSwitch() || eVar.isLog2FileSwitch() || i4 == 16) {
                if (i3 >= eVar.m || i3 >= eVar.n) {
                    l lVarProcessTagAndHead = processTagAndHead(str);
                    String strProcessBody = processBody(i4, objArr);
                    if (eVar.isLog2ConsoleSwitch() && i4 != 16 && i3 >= eVar.m) {
                        print2Console(i3, lVarProcessTagAndHead.a, lVarProcessTagAndHead.b, strProcessBody);
                    }
                    if ((eVar.isLog2FileSwitch() || i4 == 16) && i3 >= eVar.n) {
                        C.execute(new a(i3, lVarProcessTagAndHead, strProcessBody));
                    }
                }
            }
        }
    }

    private static void print2Console(int i2, String str, String[] strArr, String str2) {
        if (A.isSingleTagSwitch()) {
            printSingleTagMsg(i2, str, processSingleTagMsg(i2, str, strArr, str2));
            return;
        }
        printBorder(i2, str, true);
        printHead(i2, str, strArr);
        printMsg(i2, str, str2);
        printBorder(i2, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void print2File(int i2, String str, String str2) {
        Date date = new Date();
        String str3 = getSdf().format(date);
        String strSubstring = str3.substring(0, 10);
        String currentLogFilePath = getCurrentLogFilePath(date);
        if (!createOrExistsFile(currentLogFilePath, strSubstring)) {
            Log.e("LogUtils", "create " + currentLogFilePath + " failed!");
            return;
        }
        input2File(currentLogFilePath, str3.substring(11) + g[i2 - 2] + rc4.b + str + str2 + l);
    }

    private static void printBorder(int i2, String str, boolean z2) {
        if (A.isLogBorderSwitch()) {
            print2Console(i2, str, z2 ? s : u);
        }
    }

    private static void printDeviceInfo(String str, String str2) {
        e eVar = A;
        eVar.v.a("Date of Log", str2);
        input2File(str, eVar.v.toString());
    }

    private static void printHead(int i2, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (A.isLogBorderSwitch()) {
                    str2 = o + str2;
                }
                print2Console(i2, str, str2);
            }
            if (A.isLogBorderSwitch()) {
                print2Console(i2, str, t);
            }
        }
    }

    private static void printMsg(int i2, String str, String str2) {
        int length = str2.length();
        int i3 = length / v;
        if (i3 <= 0) {
            printSubMsg(i2, str, str2);
            return;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i5 + v;
            printSubMsg(i2, str, str2.substring(i5, i6));
            i4++;
            i5 = i6;
        }
        if (i5 != length) {
            printSubMsg(i2, str, str2.substring(i5, length));
        }
    }

    private static void printSingleTagMsg(int i2, String str, String str2) {
        int length = str2.length();
        e eVar = A;
        boolean zIsLogBorderSwitch = eVar.isLogBorderSwitch();
        int i3 = v;
        int i4 = zIsLogBorderSwitch ? (length - 113) / v : length / v;
        if (i4 <= 0) {
            print2Console(i2, str, str2);
            return;
        }
        int i5 = 1;
        if (!eVar.isLogBorderSwitch()) {
            print2Console(i2, str, str2.substring(0, v));
            while (i5 < i4) {
                StringBuilder sb = new StringBuilder();
                sb.append(z);
                sb.append(l);
                int i6 = i3 + v;
                sb.append(str2.substring(i3, i6));
                print2Console(i2, str, sb.toString());
                i5++;
                i3 = i6;
            }
            if (i3 != length) {
                print2Console(i2, str, z + l + str2.substring(i3, length));
                return;
            }
            return;
        }
        print2Console(i2, str, str2.substring(0, v) + l + u);
        while (i5 < i4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z);
            String str3 = l;
            sb2.append(str3);
            sb2.append(s);
            sb2.append(str3);
            sb2.append(o);
            int i7 = i3 + v;
            sb2.append(str2.substring(i3, i7));
            sb2.append(str3);
            sb2.append(u);
            print2Console(i2, str, sb2.toString());
            i5++;
            i3 = i7;
        }
        if (i3 != length - 113) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(z);
            String str4 = l;
            sb3.append(str4);
            sb3.append(s);
            sb3.append(str4);
            sb3.append(o);
            sb3.append(str2.substring(i3, length));
            print2Console(i2, str, sb3.toString());
        }
    }

    private static void printSubMsg(int i2, String str, String str2) {
        if (!A.isLogBorderSwitch()) {
            print2Console(i2, str, str2);
            return;
        }
        for (String str3 : str2.split(l)) {
            print2Console(i2, str, o + str3);
        }
    }

    private static String processBody(int i2, Object... objArr) {
        String string;
        if (objArr != null) {
            if (objArr.length == 1) {
                string = formatObject(i2, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = objArr[i3];
                    sb.append(y);
                    sb.append("[");
                    sb.append(i3);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(formatObject(obj));
                    sb.append(l);
                }
                string = sb.toString();
            }
        } else {
            string = "null";
        }
        return string.length() == 0 ? w : string;
    }

    private static String processSingleTagMsg(int i2, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        if (A.isLogBorderSwitch()) {
            sb.append(z);
            String str3 = l;
            sb.append(str3);
            sb.append(s);
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append(o);
                    sb.append(str4);
                    sb.append(l);
                }
                sb.append(t);
                sb.append(l);
            }
            String[] strArrSplit = str2.split(l);
            int length = strArrSplit.length;
            while (i3 < length) {
                String str5 = strArrSplit[i3];
                sb.append(o);
                sb.append(str5);
                sb.append(l);
                i3++;
            }
            sb.append(u);
        } else {
            if (strArr != null) {
                sb.append(z);
                sb.append(l);
                int length2 = strArr.length;
                while (i3 < length2) {
                    sb.append(strArr[i3]);
                    sb.append(l);
                    i3++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    private static l processTagAndHead(String str) {
        e eVar = A;
        if (eVar.h || eVar.isLogHeadSwitch()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int stackOffset = eVar.getStackOffset() + 3;
            if (stackOffset >= stackTrace.length) {
                String fileName = getFileName(stackTrace[3]);
                if (eVar.h && n.C0(str)) {
                    int iIndexOf = fileName.indexOf(46);
                    str = iIndexOf == -1 ? fileName : fileName.substring(0, iIndexOf);
                }
                return new l(str, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[stackOffset];
            String fileName2 = getFileName(stackTraceElement);
            if (eVar.h && n.C0(str)) {
                int iIndexOf2 = fileName2.indexOf(46);
                str = iIndexOf2 == -1 ? fileName2 : fileName2.substring(0, iIndexOf2);
            }
            if (eVar.isLogHeadSwitch()) {
                String name = Thread.currentThread().getName();
                String string = new Formatter().format("%s, %s.%s(%s:%d)", name, stackTraceElement.getClassName(), stackTraceElement.getMethodName(), fileName2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str2 = " [" + string + "]: ";
                if (eVar.getStackDeep() <= 1) {
                    return new l(str, new String[]{string}, str2);
                }
                int iMin = Math.min(eVar.getStackDeep(), stackTrace.length - stackOffset);
                String[] strArr = new String[iMin];
                strArr[0] = string;
                int length = name.length() + 2;
                String string2 = new Formatter().format(bj7.a + length + w32.h, "").toString();
                for (int i2 = 1; i2 < iMin; i2++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i2 + stackOffset];
                    strArr[i2] = new Formatter().format("%s%s.%s(%s:%d)", string2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), getFileName(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new l(str, strArr, str2);
            }
        } else {
            str = eVar.getGlobalTag();
        }
        return new l(str, null, ": ");
    }

    public static void v(Object... objArr) {
        log(2, A.getGlobalTag(), objArr);
    }

    public static void vTag(String str, Object... objArr) {
        log(2, str, objArr);
    }

    public static void w(Object... objArr) {
        log(5, A.getGlobalTag(), objArr);
    }

    public static void wTag(String str, Object... objArr) {
        log(5, str, objArr);
    }

    public static void xml(String str) {
        log(51, A.getGlobalTag(), str);
    }

    public static void d(Object... objArr) {
        log(3, A.getGlobalTag(), objArr);
    }

    public static void e(Object... objArr) {
        log(6, A.getGlobalTag(), objArr);
    }

    public static void file(int i2, Object obj) {
        log(i2 | 16, A.getGlobalTag(), obj);
    }

    private static String getCurrentLogFilePath(Date date) {
        String strSubstring = getSdf().format(date).substring(0, 10);
        StringBuilder sb = new StringBuilder();
        e eVar = A;
        sb.append(eVar.getDir());
        sb.append(eVar.getFilePrefix());
        sb.append(j43.m);
        sb.append(strSubstring);
        sb.append(j43.m);
        sb.append(eVar.getProcessName());
        sb.append(eVar.getFileExtension());
        return sb.toString();
    }

    public static void i(Object... objArr) {
        log(4, A.getGlobalTag(), objArr);
    }

    public static void json(int i2, Object obj) {
        log(i2 | 32, A.getGlobalTag(), obj);
    }

    public static void xml(int i2, String str) {
        log(i2 | 48, A.getGlobalTag(), str);
    }

    public static void file(String str, Object obj) {
        log(19, str, obj);
    }

    public static void json(String str, Object obj) {
        log(35, str, obj);
    }

    public static void xml(String str, String str2) {
        log(51, str, str2);
    }

    public static void file(int i2, String str, Object obj) {
        log(i2 | 16, str, obj);
    }

    public static void json(int i2, String str, Object obj) {
        log(i2 | 32, str, obj);
    }

    public static void xml(int i2, String str, String str2) {
        log(i2 | 48, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatObject(Object obj) {
        g gVar;
        if (obj == null) {
            return "null";
        }
        rte<Class, g> rteVar = D;
        if (!rteVar.isEmpty() && (gVar = rteVar.get(getClassFromObject(obj))) != null) {
            return gVar.format(obj);
        }
        return h.a(obj);
    }

    private static void print2Console(int i2, String str, String str2) {
        Log.println(i2, str, str2);
        e eVar = A;
        if (eVar.t != null) {
            eVar.t.onConsoleOutput(i2, str, str2);
        }
    }
}
