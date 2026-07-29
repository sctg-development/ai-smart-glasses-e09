package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.f;
import com.watchfun.base.BaseActivity;
import com.watchfun.voicenotes.R;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class e9h {
    public static final String a = "Utils";
    public static int b = 0;
    public static long c = 0;
    public static final int d = 1000;
    public static final int e = 32;
    public static final int f = 160;
    public static final int g = 5120;

    public class a implements InputFilter {
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            if (charSequence.equals(f.z)) {
                return "";
            }
            return null;
        }
    }

    public class b extends RecyclerView.ItemDecoration {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@kya Rect rect, @kya View view, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() == null) {
                return;
            }
            int iCeil = (int) Math.ceil((((double) recyclerView.getAdapter().getItemCount()) * 1.0d) / ((double) this.a));
            int i = this.a;
            int i2 = childAdapterPosition / i;
            int i3 = childAdapterPosition - (i2 * i);
            if (i3 == 0) {
                int i4 = this.b;
                rect.left = i4;
                if (i != 1) {
                    i4 = this.c;
                }
                rect.right = i4;
            } else if (i3 == i - 1) {
                rect.right = this.b;
                rect.left = this.c;
            } else {
                int i5 = this.c;
                rect.right = i5;
                rect.left = i5;
            }
            if (i2 == 0) {
                rect.top = this.b;
                rect.bottom = this.c;
            } else if (i2 == iCeil - 1) {
                rect.top = this.c;
                rect.bottom = this.b;
            } else {
                int i6 = this.c;
                rect.top = i6;
                rect.bottom = i6;
            }
        }
    }

    public class c extends RecyclerView.ItemDecoration {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@kya Rect rect, @kya View view, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() == null) {
                return;
            }
            int iCeil = (int) Math.ceil((((double) recyclerView.getAdapter().getItemCount()) * 1.0d) / ((double) this.a));
            int i = this.a;
            int i2 = childAdapterPosition / i;
            int i3 = childAdapterPosition - (i2 * i);
            if (i3 == 0) {
                rect.left = 0;
                rect.right = this.b;
            } else if (i3 == i - 1) {
                rect.right = 0;
                rect.left = this.b;
            }
            if (i2 == 0) {
                rect.top = 0;
                rect.bottom = this.b;
            } else if (i2 == iCeil - 1) {
                rect.top = this.b;
                rect.bottom = 0;
            } else {
                int i4 = this.b;
                rect.top = i4;
                rect.bottom = i4;
            }
        }
    }

    public class d implements TextWatcher {
        public final /* synthetic */ TextView a;

        public d(TextView textView) {
            this.a = textView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (charSequence.length() > 0) {
                this.a.setEnabled(true);
                this.a.setTextColor(e9h.getResources().getColor(R.color.base_purple));
            } else {
                this.a.setEnabled(false);
                this.a.setTextColor(e9h.getResources().getColor(R.color.gray_828282));
            }
        }
    }

    public static void addUnifyItemDecoration(RecyclerView recyclerView, int i) {
        if (recyclerView == null || i == 0) {
            return;
        }
        recyclerView.addItemDecoration(new b(i, getDimenPx(R.dimen.dp_2), getDimenPx(R.dimen.dp_5)));
    }

    public static void addUnifyItemSleepDecoration(RecyclerView recyclerView, int i) {
        if (recyclerView == null || i == 0) {
            return;
        }
        getDimenPx(R.dimen.dp_10);
        getDimenPx(R.dimen.dp_6);
        recyclerView.addItemDecoration(new c(i, getDimenPx(R.dimen.dp_6)));
    }

    public static Bitmap blurBitmap(Context context, Bitmap bitmap, float f2) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCopy = bitmap.copy(config, true);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCopy);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(f2);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), config);
        allocationCreateTyped.copyTo(bitmapCreateBitmap);
        renderScriptCreate.destroy();
        return bitmapCreateBitmap;
    }

    public static GradientDrawable buildRandomDrawable() {
        Random random = new Random();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(255, random.nextInt(256), random.nextInt(256), random.nextInt(256)));
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setAlpha(30);
        return gradientDrawable;
    }

    public static int bytesToTime(int i) {
        return i / 32;
    }

    public static String decodeUTF8(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            Log.e("Utils", "decodeUTF8:e:" + e2.getMessage());
            return str;
        }
    }

    public static int dip2Px(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int dip2px(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private static NetworkInfo getActiveNetworkInfo() {
        try {
            return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    public static AssetManager getAsset() {
        return getResources().getAssets();
    }

    public static int getColor(Context context, int i) {
        return context.getResources().getColor(i);
    }

    public static float getDensity() {
        return getResources().getDisplayMetrics().density;
    }

    public static int getDimenPx(int i) {
        return getResources().getDimensionPixelSize(i);
    }

    public static Drawable getDrawable(int i) {
        try {
            return getResources().getDrawable(i, null);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String getFromAssets(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getAsset().open(str)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int getH(int i, float f2) {
        return (int) (i * f2);
    }

    public static LayoutInflater getInflater() {
        return LayoutInflater.from(ol.getInstance().getAppContext());
    }

    public static int getNetworkType() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    public static List<ApplicationInfo> getPackageManager(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().activityInfo.applicationInfo);
        }
        return arrayList.subList(0, 8);
    }

    public static int getPhoneHeight() {
        return getResources().getDisplayMetrics().heightPixels;
    }

    public static int getPhoneWidth() {
        return getResources().getDisplayMetrics().widthPixels;
    }

    public static String getProcessName() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                try {
                    bufferedReader.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return line;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static int[] getResourceArray(int i) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(i);
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
        }
        typedArrayObtainTypedArray.recycle();
        return iArr;
    }

    public static Resources getResources() {
        return ol.getInstance().getAppContext().getResources();
    }

    public static int getScreenWidth() {
        return ((WindowManager) ol.getInstance().getAppContext().getSystemService("window")).getDefaultDisplay().getWidth();
    }

    @nrf({"InternalInsetResource"})
    public static int getStatusBarHeight(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier(ztf.d, "dimen", "android"));
    }

    public static String getString(int i) {
        return getResources().getString(i);
    }

    private static Object getSystemService(String str) {
        return ol.getInstance().getAppContext().getSystemService(str);
    }

    public static String getUTF8(String str) {
        try {
            return !TextUtils.isEmpty(str) ? URLEncoder.encode(str, "UTF-8") : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String getVersion(Context context) {
        String str = "";
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return (str == null || !str.endsWith("-c")) ? str : str.substring(0, str.length() - 2);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public static String getVersionAbout(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean hasNetwork() {
        return getActiveNetworkInfo() != null && isNetworkOnline(ol.getInstance().getAppContext());
    }

    public static View inflate(int i) {
        return getInflater().inflate(i, (ViewGroup) null);
    }

    public static boolean isAllZeroEqValue(byte[] bArr) {
        return Arrays.equals(bArr, new byte[10]);
    }

    public static boolean isFastClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - c <= 1000) {
            return true;
        }
        c = jCurrentTimeMillis;
        return false;
    }

    public static boolean isIntentAvailable(Context context, String str) {
        return context.getPackageManager().queryIntentActivities(new Intent(str), 65536).size() > 0;
    }

    public static boolean isNetworkOnline(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (Exception e2) {
            Log.e("Utils", "isNetworkOnline", e2);
            return true;
        }
    }

    public static boolean isSamsungDevice() {
        return te9.b.equalsIgnoreCase(Build.MANUFACTURER) || te9.b.equalsIgnoreCase(Build.BRAND);
    }

    public static boolean isSmallScreen() {
        return getScreenWidth() <= 480;
    }

    public static boolean isSmallScreenAtManageHomeView() {
        return getScreenWidth() <= 960;
    }

    public static BaseActivity scanForBaseActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof BaseActivity) {
            return (BaseActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return scanForBaseActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void setEditTextInhibitInputSpace(EditText editText) {
        editText.setFilters(new InputFilter[]{new a()});
    }

    public static void setMargins(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public static void setupTextWatcher(EditText editText, TextView textView) {
        editText.addTextChangedListener(new d(textView));
    }

    public static void sleep(long j) {
        if (j <= 0) {
            return;
        }
        try {
            Thread.sleep(j);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            throw new RuntimeException(e2);
        }
    }

    public static int sp2px(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static List<Pair<String, String>> splitLongEnglishText(String str, int i) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty() && i > 0) {
            String strTrim = str.trim();
            StringBuilder sb = new StringBuilder();
            for (String str2 : strTrim.split("\\s+")) {
                if (sb.length() + str2.length() > i) {
                    arrayList.add(new Pair(sb.toString(), ""));
                    sb = new StringBuilder();
                }
                sb.append(str2);
                sb.append(f.z);
            }
            if (sb.length() > 0) {
                arrayList.add(new Pair(sb.toString().trim(), ""));
            }
        }
        return arrayList;
    }

    public static List<Pair<String, String>> splitLongText(String str, int i) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty() && i > 0) {
            for (String str2 : str.split("\n")) {
                String strTrim = str2.trim();
                int i2 = 0;
                while (i2 < strTrim.length()) {
                    int iMin = Math.min(i2 + i, strTrim.length());
                    arrayList.add(new Pair(strTrim.substring(i2, iMin), ""));
                    i2 = iMin;
                }
            }
        }
        return arrayList;
    }

    public static long timeToBytes(long j) {
        return j * 32;
    }

    public static int dip2px(int i) {
        return (int) ((i * getDensity()) + 0.5f);
    }

    public static int getColor(int i) {
        return ol.getInstance().getAppContext().getResources().getColor(i, null);
    }

    public static LayoutInflater getInflater(Context context) {
        return LayoutInflater.from(context);
    }

    public static String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public static View inflate(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public static Drawable getDrawable(Context context, int i) {
        return context.getResources().getDrawable(i);
    }

    public static View inflate(Context context, int i, ViewGroup viewGroup) {
        return LayoutInflater.from(context).inflate(i, viewGroup, false);
    }
}
