package com.mbridge.msdk.interstitial.p358b;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: InterstitialCamapignCache.java */
/* renamed from: com.mbridge.msdk.interstitial.b.a */
/* loaded from: classes3.dex */
public class C7764a {

    /* renamed from: a */
    private static final String f21333a = "com.mbridge.msdk.interstitial.b.a";

    /* renamed from: c */
    private static C7764a f21334c;

    /* renamed from: b */
    private C7544f f21335b;

    private C7764a() {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g != null) {
                this.f21335b = C7544f.m25294a(C7546h.m25341a(m25238g));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized C7764a m26548a() {
        C7764a c7764a;
        synchronized (C7764a.class) {
            if (f21334c == null) {
                f21334c = new C7764a();
            }
            c7764a = f21334c;
        }
        return c7764a;
    }

    /* renamed from: a */
    public final List<CampaignEx> m26549a(String str, int i2) {
        List<CampaignEx> m25299a;
        ArrayList arrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (m25299a = this.f21335b.m25299a(str, i2, 0, 1)) == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator<CampaignEx> it = m25299a.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    public final void m26551a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.f21335b.m25308a(campaignEx.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m26552a(List<CampaignEx> list, String str) {
        if (list == null || list.size() <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<CampaignEx> it = list.iterator();
        while (it.hasNext()) {
            m26551a(it.next(), str);
        }
    }

    /* renamed from: b */
    public final void m26553b(CampaignEx campaignEx, String str) {
        try {
            if (this.f21335b == null || campaignEx == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f21335b.m25298a(campaignEx, str, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final synchronized void m26550a(long j2, String str) {
        try {
            if (this.f21335b != null && j2 != 0 && !TextUtils.isEmpty(str)) {
                this.f21335b.m25322b(j2, str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f21333a, e2.getMessage());
        }
    }
}
