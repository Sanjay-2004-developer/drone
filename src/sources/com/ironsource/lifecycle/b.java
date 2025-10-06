package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* loaded from: classes3.dex */
public class b extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    private static final String f9071b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* renamed from: a, reason: collision with root package name */
    private a f9072a;

    interface a {
        void a(Activity activity);

        void b(Activity activity);

        void onResume(Activity activity);
    }

    static b a(Activity activity) {
        return (b) activity.getFragmentManager().findFragmentByTag(f9071b);
    }

    private void a(a aVar) {
        if (aVar != null) {
            aVar.b(getActivity());
        }
    }

    static void b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f9071b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new b(), f9071b).commit();
        fragmentManager.executePendingTransactions();
    }

    private void b(a aVar) {
        if (aVar != null) {
            aVar.onResume(getActivity());
        }
    }

    private void c(a aVar) {
        if (aVar != null) {
            aVar.a(getActivity());
        }
    }

    void d(a aVar) {
        this.f9072a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(this.f9072a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f9072a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        b(this.f9072a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        c(this.f9072a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
