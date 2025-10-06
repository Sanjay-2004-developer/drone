package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;

/* loaded from: classes3.dex */
public class ISDemandOnlyBannerLayout extends FrameLayout {

    /* renamed from: a */
    private View f15396a;

    /* renamed from: b */
    private ISBannerSize f15397b;

    /* renamed from: c */
    private String f15398c;

    /* renamed from: d */
    private Activity f15399d;

    /* renamed from: e */
    private boolean f15400e;

    /* renamed from: f */
    private C7002b f15401f;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout$a */
    class RunnableC6999a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f15402a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout.LayoutParams f15403b;

        RunnableC6999a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f15402a = view;
            this.f15403b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.f15402a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f15402a);
            }
            ISDemandOnlyBannerLayout.this.f15396a = this.f15402a;
            ISDemandOnlyBannerLayout.this.addView(this.f15402a, 0, this.f15403b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f15400e = false;
        this.f15399d = activity;
        this.f15397b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f15401f = new C7002b();
    }

    /* renamed from: a */
    protected void m21249a() {
        this.f15400e = true;
        this.f15399d = null;
        this.f15397b = null;
        this.f15398c = null;
        this.f15396a = null;
        removeBannerListener();
    }

    /* renamed from: a */
    void m21250a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC6999a(view, layoutParams));
    }

    public Activity getActivity() {
        return this.f15399d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return this.f15401f.m21378a();
    }

    public View getBannerView() {
        return this.f15396a;
    }

    public C7002b getListener() {
        return this.f15401f;
    }

    public String getPlacementName() {
        return this.f15398c;
    }

    public ISBannerSize getSize() {
        return this.f15397b;
    }

    public boolean isDestroyed() {
        return this.f15400e;
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f15401f.m21379a((C7002b) null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f15401f.m21379a((C7002b) iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.f15398c = str;
    }
}
