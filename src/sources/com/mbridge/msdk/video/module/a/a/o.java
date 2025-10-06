package com.mbridge.msdk.video.module.a.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.a.a.k;
import java.io.File;
import java.util.Map;

/* compiled from: VideoViewStatisticsListener.java */
/* loaded from: classes4.dex */
public class o extends k {

    /* renamed from: k, reason: collision with root package name */
    protected int f16467k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f16468l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f16469m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f16470n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f16471o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f16472p;

    /* renamed from: q, reason: collision with root package name */
    private Map<Integer, String> f16473q;

    /* renamed from: r, reason: collision with root package name */
    private int f16474r;

    public o(CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
        this.f16472p = false;
        this.f16467k = 0;
        this.f16474r = -1;
        if (this.f16435a) {
            this.f16473q = campaignEx.getAdvImpList();
        }
        this.f16467k = campaignEx.getVideoCompleteTime();
    }

    @Override // com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i2, final Object obj) {
        int i3;
        try {
            if (i2 != 2) {
                if (i2 != 130) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            int i4 = 0;
                            if (i2 == 15) {
                                g();
                                f();
                                e();
                                if (obj == null || !(obj instanceof MBridgeVideoView.a)) {
                                    i3 = 0;
                                } else {
                                    int i5 = ((MBridgeVideoView.a) obj).f16403a;
                                    i4 = ((MBridgeVideoView.a) obj).f16404b;
                                    i3 = i5;
                                }
                                if (i4 == 0 && this.f16436b != null) {
                                    i4 = this.f16436b.getVideoLength();
                                }
                                com.mbridge.msdk.video.module.b.b.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, i3, i4, this.f16444j);
                                com.mbridge.msdk.video.module.b.b.a(this.f16436b, this.f16473q, this.f16441g, i3);
                                if (!this.f16471o) {
                                    this.f16471o = true;
                                    com.mbridge.msdk.video.module.b.b.a(this.f16436b, this.f16441g);
                                }
                                if (!this.f16472p) {
                                    int i6 = this.f16467k;
                                    if (i6 != 0) {
                                        i4 = i6;
                                    }
                                    if (i3 >= i4) {
                                        this.f16472p = true;
                                        i2 = 17;
                                    }
                                }
                                aa.d("NotifyListener", "onPlayProgress:" + i3);
                                this.f16474r = i3;
                            } else if (i2 != 16) {
                                switch (i2) {
                                    case 11:
                                        com.mbridge.msdk.videocommon.download.c.getInstance().b(false);
                                        d();
                                        break;
                                    case 12:
                                        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.o.1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object obj2 = obj;
                                                if (obj2 == null || !(obj2 instanceof String)) {
                                                    return;
                                                }
                                                o.this.a((String) obj2);
                                            }
                                        };
                                        com.mbridge.msdk.foundation.controller.c.a();
                                        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
                                        d();
                                        b();
                                        c();
                                        k.AnonymousClass4 anonymousClass4 = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.4
                                            AnonymousClass4() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    if (ac.a().a("c_r_v_f_w_s_e", false) || !k.this.f16435a || k.this.f16439e == null) {
                                                        return;
                                                    }
                                                    if (k.this.f16439e.k() != null && !TextUtils.isEmpty(k.this.f16439e.k().getVideoUrlEncode())) {
                                                        p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).b(k.this.f16439e.k().getVideoUrlEncode());
                                                    }
                                                    if (TextUtils.isEmpty(k.this.f16439e.h())) {
                                                        return;
                                                    }
                                                    File file = new File(k.this.f16439e.h());
                                                    if (file.exists() && file.isFile() && file.delete()) {
                                                        aa.a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                                                    }
                                                } catch (Exception e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        };
                                        com.mbridge.msdk.foundation.controller.c.a();
                                        com.mbridge.msdk.foundation.same.f.b.a().execute(anonymousClass4);
                                        com.mbridge.msdk.videocommon.download.c.getInstance().b(false);
                                        break;
                                    case 13:
                                        b();
                                        c();
                                        break;
                                }
                            }
                        } else if (this.f16435a && obj != null && (obj instanceof Integer)) {
                            int intValue = ((Integer) obj).intValue();
                            if (intValue == 2) {
                                if (!this.f16469m) {
                                    this.f16469m = true;
                                    com.mbridge.msdk.video.module.b.b.b(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b);
                                }
                            } else if (intValue == 1 && !this.f16468l) {
                                this.f16468l = true;
                                com.mbridge.msdk.video.module.b.b.c(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b);
                            }
                        }
                    }
                } else if (obj instanceof Integer) {
                    this.f16467k = ((Integer) obj).intValue();
                }
                this.f16443i.a(i2, obj);
            }
            if (this.f16435a && !this.f16470n) {
                this.f16470n = true;
                d();
                com.mbridge.msdk.video.module.b.b.e(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b);
            }
            this.f16443i.a(i2, obj);
        } catch (Throwable th) {
            aa.b("NotifyListener", th.getMessage(), th);
        }
    }
}
