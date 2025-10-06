package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7793b;

/* compiled from: BannerDelivery.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.util.a */
/* loaded from: classes3.dex */
public class C7810a {

    /* renamed from: a */
    private static final String f21577a = "a";

    /* renamed from: b */
    private final Handler f21578b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private boolean f21579c;

    /* renamed from: a */
    public final void m26800a(boolean z) {
        this.f21579c = z;
    }

    /* renamed from: a */
    public final boolean m26801a() {
        return this.f21579c;
    }

    /* renamed from: a */
    public final void m26796a(final InterfaceC7793b interfaceC7793b, final CampaignUnit campaignUnit, final String str) {
        this.f21578b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.1
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7793b interfaceC7793b2 = interfaceC7793b;
                if (interfaceC7793b2 != null) {
                    interfaceC7793b2.mo26663a(str, campaignUnit, C7810a.this.f21579c);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m26797a(final InterfaceC7793b interfaceC7793b, final C7592e c7592e, final String str, final CampaignEx campaignEx) {
        this.f21578b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.2
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7793b interfaceC7793b2 = interfaceC7793b;
                if (interfaceC7793b2 != null) {
                    interfaceC7793b2.mo26664a(str, c7592e, C7810a.this.f21579c, campaignEx);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m26798a(final InterfaceC7793b interfaceC7793b, final String str) {
        this.f21578b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.3
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7793b interfaceC7793b2 = interfaceC7793b;
                if (interfaceC7793b2 != null) {
                    interfaceC7793b2.mo26665a(str, C7810a.this.f21579c);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m26799a(final InterfaceC7793b interfaceC7793b, final String str, final CampaignEx campaignEx) {
        this.f21578b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.4
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC7793b interfaceC7793b2 = interfaceC7793b;
                if (interfaceC7793b2 != null) {
                    interfaceC7793b2.mo26666a(str, C7810a.this.f21579c, campaignEx);
                }
            }
        });
    }
}
