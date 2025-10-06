package com.mbridge.msdk.mbnative.p374c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbnative.p375d.C7850a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: AdListenerProxy.java */
/* renamed from: com.mbridge.msdk.mbnative.c.a */
/* loaded from: classes3.dex */
public class C7826a implements NativeListener.NativeAdListener {

    /* renamed from: a */
    private static final String f21642a = "a";

    /* renamed from: b */
    private NativeListener.NativeAdListener f21643b;

    /* renamed from: c */
    private boolean f21644c = false;

    /* renamed from: d */
    private String f21645d;

    /* renamed from: e */
    private Context f21646e;

    /* renamed from: f */
    private boolean f21647f;

    /* renamed from: a */
    public final void m26840a(boolean z) {
        this.f21647f = z;
    }

    /* renamed from: a */
    public final boolean m26841a() {
        return this.f21647f;
    }

    /* renamed from: a */
    public final void m26839a(String str) {
        this.f21645d = str;
    }

    public C7826a() {
    }

    public C7826a(NativeListener.NativeAdListener nativeAdListener) {
        this.f21643b = nativeAdListener;
    }

    /* renamed from: b */
    public final boolean m26842b() {
        return this.f21644c;
    }

    /* renamed from: c */
    public final void m26843c() {
        this.f21644c = true;
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List<Campaign> list, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.f21644c = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.f21643b != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.f21643b.onAdLoaded(copyOnWriteArrayList, i2);
                } else {
                    this.f21643b.onAdLoaded(list, i2);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m26838a(CampaignEx campaignEx, String str) {
        this.f21644c = false;
        NativeListener.NativeAdListener nativeAdListener = this.f21643b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f21646e == null) {
                this.f21646e = C7535b.m25216d().m25238g();
            }
            if (TextUtils.isEmpty(this.f21645d)) {
                return;
            }
            C7850a.m26977a(this.f21646e, str, this.f21645d, this.f21647f, campaignEx);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        this.f21644c = false;
        NativeListener.NativeAdListener nativeAdListener = this.f21643b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f21646e == null) {
                this.f21646e = C7535b.m25216d().m25238g();
            }
            if (TextUtils.isEmpty(this.f21645d)) {
                return;
            }
            C7850a.m26977a(this.f21646e, str, this.f21645d, this.f21647f, null);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.f21643b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.f21643b;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i2) {
        NativeListener.NativeAdListener nativeAdListener = this.f21643b;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i2);
        }
    }
}
