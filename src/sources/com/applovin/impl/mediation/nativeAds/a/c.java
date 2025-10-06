package com.applovin.impl.mediation.nativeAds.a;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class c {
    private final WeakHashMap<View, Integer> auU = new WeakHashMap<>();
    private final Object auV = new Object();
    private final Handler auW = new Handler();
    private boolean auX = false;
    private final WeakReference<View> auY;
    private final ViewTreeObserver.OnPreDrawListener auZ;
    private a ava;

    public interface a {
        void S(int i2, int i3);
    }

    public c(View view) {
        this.auY = new WeakReference<>(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.mediation.nativeAds.a.c$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    boolean yS;
                    yS = c.this.yS();
                    return yS;
                }
            };
            this.auZ = onPreDrawListener;
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            return;
        }
        this.auZ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean yS() {
        yQ();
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

    public void a(a aVar) {
        this.ava = aVar;
    }

    public void a(View view, int i2) {
        synchronized (this.auV) {
            this.auU.put(view, Integer.valueOf(i2));
            yQ();
        }
    }

    public void k(View view) {
        synchronized (this.auV) {
            this.auU.remove(view);
        }
    }

    private void yQ() {
        if (this.auX) {
            return;
        }
        this.auX = true;
        this.auW.postDelayed(new Runnable() { // from class: com.applovin.impl.mediation.nativeAds.a.c$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                c.this.yR();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yR() {
        synchronized (this.auV) {
            this.auX = false;
            int i2 = -1;
            int i3 = -1;
            for (Map.Entry<View, Integer> entry : this.auU.entrySet()) {
                if (t(entry.getKey())) {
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
                aVar.S(i2, i3);
            }
        }
    }

    private boolean t(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }
}
