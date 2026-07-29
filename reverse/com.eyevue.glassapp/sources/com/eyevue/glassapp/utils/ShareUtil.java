package com.eyevue.glassapp.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.ddf;
import defpackage.dza;
import defpackage.hfa;
import defpackage.nj5;
import defpackage.p9f;
import defpackage.t08;
import defpackage.u82;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nShareUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUtil.kt\ncom/eyevue/glassapp/utils/ShareUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1557#2:118\n1628#2,3:119\n1863#2,2:122\n*S KotlinDebug\n*F\n+ 1 ShareUtil.kt\ncom/eyevue/glassapp/utils/ShareUtil\n*L\n45#1:118\n45#1:119,3\n56#1:122,2\n*E\n"})
public final class ShareUtil {
    public static final int $stable = 0;

    @dza
    public static final ShareUtil INSTANCE = new ShareUtil();

    private ShareUtil() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x004e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007d A[RETURN, SYNTHETIC] */
    private final String getMimeType(String str) {
        Locale locale = Locale.getDefault();
        t08.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "3gp":
                return hfa.i;
            case "avi":
                return hfa.z;
            case "gif":
                return "image/gif";
            case "jpg":
                return hfa.V0;
            case "m4v":
                return hfa.f;
            case "mkv":
                return hfa.g;
            case "mp4":
                return hfa.f;
            case "png":
                return hfa.X0;
            case "jpeg":
                return hfa.V0;
            default:
                return "*/*";
        }
    }

    private final Uri getUriForFile(Context context, File file) {
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
        t08.checkNotNull(uriForFile);
        return uriForFile;
    }

    public static /* synthetic */ void shareFile$default(ShareUtil shareUtil, Context context, File file, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "分享";
        }
        shareUtil.shareFile(context, file, str);
    }

    public static /* synthetic */ void shareMedia$default(ShareUtil shareUtil, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "分享";
        }
        shareUtil.shareMedia(context, str, str2);
    }

    public static /* synthetic */ void shareMultipleFiles$default(ShareUtil shareUtil, Context context, List list, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "分享";
        }
        shareUtil.shareMultipleFiles(context, list, str);
    }

    public static /* synthetic */ void shareMultipleMedia$default(ShareUtil shareUtil, Context context, List list, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "分享";
        }
        shareUtil.shareMultipleMedia(context, list, str);
    }

    public static /* synthetic */ void shareText$default(ShareUtil shareUtil, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "分享";
        }
        shareUtil.shareText(context, str, str2);
    }

    public final void shareFile(@dza Context context, @dza File file, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(file, "file");
        t08.checkNotNullParameter(str, CommonWebViewActivity.N);
        Uri uriForFile = getUriForFile(context, file);
        String mimeType = getMimeType(nj5.getExtension(file));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(mimeType);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.addFlags(1);
        context.startActivity(Intent.createChooser(intent, str));
    }

    public final void shareMedia(@dza Context context, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "filePath");
        t08.checkNotNullParameter(str2, CommonWebViewActivity.N);
        shareFile(context, new File(str), str2);
    }

    public final void shareMultipleFiles(@dza Context context, @dza List<? extends File> list, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(list, "files");
        t08.checkNotNullParameter(str, CommonWebViewActivity.N);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        String mimeType = "*/*";
        for (File file : list) {
            ShareUtil shareUtil = INSTANCE;
            arrayList.add(shareUtil.getUriForFile(context, file));
            if (t08.areEqual(mimeType, "*/*")) {
                mimeType = shareUtil.getMimeType(nj5.getExtension(file));
            }
        }
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType(mimeType);
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.addFlags(1);
        context.startActivity(Intent.createChooser(intent, str));
    }

    public final void shareMultipleMedia(@dza Context context, @dza List<String> list, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(list, "filePaths");
        t08.checkNotNullParameter(str, CommonWebViewActivity.N);
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new File((String) it.next()));
        }
        shareMultipleFiles(context, arrayList, str);
    }

    public final void shareText(@dza Context context, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "text");
        t08.checkNotNullParameter(str2, CommonWebViewActivity.N);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, str2));
    }
}
