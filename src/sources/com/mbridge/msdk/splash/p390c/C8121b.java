package com.mbridge.msdk.splash.p390c;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.splash.p390c.C8124e;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.nativeview.InterfaceC8163a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ResManager.java */
/* renamed from: com.mbridge.msdk.splash.c.b */
/* loaded from: classes3.dex */
public final class C8121b {

    /* renamed from: b */
    private static String f22749b = "ResManager";

    /* renamed from: c */
    private static int f22750c = 1;

    /* renamed from: a */
    public static C7544f f22748a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));

    /* renamed from: d */
    private static ConcurrentHashMap<String, Boolean> f22751d = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static CampaignEx m27618a(MBSplashView mBSplashView, String str, String str2, String str3, boolean z, int i2, boolean z2, boolean z3) {
        if (f22748a == null) {
            f22748a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        long m24263W = m24393b.m24263W() * 1000;
        long m24257Q = m24393b.m24257Q() * 1000;
        if (f22748a == null) {
            f22748a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f22748a.m25322b(m24257Q, str2);
        List<CampaignEx> m25301a = f22748a.m25301a(str2, 0, 0, f22750c, !TextUtils.isEmpty(str3));
        if (m25301a == null || m25301a.size() <= 0) {
            return null;
        }
        CampaignEx campaignEx = m25301a.get(0);
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - m24263W;
        if (!z2) {
            if (((campaignEx.getPlct() <= 0 || (campaignEx.getPlct() * 1000) + campaignEx.getTimestamp() < currentTimeMillis) && (campaignEx.getPlct() > 0 || campaignEx.getTimestamp() < j2)) || !m27626a(mBSplashView, campaignEx, str, str2, z, i2, z3)) {
                return null;
            }
            return m27617a(campaignEx);
        }
        if ((campaignEx.getPlct() > 0 && (campaignEx.getPlct() * 1000) + campaignEx.getTimestamp() >= currentTimeMillis) || (campaignEx.getPlct() <= 0 && campaignEx.getTimestamp() >= j2)) {
            if (m27626a(mBSplashView, campaignEx, str, str2, z, i2, z3)) {
                return m27617a(campaignEx);
            }
            return null;
        }
        if (m27626a(mBSplashView, campaignEx, str, str2, z, i2, z3) && campaignEx.isSpareOffer(m24263W, m24257Q)) {
            return m27617a(campaignEx);
        }
        return null;
    }

    /* renamed from: a */
    private static CampaignEx m27617a(CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || (!TextUtils.isEmpty(campaignEx.getAdHtml()) && campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        } else {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        }
        return campaignEx;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m27626a(com.mbridge.msdk.splash.view.MBSplashView r13, com.mbridge.msdk.foundation.entity.CampaignEx r14, java.lang.String r15, java.lang.String r16, boolean r17, int r18, boolean r19) {
        /*
            r7 = r13
            r8 = r14
            r9 = r16
            r10 = 0
            if (r8 == 0) goto Lc7
            r13.clearResState()
            java.lang.String r0 = r14.getVideoUrlEncode()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r11 = 1
            if (r0 != 0) goto L3a
            boolean r0 = r13.isVideoReady()
            if (r0 != 0) goto L2e
            com.mbridge.msdk.videocommon.download.c r0 = com.mbridge.msdk.videocommon.download.C8524c.getInstance()
            r1 = 297(0x129, float:4.16E-43)
            boolean r2 = r14.isBidCampaign()
            boolean r0 = r0.m28923a(r1, r9, r2)
            if (r0 == 0) goto L2c
            goto L2e
        L2c:
            r0 = 0
            goto L2f
        L2e:
            r0 = 1
        L2f:
            if (r0 != 0) goto L35
            m27622a(r13, r14, r9)
            goto L38
        L35:
            r13.setVideoReady(r11)
        L38:
            r12 = r0
            goto L3b
        L3a:
            r12 = 1
        L3b:
            java.lang.String r0 = r14.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6d
            boolean r0 = r13.isH5Ready()
            if (r0 != 0) goto L6d
            com.mbridge.msdk.videocommon.download.g r0 = com.mbridge.msdk.videocommon.download.C8528g.m28933a()
            java.lang.String r1 = r14.getAdZip()
            java.lang.String r1 = r0.m28939b(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6c
            if (r19 != 0) goto L6d
            r0 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            m27623a(r0, r1, r2, r3, r4, r5, r6)
            goto L6d
        L6c:
            r12 = 0
        L6d:
            java.lang.String r0 = r14.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto La3
            java.lang.String r0 = r14.getAdHtml()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La3
            boolean r0 = r13.isH5Ready()
            if (r0 != 0) goto La3
            java.lang.String r0 = r14.getAdHtml()
            java.lang.String r1 = m27628c(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto La4
            if (r19 != 0) goto La3
            r0 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            m27623a(r0, r1, r2, r3, r4, r5, r6)
        La3:
            r10 = r12
        La4:
            boolean r0 = r14.isDynamicView()
            if (r0 == 0) goto Lc7
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = com.mbridge.msdk.splash.p390c.C8121b.f22751d
            java.lang.String r1 = r14.getImageUrl()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lbd
            boolean r0 = r0.booleanValue()
            r10 = r0
        Lbd:
            if (r10 != 0) goto Lc4
            r0 = 0
            m27621a(r13, r14, r0)
            goto Lc7
        Lc4:
            r13.setImageReady(r11)
        Lc7:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.p390c.C8121b.m27626a(com.mbridge.msdk.splash.view.MBSplashView, com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.String, java.lang.String, boolean, int, boolean):boolean");
    }

    /* renamed from: a */
    private static void m27622a(final MBSplashView mBSplashView, CampaignEx campaignEx, String str) {
        InterfaceC8536a interfaceC8536a = new InterfaceC8536a() { // from class: com.mbridge.msdk.splash.c.b.1
            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24039a(String str2) {
                MBSplashView.this.setVideoReady(true);
            }

            @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
            /* renamed from: a */
            public final void mo24040a(String str2, String str3) {
                MBSplashView.this.setVideoReady(false);
            }
        };
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(campaignEx);
        C8524c.getInstance().createUnitCache(C7535b.m25216d().m25238g(), str, copyOnWriteArrayList, 297, interfaceC8536a);
        if (!C8524c.getInstance().m28923a(297, str, campaignEx.isBidCampaign())) {
            C8524c.getInstance().load(str);
        } else {
            mBSplashView.setVideoReady(true);
        }
    }

    /* renamed from: a */
    public static void m27621a(final MBSplashView mBSplashView, final CampaignEx campaignEx, final InterfaceC8163a interfaceC8163a) {
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(campaignEx.getImageUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.c.b.2
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
                C8121b.f22751d.put(CampaignEx.this.getImageUrl(), true);
                InterfaceC8163a interfaceC8163a2 = interfaceC8163a;
                if (interfaceC8163a2 != null) {
                    interfaceC8163a2.mo27673a();
                }
                MBSplashView mBSplashView2 = mBSplashView;
                if (mBSplashView2 != null) {
                    mBSplashView2.setImageReady(true);
                }
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str, String str2) {
                C8121b.f22751d.put(CampaignEx.this.getImageUrl(), false);
                InterfaceC8163a interfaceC8163a2 = interfaceC8163a;
                if (interfaceC8163a2 != null) {
                    interfaceC8163a2.mo27674b();
                }
                MBSplashView mBSplashView2 = mBSplashView;
                if (mBSplashView2 != null) {
                    mBSplashView2.setImageReady(false);
                }
            }
        });
        if (TextUtils.isEmpty(campaignEx.getIconUrl())) {
            return;
        }
        C7617b.m25692a(C7535b.m25216d().m25238g()).m25705a(campaignEx.getIconUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.splash.c.b.3
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str, String str2) {
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str) {
            }
        });
    }

    /* renamed from: a */
    private static void m27623a(MBSplashView mBSplashView, String str, CampaignEx campaignEx, String str2, String str3, boolean z, int i2) {
        C8124e c8124e;
        C8124e.c cVar = new C8124e.c();
        cVar.m27733c(str3);
        cVar.m27731b(str2);
        cVar.m27727a(campaignEx);
        cVar.m27728a(str);
        cVar.m27729a(z);
        cVar.m27726a(i2);
        c8124e = C8124e.a.f22841a;
        c8124e.m27723a(mBSplashView, cVar, null);
    }

    /* renamed from: c */
    private static String m27628c(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            return "file:///" + file.getAbsolutePath();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Exception e2) {
                e2.getMessage();
                return "";
            }
        }
    }

    /* renamed from: a */
    public static boolean m27625a(MBSplashView mBSplashView, CampaignEx campaignEx) {
        if (mBSplashView == null) {
            return false;
        }
        boolean isVideoReady = !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) ? mBSplashView.isVideoReady() : true;
        if (isVideoReady && !TextUtils.isEmpty(campaignEx.getAdZip())) {
            isVideoReady = mBSplashView.isH5Ready();
        }
        if (isVideoReady && TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            isVideoReady = mBSplashView.isH5Ready();
        }
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            isVideoReady = false;
        }
        if (!campaignEx.isDynamicView()) {
            return isVideoReady;
        }
        if (TextUtils.isEmpty(campaignEx.getImageUrl())) {
            return false;
        }
        return mBSplashView.isImageReady();
    }

    /* renamed from: a */
    public static void m27620a(CampaignEx campaignEx, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        if (f22748a == null) {
            f22748a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f22748a.m25325b(arrayList, str);
    }

    /* renamed from: a */
    public static void m27624a(String str) {
        if (f22748a == null) {
            f22748a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        }
        f22748a.m25305a(str, 0, f22750c);
    }

    /* renamed from: b */
    public static void m27627b(String str) {
        f22751d.remove(str);
    }
}
