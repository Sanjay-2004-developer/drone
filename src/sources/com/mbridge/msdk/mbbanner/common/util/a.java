package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.e;
import com.mbridge.msdk.mbbanner.common.b.b;

/* compiled from: BannerDelivery.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14635a = "a";

    /* renamed from: b, reason: collision with root package name */
    private final Handler f14636b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private boolean f14637c;

    public final void a(boolean z) {
        this.f14637c = z;
    }

    public final boolean a() {
        return this.f14637c;
    }

    public final void a(final b bVar, final CampaignUnit campaignUnit, final String str) {
        this.f14636b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(str, campaignUnit, a.this.f14637c);
                }
            }
        });
    }

    public final void a(final b bVar, final e eVar, final String str, final CampaignEx campaignEx) {
        this.f14636b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.2
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(str, eVar, a.this.f14637c, campaignEx);
                }
            }
        });
    }

    public final void a(final b bVar, final String str) {
        this.f14636b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.3
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(str, a.this.f14637c);
                }
            }
        });
    }

    public final void a(final b bVar, final String str, final CampaignEx campaignEx) {
        this.f14636b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.4
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(str, a.this.f14637c, campaignEx);
                }
            }
        });
    }
}
