package com.applovin.impl.mediation.nativeAds.p097a;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.applovin.impl.mediation.nativeAds.a.c */
/* loaded from: classes.dex */
public class C1644c {
    private final WeakHashMap<View, Integer> auU = new WeakHashMap<>();
    private final Object auV = new Object();
    private final Handler auW = new Handler();
    private boolean auX = false;
    private final WeakReference<View> auY;
    private final ViewTreeObserver.OnPreDrawListener auZ;
    private a ava;

    /* renamed from: com.applovin.impl.mediation.nativeAds.a.c$a */
    public interface a {
        /* renamed from: S */
        void mo8241S(int i2, int i3);
    }

    public C1644c(View view) {
        this.auY = new WeakReference<>(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.mediation.nativeAds.a.c$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    boolean m8237yS;
                    m8237yS = C1644c.this.m8237yS();
                    return m8237yS;
                }
            };
            this.auZ = onPreDrawListener;
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            return;
        }
        this.auZ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yS */
    public /* synthetic */ boolean m8237yS() {
        m8235yQ();
        return true;
    }

    public void destroy() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.ava = null;
        View view = this.auY.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.auZ) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.auY.clear();
        }
    }

    /* renamed from: a */
    public void m8239a(a aVar) {
        this.ava = aVar;
    }

    /* renamed from: a */
    public void m8238a(View view, int i2) {
        synchronized (this.auV) {
            this.auU.put(view, Integer.valueOf(i2));
            m8235yQ();
        }
    }

    /* renamed from: k */
    public void m8240k(View view) {
        synchronized (this.auV) {
            this.auU.remove(view);
        }
    }

    /* renamed from: yQ */
    private void m8235yQ() {
        if (this.auX) {
            return;
        }
        this.auX = true;
        this.auW.postDelayed(new Runnable() { // from class: com.applovin.impl.mediation.nativeAds.a.c$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1644c.this.m8236yR();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yR */
    public /* synthetic */ void m8236yR() {
        synchronized (this.auV) {
            this.auX = false;
            int i2 = -1;
            int i3 = -1;
            for (Map.Entry<View, Integer> entry : this.auU.entrySet()) {
                if (m8234t(entry.getKey())) {
                    Integer value = entry.getValue();
                    if (i2 == -1 && i3 == -1) {
                        i2 = value.intValue();
                        i3 = value.intValue();
                    } else {
                        i2 = Math.min(i2, entry.getValue().intValue());
                        i3 = Math.max(i3, entry.getValue().intValue());
                    }
                }
            }
            a aVar = this.ava;
            if (aVar != null) {
                aVar.mo8241S(i2, i3);
            }
        }
    }

    /* renamed from: t */
    private boolean m8234t(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
