package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7725an;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ImpressionTracker.java */
/* renamed from: com.mbridge.msdk.mbnative.controller.a */
/* loaded from: classes3.dex */
public final class C7846a {

    /* renamed from: a */
    private WeakReference<ViewTreeObserver> f21761a;

    /* renamed from: b */
    private List<View> f21762b;

    /* renamed from: c */
    private ViewTreeObserver.OnPreDrawListener f21763c;

    /* renamed from: d */
    private a f21764d;

    /* renamed from: e */
    private Handler f21765e;

    /* renamed from: f */
    private boolean f21766f;

    /* renamed from: g */
    private int f21767g;

    /* compiled from: ImpressionTracker.java */
    /* renamed from: com.mbridge.msdk.mbnative.controller.a$a */
    public interface a {
        /* renamed from: a */
        void mo26914a(ArrayList<View> arrayList, ArrayList<View> arrayList2);
    }

    public C7846a(List<View> list, a aVar, Handler handler, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f21762b = arrayList;
        this.f21763c = null;
        this.f21764d = aVar;
        this.f21765e = handler;
        this.f21767g = i2;
        if (list != null) {
            this.f21762b = list;
        } else {
            arrayList.clear();
        }
        try {
            m26923b();
        } catch (Throwable th) {
            C7712aa.m26196b("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.f21763c = new ViewTreeObserver.OnPreDrawListener() { // from class: com.mbridge.msdk.mbnative.controller.a.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    C7846a.this.m26923b();
                    return true;
                }
            };
        } catch (Throwable th2) {
            C7712aa.m26196b("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26923b() {
        if (this.f21766f) {
            return;
        }
        Handler handler = this.f21765e;
        if (handler != null) {
            if (this.f21767g == 1) {
                m26927c();
            } else {
                handler.postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7846a.this.m26927c();
                    }
                }, 100L);
            }
        }
        this.f21766f = true;
    }

    /* renamed from: a */
    public final void m26929a(View view) {
        final View view2;
        View view3;
        if (view != null) {
            view2 = C7849d.m26975a(view.getContext(), view);
            this.f21762b.add(view);
        } else {
            List<View> list = this.f21762b;
            view2 = null;
            if (list != null && list.size() > 0) {
                for (int i2 = 0; i2 < this.f21762b.size() && ((view3 = this.f21762b.get(i2)) == null || (view2 = C7849d.m26975a(view3.getContext(), view3)) == null); i2++) {
                }
            }
        }
        if (view2 == null) {
            return;
        }
        view2.post(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.a.3
            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                if (viewTreeObserver == null || viewTreeObserver.isAlive()) {
                    C7846a.this.f21761a = new WeakReference(viewTreeObserver);
                    if (C7846a.this.f21763c != null) {
                        viewTreeObserver.addOnPreDrawListener(C7846a.this.f21763c);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m26927c() {
        try {
            this.f21766f = false;
            List<View> list = this.f21762b;
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < this.f21762b.size(); i2++) {
                View view = this.f21762b.get(i2);
                if (m26925b(view)) {
                    arrayList.add(view);
                } else {
                    arrayList2.add(view);
                }
            }
            a aVar = this.f21764d;
            if (aVar != null) {
                aVar.mo26914a(arrayList, arrayList2);
            }
            if (arrayList.size() > 0) {
                m26928a();
            }
            arrayList.clear();
            arrayList2.clear();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private boolean m26925b(View view) {
        return !C7725an.m26334a(view, this.f21767g);
    }

    /* renamed from: a */
    public final void m26928a() {
        try {
            this.f21766f = false;
            WeakReference<ViewTreeObserver> weakReference = this.f21761a;
            if (weakReference != null && weakReference.get() != null) {
                ViewTreeObserver viewTreeObserver = this.f21761a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f21763c);
                }
                this.f21761a.clear();
            }
            this.f21764d = null;
            this.f21763c = null;
            List<View> list = this.f21762b;
            if (list != null) {
                list.clear();
            }
            this.f21762b = null;
        } catch (Throwable unused) {
        }
    }
}
