package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.an;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ImpressionTracker.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<ViewTreeObserver> f14782a;

    /* renamed from: b, reason: collision with root package name */
    private List<View> f14783b;

    /* renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f14784c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC0274a f14785d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f14786e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14787f;

    /* renamed from: g, reason: collision with root package name */
    private int f14788g;

    /* compiled from: ImpressionTracker.java */
    /* renamed from: com.mbridge.msdk.mbnative.controller.a$a, reason: collision with other inner class name */
    public interface InterfaceC0274a {
        void a(ArrayList<View> arrayList, ArrayList<View> arrayList2);
    }

    public a(List<View> list, InterfaceC0274a interfaceC0274a, Handler handler, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f14783b = arrayList;
        this.f14784c = null;
        this.f14785d = interfaceC0274a;
        this.f14786e = handler;
        this.f14788g = i2;
        if (list != null) {
            this.f14783b = list;
        } else {
            arrayList.clear();
        }
        try {
            b();
        } catch (Throwable th) {
            aa.b("ImpressionTracker", th.getMessage(), th);
        }
        try {
            this.f14784c = new ViewTreeObserver.OnPreDrawListener() { // from class: com.mbridge.msdk.mbnative.controller.a.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    a.this.b();
                    return true;
                }
            };
        } catch (Throwable th2) {
            aa.b("ImpressionTracker", th2.getMessage(), th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f14787f) {
            return;
        }
        Handler handler = this.f14786e;
        if (handler != null) {
            if (this.f14788g == 1) {
                c();
            } else {
                handler.postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbnative.controller.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.c();
                    }
                }, 100L);
            }
        }
        this.f14787f = true;
    }

    public final void a(View view) {
        final View view2;
        View view3;
        if (view != null) {
            view2 = d.a(view.getContext(), view);
            this.f14783b.add(view);
        } else {
            List<View> list = this.f14783b;
            view2 = null;
            if (list != null && list.size() > 0) {
                for (int i2 = 0; i2 < this.f14783b.size() && ((view3 = this.f14783b.get(i2)) == null || (view2 = d.a(view3.getContext(), view3)) == null); i2++) {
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
                    a.this.f14782a = new WeakReference(viewTreeObserver);
                    if (a.this.f14784c != null) {
                        viewTreeObserver.addOnPreDrawListener(a.this.f14784c);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            this.f14787f = false;
            List<View> list = this.f14783b;
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList<View> arrayList = new ArrayList<>();
            ArrayList<View> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < this.f14783b.size(); i2++) {
                View view = this.f14783b.get(i2);
                if (b(view)) {
                    arrayList.add(view);
                } else {
                    arrayList2.add(view);
                }
            }
            InterfaceC0274a interfaceC0274a = this.f14785d;
            if (interfaceC0274a != null) {
                interfaceC0274a.a(arrayList, arrayList2);
            }
            if (arrayList.size() > 0) {
                a();
            }
            arrayList.clear();
            arrayList2.clear();
        } catch (Exception unused) {
        }
    }

    private boolean b(View view) {
        return !an.a(view, this.f14788g);
    }

    public final void a() {
        try {
            this.f14787f = false;
            WeakReference<ViewTreeObserver> weakReference = this.f14782a;
            if (weakReference != null && weakReference.get() != null) {
                ViewTreeObserver viewTreeObserver = this.f14782a.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f14784c);
                }
                this.f14782a.clear();
            }
            this.f14785d = null;
            this.f14784c = null;
            List<View> list = this.f14783b;
            if (list != null) {
                list.clear();
            }
            this.f14783b = null;
        } catch (Throwable unused) {
        }
    }
}
