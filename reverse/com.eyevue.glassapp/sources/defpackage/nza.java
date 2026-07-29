package defpackage;

import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class nza {
    public static nza f;
    public String a = "普通通知";
    public String b = "";
    public String c = "Notice";
    public String d = "app服务正在运行中";
    public int e = R.mipmap.ic_eyevue_launcher;

    private nza() {
    }

    public static nza getInstance() {
        if (f == null) {
            synchronized (nza.class) {
                try {
                    if (f == null) {
                        f = new nza();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public int getIconId() {
        return this.e;
    }

    public String getNoticeDescription() {
        return this.b;
    }

    public String getNoticeName() {
        return this.a;
    }

    public String getNoticeText() {
        return this.d;
    }

    public String getNoticeTitle() {
        return this.c;
    }

    public void setAllParameters(String noticeName, String noticeDescription, String noticeTitle, String noticeText, int iconId) {
        this.a = noticeName;
        this.b = noticeDescription;
        this.c = noticeTitle;
        this.d = noticeText;
        this.e = iconId;
    }

    public void setIconId(int iconId) {
        this.e = iconId;
    }

    public void setNoticeDescription(String noticeDescription) {
        this.b = noticeDescription;
    }

    public void setNoticeName(String noticeName) {
        this.a = noticeName;
    }

    public void setNoticeText(String noticeText) {
        this.d = noticeText;
    }

    public void setNoticeTitle(String noticeTitle) {
        this.c = noticeTitle;
    }
}
