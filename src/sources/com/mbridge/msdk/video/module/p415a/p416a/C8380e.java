package com.mbridge.msdk.video.module.p415a.p416a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: DefaultImageLoaderListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.e */
/* loaded from: classes4.dex */
public class C8380e implements InterfaceC7618c {

    /* renamed from: a */
    private CampaignEx f23923a;

    /* renamed from: b */
    protected ImageView f23924b;

    /* renamed from: c */
    private String f23925c;

    public C8380e(ImageView imageView) {
        this.f23924b = imageView;
    }

    public C8380e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.f23924b = imageView;
        this.f23923a = campaignEx;
        this.f23925c = str;
    }

    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        try {
            if (bitmap == null) {
                C7712aa.m26198d("ImageLoaderListener", "bitmap=null");
            } else {
                if (this.f23924b == null || bitmap.isRecycled()) {
                    return;
                }
                this.f23924b.setImageBitmap(bitmap);
                this.f23924b.setVisibility(0);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
    public void onFailedLoad(final String str, String str2) {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C7555q m25390a = C7555q.m25390a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                    if (C8380e.this.f23923a == null) {
                        C7712aa.m26192a("ImageLoaderListener", "campaign is null");
                        return;
                    }
                    C7601n c7601n = new C7601n();
                    c7601n.m25644s("2000044");
                    c7601n.m25612d(C7748w.m26456r(C7535b.m25216d().m25238g()));
                    c7601n.m25642r(C8380e.this.f23923a.getId());
                    c7601n.m25613d(C8380e.this.f23923a.getImageUrl());
                    c7601n.m25634n(C8380e.this.f23923a.getRequestId());
                    c7601n.m25638p(C8380e.this.f23923a.getRequestIdNotice());
                    c7601n.m25640q(C8380e.this.f23925c);
                    c7601n.m25646t(str);
                    m25390a.m25392a(c7601n);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        };
        C7536c.m25244a();
        C7630b.m25751a().execute(runnable);
        C7712aa.m26198d("ImageLoaderListener", "desc:" + str);
    }
}
