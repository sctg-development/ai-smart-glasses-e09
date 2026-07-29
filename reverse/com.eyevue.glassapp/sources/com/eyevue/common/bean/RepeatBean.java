package com.eyevue.common.bean;

import android.content.Context;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class RepeatBean {
    public static final int REPEAT_TYPE_EVERY_DAY = 2;
    public static final int REPEAT_TYPE_EVERY_HOUR = 1;
    public static final int REPEAT_TYPE_EVERY_MONTH = 4;
    public static final int REPEAT_TYPE_EVERY_WEEK = 3;
    public static final int REPEAT_TYPE_NONE = 0;
    private String repeatStr;
    private int repeatType;

    public RepeatBean(int repeatType, String repeatStr) {
        this.repeatType = repeatType;
        this.repeatStr = repeatStr;
    }

    public static String getRepeatTypeStr(Context context, int repeatType) {
        if (repeatType == 0) {
            return context.getString(R.string.string_alarm_repeat_type_none);
        }
        if (repeatType == 1) {
            return context.getString(R.string.string_alarm_repeat_type_hour);
        }
        if (repeatType == 2) {
            return context.getString(R.string.string_alarm_repeat_type_day);
        }
        if (repeatType != 3) {
            return repeatType != 4 ? "Unknown" : context.getString(R.string.string_alarm_repeat_type_month);
        }
        return context.getString(R.string.string_alarm_repeat_type_week);
    }

    public String getRepeatStr() {
        return this.repeatStr;
    }

    public int getRepeatType() {
        return this.repeatType;
    }

    public void setRepeatStr(String repeatStr) {
        this.repeatStr = repeatStr;
    }

    public void setRepeatType(int repeatType) {
        this.repeatType = repeatType;
    }
}
