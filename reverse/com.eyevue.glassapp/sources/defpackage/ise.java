package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ise {
    public static final String C = "extraPersonCount";
    public static final String D = "extraPerson_";
    public static final String E = "extraLocusId";
    public static final String F = "extraLongLived";
    public static final String G = "extraSliceUri";
    public static final int H = 1;
    public int A;
    public int B;
    public Context a;
    public String b;
    public String c;
    public Intent[] d;
    public ComponentName e;
    public CharSequence f;
    public CharSequence g;
    public CharSequence h;
    public IconCompat i;
    public boolean j;
    public Person[] k;
    public Set<String> l;

    @l1b
    public p49 m;
    public boolean n;
    public int o;
    public PersistableBundle p;
    public Bundle q;
    public long r;
    public UserHandle s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y = true;
    public boolean z;

    @smd(33)
    public static class a {
        private a() {
        }

        public static void a(@kya ShortcutInfo.Builder builder, int i) {
            builder.setExcludedFromSurfaces(i);
        }
    }

    public static class b {
        public final ise a;
        public boolean b;
        public Set<String> c;
        public Map<String, Map<String, List<String>>> d;
        public Uri e;

        public b(@kya Context context, @kya String str) {
            ise iseVar = new ise();
            this.a = iseVar;
            iseVar.a = context;
            iseVar.b = str;
        }

        @kya
        @nrf({"MissingGetterMatchingBuilder"})
        public b addCapabilityBinding(@kya String str) {
            if (this.c == null) {
                this.c = new HashSet();
            }
            this.c.add(str);
            return this;
        }

        @kya
        public ise build() {
            if (TextUtils.isEmpty(this.a.f)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            ise iseVar = this.a;
            Intent[] intentArr = iseVar.d;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.b) {
                if (iseVar.m == null) {
                    iseVar.m = new p49(iseVar.b);
                }
                this.a.n = true;
            }
            if (this.c != null) {
                ise iseVar2 = this.a;
                if (iseVar2.l == null) {
                    iseVar2.l = new HashSet();
                }
                this.a.l.addAll(this.c);
            }
            if (this.d != null) {
                ise iseVar3 = this.a;
                if (iseVar3.p == null) {
                    iseVar3.p = new PersistableBundle();
                }
                for (String str : this.d.keySet()) {
                    Map<String, List<String>> map = this.d.get(str);
                    this.a.p.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List<String> list = map.get(str2);
                        this.a.p.putStringArray(str + rc4.b + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.e != null) {
                ise iseVar4 = this.a;
                if (iseVar4.p == null) {
                    iseVar4.p = new PersistableBundle();
                }
                this.a.p.putString(ise.G, e6h.toSafeString(this.e));
            }
            return this.a;
        }

        @kya
        public b setActivity(@kya ComponentName componentName) {
            this.a.e = componentName;
            return this;
        }

        @kya
        public b setAlwaysBadged() {
            this.a.j = true;
            return this;
        }

        @kya
        public b setCategories(@kya Set<String> set) {
            c70 c70Var = new c70();
            c70Var.addAll(set);
            this.a.l = c70Var;
            return this;
        }

        @kya
        public b setDisabledMessage(@kya CharSequence charSequence) {
            this.a.h = charSequence;
            return this;
        }

        @kya
        public b setExcludedFromSurfaces(int i) {
            this.a.B = i;
            return this;
        }

        @kya
        public b setExtras(@kya PersistableBundle persistableBundle) {
            this.a.p = persistableBundle;
            return this;
        }

        @kya
        public b setIcon(IconCompat iconCompat) {
            this.a.i = iconCompat;
            return this;
        }

        @kya
        public b setIntent(@kya Intent intent) {
            return setIntents(new Intent[]{intent});
        }

        @kya
        public b setIntents(@kya Intent[] intentArr) {
            this.a.d = intentArr;
            return this;
        }

        @kya
        public b setIsConversation() {
            this.b = true;
            return this;
        }

        @kya
        public b setLocusId(@l1b p49 p49Var) {
            this.a.m = p49Var;
            return this;
        }

        @kya
        public b setLongLabel(@kya CharSequence charSequence) {
            this.a.g = charSequence;
            return this;
        }

        @kya
        @Deprecated
        public b setLongLived() {
            this.a.n = true;
            return this;
        }

        @kya
        public b setPerson(@kya Person person) {
            return setPersons(new Person[]{person});
        }

        @kya
        public b setPersons(@kya Person[] personArr) {
            this.a.k = personArr;
            return this;
        }

        @kya
        public b setRank(int i) {
            this.a.o = i;
            return this;
        }

        @kya
        public b setShortLabel(@kya CharSequence charSequence) {
            this.a.f = charSequence;
            return this;
        }

        @kya
        @nrf({"MissingGetterMatchingBuilder"})
        public b setSliceUri(@kya Uri uri) {
            this.e = uri;
            return this;
        }

        @kya
        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public b setTransientExtras(@kya Bundle bundle) {
            this.a.q = (Bundle) fqc.checkNotNull(bundle);
            return this;
        }

        @kya
        public b setLongLived(boolean z) {
            this.a.n = z;
            return this;
        }

        @kya
        @nrf({"MissingGetterMatchingBuilder"})
        public b addCapabilityBinding(@kya String str, @kya String str2, @kya List<String> list) {
            addCapabilityBinding(str);
            if (!list.isEmpty()) {
                if (this.d == null) {
                    this.d = new HashMap();
                }
                if (this.d.get(str) == null) {
                    this.d.put(str, new HashMap());
                }
                this.d.get(str).put(str2, list);
            }
            return this;
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public b(@kya ise iseVar) {
            ise iseVar2 = new ise();
            this.a = iseVar2;
            iseVar2.a = iseVar.a;
            iseVar2.b = iseVar.b;
            iseVar2.c = iseVar.c;
            Intent[] intentArr = iseVar.d;
            iseVar2.d = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            iseVar2.e = iseVar.e;
            iseVar2.f = iseVar.f;
            iseVar2.g = iseVar.g;
            iseVar2.h = iseVar.h;
            iseVar2.A = iseVar.A;
            iseVar2.i = iseVar.i;
            iseVar2.j = iseVar.j;
            iseVar2.s = iseVar.s;
            iseVar2.r = iseVar.r;
            iseVar2.t = iseVar.t;
            iseVar2.u = iseVar.u;
            iseVar2.v = iseVar.v;
            iseVar2.w = iseVar.w;
            iseVar2.x = iseVar.x;
            iseVar2.y = iseVar.y;
            iseVar2.m = iseVar.m;
            iseVar2.n = iseVar.n;
            iseVar2.z = iseVar.z;
            iseVar2.o = iseVar.o;
            Person[] personArr = iseVar.k;
            if (personArr != null) {
                iseVar2.k = (Person[]) Arrays.copyOf(personArr, personArr.length);
            }
            if (iseVar.l != null) {
                iseVar2.l = new HashSet(iseVar.l);
            }
            PersistableBundle persistableBundle = iseVar.p;
            if (persistableBundle != null) {
                iseVar2.p = persistableBundle;
            }
            iseVar2.B = iseVar.B;
        }

        @smd(25)
        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public b(@kya Context context, @kya ShortcutInfo shortcutInfo) {
            ise iseVar = new ise();
            this.a = iseVar;
            iseVar.a = context;
            iseVar.b = shortcutInfo.getId();
            iseVar.c = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            iseVar.d = (Intent[]) Arrays.copyOf(intents, intents.length);
            iseVar.e = shortcutInfo.getActivity();
            iseVar.f = shortcutInfo.getShortLabel();
            iseVar.g = shortcutInfo.getLongLabel();
            iseVar.h = shortcutInfo.getDisabledMessage();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                iseVar.A = shortcutInfo.getDisabledReason();
            } else {
                iseVar.A = shortcutInfo.isEnabled() ? 0 : 3;
            }
            iseVar.l = shortcutInfo.getCategories();
            iseVar.k = ise.e(shortcutInfo.getExtras());
            iseVar.s = shortcutInfo.getUserHandle();
            iseVar.r = shortcutInfo.getLastChangedTimestamp();
            if (i >= 30) {
                iseVar.t = shortcutInfo.isCached();
            }
            iseVar.u = shortcutInfo.isDynamic();
            iseVar.v = shortcutInfo.isPinned();
            iseVar.w = shortcutInfo.isDeclaredInManifest();
            iseVar.x = shortcutInfo.isImmutable();
            iseVar.y = shortcutInfo.isEnabled();
            iseVar.z = shortcutInfo.hasKeyFieldsOnly();
            iseVar.m = ise.c(shortcutInfo);
            iseVar.o = shortcutInfo.getRank();
            iseVar.p = shortcutInfo.getExtras();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @smd(25)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static List<ise> b(@kya Context context, @kya List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(context, it.next()).build());
        }
        return arrayList;
    }

    @smd(22)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    private PersistableBundle buildLegacyExtrasBundle() {
        if (this.p == null) {
            this.p = new PersistableBundle();
        }
        Person[] personArr = this.k;
        if (personArr != null && personArr.length > 0) {
            this.p.putInt(C, personArr.length);
            int i = 0;
            while (i < this.k.length) {
                PersistableBundle persistableBundle = this.p;
                StringBuilder sb = new StringBuilder();
                sb.append(D);
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.k[i].toPersistableBundle());
                i = i2;
            }
        }
        p49 p49Var = this.m;
        if (p49Var != null) {
            this.p.putString(E, p49Var.getId());
        }
        this.p.putBoolean(F, this.n);
        return this.p;
    }

    @smd(25)
    @l1b
    public static p49 c(@kya ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return getLocusIdFromExtra(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return p49.toLocusIdCompat(shortcutInfo.getLocusId());
    }

    @smd(25)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public static boolean d(@l1b PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(F)) {
            return false;
        }
        return persistableBundle.getBoolean(F);
    }

    @smd(25)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    @mkh
    public static Person[] e(@kya PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(C)) {
            return null;
        }
        int i = persistableBundle.getInt(C);
        Person[] personArr = new Person[i];
        int i2 = 0;
        while (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(D);
            int i3 = i2 + 1;
            sb.append(i3);
            personArr[i2] = Person.fromPersistableBundle(persistableBundle.getPersistableBundle(sb.toString()));
            i2 = i3;
        }
        return personArr;
    }

    @smd(25)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    private static p49 getLocusIdFromExtra(@l1b PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString(E)) == null) {
            return null;
        }
        return new p49(string);
    }

    public Intent a(Intent intent) {
        Intent[] intentArr = this.d;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f.toString());
        if (this.i != null) {
            Drawable activityIcon = null;
            if (this.j) {
                PackageManager packageManager = this.a.getPackageManager();
                ComponentName componentName = this.e;
                if (componentName != null) {
                    try {
                        activityIcon = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (activityIcon == null) {
                    activityIcon = this.a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.i.addToShortcutIntent(intent, activityIcon, this.a);
        }
        return intent;
    }

    @l1b
    public ComponentName getActivity() {
        return this.e;
    }

    @l1b
    public Set<String> getCategories() {
        return this.l;
    }

    @l1b
    public CharSequence getDisabledMessage() {
        return this.h;
    }

    public int getDisabledReason() {
        return this.A;
    }

    public int getExcludedFromSurfaces() {
        return this.B;
    }

    @l1b
    public PersistableBundle getExtras() {
        return this.p;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public IconCompat getIcon() {
        return this.i;
    }

    @kya
    public String getId() {
        return this.b;
    }

    @kya
    public Intent getIntent() {
        Intent[] intentArr = this.d;
        return intentArr[intentArr.length - 1];
    }

    @kya
    public Intent[] getIntents() {
        Intent[] intentArr = this.d;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    public long getLastChangedTimestamp() {
        return this.r;
    }

    @l1b
    public p49 getLocusId() {
        return this.m;
    }

    @l1b
    public CharSequence getLongLabel() {
        return this.g;
    }

    @kya
    public String getPackage() {
        return this.c;
    }

    public int getRank() {
        return this.o;
    }

    @kya
    public CharSequence getShortLabel() {
        return this.f;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public Bundle getTransientExtras() {
        return this.q;
    }

    @l1b
    public UserHandle getUserHandle() {
        return this.s;
    }

    public boolean hasKeyFieldsOnly() {
        return this.z;
    }

    public boolean isCached() {
        return this.t;
    }

    public boolean isDeclaredInManifest() {
        return this.w;
    }

    public boolean isDynamic() {
        return this.u;
    }

    public boolean isEnabled() {
        return this.y;
    }

    public boolean isExcludedFromSurfaces(int i) {
        return (i & this.B) != 0;
    }

    public boolean isImmutable() {
        return this.x;
    }

    public boolean isPinned() {
        return this.v;
    }

    @smd(25)
    public ShortcutInfo toShortcutInfo() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.a, this.b).setShortLabel(this.f).setIntents(this.d);
        IconCompat iconCompat = this.i;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.toIcon(this.a));
        }
        if (!TextUtils.isEmpty(this.g)) {
            intents.setLongLabel(this.g);
        }
        if (!TextUtils.isEmpty(this.h)) {
            intents.setDisabledMessage(this.h);
        }
        ComponentName componentName = this.e;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.l;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.o);
        PersistableBundle persistableBundle = this.p;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Person[] personArr = this.k;
            if (personArr != null && personArr.length > 0) {
                int length = personArr.length;
                android.app.Person[] personArr2 = new android.app.Person[length];
                for (int i = 0; i < length; i++) {
                    personArr2[i] = this.k[i].toAndroidPerson();
                }
                intents.setPersons(personArr2);
            }
            p49 p49Var = this.m;
            if (p49Var != null) {
                intents.setLocusId(p49Var.toLocusId());
            }
            intents.setLongLived(this.n);
        } else {
            intents.setExtras(buildLegacyExtrasBundle());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.a(intents, this.B);
        }
        return intents.build();
    }
}
