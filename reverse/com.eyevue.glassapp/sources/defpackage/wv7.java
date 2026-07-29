package defpackage;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class wv7 {
    public static final String p = "IntentSanitizer";
    public int a;
    public uqc<String> b;
    public uqc<Uri> c;
    public uqc<String> d;
    public uqc<String> e;
    public uqc<String> f;
    public uqc<ComponentName> g;
    public boolean h;
    public Map<String, uqc<Object>> i;
    public boolean j;
    public uqc<Uri> k;
    public uqc<ClipData> l;
    public boolean m;
    public boolean n;
    public boolean o;

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static String a(Intent intent) {
            return intent.getIdentifier();
        }

        @la4
        public static Intent b(Intent intent, String str) {
            return intent.setIdentifier(str);
        }
    }

    @smd(31)
    public static class c {
        private c() {
        }

        @la4
        public static void a(int i, ClipData.Item item, uu2<String> uu2Var) {
            if (item.getHtmlText() == null && item.getIntent() == null && item.getTextLinks() == null) {
                return;
            }
            uu2Var.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
        }
    }

    public static final class d {
        public static final int q = 2112614400;
        public static final int r = 2015363072;
        public int a;
        public boolean h;
        public boolean i;
        public boolean n;
        public boolean o;
        public boolean p;
        public uqc<String> b = new uqc() { // from class: hw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$0((String) obj);
            }
        };
        public uqc<Uri> c = new uqc() { // from class: iw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$1((Uri) obj);
            }
        };
        public uqc<String> d = new uqc() { // from class: jw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$2((String) obj);
            }
        };
        public uqc<String> e = new uqc() { // from class: kw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$3((String) obj);
            }
        };
        public uqc<String> f = new uqc() { // from class: lw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$4((String) obj);
            }
        };
        public uqc<ComponentName> g = new uqc() { // from class: mw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$5((ComponentName) obj);
            }
        };
        public Map<String, uqc<Object>> j = new HashMap();
        public boolean k = false;
        public uqc<Uri> l = new uqc() { // from class: nw7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$6((Uri) obj);
            }
        };
        public uqc<ClipData> m = new uqc() { // from class: ow7
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return wv7.d.lambda$new$7((ClipData) obj);
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowAnyComponent$10(ComponentName componentName) {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowClipDataUriWithAuthority$11(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowComponentWithPackage$9(String str, ComponentName componentName) {
            return str.equals(componentName.getPackageName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowDataWithAuthority$8(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowExtra$12(Object obj) {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowExtra$13(Class cls, uqc uqcVar, Object obj) {
            return cls.isInstance(obj) && uqcVar.test(cls.cast(obj));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowExtra$14(Object obj) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowExtraOutput$16(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$allowExtraStreamUriWithAuthority$15(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$0(String str) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$1(Uri uri) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$2(String str) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$3(String str) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$4(String str) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$5(ComponentName componentName) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$6(Uri uri) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$7(ClipData clipData) {
            return false;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowAction(@kya String str) {
            fqc.checkNotNull(str);
            Objects.requireNonNull(str);
            allowAction(new yv7(str));
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowAnyComponent() {
            this.h = true;
            this.g = new uqc() { // from class: dw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowAnyComponent$10((ComponentName) obj);
                }
            };
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowCategory(@kya String str) {
            fqc.checkNotNull(str);
            Objects.requireNonNull(str);
            return allowCategory(new yv7(str));
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowClipData(@kya uqc<ClipData> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.m = this.m.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowClipDataText() {
            this.k = true;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowClipDataUri(@kya uqc<Uri> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.l = this.l.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowClipDataUriWithAuthority(@kya final String str) {
            fqc.checkNotNull(str);
            return allowClipDataUri(new uqc() { // from class: ew7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowClipDataUriWithAuthority$11(str, (Uri) obj);
                }
            });
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowComponent(@kya final ComponentName componentName) {
            fqc.checkNotNull(componentName);
            Objects.requireNonNull(componentName);
            return allowComponent(new uqc() { // from class: cw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return componentName.equals((ComponentName) obj);
                }
            });
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowComponentWithPackage(@kya final String str) {
            fqc.checkNotNull(str);
            return allowComponent(new uqc() { // from class: zv7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowComponentWithPackage$9(str, (ComponentName) obj);
                }
            });
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowData(@kya uqc<Uri> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.c = this.c.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowDataWithAuthority(@kya final String str) {
            fqc.checkNotNull(str);
            allowData(new uqc() { // from class: aw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowDataWithAuthority$8(str, (Uri) obj);
                }
            });
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtra(@kya String str, @kya Class<?> cls) {
            return allowExtra(str, cls, new uqc() { // from class: pw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowExtra$12(obj);
                }
            });
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtraOutput(@kya final String str) {
            allowExtra("output", Uri.class, new uqc() { // from class: xv7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowExtraOutput$16(str, (Uri) obj);
                }
            });
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtraStream(@kya uqc<Uri> uqcVar) {
            allowExtra("android.intent.extra.STREAM", Uri.class, uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtraStreamUriWithAuthority(@kya final String str) {
            fqc.checkNotNull(str);
            allowExtra("android.intent.extra.STREAM", Uri.class, new uqc() { // from class: gw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowExtraStreamUriWithAuthority$15(str, (Uri) obj);
                }
            });
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowFlags(int i) {
            this.a = i | this.a;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowHistoryStackFlags() {
            this.a |= q;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowIdentifier() {
            this.n = true;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowPackage(@kya String str) {
            fqc.checkNotNull(str);
            Objects.requireNonNull(str);
            return allowPackage(new yv7(str));
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowReceiverFlags() {
            this.a |= r;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowSelector() {
            this.o = true;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowSourceBounds() {
            this.p = true;
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowType(@kya String str) {
            fqc.checkNotNull(str);
            Objects.requireNonNull(str);
            return allowType(new yv7(str));
        }

        @kya
        public wv7 build() {
            boolean z = this.h;
            if ((z && this.i) || (!z && !this.i)) {
                throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            }
            wv7 wv7Var = new wv7();
            wv7Var.a = this.a;
            wv7Var.b = this.b;
            wv7Var.c = this.c;
            wv7Var.d = this.d;
            wv7Var.e = this.e;
            wv7Var.f = this.f;
            wv7Var.h = this.h;
            wv7Var.g = this.g;
            wv7Var.i = this.j;
            wv7Var.j = this.k;
            wv7Var.k = this.l;
            wv7Var.l = this.m;
            wv7Var.m = this.n;
            wv7Var.n = this.o;
            wv7Var.o = this.p;
            return wv7Var;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public <T> d allowExtra(@kya String str, @kya final Class<T> cls, @kya final uqc<T> uqcVar) {
            fqc.checkNotNull(str);
            fqc.checkNotNull(cls);
            fqc.checkNotNull(uqcVar);
            return allowExtra(str, new uqc() { // from class: bw7
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return wv7.d.lambda$allowExtra$13(cls, uqcVar, obj);
                }
            });
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtraOutput(@kya uqc<Uri> uqcVar) {
            allowExtra("output", Uri.class, uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowAction(@kya uqc<String> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.b = this.b.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowCategory(@kya uqc<String> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.e = this.e.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowComponent(@kya uqc<ComponentName> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.i = true;
            this.g = this.g.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowPackage(@kya uqc<String> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.f = this.f.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowType(@kya uqc<String> uqcVar) {
            fqc.checkNotNull(uqcVar);
            this.d = this.d.or(uqcVar);
            return this;
        }

        @kya
        @nrf({"BuilderSetStyle"})
        public d allowExtra(@kya String str, @kya uqc<Object> uqcVar) {
            fqc.checkNotNull(str);
            fqc.checkNotNull(uqcVar);
            uqc<Object> uqcVar2 = this.j.get(str);
            if (uqcVar2 == null) {
                uqcVar2 = new uqc() { // from class: fw7
                    @Override // defpackage.uqc
                    public final boolean test(Object obj) {
                        return wv7.d.lambda$allowExtra$14(obj);
                    }
                };
            }
            this.j.put(str, uqcVar2.or(uqcVar));
            return this;
        }
    }

    private static void checkOtherMembers(int i, ClipData.Item item, uu2<String> uu2Var) {
        if (item.getHtmlText() == null && item.getIntent() == null) {
            return;
        }
        uu2Var.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sanitizeByFiltering$0(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sanitizeByThrowing$1(String str) {
        throw new SecurityException(str);
    }

    private void putExtra(Intent intent, String str, Object obj) {
        if (obj == null) {
            intent.getExtras().putString(str, null);
            return;
        }
        if (obj instanceof Parcelable) {
            intent.putExtra(str, (Parcelable) obj);
            return;
        }
        if (obj instanceof Parcelable[]) {
            intent.putExtra(str, (Parcelable[]) obj);
        } else {
            if (obj instanceof Serializable) {
                intent.putExtra(str, (Serializable) obj);
                return;
            }
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    public static void r(@kya Intent intent, Intent intent2, uqc<ClipData> uqcVar, boolean z, uqc<Uri> uqcVar2, uu2<String> uu2Var) {
        CharSequence text;
        Uri uri;
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return;
        }
        if (uqcVar != null && uqcVar.test(clipData)) {
            intent2.setClipData(clipData);
            return;
        }
        ClipData clipData2 = null;
        for (int i = 0; i < clipData.getItemCount(); i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            if (Build.VERSION.SDK_INT >= 31) {
                c.a(i, itemAt, uu2Var);
            } else {
                checkOtherMembers(i, itemAt, uu2Var);
            }
            if (z) {
                text = itemAt.getText();
            } else {
                if (itemAt.getText() != null) {
                    uu2Var.accept("Item text cannot contain value. Item position: " + i + ". Text: " + ((Object) itemAt.getText()));
                }
                text = null;
            }
            if (uqcVar2 != null) {
                if (itemAt.getUri() == null || uqcVar2.test(itemAt.getUri())) {
                    uri = itemAt.getUri();
                } else {
                    uu2Var.accept("Item URI is not allowed. Item position: " + i + ". URI: " + itemAt.getUri());
                }
                if (text == null || uri != null) {
                    if (clipData2 == null) {
                        clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                    } else {
                        clipData2.addItem(new ClipData.Item(text, null, uri));
                    }
                }
            } else if (itemAt.getUri() != null) {
                uu2Var.accept("Item URI is not allowed. Item position: " + i + ". URI: " + itemAt.getUri());
            }
            uri = null;
            if (text == null) {
                if (clipData2 == null) {
                    clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                } else {
                    clipData2.addItem(new ClipData.Item(text, null, uri));
                }
            } else if (clipData2 == null) {
                clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
            } else {
                clipData2.addItem(new ClipData.Item(text, null, uri));
            }
        }
        if (clipData2 != null) {
            intent2.setClipData(clipData2);
        }
    }

    @kya
    public Intent sanitize(@kya Intent intent, @kya uu2<String> uu2Var) {
        Intent intent2 = new Intent();
        ComponentName component = intent.getComponent();
        if ((this.h && component == null) || this.g.test(component)) {
            intent2.setComponent(component);
        } else {
            uu2Var.accept("Component is not allowed: " + component);
            intent2.setComponent(new ComponentName("android", "java.lang.Void"));
        }
        String str = intent.getPackage();
        if (str == null || this.f.test(str)) {
            intent2.setPackage(str);
        } else {
            uu2Var.accept("Package is not allowed: " + str);
        }
        int flags = this.a | intent.getFlags();
        int i = this.a;
        if (flags == i) {
            intent2.setFlags(intent.getFlags());
        } else {
            intent2.setFlags(intent.getFlags() & i);
            uu2Var.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(intent.getFlags() & (~this.a)));
        }
        String action = intent.getAction();
        if (action == null || this.b.test(action)) {
            intent2.setAction(action);
        } else {
            uu2Var.accept("Action is not allowed: " + action);
        }
        Uri data = intent.getData();
        if (data == null || this.c.test(data)) {
            intent2.setData(data);
        } else {
            uu2Var.accept("Data is not allowed: " + data);
        }
        String type = intent.getType();
        if (type == null || this.d.test(type)) {
            intent2.setDataAndType(intent2.getData(), type);
        } else {
            uu2Var.accept("Type is not allowed: " + type);
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            for (String str2 : categories) {
                if (this.e.test(str2)) {
                    intent2.addCategory(str2);
                } else {
                    uu2Var.accept("Category is not allowed: " + str2);
                }
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str3 : extras.keySet()) {
                if (str3.equals("android.intent.extra.STREAM") && (this.a & 1) == 0) {
                    uu2Var.accept("Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.");
                } else if (!str3.equals("output") || ((~this.a) & 3) == 0) {
                    Object obj = extras.get(str3);
                    uqc<Object> uqcVar = this.i.get(str3);
                    if (uqcVar == null || !uqcVar.test(obj)) {
                        uu2Var.accept("Extra is not allowed. Key: " + str3 + ". Value: " + obj);
                    } else {
                        putExtra(intent2, str3, obj);
                    }
                } else {
                    uu2Var.accept("Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.");
                }
            }
        }
        r(intent, intent2, this.l, this.j, this.k, uu2Var);
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.m) {
                b.b(intent2, b.a(intent));
            } else if (b.a(intent) != null) {
                uu2Var.accept("Identifier is not allowed: " + b.a(intent));
            }
        }
        if (this.n) {
            intent2.setSelector(intent.getSelector());
        } else if (intent.getSelector() != null) {
            uu2Var.accept("Selector is not allowed: " + intent.getSelector());
        }
        if (this.o) {
            intent2.setSourceBounds(intent.getSourceBounds());
        } else if (intent.getSourceBounds() != null) {
            uu2Var.accept("SourceBounds is not allowed: " + intent.getSourceBounds());
        }
        return intent2;
    }

    @kya
    public Intent sanitizeByFiltering(@kya Intent intent) {
        return sanitize(intent, new uu2() { // from class: vv7
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                wv7.lambda$sanitizeByFiltering$0((String) obj);
            }
        });
    }

    @kya
    public Intent sanitizeByThrowing(@kya Intent intent) {
        return sanitize(intent, new uu2() { // from class: uv7
            @Override // defpackage.uu2
            public final void accept(Object obj) {
                wv7.lambda$sanitizeByThrowing$1((String) obj);
            }
        });
    }

    private wv7() {
    }
}
