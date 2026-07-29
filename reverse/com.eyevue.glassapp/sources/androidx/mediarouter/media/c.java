package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.fpd;
import defpackage.nrf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final String d = "id";
    public static final String e = "groupMemberIds";
    public static final String f = "name";
    public static final String g = "status";
    public static final String h = "iconUri";
    public static final String i = "enabled";
    public static final String j = "isDynamicGroupRoute";
    public static final String k = "connecting";
    public static final String l = "connectionState";
    public static final String m = "controlFilters";
    public static final String n = "playbackType";
    public static final String o = "playbackStream";
    public static final String p = "deviceType";
    public static final String q = "volume";
    public static final String r = "volumeMax";
    public static final String s = "volumeHandling";
    public static final String t = "presentationDisplayId";
    public static final String u = "extras";
    public static final String v = "canDisconnect";
    public static final String w = "settingsIntent";
    public static final String x = "minClientVersion";
    public static final String y = "maxClientVersion";
    public final Bundle a;
    public List<String> b;
    public List<IntentFilter> c;

    public c(Bundle bundle) {
        this.a = bundle;
    }

    public static c fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new c(bundle);
        }
        return null;
    }

    public void a() {
        if (this.c == null) {
            ArrayList parcelableArrayList = this.a.getParcelableArrayList(m);
            this.c = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.c = Collections.emptyList();
            }
        }
    }

    public Bundle asBundle() {
        return this.a;
    }

    public void b() {
        if (this.b == null) {
            ArrayList<String> stringArrayList = this.a.getStringArrayList(e);
            this.b = stringArrayList;
            if (stringArrayList == null) {
                this.b = Collections.emptyList();
            }
        }
    }

    public boolean canDisconnectAndKeepPlaying() {
        return this.a.getBoolean(v, false);
    }

    public int getConnectionState() {
        return this.a.getInt(l, 0);
    }

    public List<IntentFilter> getControlFilters() {
        a();
        return this.c;
    }

    public String getDescription() {
        return this.a.getString("status");
    }

    public int getDeviceType() {
        return this.a.getInt(p);
    }

    public Bundle getExtras() {
        return this.a.getBundle("extras");
    }

    @fpd({fpd.a.LIBRARY})
    public List<String> getGroupMemberIds() {
        b();
        return this.b;
    }

    public Uri getIconUri() {
        String string = this.a.getString(h);
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    public String getId() {
        return this.a.getString("id");
    }

    @fpd({fpd.a.LIBRARY})
    public int getMaxClientVersion() {
        return this.a.getInt(y, Integer.MAX_VALUE);
    }

    @fpd({fpd.a.LIBRARY})
    public int getMinClientVersion() {
        return this.a.getInt(x, 1);
    }

    public String getName() {
        return this.a.getString("name");
    }

    public int getPlaybackStream() {
        return this.a.getInt(o, -1);
    }

    public int getPlaybackType() {
        return this.a.getInt(n, 1);
    }

    public int getPresentationDisplayId() {
        return this.a.getInt(t, -1);
    }

    public IntentSender getSettingsActivity() {
        return (IntentSender) this.a.getParcelable(w);
    }

    public int getVolume() {
        return this.a.getInt("volume");
    }

    public int getVolumeHandling() {
        return this.a.getInt(s, 0);
    }

    public int getVolumeMax() {
        return this.a.getInt(r);
    }

    @Deprecated
    public boolean isConnecting() {
        return this.a.getBoolean(k, false);
    }

    public boolean isDynamicGroupRoute() {
        return this.a.getBoolean(j, false);
    }

    public boolean isEnabled() {
        return this.a.getBoolean(i, true);
    }

    public boolean isValid() {
        a();
        return (TextUtils.isEmpty(getId()) || TextUtils.isEmpty(getName()) || this.c.contains(null)) ? false : true;
    }

    public String toString() {
        return "MediaRouteDescriptor{ id=" + getId() + ", groupMemberIds=" + getGroupMemberIds() + ", name=" + getName() + ", description=" + getDescription() + ", iconUri=" + getIconUri() + ", isEnabled=" + isEnabled() + ", connectionState=" + getConnectionState() + ", controlFilters=" + Arrays.toString(getControlFilters().toArray()) + ", playbackType=" + getPlaybackType() + ", playbackStream=" + getPlaybackStream() + ", deviceType=" + getDeviceType() + ", volume=" + getVolume() + ", volumeMax=" + getVolumeMax() + ", volumeHandling=" + getVolumeHandling() + ", presentationDisplayId=" + getPresentationDisplayId() + ", extras=" + getExtras() + ", isValid=" + isValid() + ", minClientVersion=" + getMinClientVersion() + ", maxClientVersion=" + getMaxClientVersion() + " }";
    }

    public static final class a {
        public final Bundle a;
        public ArrayList<String> b;
        public ArrayList<IntentFilter> c;

        public a(String str, String str2) {
            this.a = new Bundle();
            setId(str);
            setName(str2);
        }

        public a addControlFilter(IntentFilter intentFilter) {
            if (intentFilter == null) {
                throw new IllegalArgumentException("filter must not be null");
            }
            if (this.c == null) {
                this.c = new ArrayList<>();
            }
            if (!this.c.contains(intentFilter)) {
                this.c.add(intentFilter);
            }
            return this;
        }

        public a addControlFilters(Collection<IntentFilter> collection) {
            if (collection == null) {
                throw new IllegalArgumentException("filters must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator<IntentFilter> it = collection.iterator();
                while (it.hasNext()) {
                    addControlFilter(it.next());
                }
            }
            return this;
        }

        @fpd({fpd.a.LIBRARY})
        public a addGroupMemberId(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("groupMemberId must not be empty");
            }
            if (this.b == null) {
                this.b = new ArrayList<>();
            }
            if (!this.b.contains(str)) {
                this.b.add(str);
            }
            return this;
        }

        @fpd({fpd.a.LIBRARY})
        public a addGroupMemberIds(Collection<String> collection) {
            if (collection == null) {
                throw new IllegalArgumentException("groupMemberIds must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator<String> it = collection.iterator();
                while (it.hasNext()) {
                    addGroupMemberId(it.next());
                }
            }
            return this;
        }

        @nrf({"UnknownNullness"})
        public c build() {
            ArrayList<IntentFilter> arrayList = this.c;
            if (arrayList != null) {
                this.a.putParcelableArrayList(c.m, arrayList);
            }
            ArrayList<String> arrayList2 = this.b;
            if (arrayList2 != null) {
                this.a.putStringArrayList(c.e, arrayList2);
            }
            return new c(this.a);
        }

        @fpd({fpd.a.LIBRARY})
        public a clearGroupMemberIds() {
            ArrayList<String> arrayList = this.b;
            if (arrayList == null) {
                this.b = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            return this;
        }

        @fpd({fpd.a.LIBRARY})
        public a removeGroupMemberId(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("memberRouteId must not be empty");
            }
            ArrayList<String> arrayList = this.b;
            if (arrayList != null) {
                arrayList.remove(str);
            }
            return this;
        }

        public a setCanDisconnect(boolean z) {
            this.a.putBoolean(c.v, z);
            return this;
        }

        @Deprecated
        public a setConnecting(boolean z) {
            this.a.putBoolean(c.k, z);
            return this;
        }

        public a setConnectionState(int i) {
            this.a.putInt(c.l, i);
            return this;
        }

        public a setDescription(String str) {
            this.a.putString("status", str);
            return this;
        }

        public a setDeviceType(int i) {
            this.a.putInt(c.p, i);
            return this;
        }

        public a setEnabled(boolean z) {
            this.a.putBoolean(c.i, z);
            return this;
        }

        public a setExtras(Bundle bundle) {
            this.a.putBundle("extras", bundle);
            return this;
        }

        public a setIconUri(Uri uri) {
            if (uri == null) {
                throw new IllegalArgumentException("iconUri must not be null");
            }
            this.a.putString(c.h, uri.toString());
            return this;
        }

        public a setId(String str) {
            this.a.putString("id", str);
            return this;
        }

        public a setIsDynamicGroupRoute(boolean z) {
            this.a.putBoolean(c.j, z);
            return this;
        }

        @fpd({fpd.a.LIBRARY})
        public a setMaxClientVersion(int i) {
            this.a.putInt(c.y, i);
            return this;
        }

        @fpd({fpd.a.LIBRARY})
        public a setMinClientVersion(int i) {
            this.a.putInt(c.x, i);
            return this;
        }

        public a setName(String str) {
            this.a.putString("name", str);
            return this;
        }

        public a setPlaybackStream(int i) {
            this.a.putInt(c.o, i);
            return this;
        }

        public a setPlaybackType(int i) {
            this.a.putInt(c.n, i);
            return this;
        }

        public a setPresentationDisplayId(int i) {
            this.a.putInt(c.t, i);
            return this;
        }

        public a setSettingsActivity(IntentSender intentSender) {
            this.a.putParcelable(c.w, intentSender);
            return this;
        }

        public a setVolume(int i) {
            this.a.putInt("volume", i);
            return this;
        }

        public a setVolumeHandling(int i) {
            this.a.putInt(c.s, i);
            return this;
        }

        public a setVolumeMax(int i) {
            this.a.putInt(c.r, i);
            return this;
        }

        public a(c cVar) {
            if (cVar != null) {
                this.a = new Bundle(cVar.a);
                if (!cVar.getGroupMemberIds().isEmpty()) {
                    this.b = new ArrayList<>(cVar.getGroupMemberIds());
                }
                if (cVar.getControlFilters().isEmpty()) {
                    return;
                }
                this.c = new ArrayList<>(cVar.c);
                return;
            }
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }
}
