package com.eyevue.glassapp.view.photo;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.eyevue.glassapp.utils.photo.FileUtils;
import defpackage.ddf;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.si6;
import defpackage.t08;
import defpackage.t82;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nImageVideoFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageVideoFragmentAdapter.kt\ncom/eyevue/glassapp/view/photo/ImageVideoFragmentAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1755#2,3:101\n*S KotlinDebug\n*F\n+ 1 ImageVideoFragmentAdapter.kt\ncom/eyevue/glassapp/view/photo/ImageVideoFragmentAdapter\n*L\n81#1:101,3\n*E\n"})
public final class a extends si6 {

    @dza
    public static final C0237a n = new C0237a(null);
    public static final int o = 8;

    @dza
    public static final String p = "isVideo";

    @dza
    public static final String q = "url";

    @dza
    public static final String r = "position";

    @dza
    public final FragmentActivity l;

    @dza
    public List<String> m;

    /* JADX INFO: renamed from: com.eyevue.glassapp.view.photo.a$a, reason: collision with other inner class name */
    public static final class C0237a {
        public /* synthetic */ C0237a(oo3 oo3Var) {
            this();
        }

        private C0237a() {
        }
    }

    public /* synthetic */ a(FragmentActivity fragmentActivity, List list, int i, oo3 oo3Var) {
        this(fragmentActivity, (i & 2) != 0 ? t82.emptyList() : list);
    }

    @Override // defpackage.si6
    public boolean containsItem(long j) {
        List<String> list = this.m;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).hashCode() == j) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.si6
    @dza
    public Fragment createFragment(int i) {
        String str = this.m.get(i);
        Log.e("ltttt", "文件:" + str + "::::" + i);
        if (FileUtils.isVideoFile(str)) {
            return VideoFragment.j1.newInstance(str, i);
        }
        if (!FileUtils.isAudioFile(str)) {
            return ImageFragment.t1.newInstance(str, i);
        }
        AudioFragment audioFragmentNewInstance = AudioFragment.newInstance(str, i);
        t08.checkNotNull(audioFragmentNewInstance);
        return audioFragmentNewInstance;
    }

    @dza
    public final List<String> getData() {
        return this.m;
    }

    @k1b
    public final Fragment getFragmentAt(int i) {
        long itemId = getItemId(i);
        StringBuilder sb = new StringBuilder();
        sb.append('f');
        sb.append(itemId);
        return this.l.getSupportFragmentManager().findFragmentByTag(sb.toString());
    }

    @k1b
    public final String getItemAt(int i) {
        if (i < 0 || i >= this.m.size()) {
            return null;
        }
        return this.m.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.m.size();
    }

    @Override // defpackage.si6, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (i < 0 || i >= this.m.size()) {
            return -1L;
        }
        return this.m.get(i).hashCode();
    }

    public final void setNewList(@dza List<String> list) {
        t08.checkNotNullParameter(list, "newFiles");
        this.m = list;
        notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@dza FragmentActivity fragmentActivity, @dza List<String> list) {
        super(fragmentActivity);
        t08.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        t08.checkNotNullParameter(list, "files");
        this.l = fragmentActivity;
        this.m = list;
    }
}
