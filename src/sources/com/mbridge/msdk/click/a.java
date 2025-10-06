package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: CommonClickControl.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12359a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Map<String, Long> f12360b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static Set<String> f12361c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    private String f12362d;

    /* renamed from: e, reason: collision with root package name */
    private long f12363e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.foundation.db.h f12364f;

    /* renamed from: g, reason: collision with root package name */
    private Context f12365g;

    /* renamed from: h, reason: collision with root package name */
    private c f12366h;

    /* renamed from: j, reason: collision with root package name */
    private p f12368j;

    /* renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.c.e f12369k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f12370l;

    /* renamed from: o, reason: collision with root package name */
    private boolean f12373o;

    /* renamed from: p, reason: collision with root package name */
    private h f12374p;

    /* renamed from: i, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f12367i = null;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12371m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f12372n = true;

    static /* synthetic */ String a(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "" : "2000138" : "2000139" : "2000137" : "2000136";
    }

    public a(Context context, String str) {
        this.f12364f = null;
        this.f12365g = null;
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(str);
        this.f12369k = b2;
        if (b2 == null) {
            this.f12369k = com.mbridge.msdk.c.f.a().b();
        }
        this.f12370l = this.f12369k.T();
        Context applicationContext = context.getApplicationContext();
        this.f12365g = applicationContext;
        this.f12362d = str;
        if (this.f12364f == null) {
            this.f12364f = com.mbridge.msdk.foundation.db.h.a(applicationContext);
        }
        this.f12368j = new p(this.f12365g);
    }

    public final void a(String str) {
        this.f12362d = str;
    }

    public final void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f12367i = nativeTrackingListener;
    }

    public final void a(h hVar) {
        this.f12374p = hVar;
    }

    public final void a(boolean z) {
        this.f12372n = z;
    }

    public final void a() {
        try {
            this.f12367i = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick(campaignEx);
        }
        a(campaignEx);
    }

    private boolean b(CampaignEx campaignEx) {
        Long l2;
        if (campaignEx == null) {
            return true;
        }
        try {
            if (2 != campaignEx.getLinkType() && 3 != campaignEx.getLinkType()) {
                return true;
            }
            String id = campaignEx.getId();
            Map<String, Long> map = f12360b;
            if (map == null) {
                return true;
            }
            if (map.containsKey(id) && (l2 = f12360b.get(id)) != null) {
                if (l2.longValue() > System.currentTimeMillis() || f12361c.contains(campaignEx.getId())) {
                    return false;
                }
            }
            f12360b.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + (campaignEx.getClickTimeOutInterval() * 1000)));
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            e2.printStackTrace();
            return true;
        }
    }

    private void a(CampaignEx campaignEx, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(this.f12365g, campaignEx, this.f12362d, str, true, false, com.mbridge.msdk.click.a.a.f12397i);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02ca A[Catch: all -> 0x03a9, TryCatch #3 {all -> 0x03a9, blocks: (B:3:0x000c, B:7:0x0013, B:9:0x003f, B:11:0x0045, B:12:0x0049, B:13:0x0051, B:16:0x006b, B:18:0x008c, B:20:0x0090, B:21:0x0097, B:23:0x00ad, B:25:0x00b4, B:31:0x00bf, B:32:0x00c9, B:33:0x00e4, B:35:0x00ec, B:37:0x00f0, B:38:0x00f7, B:40:0x0103, B:45:0x010e, B:47:0x0114, B:49:0x011a, B:51:0x0126, B:53:0x012a, B:54:0x0131, B:56:0x0135, B:58:0x013f, B:61:0x0144, B:63:0x015a, B:66:0x0162, B:67:0x0172, B:69:0x0178, B:71:0x017c, B:72:0x0183, B:74:0x018d, B:76:0x0193, B:80:0x019d, B:82:0x01a7, B:83:0x01af, B:85:0x01b3, B:86:0x01ba, B:88:0x01c4, B:90:0x01cd, B:92:0x01d9, B:94:0x01e6, B:95:0x01ed, B:97:0x01f4, B:100:0x0201, B:106:0x021b, B:108:0x0225, B:110:0x022d, B:112:0x0235, B:114:0x0239, B:115:0x0240, B:117:0x024e, B:119:0x0268, B:121:0x026f, B:128:0x0286, B:129:0x0298, B:131:0x02bd, B:138:0x02ca, B:140:0x02d2, B:141:0x02d5, B:143:0x02db, B:145:0x02df, B:146:0x02e2, B:149:0x02e8, B:151:0x02ee, B:153:0x02f8, B:155:0x02fc, B:157:0x0300, B:158:0x0303, B:159:0x0317, B:161:0x0309, B:163:0x0314, B:166:0x031f, B:168:0x0331, B:174:0x033a, B:175:0x0342, B:176:0x034d, B:178:0x0351, B:179:0x0354, B:182:0x035a, B:202:0x0361, B:186:0x0377, B:188:0x037f, B:189:0x0382, B:191:0x0388, B:193:0x038c, B:194:0x038f, B:196:0x0393, B:198:0x0397, B:199:0x039a, B:203:0x0373), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0358  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.mbridge.msdk.foundation.entity.CampaignEx r21) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    private AppletSchemeCallBack a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        return new f(nativeTrackingListener, campaignEx, appletsModel, aVar);
    }

    private void a(Context context, CampaignEx campaignEx) {
        if (context == null) {
            q.a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, 2, "context is null", this.f12362d);
            return;
        }
        boolean z = w.g() == 1;
        boolean z2 = w.f(context) == 1;
        if (!z || !z2) {
            q.a(context, campaignEx, 2, "integrated:" + z + "-hasWx:" + z2, this.f12362d);
            c(campaignEx);
            return;
        }
        String ghId = campaignEx.getGhId();
        String ghPath = campaignEx.getGhPath();
        String bindId = campaignEx.getBindId();
        String i2 = com.mbridge.msdk.foundation.controller.b.d().i();
        if (!TextUtils.isEmpty(ghId)) {
            try {
                if (!TextUtils.isEmpty(i2)) {
                    bindId = i2;
                }
                Object b2 = w.b(bindId);
                Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
                Object newInstance = cls.newInstance();
                cls.getField("userName").set(newInstance, ghId);
                cls.getField("path").set(newInstance, ghPath);
                cls.getField("miniprogramType").set(newInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
                Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")).invoke(b2, newInstance);
                q.a(context, campaignEx, 1, "", this.f12362d);
                return;
            } catch (Throwable th) {
                q.a(context, campaignEx, 2, th.getMessage(), this.f12362d);
                c(campaignEx);
                return;
            }
        }
        c(campaignEx);
        q.a(context, campaignEx, 2, "ghid is empty", this.f12362d);
    }

    private void c(CampaignEx campaignEx) {
        if (b() == 2) {
            ae.a(this.f12365g, campaignEx.getClickURL(), campaignEx, this.f12367i);
        } else {
            ae.a(this.f12365g, campaignEx.getClickURL(), this.f12367i, campaignEx.getCurrentLRid());
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        new c(context.getApplicationContext()).a(str, campaignEx, null, str2, z, z2, com.mbridge.msdk.click.a.a.f12394f);
    }

    public static void a(Context context, final CampaignEx campaignEx, String str, String str2, boolean z, boolean z2, final int i2) {
        if (context == null) {
            return;
        }
        final int i3 = TextUtils.isEmpty(str2) ? -1 : str2.startsWith("tcp") ? 1 : 0;
        new c(context.getApplicationContext()).a(str, campaignEx, new e() { // from class: com.mbridge.msdk.click.a.1
            @Override // com.mbridge.msdk.click.e
            public final void a(Object obj) {
            }

            @Override // com.mbridge.msdk.click.e
            public final void b(Object obj) {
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
                    String a2 = a.a(i2);
                    hashMap.put("update", "1");
                    com.mbridge.msdk.foundation.same.report.m.a().a(a2, campaignEx, hashMap);
                } catch (Exception e2) {
                    aa.d("MBridge SDK M", e2.getMessage());
                }
            }

            @Override // com.mbridge.msdk.click.e
            public final void a(Object obj, String str3) {
                try {
                    String a2 = a.a(i2);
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
                    com.mbridge.msdk.foundation.same.report.m.a().a(a2, campaignEx, hashMap);
                } catch (Exception e2) {
                    aa.d("MBridge SDK M", e2.getMessage());
                }
            }
        }, str2, z, z2, i2);
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z, boolean z2) {
        if (context == null || campaignEx == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        c cVar = new c(context.getApplicationContext());
        for (String str2 : strArr) {
            cVar.a(str, campaignEx, new e() { // from class: com.mbridge.msdk.click.a.2
                @Override // com.mbridge.msdk.click.e
                public final void a(Object obj) {
                }

                @Override // com.mbridge.msdk.click.e
                public final void a(Object obj, String str3) {
                }

                @Override // com.mbridge.msdk.click.e
                public final void b(Object obj) {
                }
            }, str2, z, z2, com.mbridge.msdk.click.a.a.f12394f);
        }
    }

    private void a(final CampaignEx campaignEx, final boolean z) {
        final boolean z2;
        boolean z3;
        try {
            this.f12363e = System.currentTimeMillis();
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f12367i;
            if (nativeTrackingListener == null || z) {
                z2 = true;
            } else {
                nativeTrackingListener.onStartRedirection(campaignEx, campaignEx.getClickURL());
                z2 = !this.f12367i.onInterceptDefaultLoadingDialog();
            }
            final boolean z4 = false;
            this.f12373o = false;
            if (campaignEx.getJumpResult() != null) {
                if (!z) {
                    a(campaignEx, campaignEx.getJumpResult(), true, this.f12371m);
                }
                this.f12373o = true;
                this.f12371m = false;
                z3 = false;
            } else {
                z3 = true;
            }
            if (!com.mbridge.msdk.foundation.db.d.a(this.f12364f).a(campaignEx.getId(), this.f12362d) || campaignEx.getJumpResult() == null) {
                com.mbridge.msdk.foundation.db.d a2 = com.mbridge.msdk.foundation.db.d.a(this.f12364f);
                a2.a();
                JumpLoaderResult b2 = a2.b(campaignEx.getId(), this.f12362d);
                if (b2 != null && !z) {
                    campaignEx.setJumpResult(b2);
                    if (z3) {
                        a(campaignEx, b2, z3, this.f12371m);
                        this.f12373o = true;
                        this.f12371m = false;
                    }
                    z4 = z3;
                } else {
                    if (campaignEx.getClick_mode().equals("6") && !campaignEx.getPackageName().isEmpty() && campaignEx.getLinkType() == 2 && !z) {
                        ae.a.a(this.f12365g, "market://details?id=" + campaignEx.getPackageName(), this.f12367i);
                        NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f12367i;
                        if (nativeTrackingListener2 != null && z3) {
                            nativeTrackingListener2.onDismissLoading(campaignEx);
                            this.f12367i.onFinishRedirection(campaignEx, null);
                        }
                        this.f12373o = true;
                        z3 = false;
                    }
                    if (z) {
                        this.f12373o = true;
                        this.f12371m = false;
                    }
                    z4 = z3;
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z2 && !a.f12359a && !a.this.f12373o && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !z) {
                            a.a(a.this, campaignEx);
                        }
                        if (z2 || a.this.f12367i == null || a.f12359a || a.this.f12373o || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                            return;
                        }
                        a.this.f12367i.onShowLoading(campaignEx);
                    }
                });
                c cVar = this.f12366h;
                if (cVar != null) {
                    cVar.a();
                }
                Set<String> set = f12361c;
                if (set != null && set.contains(campaignEx.getId())) {
                    NativeListener.NativeTrackingListener nativeTrackingListener3 = this.f12367i;
                    if (nativeTrackingListener3 != null) {
                        nativeTrackingListener3.onDismissLoading(campaignEx);
                        this.f12367i.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                Set<String> set2 = f12361c;
                if (set2 != null) {
                    set2.add(campaignEx.getId());
                }
                c cVar2 = new c(this.f12365g);
                this.f12366h = cVar2;
                cVar2.a(this.f12362d, campaignEx, new e() { // from class: com.mbridge.msdk.click.a.4
                    @Override // com.mbridge.msdk.click.e
                    public final void a(Object obj) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mbridge.msdk.click.e
                    public final void b(Object obj) {
                        if (a.f12361c != null) {
                            a.f12361c.remove(campaignEx.getId());
                        }
                        if (obj instanceof JumpLoaderResult) {
                            JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                            campaignEx.setJumpResult(jumpLoaderResult);
                            a aVar = a.this;
                            aVar.a(campaignEx, jumpLoaderResult, z4, aVar.f12371m);
                            if (jumpLoaderResult.isjumpDone()) {
                                com.mbridge.msdk.foundation.db.d.a(a.this.f12364f).a(campaignEx, a.this.f12362d);
                            }
                            a.a(a.this, z2, campaignEx);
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
                                aa.d("MBridge SDK M", th.getMessage());
                            }
                            hashMap.put("net_ty", String.valueOf(i2));
                            com.mbridge.msdk.foundation.same.report.m.a().a("2000138", campaignEx, hashMap);
                        } catch (Throwable th2) {
                            aa.d("MBridge SDK M", th2.getMessage());
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mbridge.msdk.click.e
                    public final void a(Object obj, String str) {
                        if (a.f12361c != null) {
                            a.f12361c.remove(campaignEx.getId());
                        }
                        if (obj instanceof JumpLoaderResult) {
                            a.this.a((JumpLoaderResult) obj, campaignEx, true);
                        }
                        if (a.this.f12367i != null) {
                            a.this.f12367i.onRedirectionFailed(campaignEx, str);
                        }
                        a.a(a.this, z2, campaignEx);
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
                                aa.d("MBridge SDK M", th.getMessage());
                            }
                            hashMap.put("net_ty", String.valueOf(i2));
                            com.mbridge.msdk.foundation.same.report.m.a().a("2000138", campaignEx, hashMap);
                        } catch (Throwable th2) {
                            aa.d("MBridge SDK M", th2.getMessage());
                        }
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int i2, boolean z) {
        if (campaignEx == null || jumpLoaderResult == null) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis() - this.f12363e;
            com.mbridge.msdk.foundation.entity.d dVar = new com.mbridge.msdk.foundation.entity.d();
            int r2 = w.r(this.f12365g);
            dVar.a(r2);
            dVar.a(w.a(this.f12365g, r2));
            dVar.j(campaignEx.getRequestId());
            dVar.k(campaignEx.getRequestIdNotice());
            dVar.d(i2);
            dVar.i(currentTimeMillis + "");
            dVar.h(campaignEx.getId());
            dVar.f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                dVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), com.ironsource.sdk.constants.b.L));
            }
            dVar.c((this.f12363e / 1000) + "");
            dVar.b(Integer.parseInt(campaignEx.getLandingType()));
            dVar.c(campaignEx.getLinkType());
            dVar.b(this.f12362d);
            dVar.f(jumpLoaderResult.getType());
            if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                dVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), com.ironsource.sdk.constants.b.L));
            }
            if (this.f12370l) {
                dVar.e(jumpLoaderResult.getStatusCode());
                if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                    dVar.e(URLEncoder.encode(jumpLoaderResult.getHeader(), com.ironsource.sdk.constants.b.L));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                    dVar.f(URLEncoder.encode(jumpLoaderResult.getContent(), C.UTF8_NAME));
                }
                if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                    dVar.d(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), com.ironsource.sdk.constants.b.L));
                }
            }
            if (z) {
                this.f12368j.a("click_jump_error", dVar, this.f12362d);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(dVar);
            String a2 = com.mbridge.msdk.foundation.entity.d.a(arrayList);
            if (ak.b(a2)) {
                if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                    com.mbridge.msdk.foundation.same.report.k.a().a(a2);
                } else {
                    new p(this.f12365g, 0).a("click_jump_success", a2, null, null);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(Campaign campaign, String str) {
        try {
            if (!TextUtils.isEmpty(str) && campaign != null) {
                CampaignEx campaignEx = campaign instanceof CampaignEx ? (CampaignEx) campaign : null;
                if ((!str.startsWith("market://") && !str.startsWith("https://play.google.com/")) || ae.a.a(this.f12365g, str, this.f12367i) || campaignEx == null) {
                    return;
                }
                if (!TextUtils.isEmpty(campaignEx.getPackageName())) {
                    ae.a.a(this.f12365g, "market://details?id=" + campaignEx.getPackageName(), this.f12367i);
                    return;
                }
                if (b() == 2) {
                    ae.a(this.f12365g, campaignEx.getClickURL(), campaignEx, this.f12367i);
                } else {
                    ae.a(this.f12365g, campaignEx.getClickURL(), this.f12367i, campaignEx.getCurrentLRid());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z) {
        a(jumpLoaderResult, campaignEx, 1, z);
    }

    private void a(int i2, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (i2 == 2) {
                    ae.a(this.f12365g, str, campaignEx, nativeTrackingListener);
                } else {
                    ae.a(this.f12365g, str, nativeTrackingListener, campaignEx.getCurrentLRid());
                }
            }
        } catch (Throwable th) {
            aa.b("MBridge SDK M", th.getMessage(), th);
        }
    }

    private boolean a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z, int i2) {
        boolean z2 = false;
        if (z) {
            try {
                int parseInt = Integer.parseInt(campaignEx.getLandingType());
                if (parseInt == 1) {
                    ae.a(this.f12365g, jumpLoaderResult.getUrl(), this.f12367i, campaignEx.getCurrentLRid());
                } else if (parseInt == 2) {
                    ae.a(this.f12365g, jumpLoaderResult.getUrl(), campaignEx, this.f12367i);
                } else if (campaignEx.getPackageName() != null) {
                    if (!ae.a.a(this.f12365g, "market://details?id=" + campaignEx.getPackageName(), this.f12367i)) {
                        a(i2, jumpLoaderResult.getUrl(), campaignEx, this.f12367i);
                    }
                } else {
                    a(i2, jumpLoaderResult.getUrl(), campaignEx, this.f12367i);
                }
                z2 = true;
            } catch (Throwable th) {
                aa.b("MBridge SDK M", th.getMessage(), th);
            }
        }
        if (z2) {
            a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f12367i;
            if (nativeTrackingListener != null) {
                nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            a(jumpLoaderResult, campaignEx, true);
            NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f12367i;
            if (nativeTrackingListener2 != null && z) {
                nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    private boolean a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z) {
        boolean z2 = false;
        if (z) {
            try {
                ae.a(this.f12365g, campaignEx.getClickURL(), this.f12367i, campaignEx.getCurrentLRid());
                z2 = true;
            } catch (Throwable th) {
                aa.b("MBridge SDK M", th.getMessage(), th);
            }
        }
        a(jumpLoaderResult, campaignEx, true);
        if (z2) {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f12367i;
            if (nativeTrackingListener != null) {
                nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f12367i;
            if (nativeTrackingListener2 != null) {
                nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (com.mbridge.msdk.foundation.tools.ae.a.a(r7.f12365g, "market://details?id=" + r8.getPackageName(), r7.f12367i) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0145, code lost:
    
        a(r9, r8, true);
        r8 = r7.f12367i;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r8, com.mbridge.msdk.click.entity.JumpLoaderResult r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, boolean):void");
    }

    private int b() {
        try {
            com.mbridge.msdk.c.e eVar = this.f12369k;
            if (eVar != null) {
                return eVar.O();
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(int r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            if (r4 != r0) goto Lc
            boolean r4 = com.mbridge.msdk.foundation.tools.ae.a.a(r5)     // Catch: java.lang.Exception -> L16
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(int, java.lang.String):boolean");
    }

    static /* synthetic */ void a(a aVar, CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(aVar.f12365g, (Class<?>) LoadingActivity.class);
            intent.setFlags(268435456);
            intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            aVar.f12365g.startActivity(intent);
        } catch (Exception e2) {
            aa.b("MBridge SDK M", "Exception", e2);
        }
    }

    static /* synthetic */ void a(a aVar, final boolean z, final Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.click.a.5
            @Override // java.lang.Runnable
            public final void run() {
                if (z && !a.f12359a && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    a.f(a.this);
                }
                if (a.this.f12367i == null || a.f12359a || !MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                    return;
                }
                a.this.f12367i.onDismissLoading(campaign);
            }
        });
    }

    static /* synthetic */ void f(a aVar) {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            aVar.f12365g.sendBroadcast(intent);
        } catch (Exception e2) {
            aa.b("MBridge SDK M", "Exception", e2);
        }
    }
}
