package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7591d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7542d;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: CommonClickControl.java */
/* renamed from: com.mbridge.msdk.click.a */
/* loaded from: classes3.dex */
public final class C7357a {

    /* renamed from: a */
    public static boolean f19116a = false;

    /* renamed from: b */
    public static Map<String, Long> f19117b = new HashMap();

    /* renamed from: c */
    public static Set<String> f19118c = new HashSet();

    /* renamed from: d */
    private String f19119d;

    /* renamed from: e */
    private long f19120e;

    /* renamed from: f */
    private C7546h f19121f;

    /* renamed from: g */
    private Context f19122g;

    /* renamed from: h */
    private C7363c f19123h;

    /* renamed from: j */
    private C7700p f19125j;

    /* renamed from: k */
    private C7353e f19126k;

    /* renamed from: l */
    private boolean f19127l;

    /* renamed from: o */
    private boolean f19130o;

    /* renamed from: p */
    private InterfaceC7370h f19131p;

    /* renamed from: i */
    private NativeListener.NativeTrackingListener f19124i = null;

    /* renamed from: m */
    private boolean f19128m = false;

    /* renamed from: n */
    private boolean f19129n = true;

    /* renamed from: a */
    static /* synthetic */ String m24454a(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "" : "2000138" : "2000139" : "2000137" : "2000136";
    }

    public C7357a(Context context, String str) {
        this.f19121f = null;
        this.f19122g = null;
        C7353e m24393b = C7354f.m24384a().m24393b(str);
        this.f19126k = m24393b;
        if (m24393b == null) {
            this.f19126k = C7354f.m24384a().m24392b();
        }
        this.f19127l = this.f19126k.m24260T();
        Context applicationContext = context.getApplicationContext();
        this.f19122g = applicationContext;
        this.f19119d = str;
        if (this.f19121f == null) {
            this.f19121f = C7546h.m25341a(applicationContext);
        }
        this.f19125j = new C7700p(this.f19122g);
    }

    /* renamed from: a */
    public final void m24487a(String str) {
        this.f19119d = str;
    }

