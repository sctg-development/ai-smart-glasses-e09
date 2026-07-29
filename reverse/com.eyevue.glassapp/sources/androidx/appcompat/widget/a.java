package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class a extends DataSetObservable {
    public static final Object A = new Object();
    public static final Map<String, a> B = new HashMap();
    public static final boolean n = false;
    public static final String o = "a";
    public static final String p = "historical-records";
    public static final String q = "historical-record";
    public static final String r = "activity";
    public static final String s = "time";
    public static final String t = "weight";
    public static final String u = "activity_choser_model_history.xml";
    public static final int v = 50;
    public static final int w = 5;
    public static final float x = 1.0f;
    public static final String y = ".xml";
    public static final int z = -1;
    public final Context d;
    public final String e;
    public Intent f;
    public f m;
    public final Object a = new Object();
    public final List<b> b = new ArrayList();
    public final List<e> c = new ArrayList();
    public c g = new d();
    public int h = 50;
    public boolean i = true;
    public boolean j = false;
    public boolean k = true;
    public boolean l = false;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0021a {
        void setActivityChooserModel(a aVar);
    }

    public static final class b implements Comparable<b> {
        public final ResolveInfo a;
        public float b;

        public b(ResolveInfo resolveInfo) {
            this.a = resolveInfo;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && Float.floatToIntBits(this.b) == Float.floatToIntBits(((b) obj).b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.a.toString() + "; weight:" + new BigDecimal(this.b) + "]";
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            return Float.floatToIntBits(bVar.b) - Float.floatToIntBits(this.b);
        }
    }

    public interface c {
        void sort(Intent intent, List<b> list, List<e> list2);
    }

    public static final class d implements c {
        public static final float b = 0.95f;
        public final Map<ComponentName, b> a = new HashMap();

        @Override // androidx.appcompat.widget.a.c
        public void sort(Intent intent, List<b> list, List<e> list2) {
            Map<ComponentName, b> map = this.a;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                b bVar = list.get(i);
                bVar.b = 0.0f;
                ActivityInfo activityInfo = bVar.a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), bVar);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                b bVar2 = map.get(eVar.a);
                if (bVar2 != null) {
                    bVar2.b += eVar.c * f;
                    f *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    public static final class e {
        public final ComponentName a;
        public final long b;
        public final float c;

        public e(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.a;
            if (componentName == null) {
                if (eVar.a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.a)) {
                return false;
            }
            return this.b == eVar.b && Float.floatToIntBits(this.c) == Float.floatToIntBits(eVar.c);
        }

        public int hashCode() {
            ComponentName componentName = this.a;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.b;
            return ((((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.c);
        }

        public String toString() {
            return "[; activity:" + this.a + "; time:" + this.b + "; weight:" + new BigDecimal(this.c) + "]";
        }

        public e(ComponentName componentName, long j, float f) {
            this.a = componentName;
            this.b = j;
            this.c = f;
        }
    }

    public interface f {
        boolean onChooseActivity(a aVar, Intent intent);
    }

    public final class g extends AsyncTask<Object, Void, Void> {
        public g() {
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0076 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = a.this.d.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, a.p);
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        e eVar = (e) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, a.q);
                        xmlSerializerNewSerializer.attribute(null, "activity", eVar.a.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, a.s, String.valueOf(eVar.b));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(eVar.c));
                        xmlSerializerNewSerializer.endTag(null, a.q);
                    }
                    xmlSerializerNewSerializer.endTag(null, a.p);
                    xmlSerializerNewSerializer.endDocument();
                } catch (IOException e) {
                    Log.e(a.o, "Error writing historical record file: " + a.this.e, e);
                } catch (IllegalStateException e2) {
                    Log.e(a.o, "Error writing historical record file: " + a.this.e, e2);
                } catch (IllegalArgumentException e3) {
                    Log.e(a.o, "Error writing historical record file: " + a.this.e, e3);
                } finally {
                    a.this.i = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException e4) {
                Log.e(a.o, "Error writing historical record file: " + str, e4);
                return null;
            }
        }
    }

    private a(Context context, String str) {
        this.d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(y)) {
            this.e = str;
            return;
        }
        this.e = str + y;
    }

    private boolean addHistoricalRecord(e eVar) {
        boolean zAdd = this.c.add(eVar);
        if (zAdd) {
            this.k = true;
            pruneExcessiveHistoricalRecordsIfNeeded();
            persistHistoricalDataIfNeeded();
            sortActivitiesIfNeeded();
            notifyChanged();
        }
        return zAdd;
    }

    private void ensureConsistentState() {
        boolean zLoadActivitiesIfNeeded = loadActivitiesIfNeeded() | readHistoricalDataIfNeeded();
        pruneExcessiveHistoricalRecordsIfNeeded();
        if (zLoadActivitiesIfNeeded) {
            sortActivitiesIfNeeded();
            notifyChanged();
        }
    }

    public static a get(Context context, String str) {
        a aVar;
        synchronized (A) {
            try {
                Map<String, a> map = B;
                aVar = map.get(str);
                if (aVar == null) {
                    aVar = new a(context, str);
                    map.put(str, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private boolean loadActivitiesIfNeeded() {
        if (!this.l || this.f == null) {
            return false;
        }
        this.l = false;
        this.b.clear();
        List<ResolveInfo> listQueryIntentActivities = this.d.getPackageManager().queryIntentActivities(this.f, 0);
        int size = listQueryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.b.add(new b(listQueryIntentActivities.get(i)));
        }
        return true;
    }

    private void persistHistoricalDataIfNeeded() {
        if (!this.j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.k) {
            this.k = false;
            if (TextUtils.isEmpty(this.e)) {
                return;
            }
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.c), this.e);
        }
    }

    private void pruneExcessiveHistoricalRecordsIfNeeded() {
        int size = this.c.size() - this.h;
        if (size <= 0) {
            return;
        }
        this.k = true;
        for (int i = 0; i < size; i++) {
            this.c.remove(0);
        }
    }

    private boolean readHistoricalDataIfNeeded() {
        if (!this.i || !this.k || TextUtils.isEmpty(this.e)) {
            return false;
        }
        this.i = false;
        this.j = true;
        readHistoricalDataImpl();
        return true;
    }

    private void readHistoricalDataImpl() {
        FileInputStream fileInputStreamOpenFileInput;
        try {
            try {
                fileInputStreamOpenFileInput = this.d.openFileInput(this.e);
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!p.equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List<e> list = this.c;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                break;
                            } else {
                                return;
                            }
                        } else if (next2 != 3 && next2 != 4) {
                            if (!q.equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new e(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, s)), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException e2) {
                    Log.e(o, "Error reading historical recrod file: " + this.e, e2);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                } catch (XmlPullParserException e3) {
                    Log.e(o, "Error reading historical recrod file: " + this.e, e3);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                }
            } catch (FileNotFoundException unused2) {
            }
        } catch (Throwable th) {
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    private boolean sortActivitiesIfNeeded() {
        if (this.g == null || this.f == null || this.b.isEmpty() || this.c.isEmpty()) {
            return false;
        }
        this.g.sort(this.f, this.b, Collections.unmodifiableList(this.c));
        return true;
    }

    public Intent chooseActivity(int i) {
        synchronized (this.a) {
            try {
                if (this.f == null) {
                    return null;
                }
                ensureConsistentState();
                ActivityInfo activityInfo = this.b.get(i).a.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f);
                intent.setComponent(componentName);
                if (this.m != null) {
                    if (this.m.onChooseActivity(this, new Intent(intent))) {
                        return null;
                    }
                }
                addHistoricalRecord(new e(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo getActivity(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.a) {
            ensureConsistentState();
            resolveInfo = this.b.get(i).a;
        }
        return resolveInfo;
    }

    public int getActivityCount() {
        int size;
        synchronized (this.a) {
            ensureConsistentState();
            size = this.b.size();
        }
        return size;
    }

    public int getActivityIndex(ResolveInfo resolveInfo) {
        synchronized (this.a) {
            try {
                ensureConsistentState();
                List<b> list = this.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (list.get(i).a == resolveInfo) {
                        return i;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo getDefaultActivity() {
        synchronized (this.a) {
            try {
                ensureConsistentState();
                if (this.b.isEmpty()) {
                    return null;
                }
                return this.b.get(0).a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getHistoryMaxSize() {
        int i;
        synchronized (this.a) {
            i = this.h;
        }
        return i;
    }

    public int getHistorySize() {
        int size;
        synchronized (this.a) {
            ensureConsistentState();
            size = this.c.size();
        }
        return size;
    }

    public Intent getIntent() {
        Intent intent;
        synchronized (this.a) {
            intent = this.f;
        }
        return intent;
    }

    public void setActivitySorter(c cVar) {
        synchronized (this.a) {
            try {
                if (this.g == cVar) {
                    return;
                }
                this.g = cVar;
                if (sortActivitiesIfNeeded()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setDefaultActivity(int i) {
        synchronized (this.a) {
            try {
                ensureConsistentState();
                b bVar = this.b.get(i);
                b bVar2 = this.b.get(0);
                float f2 = bVar2 != null ? (bVar2.b - bVar.b) + 5.0f : 1.0f;
                ActivityInfo activityInfo = bVar.a.activityInfo;
                addHistoricalRecord(new e(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setHistoryMaxSize(int i) {
        synchronized (this.a) {
            try {
                if (this.h == i) {
                    return;
                }
                this.h = i;
                pruneExcessiveHistoricalRecordsIfNeeded();
                if (sortActivitiesIfNeeded()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setIntent(Intent intent) {
        synchronized (this.a) {
            try {
                if (this.f == intent) {
                    return;
                }
                this.f = intent;
                this.l = true;
                ensureConsistentState();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setOnChooseActivityListener(f fVar) {
        synchronized (this.a) {
            this.m = fVar;
        }
    }
}
