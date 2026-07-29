package com.watchfun.transcommon.utils;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.google.gson.Gson;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import defpackage.dy2;
import defpackage.q59;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class AppUtils {
    private static String DEFAULT_TIME_ZONE = "GMT+08:00";
    private static final String TAG = "AppUtils";
    private static int clickCount;

    public static String ShowDateMMToStr(long j) {
        if (j == 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(DEFAULT_TIME_ZONE));
        if ((j + "").length() == 10) {
            j *= 1000;
        }
        calendar.setTimeInMillis(j);
        Date time = calendar.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(DEFAULT_TIME_ZONE));
        return simpleDateFormat.format(time);
    }

    public static String ShowDateMonthToStr(long j) {
        if (j == 0) {
            return "";
        }
        q59.i("群创建时间:", Long.valueOf(j));
        Calendar calendar = Calendar.getInstance();
        String str = j + "";
        if (str.length() == 10) {
            j *= 1000;
        }
        if (str.length() > 13) {
            j /= 1000;
        }
        calendar.setTimeInMillis(j);
        return new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
    }

    public static String getCollectTime(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String getTextFromAssets(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        if (context == null || str == null) {
            return null;
        }
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str2 = new String(bArr, StandardCharsets.UTF_8);
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return str2;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static TransLanguageData getTransLanguageData(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (TransLanguageData) new Gson().fromJson(str, TransLanguageData.class);
    }

    public static boolean isEmpty(List list) {
        return list == null || list.size() == 0;
    }

    public static String secondsToHMS(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j);
        long seconds = j - TimeUnit.HOURS.toSeconds(hours);
        long minutes = timeUnit.toMinutes(seconds);
        return String.format("%02d:%02d:%02d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds - TimeUnit.MINUTES.toSeconds(minutes)));
    }

    public static void setupTextWatcher(EditText editText, final TextView textView, final boolean z, final int i, final int i2, final int i3, final int i4) {
        editText.addTextChangedListener(new TextWatcher() { // from class: com.watchfun.transcommon.utils.AppUtils.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
                if (charSequence.length() > 0) {
                    textView.setEnabled(true);
                    if (!z) {
                        textView.setTextColor(dy2.getAppContext().getResources().getColor(i3));
                        return;
                    } else {
                        textView.setTextColor(dy2.getAppContext().getResources().getColor(i));
                        textView.setBackgroundResource(i2);
                        return;
                    }
                }
                textView.setEnabled(false);
                if (!z) {
                    textView.setTextColor(dy2.getAppContext().getResources().getColor(R.color.gray_828282));
                } else {
                    textView.setTextColor(dy2.getAppContext().getResources().getColor(R.color.white_8F8F8F));
                    textView.setBackgroundResource(i4);
                }
            }
        });
    }
}
