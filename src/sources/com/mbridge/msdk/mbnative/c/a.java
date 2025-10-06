package com.mbridge.msdk.mbnative.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: AdListenerProxy.java */
/* loaded from: classes3.dex */
public class a implements NativeListener.NativeAdListener {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14698a = "a";

    /* renamed from: b, reason: collision with root package name */
    private NativeListener.NativeAdListener f14699b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14700c = false;

    /* renamed from: d, reason: collision with root package name */
    private String f14701d;

    /* renamed from: e, reason: collision with root package name */
    private Context f14702e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14703f;

    public final void a(boolean z) {
        this.f14703f = z;
    }

    public final boolean a() {
        return this.f14703f;
    }

    public final void a(String str) {
        this.f14701d = str;
    }

    public a() {
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.f14699b = nativeAdListener;
    }

    public final boolean b() {
        return this.f14700c;
    }

    public final void c() {
        this.f14700c = true;
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List<Campaign> list, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.f14700c = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.f14699b != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.f14699b.onAdLoaded(copyOnWriteArrayList, i2);
                } else {
                    this.f14699b.onAdLoaded(list, i2);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(CampaignEx campaignEx, String str) {
        this.f14700c = false;
        NativeListener.NativeAdListener nativeAdListener = this.f14699b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f14702e == null) {
                this.f14702e = b.d().g();
            }
            if (TextUtils.isEmpty(this.f14701d)) {
                return;
            }
            com.mbridge.msdk.mbnative.d.a.a(this.f14702e, str, this.f14701d, this.f14703f, campaignEx);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        this.f14700c = false;
        NativeListener.NativeAdListener nativeAdListener = this.f14699b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f14702e == null) {
                this.f14702e = b.d().g();
            }
            if (TextUtils.isEmpty(this.f14701d)) {
                return;
            }
            com.mbridge.msdk.mbnative.d.a.a(this.f14702e, str, this.f14701d, this.f14703f, null);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.f14699b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.f14699b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i2) {
        NativeListener.NativeAdListener nativeAdListener = this.f14699b;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i2);
        }
    }
}
