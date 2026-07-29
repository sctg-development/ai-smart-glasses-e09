package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nc {

    public static class a extends mc<Uri, Boolean> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Boolean> getSynchronousResult(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uri);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @dza
        public final Boolean parseResult(int i, @k1b Intent intent) {
            return Boolean.valueOf(i == -1);
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$CreateDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @smd(19)
    public static class b extends mc<String, Uri> {

        @dza
        public final String a;

        public b(@dza String str) {
            t08.checkNotNullParameter(str, "mimeType");
            this.a = str;
        }

        @Override // defpackage.mc
        @k1b
        public final mc.a<Uri> getSynchronousResult(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.a).putExtra("android.intent.extra.TITLE", str);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)");
            return intentPutExtra;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @qz3(message = "Using a wildcard mime type with CreateDocument is not recommended as it breaks the automatic handling of file extensions. Instead, specify the mime type by using the constructor that takes an concrete mime type (e.g.., CreateDocument(\"image/png\")).", replaceWith = @bkd(expression = "CreateDocument(\"todo/todo\")", imports = {}))
        public b() {
            this("*/*");
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$GetContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static class c extends mc<String, Uri> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Uri> getSynchronousResult(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
            t08.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_GET…          .setType(input)");
            return type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }
    }

    @smd(18)
    public static class d extends mc<String, List<Uri>> {

        @dza
        public static final a a = new a(null);

        @smd(18)
        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final List<Uri> getClipDataUris$activity_release(@dza Intent intent) {
                t08.checkNotNullParameter(intent, "<this>");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return t82.emptyList();
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i = 0; i < itemCount; i++) {
                        Uri uri = clipData.getItemAt(i).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            }

            private a() {
            }
        }

        @Override // defpackage.mc
        @k1b
        public final mc.a<List<Uri>> getSynchronousResult(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            Intent intentPutExtra = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(Intent.ACTION_GET…TRA_ALLOW_MULTIPLE, true)");
            return intentPutExtra;
        }

        @Override // defpackage.mc
        @dza
        public final List<Uri> parseResult(int i, @k1b Intent intent) {
            List<Uri> clipDataUris$activity_release;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (clipDataUris$activity_release = a.getClipDataUris$activity_release(intent)) == null) ? t82.emptyList() : clipDataUris$activity_release;
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$OpenDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @smd(19)
    public static class e extends mc<String[], Uri> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Uri> getSynchronousResult(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
            t08.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
            return type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$OpenDocumentTree\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @smd(21)
    public static class f extends mc<Uri, Uri> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Uri> getSynchronousResult(@dza Context context, @k1b Uri uri) {
            t08.checkNotNullParameter(context, "context");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @k1b Uri uri) {
            t08.checkNotNullParameter(context, "context");
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            if (uri != null) {
                intent.putExtra("android.provider.extra.INITIAL_URI", uri);
            }
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }
    }

    @smd(19)
    public static class g extends mc<String[], List<Uri>> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<List<Uri>> getSynchronousResult(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
            t08.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
            return type;
        }

        @Override // defpackage.mc
        @dza
        public final List<Uri> parseResult(int i, @k1b Intent intent) {
            List<Uri> clipDataUris$activity_release;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (clipDataUris$activity_release = d.a.getClipDataUris$activity_release(intent)) == null) ? t82.emptyList() : clipDataUris$activity_release;
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$PickContact\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static final class h extends mc<Void, Uri> {
        @Override // defpackage.mc
        @dza
        public Intent createIntent(@dza Context context, @k1b Void r2) {
            t08.checkNotNullParameter(context, "context");
            Intent type = new Intent("android.intent.action.PICK").setType("vnd.android.cursor.dir/contact");
            t08.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_PIC…ct.Contacts.CONTENT_TYPE)");
            return type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }
    }

    @smd(19)
    public static class i extends mc<qec, List<Uri>> {

        @dza
        public static final a b = new a(null);
        public final int a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @nrf({"NewApi", "ClassVerificationFailure"})
            public final int getMaxItems$activity_release() {
                if (j.a.isSystemPickerAvailable$activity_release()) {
                    return MediaStore.getPickImagesMaxLimit();
                }
                return Integer.MAX_VALUE;
            }

            private a() {
            }
        }

        public i() {
            this(0, 1, null);
        }

        @Override // defpackage.mc
        @k1b
        public final mc.a<List<Uri>> getSynchronousResult(@dza Context context, @dza qec qecVar) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(qecVar, "input");
            return null;
        }

        public /* synthetic */ i(int i, int i2, oo3 oo3Var) {
            this((i2 & 1) != 0 ? b.getMaxItems$activity_release() : i);
        }

        @Override // defpackage.mc
        @em1
        @dza
        @nrf({"NewApi", "ClassVerificationFailure"})
        public Intent createIntent(@dza Context context, @dza qec qecVar) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(qecVar, "input");
            j.a aVar = j.a;
            if (aVar.isSystemPickerAvailable$activity_release()) {
                Intent intent = new Intent("android.provider.action.PICK_IMAGES");
                intent.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
                if (this.a > MediaStore.getPickImagesMaxLimit()) {
                    throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()");
                }
                intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", this.a);
                return intent;
            }
            if (aVar.isSystemFallbackPickerAvailable$activity_release(context)) {
                ResolveInfo systemFallbackPicker$activity_release = aVar.getSystemFallbackPicker$activity_release(context);
                if (systemFallbackPicker$activity_release == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ActivityInfo activityInfo = systemFallbackPicker$activity_release.activityInfo;
                Intent intent2 = new Intent(j.b);
                intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent2.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
                intent2.putExtra(j.e, this.a);
                return intent2;
            }
            if (aVar.isGmsPickerAvailable$activity_release(context)) {
                ResolveInfo gmsPicker$activity_release = aVar.getGmsPicker$activity_release(context);
                if (gmsPicker$activity_release == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ActivityInfo activityInfo2 = gmsPicker$activity_release.activityInfo;
                Intent intent3 = new Intent(j.d);
                intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                intent3.putExtra(j.e, this.a);
                return intent3;
            }
            Intent intent4 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent4.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent4.getType() != null) {
                return intent4;
            }
            intent4.setType("*/*");
            intent4.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            return intent4;
        }

        @Override // defpackage.mc
        @dza
        public final List<Uri> parseResult(int i, @k1b Intent intent) {
            List<Uri> clipDataUris$activity_release;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (clipDataUris$activity_release = d.a.getClipDataUris$activity_release(intent)) == null) ? t82.emptyList() : clipDataUris$activity_release;
        }

        public i(int i) {
            this.a = i;
            if (i <= 1) {
                throw new IllegalArgumentException("Max items must be higher than 1");
            }
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @smd(19)
    public static class j extends mc<qec, Uri> {

        @dza
        public static final a a = new a(null);

        @dza
        public static final String b = "androidx.activity.result.contract.action.PICK_IMAGES";

        @dza
        public static final String c = "androidx.activity.result.contract.extra.PICK_IMAGES_MAX";

        @dza
        public static final String d = "com.google.android.gms.provider.action.PICK_IMAGES";

        @dza
        public static final String e = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            public static /* synthetic */ void getACTION_SYSTEM_FALLBACK_PICK_IMAGES$annotations() {
            }

            public static /* synthetic */ void getEXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX$annotations() {
            }

            @lb8
            @k1b
            public final ResolveInfo getGmsPicker$activity_release(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return context.getPackageManager().resolveActivity(new Intent(j.d), o0c.d);
            }

            @lb8
            @k1b
            public final ResolveInfo getSystemFallbackPicker$activity_release(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return context.getPackageManager().resolveActivity(new Intent(j.b), o0c.d);
            }

            @k1b
            public final String getVisualMimeType$activity_release(@dza f fVar) {
                t08.checkNotNullParameter(fVar, "input");
                if (fVar instanceof c) {
                    return "image/*";
                }
                if (fVar instanceof e) {
                    return "video/*";
                }
                if (fVar instanceof d) {
                    return ((d) fVar).getMimeType();
                }
                if (fVar instanceof b) {
                    return null;
                }
                throw new ixa();
            }

            @lb8
            public final boolean isGmsPickerAvailable$activity_release(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return getGmsPicker$activity_release(context) != null;
            }

            @lb8
            @qz3(message = "This method is deprecated in favor of isPhotoPickerAvailable(context) to support the picker provided by updatable system apps", replaceWith = @bkd(expression = "isPhotoPickerAvailable(context)", imports = {}))
            @nrf({"ClassVerificationFailure", "NewApi"})
            public final boolean isPhotoPickerAvailable() {
                return isSystemPickerAvailable$activity_release();
            }

            @lb8
            public final boolean isSystemFallbackPickerAvailable$activity_release(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return getSystemFallbackPicker$activity_release(context) != null;
            }

            @lb8
            @nrf({"ClassVerificationFailure", "NewApi"})
            public final boolean isSystemPickerAvailable$activity_release() {
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    return true;
                }
                return i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
            }

            private a() {
            }

            @lb8
            @nrf({"ClassVerificationFailure", "NewApi"})
            public final boolean isPhotoPickerAvailable(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return isSystemPickerAvailable$activity_release() || isSystemFallbackPickerAvailable$activity_release(context) || isGmsPickerAvailable$activity_release(context);
            }
        }

        public static final class b implements f {

            @dza
            public static final b a = new b();

            private b() {
            }
        }

        public static final class c implements f {

            @dza
            public static final c a = new c();

            private c() {
            }
        }

        public static final class d implements f {

            @dza
            public final String a;

            public d(@dza String str) {
                t08.checkNotNullParameter(str, "mimeType");
                this.a = str;
            }

            @dza
            public final String getMimeType() {
                return this.a;
            }
        }

        public static final class e implements f {

            @dza
            public static final e a = new e();

            private e() {
            }
        }

        public interface f {
        }

        @lb8
        @qz3(message = "This method is deprecated in favor of isPhotoPickerAvailable(context) to support the picker provided by updatable system apps", replaceWith = @bkd(expression = "isPhotoPickerAvailable(context)", imports = {}))
        @nrf({"ClassVerificationFailure", "NewApi"})
        public static final boolean isPhotoPickerAvailable() {
            return a.isPhotoPickerAvailable();
        }

        @Override // defpackage.mc
        @k1b
        public final mc.a<Uri> getSynchronousResult(@dza Context context, @dza qec qecVar) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(qecVar, "input");
            return null;
        }

        @lb8
        @nrf({"ClassVerificationFailure", "NewApi"})
        public static final boolean isPhotoPickerAvailable(@dza Context context) {
            return a.isPhotoPickerAvailable(context);
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza qec qecVar) {
            Intent intent;
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(qecVar, "input");
            a aVar = a;
            if (aVar.isSystemPickerAvailable$activity_release()) {
                Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
                intent2.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
                return intent2;
            }
            if (aVar.isSystemFallbackPickerAvailable$activity_release(context)) {
                ResolveInfo systemFallbackPicker$activity_release = aVar.getSystemFallbackPicker$activity_release(context);
                if (systemFallbackPicker$activity_release == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ActivityInfo activityInfo = systemFallbackPicker$activity_release.activityInfo;
                intent = new Intent(b);
                intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
            } else {
                if (!aVar.isGmsPickerAvailable$activity_release(context)) {
                    Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent3.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
                    if (intent3.getType() != null) {
                        return intent3;
                    }
                    intent3.setType("*/*");
                    intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    return intent3;
                }
                ResolveInfo gmsPicker$activity_release = aVar.getGmsPicker$activity_release(context);
                if (gmsPicker$activity_release == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ActivityInfo activityInfo2 = gmsPicker$activity_release.activityInfo;
                intent = new Intent(d);
                intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                intent.setType(aVar.getVisualMimeType$activity_release(qecVar.getMediaType()));
            }
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Uri parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent == null) {
                return null;
            }
            Uri data = intent.getData();
            if (data == null) {
                data = (Uri) d92.firstOrNull((List) d.a.getClipDataUris$activity_release(intent));
            }
            return data;
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n12541#2,2:960\n8676#2,2:962\n9358#2,4:964\n11365#2:968\n11700#2,3:969\n*S KotlinDebug\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions\n*L\n188#1:960,2\n195#1:962,2\n195#1:964,4\n208#1:968\n208#1:969,3\n*E\n"})
    public static final class k extends mc<String[], Map<String, Boolean>> {

        @dza
        public static final a a = new a(null);

        @dza
        public static final String b = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";

        @dza
        public static final String c = "androidx.activity.result.contract.extra.PERMISSIONS";

        @dza
        public static final String d = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final Intent createIntent$activity_release(@dza String[] strArr) {
                t08.checkNotNullParameter(strArr, "input");
                Intent intentPutExtra = new Intent(k.b).putExtra(k.c, strArr);
                t08.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            }

            private a() {
            }
        }

        @Override // defpackage.mc
        @dza
        public Intent createIntent(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            return a.createIntent$activity_release(strArr);
        }

        @Override // defpackage.mc
        @k1b
        public mc.a<Map<String, Boolean>> getSynchronousResult(@dza Context context, @dza String[] strArr) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(strArr, "input");
            if (strArr.length == 0) {
                return new mc.a<>(pg9.emptyMap());
            }
            for (String str : strArr) {
                if (gx2.checkSelfPermission(context, str) != 0) {
                    return null;
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(strArr.length), 16));
            for (String str2 : strArr) {
                zvb zvbVar = rtg.to(str2, Boolean.TRUE);
                linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
            }
            return new mc.a<>(linkedHashMap);
        }

        @Override // defpackage.mc
        @dza
        public Map<String, Boolean> parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                return pg9.emptyMap();
            }
            if (intent == null) {
                return pg9.emptyMap();
            }
            String[] stringArrayExtra = intent.getStringArrayExtra(c);
            int[] intArrayExtra = intent.getIntArrayExtra(d);
            if (intArrayExtra == null || stringArrayExtra == null) {
                return pg9.emptyMap();
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i2 : intArrayExtra) {
                arrayList.add(Boolean.valueOf(i2 == 0));
            }
            return pg9.toMap(d92.zip(a80.filterNotNull(stringArrayExtra), arrayList));
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestPermission\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n12774#2,2:960\n*S KotlinDebug\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestPermission\n*L\n228#1:960,2\n*E\n"})
    public static final class l extends mc<String, Boolean> {
        @Override // defpackage.mc
        @dza
        public Intent createIntent(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            return k.a.createIntent$activity_release(new String[]{str});
        }

        @Override // defpackage.mc
        @k1b
        public mc.a<Boolean> getSynchronousResult(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "input");
            if (gx2.checkSelfPermission(context, str) == 0) {
                return new mc.a<>(Boolean.TRUE);
            }
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @dza
        public Boolean parseResult(int i, @k1b Intent intent) {
            if (intent == null || i != -1) {
                return Boolean.FALSE;
            }
            int[] intArrayExtra = intent.getIntArrayExtra(k.d);
            boolean z = false;
            if (intArrayExtra != null) {
                for (int i2 : intArrayExtra) {
                    if (i2 == 0) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class m extends mc<Intent, ActivityResult> {

        @dza
        public static final a a = new a(null);

        @dza
        public static final String b = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            private a() {
            }
        }

        @Override // defpackage.mc
        @dza
        public Intent createIntent(@dza Context context, @dza Intent intent) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(intent, "input");
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @dza
        public ActivityResult parseResult(int i, @k1b Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    public static final class n extends mc<IntentSenderRequest, ActivityResult> {

        @dza
        public static final a a = new a(null);

        @dza
        public static final String b = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";

        @dza
        public static final String c = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";

        @dza
        public static final String d = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION";

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            private a() {
            }
        }

        @Override // defpackage.mc
        @dza
        public Intent createIntent(@dza Context context, @dza IntentSenderRequest intentSenderRequest) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(intentSenderRequest, "input");
            Intent intentPutExtra = new Intent(b).putExtra(c, intentSenderRequest);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
            return intentPutExtra;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @dza
        public ActivityResult parseResult(int i, @k1b Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    public static class o extends mc<Uri, Boolean> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Boolean> getSynchronousResult(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @dza
        public final Boolean parseResult(int i, @k1b Intent intent) {
            return Boolean.valueOf(i == -1);
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$TakePicturePreview\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static class p extends mc<Void, Bitmap> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Bitmap> getSynchronousResult(@dza Context context, @k1b Void r2) {
            t08.checkNotNullParameter(context, "context");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @k1b Void r2) {
            t08.checkNotNullParameter(context, "context");
            return new Intent("android.media.action.IMAGE_CAPTURE");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Bitmap parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return (Bitmap) intent.getParcelableExtra("data");
            }
            return null;
        }
    }

    @p9f({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$TakeVideo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @qz3(message = "The thumbnail bitmap is rarely returned and is not a good signal to determine\n      whether the video was actually successfully captured. Use {@link CaptureVideo} instead.")
    public static class q extends mc<Uri, Bitmap> {
        @Override // defpackage.mc
        @k1b
        public final mc.a<Bitmap> getSynchronousResult(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            return null;
        }

        @Override // defpackage.mc
        @em1
        @dza
        public Intent createIntent(@dza Context context, @dza Uri uri) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uri);
            t08.checkNotNullExpressionValue(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.mc
        @k1b
        public final Bitmap parseResult(int i, @k1b Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return (Bitmap) intent.getParcelableExtra("data");
            }
            return null;
        }
    }

    private nc() {
    }
}
