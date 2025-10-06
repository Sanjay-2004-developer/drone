package com.mbridge.msdk.interstitial.b;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: InterstitialCamapignCache.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14406a = "com.mbridge.msdk.interstitial.b.a";

    /* renamed from: c, reason: collision with root package name */
    private static a f14407c;

    /* renamed from: b, reason: collision with root package name */
    private f f14408b;

    private a() {
        try {
            Context g2 = b.d().g();
            if (g2 != null) {
                this.f14408b = f.a(h.a(g2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f14407c == null) {
                f14407c = new a();
            }
            aVar = f14407c;
        }
        return aVar;
    }

    public final List<CampaignEx> a(String str, int i2) {
        List<CampaignEx> a2;
        ArrayList arrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (a2 = this.f14408b.a(str, i2, 0, 1)) == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator<CampaignEx> it = a2.iterator();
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

    public final void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.f14408b.a(campaignEx.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(List<CampaignEx> list, String str) {
        if (list == null || list.size() <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<CampaignEx> it = list.iterator();
        while (it.hasNext()) {
            a(it.next(), str);
        }
    }

    public final void b(CampaignEx campaignEx, String str) {
        try {
            if (this.f14408b == null || campaignEx == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f14408b.a(campaignEx, str, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final synchronized void a(long j2, String str) {
        try {
            if (this.f14408b != null && j2 != 0 && !TextUtils.isEmpty(str)) {
                this.f14408b.b(j2, str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f14406a, e2.getMessage());
        }
    }
}
