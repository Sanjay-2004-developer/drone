package com.mbridge.msdk.video.module.p415a.p416a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7554p;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.module.p415a.p416a.C8386k;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import java.io.File;
import java.util.Map;

/* compiled from: VideoViewStatisticsListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.o */
/* loaded from: classes4.dex */
public class C8390o extends C8386k {

    /* renamed from: k */
    protected int f23964k;

    /* renamed from: l */
    private boolean f23965l;

    /* renamed from: m */
    private boolean f23966m;

    /* renamed from: n */
    private boolean f23967n;

    /* renamed from: o */
    private boolean f23968o;

    /* renamed from: p */
    private boolean f23969p;

    /* renamed from: q */
    private Map<Integer, String> f23970q;

    /* renamed from: r */
    private int f23971r;

    public C8390o(CampaignEx campaignEx, C8515c c8515c, C8522a c8522a, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        super(campaignEx, c8522a, c8515c, str, str2, interfaceC8375a, i2, z);
        this.f23969p = false;
        this.f23964k = 0;
        this.f23971r = -1;
        if (this.f23931a) {
            this.f23970q = campaignEx.getAdvImpList();
        }
        this.f23964k = campaignEx.getVideoCompleteTime();
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public void mo28042a(int i2, final Object obj) {
        int i3;
        try {
            if (i2 != 2) {
                if (i2 != 130) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            int i4 = 0;
                            if (i2 == 15) {
                                m28476g();
                                m28475f();
                                m28474e();
                                if (obj == null || !(obj instanceof MBridgeVideoView.C8373a)) {
                                    i3 = 0;
                                } else {
                                    int i5 = ((MBridgeVideoView.C8373a) obj).f23899a;
                                    i4 = ((MBridgeVideoView.C8373a) obj).f23900b;
                                    i3 = i5;
                                }
                                if (i4 == 0 && this.f23932b != null) {
                                    i4 = this.f23932b.getVideoLength();
                                }
                                C8392b.m28486a(C7535b.m25216d().m25238g(), this.f23932b, i3, i4, this.f23940j);
                                C8392b.m28489a(this.f23932b, this.f23970q, this.f23937g, i3);
                                if (!this.f23968o) {
                                    this.f23968o = true;
                                    C8392b.m28488a(this.f23932b, this.f23937g);
                                }
                                if (!this.f23969p) {
                                    int i6 = this.f23964k;
                                    if (i6 != 0) {
                                        i4 = i6;
                                    }
                                    if (i3 >= i4) {
                                        this.f23969p = true;
                                        i2 = 17;
                                    }
                                }
                                C7712aa.m26198d("NotifyListener", "onPlayProgress:" + i3);
                                this.f23971r = i3;
                            } else if (i2 != 16) {
                                switch (i2) {
                                    case 11:
                                        C8524c.getInstance().m28928b(false);
                                        m28473d();
                                        break;
                                    case 12:
                                        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.o.1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Object obj2 = obj;
                                                if (obj2 == null || !(obj2 instanceof String)) {
                                                    return;
                                                }
                                                C8390o.this.m28467a((String) obj2);
                                            }
                                        };
                                        C7536c.m25244a();
                                        C7630b.m25751a().execute(runnable);
                                        m28473d();
                                        m28469b();
                                        m28472c();
                                        C8386k.AnonymousClass4 anonymousClass4 = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.4
                                            AnonymousClass4() {
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    if (C7714ac.m26204a().m26215a("c_r_v_f_w_s_e", false) || !C8386k.this.f23931a || C8386k.this.f23935e == null) {
                                                        return;
                                                    }
                                                    if (C8386k.this.f23935e.m28906k() != null && !TextUtils.isEmpty(C8386k.this.f23935e.m28906k().getVideoUrlEncode())) {
                                                        C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25389b(C8386k.this.f23935e.m28906k().getVideoUrlEncode());
                                                    }
                                                    if (TextUtils.isEmpty(C8386k.this.f23935e.m28903h())) {
                                                        return;
                                                    }
                                                    File file = new File(C8386k.this.f23935e.m28903h());
                                                    if (file.exists() && file.isFile() && file.delete()) {
                                                        C7712aa.m26192a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                                                    }
                                                } catch (Exception e2) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        };
                                        C7536c.m25244a();
                                        C7630b.m25751a().execute(anonymousClass4);
                                        C8524c.getInstance().m28928b(false);
                                        break;
                                    case 13:
                                        m28469b();
                                        m28472c();
                                        break;
                                }
                            }
                        } else if (this.f23931a && obj != null && (obj instanceof Integer)) {
                            int intValue = ((Integer) obj).intValue();
                            if (intValue == 2) {
                                if (!this.f23966m) {
                                    this.f23966m = true;
                                    C8392b.m28492b(C7535b.m25216d().m25238g(), this.f23932b);
                                }
                            } else if (intValue == 1 && !this.f23965l) {
                                this.f23965l = true;
                                C8392b.m28493c(C7535b.m25216d().m25238g(), this.f23932b);
                            }
                        }
                    }
                } else if (obj instanceof Integer) {
                    this.f23964k = ((Integer) obj).intValue();
                }
                this.f23939i.mo28042a(i2, obj);
            }
            if (this.f23931a && !this.f23967n) {
                this.f23967n = true;
                m28473d();
                C8392b.m28495e(C7535b.m25216d().m25238g(), this.f23932b);
            }
            this.f23939i.mo28042a(i2, obj);
        } catch (Throwable th) {
            C7712aa.m26196b("NotifyListener", th.getMessage(), th);
        }
    }
}