    /* renamed from: a */
    public final void m24486a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f19124i = nativeTrackingListener;
    }

    /* renamed from: a */
    public final void m24482a(InterfaceC7370h interfaceC7370h) {
        this.f19131p = interfaceC7370h;
    }

    /* renamed from: a */
    public final void m24488a(boolean z) {
        this.f19129n = z;
    }

    /* renamed from: a */
    public final void m24480a() {
        try {
            this.f19124i = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m24484a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick(campaignEx);
        }
        m24483a(campaignEx);
    }

    /* renamed from: b */
    private boolean m24474b(CampaignEx campaignEx) {
        Long l2;
        if (campaignEx == null) {
            return true;
        }
        try {
            if (2 != campaignEx.getLinkType() && 3 != campaignEx.getLinkType()) {
                return true;
            }
            String id = campaignEx.getId();
            Map<String, Long> map = f19117b;
            if (map == null) {
                return true;
            }
            if (map.containsKey(id) && (l2 = f19117b.get(id)) != null) {
                if (l2.longValue() > System.currentTimeMillis() || f19118c.contains(campaignEx.getId())) {
                    return false;
                }
            }
            f19117b.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + (campaignEx.getClickTimeOutInterval() * 1000)));
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            e2.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    private void m24466a(CampaignEx campaignEx, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m24458a(this.f19122g, campaignEx, this.f19119d, str, true, false, C7358a.f19154i);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02ca A[Catch: all -> 0x03a9, TryCatch #3 {all -> 0x03a9, blocks: (B:3:0x000c, B:7:0x0013, B:9:0x003f, B:11:0x0045, B:12:0x0049, B:13:0x0051, B:16:0x006b, B:18:0x008c, B:20:0x0090, B:21:0x0097, B:23:0x00ad, B:25:0x00b4, B:31:0x00bf, B:32:0x00c9, B:33:0x00e4, B:35:0x00ec, B:37:0x00f0, B:38:0x00f7, B:40:0x0103, B:45:0x010e, B:47:0x0114, B:49:0x011a, B:51:0x0126, B:53:0x012a, B:54:0x0131, B:56:0x0135, B:58:0x013f, B:61:0x0144, B:63:0x015a, B:66:0x0162, B:67:0x0172, B:69:0x0178, B:71:0x017c, B:72:0x0183, B:74:0x018d, B:76:0x0193, B:80:0x019d, B:82:0x01a7, B:83:0x01af, B:85:0x01b3, B:86:0x01ba, B:88:0x01c4, B:90:0x01cd, B:92:0x01d9, B:94:0x01e6, B:95:0x01ed, B:97:0x01f4, B:100:0x0201, B:106:0x021b, B:108:0x0225, B:110:0x022d, B:112:0x0235, B:114:0x0239, B:115:0x0240, B:117:0x024e, B:119:0x0268, B:121:0x026f, B:128:0x0286, B:129:0x0298, B:131:0x02bd, B:138:0x02ca, B:140:0x02d2, B:141:0x02d5, B:143:0x02db, B:145:0x02df, B:146:0x02e2, B:149:0x02e8, B:151:0x02ee, B:153:0x02f8, B:155:0x02fc, B:157:0x0300, B:158:0x0303, B:159:0x0317, B:161:0x0309, B:163:0x0314, B:166:0x031f, B:168:0x0331, B:174:0x033a, B:175:0x0342, B:176:0x034d, B:178:0x0351, B:179:0x0354, B:182:0x035a, B:202:0x0361, B:186:0x0377, B:188:0x037f, B:189:0x0382, B:191:0x0388, B:193:0x038c, B:194:0x038f, B:196:0x0393, B:198:0x0397, B:199:0x039a, B:203:0x0373), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0358  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m24483a(com.mbridge.msdk.foundation.entity.CampaignEx r21) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7357a.m24483a(com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    /* renamed from: a */
    private AppletSchemeCallBack m24453a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, C7357a c7357a) {
        return new C7368f(nativeTrackingListener, campaignEx, appletsModel, c7357a);
    }

    /* renamed from: a */
    private void m24456a(Context context, CampaignEx campaignEx) {
        if (context == null) {
            C7701q.m26132a(C7535b.m25216d().m25238g(), campaignEx, 2, "context is null", this.f19119d);
            return;
        }
        boolean z = C7748w.m26434g() == 1;
        boolean z2 = C7748w.m26433f(context) == 1;
        if (!z || !z2) {
            C7701q.m26132a(context, campaignEx, 2, "integrated:" + z + "-hasWx:" + z2, this.f19119d);
            m24475c(campaignEx);
            return;
        }
        String ghId = campaignEx.getGhId();
        String ghPath = campaignEx.getGhPath();
        String bindId = campaignEx.getBindId();
        String m25240i = C7535b.m25216d().m25240i();
        if (!TextUtils.isEmpty(ghId)) {
            try {
                if (!TextUtils.isEmpty(m25240i)) {
                    bindId = m25240i;
                }
                Object m26423b = C7748w.m26423b(bindId);
                Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
                Object newInstance = cls.newInstance();
                cls.getField("userName").set(newInstance, ghId);
                cls.getField("path").set(newInstance, ghPath);
                cls.getField("miniprogramType").set(newInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
                Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")).invoke(m26423b, newInstance);
                C7701q.m26132a(context, campaignEx, 1, "", this.f19119d);
                return;
            } catch (Throwable th) {
                C7701q.m26132a(context, campaignEx, 2, th.getMessage(), this.f19119d);
                m24475c(campaignEx);
                return;
            }
        }
        m24475c(campaignEx);
        C7701q.m26132a(context, campaignEx, 2, "ghid is empty", this.f19119d);
    }

    /* renamed from: c */
    private void m24475c(CampaignEx campaignEx) {
        if (m24472b() == 2) {
            C7716ae.m26228a(this.f19122g, campaignEx.getClickURL(), campaignEx, this.f19124i);
        } else {
            C7716ae.m26230a(this.f19122g, campaignEx.getClickURL(), this.f19124i, campaignEx.getCurrentLRid());
        }
    }

    /* renamed from: a */
    public static void m24457a(Context context, CampaignEx campaignEx, String str, String str2, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        new C7363c(context.getApplicationContext()).m24541a(str, campaignEx, null, str2, z, z2, C7358a.f19151f);
    }

    /* renamed from: a */
    public static void m24458a(Context context, final CampaignEx campaignEx, String str, String str2, boolean z, boolean z2, final int i2) {
        if (context == null) {
            return;
        }
        final int i3 = TextUtils.isEmpty(str2) ? -1 : str2.startsWith("tcp") ? 1 : 0;
        new C7363c(context.getApplicationContext()).m24541a(str, campaignEx, new InterfaceC7365e() { // from class: com.mbridge.msdk.click.a.1
            @Override // com.mbridge.msdk.click.InterfaceC7365e
            /* renamed from: a */
            public final void mo24489a(Object obj) {
            }

            @Override // com.mbridge.msdk.click.InterfaceC7365e
            /* renamed from: b */
            public final void mo24491b(Object obj) {
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put("result", "2");
                    hashMap.put("net_ty", String.valueOf(i3));
                    if (obj instanceof JumpLoaderResult) {
                        String str3 = ((JumpLoaderResult) obj).getStatusCode() + "";
                        hashMap.put("status_code", str3);
                        if (str3.startsWith("2")) {
                            hashMap.put("result", "1");
                        }
                    }
                    String m24454a = C7357a.m24454a(i2);
                    hashMap.put("update", "1");
                    C7697m.m26065a().m26083a(m24454a, campaignEx, hashMap);
                } catch (Exception e2) {
                    C7712aa.m26198d("MBridge SDK M", e2.getMessage());
                }
            }

            @Override // com.mbridge.msdk.click.InterfaceC7365e
            /* renamed from: a */
            public final void mo24490a(Object obj, String str3) {
                try {
                    String m24454a = C7357a.m24454a(i2);
                    HashMap hashMap = new HashMap();
                    hashMap.put("result", "2");
                    hashMap.put("code", "");
                    if (obj instanceof JumpLoaderResult) {
                        String exceptionMsg = ((JumpLoaderResult) obj).getExceptionMsg();
                        if (!TextUtils.isEmpty(exceptionMsg)) {
                            str3 = exceptionMsg;
                        }
                        hashMap.put("reason", str3);
                    }
                    hashMap.put("failing", "");
                    hashMap.put("update", "1");
                    hashMap.put("net_ty", String.valueOf(i3));
                    C7697m.m26065a().m26083a(m24454a, campaignEx, hashMap);
                } catch (Exception e2) {
                    C7712aa.m26198d("MBridge SDK M", e2.getMessage());
                }
            }
        }, str2, z, z2, i2);
    }

    /* renamed from: a */
    public static void m24459a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z, boolean z2) {
        if (context == null || campaignEx == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        C7363c c7363c = new C7363c(context.getApplicationContext());
        for (String str2 : strArr) {
            c7363c.m24541a(str, campaignEx, new InterfaceC7365e() { // from class: com.mbridge.msdk.click.a.2
                @Override // com.mbridge.msdk.click.InterfaceC7365e
                /* renamed from: a */
                public final void mo24489a(Object obj) {
                }

                @Override // com.mbridge.msdk.click.InterfaceC7365e
                /* renamed from: a */
                public final void mo24490a(Object obj, String str3) {
                }

                @Override // com.mbridge.msdk.click.InterfaceC7365e
                /* renamed from: b */
                public final void mo24491b(Object obj) {
                }
            }, str2, z, z2, C7358a.f19151f);
        }
    }

    /* renamed from: a */
    private void m24467a(final CampaignEx campaignEx, final boolean z) {
        final boolean z2;
        boolean z3;
        try {
            this.f19120e = System.currentTimeMillis();
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f19124i;
            if (nativeTrackingListener == null || z) {
                z2 = true;
            } else {
                nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                z2 = !this.f19124i.onInterceptDefaultLoadingDialog();
            }
            final boolean z4 = false;
            this.f19130o = false;
            if (campaignEx.getJumpResult() != null) {
                if (!z) {
                    m24465a(campaignEx, campaignEx.getJumpResult(), true, this.f19128m);
                }
                this.f19130o = true;
                this.f19128m = false;
                z3 = false;
            } else {
                z3 = true;
            }
            if (!C7542d.m25284a(this.f19121f).m25288a(campaignEx.getId(), this.f19119d) || campaignEx.getJumpResult() == null) {
                C7542d m25284a = C7542d.m25284a(this.f19121f);
                m25284a.m25287a();
                JumpLoaderResult m25289b = m25284a.m25289b(campaignEx.getId(), this.f19119d);
                if (m25289b != null && !z) {
                    campaignEx.setJumpResult(m25289b);
                    if (z3) {
                        m24465a(campaignEx, m25289b, z3, this.f19128m);
                        this.f19130o = true;
                        this.f19128m = false;
                    }
                    z4 = z3;
                } else {
                    if (campaignEx.getClick_mode().equals("6") && !campaignEx.getPackageName().isEmpty() && campaignEx.getLinkType() == 2 && !z) {
                        C7716ae.a.m26237a(this.f19122g, "market://details?id=" + campaignEx.getPackageName(), this.f19124i);
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f19124i;
                        if (nativeTrackingListener2 != null && z3) {
                            nativeTrackingListener2.onDismissLoading(campaignEx);
                            this.f19124i.onFinishRedirection(campaignEx, null);
                        }
                        this.f19130o = true;
                        z3 = false;
                    }
                    if (z) {
                        this.f19130o = true;
                        this.f19128m = false;
                    }
                    z4 = z3;
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z2 && !C7357a.f19116a && !C7357a.this.f19130o && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !z) {
                            C7357a.m24461a(C7357a.this, campaignEx);
                        }
                        if (z2 || C7357a.this.f19124i == null || C7357a.f19116a || C7357a.this.f19130o || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                            return;
                        }
                        C7357a.this.f19124i.onShowLoading(campaignEx);
                    }
                });
                C7363c c7363c = this.f19123h;
                if (c7363c != null) {
                    c7363c.mo24539a();
                }
                Set<String> set = f19118c;
                if (set != null && set.contains(campaignEx.getId())) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f19124i;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onDismissLoading(campaignEx);
                        this.f19124i.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                Set<String> set2 = f19118c;
                if (set2 != null) {
                    set2.add(campaignEx.getId());
                }
                C7363c c7363c2 = new C7363c(this.f19122g);
                this.f19123h = c7363c2;
                c7363c2.m24540a(this.f19119d, campaignEx, new InterfaceC7365e() { // from class: com.mbridge.msdk.click.a.4
                    @Override // com.mbridge.msdk.click.InterfaceC7365e
                    /* renamed from: a */
                    public final void mo24489a(Object obj) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mbridge.msdk.click.InterfaceC7365e
                    /* renamed from: b */
                    public final void mo24491b(Object obj) {
                        if (C7357a.f19118c != null) {
                            C7357a.f19118c.remove(campaignEx.getId());
                        }
                        if (obj instanceof JumpLoaderResult) {
                            JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                            campaignEx.setJumpResult(jumpLoaderResult);
                            C7357a c7357a = C7357a.this;
                            c7357a.m24465a(campaignEx, jumpLoaderResult, z4, c7357a.f19128m);
                            if (jumpLoaderResult.isjumpDone()) {
                                C7542d.m25284a(C7357a.this.f19121f).m25286a(campaignEx, C7357a.this.f19119d);
                            }
                            C7357a.m24463a(C7357a.this, z2, campaignEx);
                        }
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("result", "1");
                            hashMap.put("update", "1");
                            int i2 = -1;
                            i2 = -1;
                            try {
                                String clickURL = campaignEx.getClickURL();
                                if (!TextUtils.isEmpty(clickURL)) {
                                    i2 = clickURL.startsWith("tcp");
                                }
                            } catch (Throwable th) {
                                C7712aa.m26198d("MBridge SDK M", th.getMessage());
                            }
                            hashMap.put("net_ty", String.valueOf(i2));
                            C7697m.m26065a().m26083a("2000138", campaignEx, hashMap);
                        } catch (Throwable th2) {
                            C7712aa.m26198d("MBridge SDK M", th2.getMessage());
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mbridge.msdk.click.InterfaceC7365e
                    /* renamed from: a */
                    public final void mo24490a(Object obj, String str) {
                        if (C7357a.f19118c != null) {
                            C7357a.f19118c.remove(campaignEx.getId());
                        }
                        if (obj instanceof JumpLoaderResult) {
                            C7357a.this.m24464a((JumpLoaderResult) obj, campaignEx, true);
                        }
                        if (C7357a.this.f19124i != null) {
                            C7357a.this.f19124i.onRedirectionFailed(campaignEx, str);
                        }
                        C7357a.m24463a(C7357a.this, z2, campaignEx);
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put("result", "2");
                            hashMap.put("update", "1");
                            int i2 = -1;
                            i2 = -1;
                            try {
                                String clickURL = campaignEx.getClickURL();
                                if (!TextUtils.isEmpty(clickURL)) {
                                    i2 = clickURL.startsWith("tcp");
                                }
                            } catch (Throwable th) {
                                C7712aa.m26198d("MBridge SDK M", th.getMessage());
                            }
                            hashMap.put("net_ty", String.valueOf(i2));
                            C7697m.m26065a().m26083a("2000138", campaignEx, hashMap);
                        } catch (Throwable th2) {
                            C7712aa.m26198d("MBridge SDK M", th2.getMessage());
                        }
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m24481a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int i2, boolean z) {
        if (campaignEx == null || jumpLoaderResult == null) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis() - this.f19120e;
            C7591d c7591d = new C7591d();
            int m26456r = C7748w.m26456r(this.f19122g);
            c7591d.m25445a(m26456r);
            c7591d.m25446a(C7748w.m26421a(this.f19122g, m26456r));
            c7591d.m25460j(campaignEx.getRequestId());
            c7591d.m25461k(campaignEx.getRequestIdNotice());
            c7591d.m25451d(i2);
            c7591d.m25459i(currentTimeMillis + "");
            c7591d.m25458h(campaignEx.getId());
            c7591d.m25455f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                c7591d.m25457g(URLEncoder.encode(jumpLoaderResult.getUrl(), C7199b.f17716L));
            }
            c7591d.m25450c((this.f19120e / 1000) + "");
            c7591d.m25447b(Integer.parseInt(campaignEx.getLandingType()));
            c7591d.m25449c(campaignEx.getLinkType());
            c7591d.m25448b(this.f19119d);
            c7591d.m25455f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                c7591d.m25457g(URLEncoder.encode(jumpLoaderResult.getUrl(), C7199b.f17716L));
            }
            if (this.f19127l) {
                c7591d.m25453e(jumpLoaderResult.getStatusCode());
                if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                    c7591d.m25454e(URLEncoder.encode(jumpLoaderResult.getHeader(), C7199b.f17716L));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                    c7591d.m25456f(URLEncoder.encode(jumpLoaderResult.getContent(), C7963C.UTF8_NAME));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                    c7591d.m25452d(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), C7199b.f17716L));
                }
            }
            if (z) {
                this.f19125j.m26116a("click_jump_error", c7591d, this.f19119d);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(c7591d);
            String m25444a = C7591d.m25444a(arrayList);
            if (C7722ak.m26318b(m25444a)) {
                if (C7695k.m26035a().m26047c()) {
                    C7695k.m26035a().m26045a(m25444a);
                } else {
                    new C7700p(this.f19122g, 0).m26119a("click_jump_success", m25444a, null, null);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m24485a(Campaign campaign, String str) {
        try {
            if (!TextUtils.isEmpty(str) && campaign != null) {
                CampaignEx campaignEx = campaign instanceof CampaignEx ? (CampaignEx) campaign : null;
                if ((!str.startsWith("market://") && !str.startsWith("https://play.google.com/")) || C7716ae.a.m26237a(this.f19122g, str, this.f19124i) || campaignEx == null) {
                    return;
                }
                if (!TextUtils.isEmpty(campaignEx.getPackageName())) {
                    C7716ae.a.m26237a(this.f19122g, "market://details?id=" + campaignEx.getPackageName(), this.f19124i);
                    return;
                }
                if (m24472b() == 2) {
                    C7716ae.m26228a(this.f19122g, campaignEx.getClickURL(), campaignEx, this.f19124i);
                } else {
                    C7716ae.m26230a(this.f19122g, campaignEx.getClickURL(), this.f19124i, campaignEx.getCurrentLRid());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24464a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z) {
        m24481a(jumpLoaderResult, campaignEx, 1, z);
    }

    /* renamed from: a */
    private void m24455a(int i2, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (i2 == 2) {
                    C7716ae.m26228a(this.f19122g, str, campaignEx, nativeTrackingListener);
                } else {
                    C7716ae.m26230a(this.f19122g, str, nativeTrackingListener, campaignEx.getCurrentLRid());
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("MBridge SDK M", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    private boolean m24471a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z, int i2) {
        boolean z2 = false;
        if (z) {
            try {
                int parseInt = Integer.parseInt(campaignEx.getLandingType());
                if (parseInt == 1) {
                    C7716ae.m26230a(this.f19122g, jumpLoaderResult.getUrl(), this.f19124i, campaignEx.getCurrentLRid());
                } else if (parseInt == 2) {
                    C7716ae.m26228a(this.f19122g, jumpLoaderResult.getUrl(), campaignEx, this.f19124i);
                } else if (campaignEx.getPackageName() != null) {
                    if (!C7716ae.a.m26237a(this.f19122g, "market://details?id=" + campaignEx.getPackageName(), this.f19124i)) {
                        m24455a(i2, jumpLoaderResult.getUrl(), campaignEx, this.f19124i);
                    }
                } else {
                    m24455a(i2, jumpLoaderResult.getUrl(), campaignEx, this.f19124i);
                }
                z2 = true;
            } catch (Throwable th) {
                C7712aa.m26196b("MBridge SDK M", th.getMessage(), th);
            }
        }
        if (z2) {
            m24464a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f19124i;
            if (nativeTrackingListener != null) {
                nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            m24464a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f19124i;
            if (nativeTrackingListener2 != null && z) {
                nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* renamed from: a */
    private boolean m24470a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z) {
        boolean z2 = false;
        if (z) {
            try {
                C7716ae.m26230a(this.f19122g, campaignEx.getClickURL(), this.f19124i, campaignEx.getCurrentLRid());
                z2 = true;
            } catch (Throwable th) {
                C7712aa.m26196b("MBridge SDK M", th.getMessage(), th);
            }
        }
        m24464a(jumpLoaderResult, campaignEx, true);
        if (z2) {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f19124i;
            if (nativeTrackingListener != null) {
                nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f19124i;
            if (nativeTrackingListener2 != null) {
                nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (com.mbridge.msdk.foundation.tools.C7716ae.a.m26237a(r7.f19122g, "market://details?id=" + r8.getPackageName(), r7.f19124i) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0145, code lost:
    
        m24464a(r9, r8, true);
        r8 = r7.f19124i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014a, code lost:
    
        if (r8 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014c, code lost:
    
        r8.onRedirectionFailed(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0150, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m24465a(com.mbridge.msdk.foundation.entity.CampaignEx r8, com.mbridge.msdk.click.entity.JumpLoaderResult r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7357a.m24465a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, boolean):void");
    }

    /* renamed from: b */
    private int m24472b() {
        try {
            C7353e c7353e = this.f19126k;
            if (c7353e != null) {
                return c7353e.m24255O();
            }
            return 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0010, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) == false) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m24468a(int r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            if (r4 != r0) goto Lc
            boolean r4 = com.mbridge.msdk.foundation.tools.C7716ae.a.m26238a(r5)     // Catch: java.lang.Exception -> L16
            if (r4 == 0) goto L13
            goto L14
        Lc:
            boolean r4 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L16
            if (r4 != 0) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            r2 = r1
            goto L1a
        L16:
            r4 = move-exception
            r4.printStackTrace()
        L1a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7357a.m24468a(int, java.lang.String):boolean");
    }

    /* renamed from: a */
    static /* synthetic */ void m24461a(C7357a c7357a, CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(c7357a.f19122g, (Class<?>) LoadingActivity.class);
            intent.setFlags(268435456);
            intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            c7357a.f19122g.startActivity(intent);
        } catch (Exception e2) {
            C7712aa.m26196b("MBridge SDK M", "Exception", e2);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24463a(C7357a c7357a, final boolean z, final Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.5
            @Override // java.lang.Runnable
            public final void run() {
                if (z && !C7357a.f19116a && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    C7357a.m24479f(C7357a.this);
                }
                if (C7357a.this.f19124i == null || C7357a.f19116a || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    return;
                }
                C7357a.this.f19124i.onDismissLoading(campaign);
            }
        });
    }

    /* renamed from: f */
    static /* synthetic */ void m24479f(C7357a c7357a) {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            c7357a.f19122g.sendBroadcast(intent);
        } catch (Exception e2) {
            C7712aa.m26196b("MBridge SDK M", "Exception", e2);
        }
    }
}
