package com.applovin.impl.sdk;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.sdk.j */
/* loaded from: classes.dex */
public class C1756j {

    /* renamed from: GH */
    private HandlerThread f5620GH;
    private final long aAg;
    private final long aAh;
    private final int aAi;
    private final int aAj;
    private a aAn;

    /* renamed from: jS */
    private Handler f5621jS;
    private final C1820x logger;
    private final C1760n sdk;
    private WeakReference<View> aAk = new WeakReference<>(null);
    private int aAl = 0;
    private Integer aAm = null;

    /* renamed from: v */
    private final Runnable f5622v = new Runnable() { // from class: com.applovin.impl.sdk.j$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            C1756j.this.m8997AZ();
        }
    };

    /* renamed from: com.applovin.impl.sdk.j$a */
    public interface a {
        void onBlackViewDetected(View view);
    }

    /* renamed from: com.applovin.impl.sdk.j$b */
    private interface b {
        /* renamed from: aJ */
        void mo9014aJ(boolean z);

        /* renamed from: b */
        void mo9015b(Bitmap bitmap);
    }

    /* renamed from: d */
    static /* synthetic */ int m9008d(C1756j c1756j) {
        int i2 = c1756j.aAl;
        c1756j.aAl = i2 + 1;
        return i2;
    }

    public C1756j(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.aAg = ((Long) c1760n.m9165a(C1709b.aQC)).longValue();
        this.aAh = ((Long) c1760n.m9165a(C1709b.aQB)).longValue();
        this.aAi = ((Integer) c1760n.m9165a(C1709b.aQD)).intValue();
        this.aAj = ((Integer) c1760n.m9165a(C1709b.aQE)).intValue();
    }

    public void destroy() {
        m8996AY();
        HandlerThread handlerThread = this.f5620GH;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f5620GH = null;
        }
    }

    /* renamed from: a */
    public void m9013a(View view, a aVar) {
        if (((Boolean) this.sdk.m9165a(C1709b.aQA)).booleanValue()) {
            View view2 = this.aAk.get();
            if (view2 != null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10035h("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
                    return;
                }
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("BlackViewDetector", "Started monitoring view: " + view);
            }
            try {
                if (this.f5620GH == null) {
                    HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                    this.f5620GH = handlerThread;
                    handlerThread.start();
                } else {
                    this.sdk.m9156Cs().m9558a(C1787r.a.CAUGHT_EXCEPTION, "BlackViewDetector", "maybeStartMonitoring() unexpectedly called multiple times");
                    m8996AY();
                }
                this.aAn = aVar;
                this.aAk = new WeakReference<>(view);
                this.aAl = 0;
                this.aAm = null;
                Handler handler = new Handler(this.f5620GH.getLooper());
                this.f5621jS = handler;
                handler.postDelayed(this.f5622v, this.aAh);
            } catch (Throwable th) {
                m8996AY();
                this.sdk.m9156Cs().m9562d("BlackViewDetector", "maybeStartMonitoring", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AY */
    public void m8996AY() {
        if (this.aAk.get() != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("BlackViewDetector", "Stopped monitoring view: " + this.aAk.get());
            }
            this.aAk.clear();
        }
        Handler handler = this.f5621jS;
        if (handler != null) {
            handler.removeCallbacks(this.f5622v);
            this.f5621jS = null;
        }
        if (this.aAn != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.j$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1756j.this.m9000Bc();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bc */
    public /* synthetic */ void m9000Bc() {
        this.aAn = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AZ */
    public void m8997AZ() {
        View view = this.aAk.get();
        if (view == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("BlackViewDetector", "Monitored view no longer exists.");
            }
            m8996AY();
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("BlackViewDetector", "Checking for black view: " + view);
        }
        final int measuredWidth = view.getMeasuredWidth();
        final int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("BlackViewDetector", "Monitored view is not visible due to dimensions (width = " + measuredWidth + ", height = " + measuredHeight + ")");
            }
            this.aAl = 0;
            m8998Ba();
            return;
        }
        m9003a(view, new b() { // from class: com.applovin.impl.sdk.j.1
            @Override // com.applovin.impl.sdk.C1756j.b
            /* renamed from: b */
            public void mo9015b(Bitmap bitmap) {
                int i2 = measuredWidth / C1756j.this.aAi;
                int i3 = measuredHeight / C1756j.this.aAi;
                int i4 = i2 / 2;
                for (int i5 = i3 / 2; i5 < measuredHeight; i5 += i3) {
                    for (int i6 = i4; i6 < measuredWidth; i6 += i2) {
                        int pixel = bitmap.getPixel(i6, i5);
                        if (C1756j.this.m9011gz(pixel)) {
                            C1756j.this.aAl = 0;
                            bitmap.recycle();
                            C1756j.this.m8998Ba();
                            return;
                        }
                        if (C1756j.this.aAm == null) {
                            C1756j.this.aAm = Integer.valueOf(pixel);
                        }
                    }
                }
                C1756j.m9008d(C1756j.this);
                bitmap.recycle();
                C1756j.this.m8998Ba();
            }

            @Override // com.applovin.impl.sdk.C1756j.b
            /* renamed from: aJ */
            public void mo9014aJ(boolean z) {
                if (z) {
                    C1756j.this.m8996AY();
                } else {
                    C1756j.this.m8998Ba();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m8998Ba() {
        long j2 = this.aAg;
        if (j2 > 0) {
            if (this.aAl > 1) {
                m8999Bb();
                m8996AY();
                return;
            }
            Handler handler = this.f5621jS;
            if (handler != null) {
                handler.postDelayed(this.f5622v, j2);
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            m8996AY();
            return;
        }
        if (this.aAl == 1) {
            m8999Bb();
        }
        m8996AY();
    }

    /* renamed from: Bb */
    private void m8999Bb() {
        final View view = this.aAk.get();
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("BlackViewDetector", "Detected black view: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.j$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1756j.this.m9012u(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m9012u(View view) {
        a aVar = this.aAn;
        if (aVar != null) {
            aVar.onBlackViewDetected(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gz */
    public boolean m9011gz(int i2) {
        boolean z = Color.red(i2) <= this.aAj && Color.blue(i2) <= this.aAj && Color.green(i2) <= this.aAj;
        Integer num = this.aAm;
        return !z || (num != null && i2 != num.intValue());
    }

    /* renamed from: a */
    private void m9003a(View view, final b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            Activity m8418AA = this.sdk.m9104BM().m8418AA();
            if (m8418AA == null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("BlackViewDetector", "Failed to capture screenshot due to no active activity");
                }
                bVar.mo9014aJ(false);
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            Rect rect = new Rect(i2, i3, i2 + measuredWidth, i3 + measuredHeight);
            try {
                final Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                PixelCopy.request(m8418AA.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.applovin.impl.sdk.j.2
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public void onPixelCopyFinished(int i4) {
                        if (i4 != 0) {
                            C1820x unused = C1756j.this.logger;
                            if (C1820x.m10022Fn()) {
                                C1756j.this.logger.m10036i("BlackViewDetector", "Failed to capture screenshot with error code: " + i4);
                            }
                            bVar.mo9014aJ(true);
                            return;
                        }
                        bVar.mo9015b(createBitmap);
                    }
                }, new Handler());
                return;
            } catch (Throwable th) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
                }
                bVar.mo9014aJ(true);
                return;
            }
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("BlackViewDetector", "Unable to capture screenshots on views below API 26");
        }
        bVar.mo9014aJ(true);
    }
}
