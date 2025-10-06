package com.mbridge.msdk.video.module.a.a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: DefaultImageLoaderListener.java */
/* loaded from: classes4.dex */
public class e implements com.mbridge.msdk.foundation.same.c.c {

    /* renamed from: a, reason: collision with root package name */
    private CampaignEx f16427a;

    /* renamed from: b, reason: collision with root package name */
    protected ImageView f16428b;

    /* renamed from: c, reason: collision with root package name */
    private String f16429c;

    public e(ImageView imageView) {
        this.f16428b = imageView;
    }

    public e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.f16428b = imageView;
        this.f16427a = campaignEx;
        this.f16429c = str;
    }

    @Override // com.mbridge.msdk.foundation.same.c.c
    public void onSuccessLoad(Bitmap bitmap, String str) {
        try {
            if (bitmap == null) {
                aa.d("ImageLoaderListener", "bitmap=null");
            } else {
                if (this.f16428b == null || bitmap.isRecycled()) {
                    return;
                }
                this.f16428b.setImageBitmap(bitmap);
                this.f16428b.setVisibility(0);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.foundation.same.c.c
    public void onFailedLoad(final String str, String str2) {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    q a2 = q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                    if (e.this.f16427a == null) {
                        aa.a("ImageLoaderListener", "campaign is null");
                        return;
                    }
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.s("2000044");
                    nVar.d(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
                    nVar.r(e.this.f16427a.getId());
                    nVar.d(e.this.f16427a.getImageUrl());
                    nVar.n(e.this.f16427a.getRequestId());
                    nVar.p(e.this.f16427a.getRequestIdNotice());
                    nVar.q(e.this.f16429c);
                    nVar.t(str);
                    a2.a(nVar);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        };
        com.mbridge.msdk.foundation.controller.c.a();
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        aa.d("ImageLoaderListener", "desc:" + str);
    }
}
