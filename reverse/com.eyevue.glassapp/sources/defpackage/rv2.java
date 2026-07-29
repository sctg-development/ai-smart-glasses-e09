package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes3.dex */
public final class rv2 {
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 1;

    @kya
    public final g a;

    @smd(31)
    public static final class a {
        private a() {
        }

        @kya
        @la4
        public static Pair<ContentInfo, ContentInfo> partition(@kya ContentInfo contentInfo, @kya final Predicate<ClipData.Item> predicate) {
            ClipData clip = contentInfo.getClip();
            if (clip.getItemCount() == 1) {
                boolean zTest = predicate.test(clip.getItemAt(0));
                ContentInfo contentInfo2 = zTest ? contentInfo : null;
                if (zTest) {
                    contentInfo = null;
                }
                return Pair.create(contentInfo2, contentInfo);
            }
            Objects.requireNonNull(predicate);
            Pair<ClipData, ClipData> pairC = rv2.c(clip, new uqc() { // from class: qv2
                @Override // defpackage.uqc
                public final boolean test(Object obj) {
                    return predicate.test((ClipData.Item) obj);
                }
            });
            if (pairC.first == null) {
                return Pair.create(null, contentInfo);
            }
            return pairC.second == null ? Pair.create(contentInfo, null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) pairC.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) pairC.second).build());
        }
    }

    public interface d {
        @kya
        rv2 build();

        void setClip(@kya ClipData clipData);

        void setExtras(@l1b Bundle bundle);

        void setFlags(int i);

        void setLinkUri(@l1b Uri uri);

        void setSource(int i);
    }

    @smd(31)
    public static final class f implements g {

        @kya
        public final ContentInfo a;

        public f(@kya ContentInfo contentInfo) {
            this.a = pv2.a(fqc.checkNotNull(contentInfo));
        }

        @Override // rv2.g
        @kya
        public ClipData getClip() {
            return this.a.getClip();
        }

        @Override // rv2.g
        @l1b
        public Bundle getExtras() {
            return this.a.getExtras();
        }

        @Override // rv2.g
        public int getFlags() {
            return this.a.getFlags();
        }

        @Override // rv2.g
        @l1b
        public Uri getLinkUri() {
            return this.a.getLinkUri();
        }

        @Override // rv2.g
        public int getSource() {
            return this.a.getSource();
        }

        @Override // rv2.g
        @kya
        public ContentInfo getWrapped() {
            return this.a;
        }

        @kya
        public String toString() {
            return "ContentInfoCompat{" + this.a + qqh.e;
        }
    }

    public interface g {
        @kya
        ClipData getClip();

        @l1b
        Bundle getExtras();

        int getFlags();

        @l1b
        Uri getLinkUri();

        int getSource();

        @l1b
        ContentInfo getWrapped();
    }

    public static final class h implements g {

        @kya
        public final ClipData a;
        public final int b;
        public final int c;

        @l1b
        public final Uri d;

        @l1b
        public final Bundle e;

        public h(e eVar) {
            this.a = (ClipData) fqc.checkNotNull(eVar.a);
            this.b = fqc.checkArgumentInRange(eVar.b, 0, 5, "source");
            this.c = fqc.checkFlagsArgument(eVar.c, 1);
            this.d = eVar.d;
            this.e = eVar.e;
        }

        @Override // rv2.g
        @kya
        public ClipData getClip() {
            return this.a;
        }

        @Override // rv2.g
        @l1b
        public Bundle getExtras() {
            return this.e;
        }

        @Override // rv2.g
        public int getFlags() {
            return this.c;
        }

        @Override // rv2.g
        @l1b
        public Uri getLinkUri() {
            return this.d;
        }

        @Override // rv2.g
        public int getSource() {
            return this.b;
        }

        @Override // rv2.g
        @l1b
        public ContentInfo getWrapped() {
            return null;
        }

        @kya
        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.a.getDescription());
            sb.append(", source=");
            sb.append(rv2.d(this.b));
            sb.append(", flags=");
            sb.append(rv2.b(this.c));
            if (this.d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.d.toString().length() + wja.d;
            }
            sb.append(str);
            sb.append(this.e != null ? ", hasExtras" : "");
            sb.append(qqh.e);
            return sb.toString();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    public rv2(@kya g gVar) {
        this.a = gVar;
    }

    @kya
    public static ClipData a(@kya ClipDescription clipDescription, @kya List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i2 = 1; i2 < list.size(); i2++) {
            clipData.addItem(list.get(i2));
        }
        return clipData;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static String b(int i2) {
        return (i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2);
    }

    @kya
    public static Pair<ClipData, ClipData> c(@kya ClipData clipData, @kya uqc<ClipData.Item> uqcVar) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i2 = 0; i2 < clipData.getItemCount(); i2++) {
            ClipData.Item itemAt = clipData.getItemAt(i2);
            if (uqcVar.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        if (arrayList == null) {
            return Pair.create(null, clipData);
        }
        return arrayList2 == null ? Pair.create(clipData, null) : Pair.create(a(clipData.getDescription(), arrayList), a(clipData.getDescription(), arrayList2));
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static String d(int i2) {
        if (i2 == 0) {
            return "SOURCE_APP";
        }
        if (i2 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i2 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i2 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i2 != 4) {
            return i2 != 5 ? String.valueOf(i2) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    @kya
    @smd(31)
    public static rv2 toContentInfoCompat(@kya ContentInfo contentInfo) {
        return new rv2(new f(contentInfo));
    }

    @kya
    public ClipData getClip() {
        return this.a.getClip();
    }

    @l1b
    public Bundle getExtras() {
        return this.a.getExtras();
    }

    public int getFlags() {
        return this.a.getFlags();
    }

    @l1b
    public Uri getLinkUri() {
        return this.a.getLinkUri();
    }

    public int getSource() {
        return this.a.getSource();
    }

    @kya
    public Pair<rv2, rv2> partition(@kya uqc<ClipData.Item> uqcVar) {
        ClipData clip = this.a.getClip();
        if (clip.getItemCount() == 1) {
            boolean zTest = uqcVar.test(clip.getItemAt(0));
            return Pair.create(zTest ? this : null, zTest ? null : this);
        }
        Pair<ClipData, ClipData> pairC = c(clip, uqcVar);
        if (pairC.first == null) {
            return Pair.create(null, this);
        }
        return pairC.second == null ? Pair.create(this, null) : Pair.create(new b(this).setClip((ClipData) pairC.first).build(), new b(this).setClip((ClipData) pairC.second).build());
    }

    @kya
    @smd(31)
    public ContentInfo toContentInfo() {
        ContentInfo wrapped = this.a.getWrapped();
        Objects.requireNonNull(wrapped);
        return pv2.a(wrapped);
    }

    @kya
    public String toString() {
        return this.a.toString();
    }

    @smd(31)
    public static final class c implements d {

        @kya
        public final ContentInfo.Builder a;

        public c(@kya ClipData clipData, int i) {
            this.a = yv2.a(clipData, i);
        }

        @Override // rv2.d
        @kya
        public rv2 build() {
            return new rv2(new f(this.a.build()));
        }

        @Override // rv2.d
        public void setClip(@kya ClipData clipData) {
            this.a.setClip(clipData);
        }

        @Override // rv2.d
        public void setExtras(@l1b Bundle bundle) {
            this.a.setExtras(bundle);
        }

        @Override // rv2.d
        public void setFlags(int i) {
            this.a.setFlags(i);
        }

        @Override // rv2.d
        public void setLinkUri(@l1b Uri uri) {
            this.a.setLinkUri(uri);
        }

        @Override // rv2.d
        public void setSource(int i) {
            this.a.setSource(i);
        }

        public c(@kya rv2 rv2Var) {
            aw2.a();
            this.a = zv2.a(rv2Var.toContentInfo());
        }
    }

    public static final class e implements d {

        @kya
        public ClipData a;
        public int b;
        public int c;

        @l1b
        public Uri d;

        @l1b
        public Bundle e;

        public e(@kya ClipData clipData, int i) {
            this.a = clipData;
            this.b = i;
        }

        @Override // rv2.d
        @kya
        public rv2 build() {
            return new rv2(new h(this));
        }

        @Override // rv2.d
        public void setClip(@kya ClipData clipData) {
            this.a = clipData;
        }

        @Override // rv2.d
        public void setExtras(@l1b Bundle bundle) {
            this.e = bundle;
        }

        @Override // rv2.d
        public void setFlags(int i) {
            this.c = i;
        }

        @Override // rv2.d
        public void setLinkUri(@l1b Uri uri) {
            this.d = uri;
        }

        @Override // rv2.d
        public void setSource(int i) {
            this.b = i;
        }

        public e(@kya rv2 rv2Var) {
            this.a = rv2Var.getClip();
            this.b = rv2Var.getSource();
            this.c = rv2Var.getFlags();
            this.d = rv2Var.getLinkUri();
            this.e = rv2Var.getExtras();
        }
    }

    public static final class b {

        @kya
        public final d a;

        public b(@kya rv2 rv2Var) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.a = new c(rv2Var);
            } else {
                this.a = new e(rv2Var);
            }
        }

        @kya
        public rv2 build() {
            return this.a.build();
        }

        @kya
        public b setClip(@kya ClipData clipData) {
            this.a.setClip(clipData);
            return this;
        }

        @kya
        public b setExtras(@l1b Bundle bundle) {
            this.a.setExtras(bundle);
            return this;
        }

        @kya
        public b setFlags(int i) {
            this.a.setFlags(i);
            return this;
        }

        @kya
        public b setLinkUri(@l1b Uri uri) {
            this.a.setLinkUri(uri);
            return this;
        }

        @kya
        public b setSource(int i) {
            this.a.setSource(i);
            return this;
        }

        public b(@kya ClipData clipData, int i) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.a = new c(clipData, i);
            } else {
                this.a = new e(clipData, i);
            }
        }
    }

    @kya
    @smd(31)
    public static Pair<ContentInfo, ContentInfo> partition(@kya ContentInfo contentInfo, @kya Predicate<ClipData.Item> predicate) {
        return a.partition(contentInfo, predicate);
    }
}
