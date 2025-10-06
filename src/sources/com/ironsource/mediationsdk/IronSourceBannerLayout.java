package com.ironsource.mediationsdk;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;

/* loaded from: classes3.dex */
public class IronSourceBannerLayout extends FrameLayout {

    /* renamed from: a */
    private View f15017a;

    /* renamed from: b */
    private ISBannerSize f15018b;

    /* renamed from: c */
    private String f15019c;

    /* renamed from: d */
    private Activity f15020d;

    /* renamed from: e */
    private boolean f15021e;

    /* renamed from: f */
    private boolean f15022f;

    /* renamed from: g */
    private InterfaceC6940b f15023g;

    /* renamed from: com.ironsource.mediationsdk.IronSourceBannerLayout$a */
    class RunnableC6939a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15024a;

        /* renamed from: b */
        final /* synthetic */ boolean f15025b;

        RunnableC6939a(IronSourceError ironSourceError, boolean z) {
            this.f15024a = ironSourceError;
            this.f15025b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7100q m22220a;
            IronSourceError ironSourceError;
            boolean z;
            if (IronSourceBannerLayout.this.f15022f) {
                m22220a = C7100q.m22220a();
                ironSourceError = this.f15024a;
                z = true;
            } else {
                if (IronSourceBannerLayout.this.f15017a != null) {
                    IronSourceBannerLayout ironSourceBannerLayout = IronSourceBannerLayout.this;
                    ironSourceBannerLayout.removeView(ironSourceBannerLayout.f15017a);
                    IronSourceBannerLayout.this.f15017a = null;
                }
                m22220a = C7100q.m22220a();
                ironSourceError = this.f15024a;
                z = this.f15025b;
            }
            m22220a.m22244a(ironSourceError, z);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.IronSourceBannerLayout$b */
    public interface InterfaceC6940b {
        void onWindowFocusChanged(boolean z);
    }

    public IronSourceBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f15021e = false;
        this.f15022f = false;
        this.f15020d = activity;
        this.f15018b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    /* renamed from: a */
    protected void m20765a() {
        this.f15021e = true;
        this.f15020d = null;
        this.f15018b = null;
        this.f15019c = null;
        this.f15017a = null;
        this.f15023g = null;
        removeBannerListener();
    }

    @Deprecated
    /* renamed from: a */
    void m20766a(View view, FrameLayout.LayoutParams layoutParams) {
        this.f15017a = view;
        C7119t.m22387a(this, view, layoutParams);
    }

    @Deprecated
    /* renamed from: a */
    void m20767a(AdInfo adInfo, boolean z) {
        C7100q.m22220a().m22243a(adInfo, z);
        this.f15022f = true;
    }

    @Deprecated
    /* renamed from: a */
    void m20768a(IronSourceError ironSourceError, boolean z) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC6939a(ironSourceError, z));
    }

    /* renamed from: b */
    protected IronSourceBannerLayout m20769b() {
        IronSourceBannerLayout ironSourceBannerLayout = new IronSourceBannerLayout(this.f15020d, this.f15018b);
        ironSourceBannerLayout.setPlacementName(this.f15019c);
        return ironSourceBannerLayout;
    }

    public Activity getActivity() {
        return this.f15020d;
    }

    public BannerListener getBannerListener() {
        return C7100q.m22220a().m22250c();
    }

    public LevelPlayBannerListener getLevelPlayBannerListener() {
        return C7100q.m22220a().m22247b();
    }

    public String getPlacementName() {
        return this.f15019c;
    }

    public ISBannerSize getSize() {
        return this.f15018b;
    }

    public InterfaceC6940b getWindowFocusChangedListener() {
        return this.f15023g;
    }

    public boolean isDestroyed() {
        return this.f15021e;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC6940b interfaceC6940b = this.f15023g;
        if (interfaceC6940b != null) {
            interfaceC6940b.onWindowFocusChanged(z);
        }
    }

    public void removeBannerListener() {
        IronLog.API.info();
        C7100q.m22220a().m22245a((BannerListener) null);
        C7100q.m22220a().m22246a((LevelPlayBannerListener) null);
    }

    public void setBannerListener(BannerListener bannerListener) {
        IronLog.API.info();
        C7100q.m22220a().m22245a(bannerListener);
    }

    public void setLevelPlayBannerListener(LevelPlayBannerListener levelPlayBannerListener) {
        IronLog.API.info();
        C7100q.m22220a().m22246a(levelPlayBannerListener);
    }

    public void setPlacementName(String str) {
        this.f15019c = str;
    }

    public void setWindowFocusChangedListener(InterfaceC6940b interfaceC6940b) {
        this.f15023g = interfaceC6940b;
    }
}
