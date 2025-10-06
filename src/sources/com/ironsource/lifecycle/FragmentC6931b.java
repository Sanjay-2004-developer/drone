package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* renamed from: com.ironsource.lifecycle.b */
/* loaded from: classes3.dex */
public class FragmentC6931b extends Fragment {

    /* renamed from: b */
    private static final String f14964b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* renamed from: a */
    private a f14965a;

    /* renamed from: com.ironsource.lifecycle.b$a */
    interface a {
        /* renamed from: a */
        void mo20722a(Activity activity);

        /* renamed from: b */
        void mo20723b(Activity activity);

        void onResume(Activity activity);
    }

    /* renamed from: a */
    static FragmentC6931b m20716a(Activity activity) {
        return (FragmentC6931b) activity.getFragmentManager().findFragmentByTag(f14964b);
    }

    /* renamed from: a */
    private void m20717a(a aVar) {
        if (aVar != null) {
            aVar.mo20723b(getActivity());
        }
    }

    /* renamed from: b */
    static void m20718b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f14964b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new FragmentC6931b(), f14964b).commit();
        fragmentManager.executePendingTransactions();
    }

    /* renamed from: b */
    private void m20719b(a aVar) {
        if (aVar != null) {
            aVar.onResume(getActivity());
        }
    }

    /* renamed from: c */
    private void m20720c(a aVar) {
        if (aVar != null) {
            aVar.mo20722a(getActivity());
        }
    }

    /* renamed from: d */
    void m20721d(a aVar) {
        this.f14965a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m20717a(this.f14965a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14965a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m20719b(this.f14965a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m20720c(this.f14965a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
