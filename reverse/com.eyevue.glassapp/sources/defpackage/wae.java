package defpackage;

import android.widget.SearchView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:onQueryTextFocusChange", method = "setOnQueryTextFocusChangeListener", type = SearchView.class), @r01(attribute = "android:onSearchClick", method = "setOnSearchClickListener", type = SearchView.class), @r01(attribute = "android:onClose", method = "setOnCloseListener", type = SearchView.class)})
@fpd({fpd.a.LIBRARY})
public class wae {

    public class a implements SearchView.OnQueryTextListener {
        public final /* synthetic */ d a;
        public final /* synthetic */ c b;

        public a(d dVar, c cVar) {
            this.a = dVar;
            this.b = cVar;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            c cVar = this.b;
            if (cVar != null) {
                return cVar.onQueryTextChange(str);
            }
            return false;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            d dVar = this.a;
            if (dVar != null) {
                return dVar.onQueryTextSubmit(str);
            }
            return false;
        }
    }

    public class b implements SearchView.OnSuggestionListener {
        public final /* synthetic */ f a;
        public final /* synthetic */ e b;

        public b(f fVar, e eVar) {
            this.a = fVar;
            this.b = eVar;
        }

        @Override // android.widget.SearchView.OnSuggestionListener
        public boolean onSuggestionClick(int i) {
            e eVar = this.b;
            if (eVar != null) {
                return eVar.onSuggestionClick(i);
            }
            return false;
        }

        @Override // android.widget.SearchView.OnSuggestionListener
        public boolean onSuggestionSelect(int i) {
            f fVar = this.a;
            if (fVar != null) {
                return fVar.onSuggestionSelect(i);
            }
            return false;
        }
    }

    @pxf(11)
    public interface c {
        boolean onQueryTextChange(String str);
    }

    @pxf(11)
    public interface d {
        boolean onQueryTextSubmit(String str);
    }

    @pxf(11)
    public interface e {
        boolean onSuggestionClick(int i);
    }

    @pxf(11)
    public interface f {
        boolean onSuggestionSelect(int i);
    }

    @l01(requireAll = false, value = {"android:onQueryTextSubmit", "android:onQueryTextChange"})
    public static void setOnQueryTextListener(SearchView searchView, d dVar, c cVar) {
        if (dVar == null && cVar == null) {
            searchView.setOnQueryTextListener(null);
        } else {
            searchView.setOnQueryTextListener(new a(dVar, cVar));
        }
    }

    @l01(requireAll = false, value = {"android:onSuggestionSelect", "android:onSuggestionClick"})
    public static void setOnSuggestListener(SearchView searchView, f fVar, e eVar) {
        if (fVar == null && eVar == null) {
            searchView.setOnSuggestionListener(null);
        } else {
            searchView.setOnSuggestionListener(new b(fVar, eVar));
        }
    }
}
