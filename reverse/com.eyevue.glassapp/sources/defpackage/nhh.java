package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/ViewModelKt\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n36#2,2:229\n23#3:231\n1#4:232\n*S KotlinDebug\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/ViewModelKt\n*L\n222#1:229,2\n222#1:231\n*E\n"})
public final class nhh {

    @dza
    public static final ftf a = new ftf();

    @dza
    public static final r13 getViewModelScope(@dza jhh jhhVar) {
        e32 e32VarCreateViewModelScope;
        t08.checkNotNullParameter(jhhVar, "<this>");
        synchronized (a) {
            e32VarCreateViewModelScope = (e32) jhhVar.getCloseable(f32.a);
            if (e32VarCreateViewModelScope == null) {
                e32VarCreateViewModelScope = f32.createViewModelScope();
                jhhVar.addCloseable(f32.a, e32VarCreateViewModelScope);
            }
        }
        return e32VarCreateViewModelScope;
    }
}
