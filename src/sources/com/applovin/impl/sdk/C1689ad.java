package com.applovin.impl.sdk;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.impl.mediation.p077b.AbstractC1565e;
import com.applovin.impl.mediation.p077b.C1562b;
import com.applovin.impl.mediation.p077b.C1564d;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.sdk.ad */
/* loaded from: classes.dex */
public class C1689ad {
    private final Runnable aFN;
    private final WeakReference<View> aFO;
    private final long aFP;
    private int aFS;
    private float aFT;
    private float aFU;
    private long aFV;
    private final ViewTreeObserver.OnPreDrawListener auZ;
    private final C1820x logger;

    /* renamed from: rT */
    private final Object f5610rT = new Object();
    private final Rect aFM = new Rect();
    private WeakReference<ViewTreeObserver> aFQ = new WeakReference<>(null);
    private WeakReference<View> aFR = new WeakReference<>(null);
    private long startTimeMillis = Long.MIN_VALUE;
    private final Handler auW = new Handler(Looper.getMainLooper());

    /* renamed from: com.applovin.impl.sdk.ad$a */
    public interface a {
        void onLogVisibilityImpression();
    }

    public C1689ad(final View view, C1760n c1760n, a aVar) {
        this.logger = c1760n.m9105BN();
        this.aFP = ((Long) c1760n.m9165a(C1709b.aMD)).longValue();
        this.aFO = new WeakReference<>(view);
        final WeakReference weakReference = new WeakReference(aVar);
        this.aFN = new Runnable() { // from class: com.applovin.impl.sdk.ad$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1689ad.this.m8498c(weakReference);
            }
        };
        this.auZ = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.sdk.ad$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean m8499h;
                m8499h = C1689ad.this.m8499h(view);
                return m8499h;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8498c(WeakReference weakReference) {
        View view = this.aFO.get();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View view2 = this.aFR.get();
        if (viewGroup == null || view2 == null) {
            return;
        }
        if (m8497b(viewGroup, view2)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
            }
            m8503Fw();
            a aVar = (a) weakReference.get();
            if (aVar != null) {
                aVar.onLogVisibilityImpression();
                return;
            }
            return;
        }
        m8502yQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ boolean m8499h(View view) {
        m8502yQ();
        m8501w(view);
        return true;
    }

    /* renamed from: b */
    public void m8505b(AbstractC1565e abstractC1565e) {
        View m7455yl;
        if (abstractC1565e instanceof C1562b) {
            m7455yl = abstractC1565e.getAdView();
        } else if (!(abstractC1565e instanceof C1564d)) {
            return;
        } else {
            m7455yl = ((C1564d) abstractC1565e).m7455yl();
        }
        m8504a(abstractC1565e.m7463yt(), abstractC1565e.m7464yu(), abstractC1565e.m7465yv(), abstractC1565e.m7467yx(), m7455yl);
    }

    /* renamed from: a */
    public void m8504a(int i2, float f2, float f3, long j2, View view) {
        synchronized (this.f5610rT) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("VisibilityTracker", "Tracking visibility for " + view);
            }
            m8503Fw();
            WeakReference<View> weakReference = new WeakReference<>(view);
            this.aFR = weakReference;
            this.aFS = i2;
            this.aFT = f2;
            this.aFU = f3;
            this.aFV = j2;
            m8500v(weakReference.get());
        }
    }

    /* renamed from: Fw */
    public void m8503Fw() {
        synchronized (this.f5610rT) {
            this.auW.removeMessages(0);
            m8501w(this.aFO.get());
            this.startTimeMillis = Long.MIN_VALUE;
            this.aFR.clear();
        }
    }

    /* renamed from: v */
    private void m8500v(View view) {
        View m9870A = AbstractC1812u.m9870A(this.aFO.get());
        if (m9870A == null) {
            m9870A = AbstractC1812u.m9870A(view);
        }
        if (m9870A == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("VisibilityTracker", "Unable to set view tree observer due to no root view.");
                return;
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = m9870A.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
            }
        } else {
            this.aFQ = new WeakReference<>(viewTreeObserver);
            viewTreeObserver.addOnPreDrawListener(this.auZ);
        }
    }

    /* renamed from: yQ */
    private void m8502yQ() {
        this.auW.postDelayed(this.aFN, this.aFP);
    }

    /* renamed from: a */
    private boolean m8496a(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || !view2.getGlobalVisibleRect(this.aFM)) {
            return false;
        }
        long pxToDp = AppLovinSdkUtils.pxToDp(view2.getContext(), this.aFM.width()) * AppLovinSdkUtils.pxToDp(view2.getContext(), this.aFM.height());
        if (pxToDp < this.aFS) {
            return false;
        }
        if ((pxToDp / (AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getWidth()) * AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getHeight()))) * 100.0f < this.aFT) {
            return false;
        }
        return (((float) ((long) (this.aFM.width() * this.aFM.height()))) / ((float) ((long) (view2.getWidth() * view2.getHeight())))) * 100.0f >= this.aFU;
    }

    /* renamed from: b */
    private boolean m8497b(View view, View view2) {
        if (!m8496a(view, view2)) {
            return false;
        }
        if (this.startTimeMillis == Long.MIN_VALUE) {
            this.startTimeMillis = SystemClock.uptimeMillis();
        }
        return SystemClock.uptimeMillis() - this.startTimeMillis >= this.aFV;
    }

    /* renamed from: w */
    private void m8501w(View view) {
        ViewTreeObserver viewTreeObserver = this.aFQ.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.auZ);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.auZ);
            } else if (C1820x.m10022Fn()) {
                this.logger.m10033f("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (C1820x.m10022Fn()) {
            this.logger.m10033f("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.aFQ.clear();
    }
}
