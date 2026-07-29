package com.watchfun.transcommon.manager.ai;

import android.content.Context;
import android.widget.TextView;
import defpackage.ch9;
import defpackage.dy2;
import defpackage.h03;
import defpackage.ru6;
import defpackage.u97;
import io.noties.markwon.ext.tables.a;

/* JADX INFO: loaded from: classes6.dex */
public class MarkDownHelper {
    ch9 markwon;

    public static class SingletonHolder {
        private static final MarkDownHelper INSTANCE = new MarkDownHelper();

        private SingletonHolder() {
        }
    }

    public static MarkDownHelper getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void init(Context context) {
        if (context == null) {
            return;
        }
        this.markwon = ch9.builder(context).usePlugin(h03.create()).usePlugin(a.create(context)).usePlugin(u97.create()).usePlugin(ru6.create(context)).build();
    }

    public void setText(String str, TextView textView) {
        ch9 ch9Var = this.markwon;
        if (ch9Var == null || textView == null) {
            return;
        }
        ch9Var.setMarkdown(textView, str);
    }

    private MarkDownHelper() {
        init(dy2.getAppContext());
    }
}
