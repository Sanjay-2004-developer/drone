package com.mbridge.msdk.reward.b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.i;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: RewardVideoController.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static String f15378b = "";

    /* renamed from: c, reason: collision with root package name */
    public static String f15379c = "";

    /* renamed from: d, reason: collision with root package name */
    public static String f15380d = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f15381f = null;

    /* renamed from: g, reason: collision with root package name */
    public static String f15382g = "";
    private volatile String A;
    private String B;
    private int F;
    private int G;
    private int H;
    private boolean M;
    private Queue<Integer> U;
    private String V;

    /* renamed from: a, reason: collision with root package name */
    b f15384a;
    private CopyOnWriteArrayList<CampaignEx> ae;
    private List<CampaignEx> af;

    /* renamed from: n, reason: collision with root package name */
    private Context f15391n;

    /* renamed from: o, reason: collision with root package name */
    private int f15392o;

    /* renamed from: p, reason: collision with root package name */
    private com.mbridge.msdk.reward.adapter.c f15393p;

    /* renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.d.c f15394q;

    /* renamed from: r, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.d.a f15395r;

    /* renamed from: s, reason: collision with root package name */
    private volatile InterVideoOutListener f15396s;
    private volatile c t;
    private String u;
    private String v;
    private MBridgeIds w;
    private String z;
    private static ConcurrentHashMap<String, Integer> S = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, String> T = new ConcurrentHashMap<>();

    /* renamed from: h, reason: collision with root package name */
    public static ConcurrentHashMap<String, d> f15383h = new ConcurrentHashMap<>();
    private String x = "";
    private String y = "";
    private int C = 0;
    private int E = 2;
    private boolean I = false;
    private boolean J = false;
    private boolean K = false;
    private boolean L = false;
    private boolean N = false;
    private ArrayList<Integer> O = new ArrayList<>(7);
    private boolean P = false;
    private final Object Q = new Object();

    /* renamed from: e, reason: collision with root package name */
    public boolean f15385e = false;
    private List<CampaignEx> R = new ArrayList();
    private h W = null;
    private volatile boolean X = true;
    private volatile boolean Y = false;
    private volatile boolean Z = false;
    private volatile boolean aa = false;
    private volatile boolean ab = false;
    private volatile boolean ac = false;
    private volatile boolean ad = false;

    /* renamed from: i, reason: collision with root package name */
    volatile boolean f15386i = false;

    /* renamed from: j, reason: collision with root package name */
    volatile boolean f15387j = false;

    /* renamed from: k, reason: collision with root package name */
    volatile boolean f15388k = false;

    /* renamed from: l, reason: collision with root package name */
    volatile boolean f15389l = false;

    /* renamed from: m, reason: collision with root package name */
    volatile boolean f15390m = false;
    private Handler D = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.reward.b.a.1
        /* JADX WARN: Removed duplicated region for block: B:181:0x045d A[Catch: Exception -> 0x0495, TryCatch #6 {Exception -> 0x0495, blocks: (B:159:0x03ea, B:161:0x03f2, B:162:0x03f7, B:164:0x0403, B:165:0x0410, B:167:0x041a, B:169:0x0426, B:171:0x042c, B:174:0x0439, B:176:0x0449, B:178:0x0453, B:181:0x045d, B:183:0x046e, B:186:0x0484), top: B:158:0x03ea }] */
        /* JADX WARN: Removed duplicated region for block: B:183:0x046e A[Catch: Exception -> 0x0495, TryCatch #6 {Exception -> 0x0495, blocks: (B:159:0x03ea, B:161:0x03f2, B:162:0x03f7, B:164:0x0403, B:165:0x0410, B:167:0x041a, B:169:0x0426, B:171:0x042c, B:174:0x0439, B:176:0x0449, B:178:0x0453, B:181:0x045d, B:183:0x046e, B:186:0x0484), top: B:158:0x03ea }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r18) {
            /*
                Method dump skipped, instructions count: 1552
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.b.a.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    };

    public final void a(boolean z) {
        this.I = z;
    }

    public final void b(boolean z) {
        this.J = z;
    }

    public final void a(int i2) {
        this.E = i2;
    }

    public final String a() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
        return cVar != null ? cVar.a(this.P) : "";
    }

    public final String b() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
        return cVar != null ? cVar.a() : "";
    }

    public final void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            ai.a(this.f15391n, "MBridge_ConfirmTitle" + this.v, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            ai.a(this.f15391n, "MBridge_ConfirmContent" + this.v, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            ai.a(this.f15391n, "MBridge_CancelText" + this.v, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        ai.a(this.f15391n, "MBridge_ConfirmText" + this.v, str3.trim());
    }

    public final void c(boolean z) {
        this.N = z;
    }

    public final void a(int i2, int i3, int i4) {
        this.F = i2;
        this.G = i3;
        if (i3 == com.mbridge.msdk.foundation.same.a.f13638r) {
            this.H = i4 < 0 ? 5 : i4;
        }
        if (this.G == com.mbridge.msdk.foundation.same.a.f13637q) {
            this.H = i4 < 0 ? 80 : i4;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i2 == com.mbridge.msdk.foundation.same.a.f13635o ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i3 == com.mbridge.msdk.foundation.same.a.f13637q ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i4);
            f.a();
            String str = this.v;
            String jSONObject2 = jSONObject.toString();
            com.mbridge.msdk.foundation.a.a.a.a().a("ivreward_" + str, jSONObject2);
        } catch (Exception unused) {
            aa.d("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    public static void a(String str, int i2) {
        try {
            if (S == null || !ak.b(str)) {
                return;
            }
            S.put(str, Integer.valueOf(i2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int a(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        try {
            if (!ak.b(str) || (concurrentHashMap = S) == null || !concurrentHashMap.containsKey(str) || (num = S.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = T) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        T.put(str, str2);
    }

    public final void c() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.P || (concurrentHashMap = T) == null || concurrentHashMap.containsKey(a())) {
            return;
        }
        T.remove(a());
    }

    public static void insertExcludeId(String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(str) || campaignEx == null || com.mbridge.msdk.foundation.controller.b.d().g() == null) {
            return;
        }
        j a2 = j.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
        com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
        fVar.a(System.currentTimeMillis());
        fVar.b(str);
        fVar.a(campaignEx.getId());
        a2.a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardVideoController.java */
    public final class d implements com.mbridge.msdk.video.bt.module.b.h {

        /* renamed from: b, reason: collision with root package name */
        private a f15454b;

        /* renamed from: c, reason: collision with root package name */
        private int f15455c;

        /* renamed from: d, reason: collision with root package name */
        private Handler f15456d;

        /* renamed from: e, reason: collision with root package name */
        private int f15457e;

        private d(a aVar, int i2, Handler handler) {
            this.f15457e = 0;
            this.f15454b = aVar;
            this.f15455c = i2;
            this.f15456d = handler;
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a() {
            a.this.f15385e = false;
            try {
                com.mbridge.msdk.reward.a.a aVar = new com.mbridge.msdk.reward.a.a(a.this.v, a.this.I);
                a aVar2 = this.f15454b;
                aVar.a(a.f15379c, (aVar2 == null || aVar2.f15393p == null) ? "" : this.f15454b.f15393p.f15270b, 3, a.f15380d);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                a aVar3 = this.f15454b;
                if (aVar3 != null) {
                    aVar3.P = true;
                    if (this.f15454b.f15393p != null) {
                        this.f15454b.f15393p.f15270b = "";
                    }
                    final a aVar4 = this.f15454b;
                    final int i2 = this.f15455c;
                    com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (a.this.W == null) {
                                    a.this.W = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
                                }
                                i a2 = i.a(a.this.W);
                                if (a2 != null) {
                                    a2.a(a.this.v);
                                }
                            } catch (Throwable unused) {
                                aa.d("RewardVideoController", "can't find DailyPlayCapDao");
                            }
                            if (i2 != 1) {
                                return;
                            }
                            ai.a(a.this.f15391n, a.this.A + "_" + i2, Integer.valueOf(a.this.f15392o + 1));
                        }
                    });
                    if (a.this.J) {
                        a.j(a.this);
                    }
                    if (this.f15454b.f15396s != null) {
                        if (TextUtils.isEmpty(a.f15378b) && !TextUtils.isEmpty(a.f15382g)) {
                            a.f15378b = a.f15382g;
                        }
                        this.f15454b.f15396s.onAdShow(a.f15378b, a.this.w);
                        this.f15457e = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(boolean z, com.mbridge.msdk.videocommon.b.c cVar) {
            try {
                a aVar = this.f15454b;
                if (aVar == null || aVar.f15396s == null) {
                    return;
                }
                if (cVar == null) {
                    cVar = com.mbridge.msdk.videocommon.b.c.b(this.f15454b.B);
                }
                if (a.this.J) {
                    a.j(a.this);
                    a.this.c();
                    com.mbridge.msdk.foundation.same.a.d.d(a.this.v, a.this.a());
                }
                RewardInfo rewardInfo = new RewardInfo(z, cVar.a(), String.valueOf(cVar.b()));
                if (TextUtils.isEmpty(a.f15378b) && !TextUtils.isEmpty(a.f15382g)) {
                    a.f15378b = a.f15382g;
                }
                this.f15454b.f15396s.onAdClose(a.f15378b, a.this.w, rewardInfo);
                this.f15457e = 7;
                this.f15454b.P = false;
                a.this.O.clear();
                this.f15454b = null;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(String str) {
            try {
                a.this.f15385e = false;
                if (this.f15454b != null) {
                    if (a.this.J) {
                        a.j(a.this);
                    }
                    this.f15454b.P = false;
                    if (this.f15454b.f15396s != null) {
                        try {
                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), com.mbridge.msdk.foundation.controller.b.d().g(), "show failed: " + str, a.this.v, a.this.J, "", "", 0L);
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            this.f15454b.f15396s.onShowFail(a.f15378b, a.this.w, str);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                        }
                        this.f15457e = 4;
                    }
                }
            } catch (Exception e3) {
                this.f15457e = 0;
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(boolean z, String str, String str2) {
            try {
                a aVar = this.f15454b;
                if (aVar == null || aVar.f15396s == null) {
                    return;
                }
                if (a.this.J) {
                    a.j(a.this);
                }
                this.f15454b.P = false;
                try {
                    this.f15454b.f15396s.onVideoAdClicked(z, a.this.w);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(String str, String str2) {
            try {
                a aVar = this.f15454b;
                if (aVar == null || aVar.f15396s == null) {
                    return;
                }
                try {
                    this.f15454b.f15396s.onVideoComplete(a.this.w);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
                this.f15457e = 5;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(boolean z, int i2) {
            try {
                a aVar = this.f15454b;
                if (aVar == null || aVar.f15396s == null) {
                    return;
                }
                try {
                    this.f15454b.f15396s.onAdCloseWithIVReward(a.this.w, new RewardInfo(z, i2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void b(String str, String str2) {
            try {
                a aVar = this.f15454b;
                if (aVar == null || aVar.f15396s == null) {
                    return;
                }
                try {
                    this.f15454b.f15396s.onEndcardShow(a.this.w);
                    com.mbridge.msdk.foundation.c.b.a().b(str2 + "_2", 2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
                this.f15457e = 6;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.b.h
        public final void a(int i2, String str, String str2) {
            this.f15457e = i2;
            a aVar = this.f15454b;
            if (aVar == null || aVar.J || this.f15454b.I || this.f15454b.f15394q == null || !this.f15454b.f15394q.s(this.f15457e) || this.f15454b.t == null || c.a(this.f15454b.t) == 1 || c.a(this.f15454b.t) == 3 || a.this.O.contains(Integer.valueOf(this.f15457e))) {
                return;
            }
            a.this.O.add(Integer.valueOf(this.f15457e));
            int B = this.f15454b.f15394q.B() * 1000;
            if (this.f15457e == 4) {
                B = PathInterpolatorCompat.MAX_NUM_POINTS;
            }
            Handler handler = this.f15456d;
            if (handler != null) {
                handler.removeMessages(1001001);
                this.f15456d.sendEmptyMessageDelayed(1001001, B);
                return;
            }
            final HashMap hashMap = new HashMap();
            try {
                String md5 = SameMD5.getMD5(af.c());
                hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                com.mbridge.msdk.reward.c.a.a("2000123", a.this.v, md5, "auto_load", 94, false);
            } catch (Exception unused) {
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f15454b != null) {
                        d.this.f15454b.a(false, hashMap);
                    }
                }
            }, B);
        }
    }

    public final void a(InterVideoOutListener interVideoOutListener) {
        this.f15396s = interVideoOutListener;
        this.t = new c(interVideoOutListener, this.D, this.v);
    }

    public final void b(String str, String str2) {
        try {
            this.f15391n = com.mbridge.msdk.foundation.controller.b.d().g();
            this.v = str2;
            this.A = str;
            this.w = new MBridgeIds(this.A, this.v);
            if (!TextUtils.isEmpty(f15378b)) {
                this.w.setLocalRequestId(f15378b);
            }
            this.f15395r = com.mbridge.msdk.videocommon.d.b.a().b();
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList<CampaignEx> a2;
                    if (a.this.f15391n == null || TextUtils.isEmpty(a.this.v)) {
                        return;
                    }
                    try {
                        com.mbridge.msdk.reward.c.a.a(a.this.f15391n, a.this.v);
                        y.b();
                        y.c(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_RES));
                        y.c(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_HTML));
                        com.mbridge.msdk.videocommon.d.b.a().b(a.this.v);
                        if (ac.a().a("c_d_v_w_i", false) || TextUtils.isEmpty(a.this.v) || (a2 = com.mbridge.msdk.videocommon.a.a.a().a(a.this.v, 1)) == null || a2.size() <= 0) {
                            return;
                        }
                        com.mbridge.msdk.videocommon.download.c.getInstance().createUnitCache(a.this.f15391n, a.this.v, a2, 94, (com.mbridge.msdk.videocommon.listener.a) null);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            aa.b("RewardVideoController", "initRewardVideoController task ", e2);
                        }
                    }
                }
            });
            if (this.W == null) {
                this.W = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
            }
        } catch (Throwable th) {
            aa.b("RewardVideoController", th.getMessage(), th);
        }
    }

    public final void a(boolean z, Map<String, String> map) {
        a(z, "", map);
    }

    private void d() {
        com.mbridge.msdk.foundation.db.f.a(h.a(this.f15391n)).a(this.v);
    }

    private void e() {
        try {
            List<CampaignEx> b2 = com.mbridge.msdk.foundation.db.f.a(h.a(this.f15391n)).b(this.v);
            if (b2 == null || b2.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : b2) {
                if (!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                    com.mbridge.msdk.videocommon.a.b(this.v + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl());
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        com.mbridge.msdk.videocommon.a.b(this.v + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e());
                    }
                } else {
                    com.mbridge.msdk.videocommon.a.b(campaignEx.getAdType(), campaignEx);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r30, java.lang.String r31, java.util.Map<java.lang.String, java.lang.String> r32) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.b.a.a(boolean, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v85, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.mbridge.msdk.reward.b.a] */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.util.List, java.util.concurrent.CopyOnWriteArrayList] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r4v42, types: [com.mbridge.msdk.reward.adapter.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(boolean r23, java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.b.a.b(boolean, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00b5 -> B:13:0x00be). Please report as a decompilation issue!!! */
    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, String str2) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        this.ad = true;
        this.t.a(this.J);
        c.e(this.t, this.A, this.v);
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        a(campaignEx.getRequestId(), str);
        com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
        if (cVar != null && cVar.a(copyOnWriteArrayList, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
            a(copyOnWriteArrayList);
            this.t.b(this.A, this.v);
        } else {
            a(copyOnWriteArrayList, this.f15393p);
        }
        try {
            m.a().a(str2, this.v, copyOnWriteArrayList.get(0).getAdType() + "", "1", str);
            hashMap.put("cache", "1");
            m.a().c(str2, "2000127", hashMap);
            m.a().c(str2, "2000048", hashMap);
            if (copyOnWriteArrayList.size() > 1) {
                m.a().b(copyOnWriteArrayList);
            } else {
                m.a().a(copyOnWriteArrayList.get(0));
            }
        } catch (Exception e2) {
            aa.d("RewardVideoController", e2.getMessage());
        }
    }

    private CopyOnWriteArrayList<CampaignEx> a(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int i2 = 1;
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx != null) {
                            if (campaignEx.getVcn() > i2) {
                                i2 = campaignEx.getVcn();
                            }
                            if (campaignEx.getTokenRule() == 1) {
                                String requestId = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId)) {
                                    if (linkedHashMap.containsKey(requestId)) {
                                        ((List) linkedHashMap.get(requestId)).add(campaignEx);
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(campaignEx);
                                        linkedHashMap.put(requestId, arrayList);
                                    }
                                }
                            } else {
                                String requestId2 = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    if (linkedHashMap2.containsKey(requestId2)) {
                                        ((List) linkedHashMap2.get(requestId2)).add(campaignEx);
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(campaignEx);
                                        linkedHashMap2.put(requestId2, arrayList2);
                                    }
                                }
                            }
                        }
                    }
                    if (linkedHashMap2.size() + linkedHashMap.size() >= i2 && linkedHashMap.size() > 0 && linkedHashMap.entrySet() != null && linkedHashMap.entrySet().iterator() != null && linkedHashMap.entrySet().iterator().next() != null && ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue() != null) {
                        copyOnWriteArrayList.addAll((Collection) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue());
                        com.mbridge.msdk.foundation.same.a.d.a(this.v, str, i2);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return copyOnWriteArrayList;
    }

    private CopyOnWriteArrayList<CampaignEx> b(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null && str.equals(campaignEx.getBidToken())) {
                    copyOnWriteArrayList.add(campaignEx);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar) {
        final CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        final boolean z = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        final int nscpt = campaignEx.getNscpt();
        this.f15386i = false;
        this.f15387j = false;
        this.f15388k = false;
        this.f15389l = false;
        this.f15390m = false;
        com.mbridge.msdk.reward.adapter.b.a().a(this.f15391n, z, nscpt, this.J, this.I ? 287 : 94, this.A, this.v, campaignEx.getRequestId(), copyOnWriteArrayList, new AnonymousClass4(z, campaignEx, cVar, nscpt), new b.i() { // from class: com.mbridge.msdk.reward.b.a.5
            @Override // com.mbridge.msdk.reward.adapter.b.i
            public final void a(String str, String str2, String str3, String str4) {
            }

            @Override // com.mbridge.msdk.reward.adapter.b.i
            public final void a(String str, String str2, String str3, String str4, com.mbridge.msdk.foundation.entity.e eVar) {
                a aVar = a.this;
                a.a(aVar, str2, aVar.af);
                if (!z && a.this.t != null) {
                    if (a.this.f15389l) {
                        return;
                    }
                    a.this.f15389l = true;
                    if (a.this.ae != null && a.this.ae.size() > 0) {
                        eVar.b("errorCode: 3202 errorMessage: temp resource download failed");
                        com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str3, campaignEx.getRequestIdNotice());
                    }
                    c.b(a.this.t, eVar.d());
                    return;
                }
                if (nscpt != 1 || a.this.f15389l || a.this.t == null) {
                    return;
                }
                a.this.f15389l = true;
                if (a.this.ae != null && a.this.ae.size() > 0) {
                    eVar.b("errorCode: 3202 errorMessage: temp resource download failed");
                    com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str3, campaignEx.getRequestIdNotice());
                }
                c.b(a.this.t, eVar.d());
            }
        });
        if (z) {
            com.mbridge.msdk.reward.adapter.b.a().a(this.f15391n, campaignEx, this.A, this.v, campaignEx.getRequestId(), new AnonymousClass6(campaignEx, copyOnWriteArrayList, cVar, z, nscpt));
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$4, reason: invalid class name */
    final class AnonymousClass4 implements b.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15400a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f15401b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f15402c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15403d;

        AnonymousClass4(boolean z, CampaignEx campaignEx, com.mbridge.msdk.reward.adapter.c cVar, int i2) {
            this.f15400a = z;
            this.f15401b = campaignEx;
            this.f15402c = cVar;
            this.f15403d = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.b.c
        public final void a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            a.this.f15386i = true;
            if (!this.f15400a) {
                Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    final CampaignEx next = it.next();
                    if (next != null && next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e()) && !next.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && a.this.D != null) {
                        a.this.D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, null, next.getRewardTemplateMode().e(), a.this.E, AnonymousClass4.this.f15401b, copyOnWriteArrayList, g.a().b(next.getRewardTemplateMode().e()), str, str2, str3, next.getRequestIdNotice(), a.this.f15394q, new b.j() { // from class: com.mbridge.msdk.reward.b.a.4.1.1
                                    @Override // com.mbridge.msdk.reward.adapter.b.j
                                    public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a) {
                                        if (AnonymousClass4.this.f15402c == null || !AnonymousClass4.this.f15402c.a(copyOnWriteArrayList, AnonymousClass4.this.f15400a, AnonymousClass4.this.f15403d)) {
                                            a.a(a.this, str6, a.this.af);
                                            if (a.this.t == null || a.this.f15389l) {
                                                return;
                                            }
                                            a.this.f15389l = true;
                                            com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str7, next.getRequestIdNotice());
                                            }
                                            c.b(a.this.t, eVar.d());
                                            return;
                                        }
                                        if (a.this.t == null || a.this.f15390m) {
                                            return;
                                        }
                                        a.this.f15390m = true;
                                        a.this.a(copyOnWriteArrayList);
                                        a.this.t.b(str5, str6);
                                    }

                                    @Override // com.mbridge.msdk.reward.adapter.b.j
                                    public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar) {
                                        a.a(a.this, str6, a.this.af);
                                        if (a.this.t == null || a.this.f15389l) {
                                            return;
                                        }
                                        a.this.f15389l = true;
                                        if (a.this.ae != null && a.this.ae.size() > 0) {
                                            eVar.b("errorCode: 3301 errorMessage: temp preload failed: " + eVar.d());
                                            com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str7, next.getRequestIdNotice());
                                        }
                                        c.b(a.this.t, eVar.d());
                                    }
                                });
                            }
                        });
                    } else {
                        com.mbridge.msdk.reward.adapter.c cVar = this.f15402c;
                        if (cVar != null && cVar.a(copyOnWriteArrayList, this.f15400a, this.f15403d)) {
                            if (a.this.t != null && !a.this.f15390m) {
                                a.this.f15390m = true;
                                aa.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                                a.this.a(copyOnWriteArrayList);
                                a.this.t.b(str, str2);
                            }
                        } else {
                            a aVar = a.this;
                            a.a(aVar, str2, aVar.af);
                            if (a.this.t != null && !a.this.f15389l) {
                                a.this.f15389l = true;
                                aa.a("RewardVideoController", "Cache onVideoLoadFailForCache");
                                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3503 errorMessage: have no temp but isReady false");
                                if (a.this.ae != null && a.this.ae.size() > 0) {
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str3, next.getRequestIdNotice());
                                }
                                c.b(a.this.t, eVar.d());
                            }
                        }
                    }
                }
                return;
            }
            if (!a.this.f15387j || a.this.f15388k || a.this.D == null) {
                return;
            }
            a.this.f15388k = true;
            a.this.D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.4.2
                @Override // java.lang.Runnable
                public final void run() {
                    com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, str3, AnonymousClass4.this.f15401b.getRequestIdNotice(), str, str2, AnonymousClass4.this.f15401b.getCMPTEntryUrl(), a.this.E, AnonymousClass4.this.f15401b, copyOnWriteArrayList, g.a().b(AnonymousClass4.this.f15401b.getCMPTEntryUrl()), str2, a.this.f15394q, new b.j() { // from class: com.mbridge.msdk.reward.b.a.4.2.1
                        @Override // com.mbridge.msdk.reward.adapter.b.j
                        public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a) {
                            if (AnonymousClass4.this.f15402c == null || !AnonymousClass4.this.f15402c.a(copyOnWriteArrayList, AnonymousClass4.this.f15400a, AnonymousClass4.this.f15403d)) {
                                a.a(a.this, str6, a.this.af);
                                if (a.this.t == null || a.this.f15389l) {
                                    return;
                                }
                                a.this.f15389l = true;
                                com.mbridge.msdk.foundation.entity.e eVar2 = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                                if (a.this.ae != null && a.this.ae.size() > 0) {
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar2, a.this.v, a.this.J, str7, AnonymousClass4.this.f15401b.getRequestIdNotice());
                                }
                                c.b(a.this.t, eVar2.d());
                                return;
                            }
                            if (a.this.t == null || a.this.f15390m) {
                                return;
                            }
                            a.this.f15390m = true;
                            aa.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                            a.this.a(copyOnWriteArrayList);
                            a.this.t.b(str5, str6);
                        }

                        @Override // com.mbridge.msdk.reward.adapter.b.j
                        public final void a(String str4, String str5, String str6, String str7, String str8, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar2) {
                            a.a(a.this, str6, a.this.af);
                            if (a.this.t == null || a.this.f15389l) {
                                return;
                            }
                            a.this.f15389l = true;
                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                eVar2.b("errorCode: 3302 errorMessage: tpl temp preload failed: " + eVar2.d());
                                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar2, a.this.v, a.this.J, str7, AnonymousClass4.this.f15401b.getRequestIdNotice());
                            }
                            c.b(a.this.t, eVar2.d());
                        }
                    }, true);
                }
            });
        }

        @Override // com.mbridge.msdk.reward.adapter.b.c
        public final void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.entity.e eVar) {
            a.this.f15386i = false;
            a aVar = a.this;
            a.a(aVar, str2, aVar.af);
            if (a.this.t == null || a.this.f15389l) {
                return;
            }
            a.this.f15389l = true;
            if (a.this.ae != null && a.this.ae.size() > 0) {
                eVar.b("errorCode: 3201 errorMessage: campaign resource download failed");
                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str3, this.f15401b.getRequestIdNotice());
            }
            c.b(a.this.t, eVar.d());
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$6, reason: invalid class name */
    final class AnonymousClass6 implements b.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f15422a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f15423b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f15424c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15425d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f15426e;

        AnonymousClass6(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar, boolean z, int i2) {
            this.f15422a = campaignEx;
            this.f15423b = copyOnWriteArrayList;
            this.f15424c = cVar;
            this.f15425d = z;
            this.f15426e = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.b.i
        public final void a(final String str, final String str2, final String str3, String str4) {
            a.this.f15387j = true;
            if (!a.this.f15386i || a.this.f15388k || a.this.D == null) {
                return;
            }
            a.this.f15388k = true;
            a.this.D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.6.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.mbridge.msdk.reward.adapter.b.a().a(a.this.N, a.this.D, a.this.I, a.this.J, str3, AnonymousClass6.this.f15422a.getRequestIdNotice(), str, str2, AnonymousClass6.this.f15422a.getCMPTEntryUrl(), a.this.E, AnonymousClass6.this.f15422a, AnonymousClass6.this.f15423b, g.a().b(AnonymousClass6.this.f15422a.getCMPTEntryUrl()), str2, a.this.f15394q, new b.j() { // from class: com.mbridge.msdk.reward.b.a.6.1.1
                        @Override // com.mbridge.msdk.reward.adapter.b.j
                        public final void a(String str5, String str6, String str7, String str8, String str9, a.C0306a c0306a) {
                            if (AnonymousClass6.this.f15424c == null || !AnonymousClass6.this.f15424c.a(AnonymousClass6.this.f15423b, AnonymousClass6.this.f15425d, AnonymousClass6.this.f15426e)) {
                                a.a(a.this, str7, a.this.af);
                                if (a.this.t == null || a.this.f15389l) {
                                    return;
                                }
                                a.this.f15389l = true;
                                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e(15, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (a.this.ae != null && a.this.ae.size() > 0) {
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str8, AnonymousClass6.this.f15422a.getRequestIdNotice());
                                }
                                c.b(a.this.t, eVar.d());
                                return;
                            }
                            if (a.this.t == null || a.this.f15390m) {
                                return;
                            }
                            a.this.f15390m = true;
                            aa.a("RewardVideoController", "Cache onVideoLoadSuccess");
                            a.this.a(AnonymousClass6.this.f15423b);
                            a.this.t.b(str6, str7);
                        }

                        @Override // com.mbridge.msdk.reward.adapter.b.j
                        public final void a(String str5, String str6, String str7, String str8, String str9, a.C0306a c0306a, com.mbridge.msdk.foundation.entity.e eVar) {
                            a.a(a.this, str7, a.this.af);
                            if (a.this.t == null || a.this.f15389l) {
                                return;
                            }
                            a.this.f15389l = true;
                            if (a.this.ae != null && a.this.ae.size() > 0) {
                                eVar.b("errorCode: 3303 errorMessage: tpl temp preload failed: " + eVar.d());
                                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str8, AnonymousClass6.this.f15422a.getRequestIdNotice());
                            }
                            c.b(a.this.t, eVar.d());
                        }
                    }, true);
                }
            });
        }

        @Override // com.mbridge.msdk.reward.adapter.b.i
        public final void a(String str, String str2, String str3, String str4, com.mbridge.msdk.foundation.entity.e eVar) {
            a aVar = a.this;
            a.a(aVar, str2, aVar.af);
            a.this.f15387j = false;
            if (a.this.t == null || a.this.f15389l) {
                return;
            }
            a.this.f15389l = true;
            if (a.this.ae != null && a.this.ae.size() > 0) {
                eVar.b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                com.mbridge.msdk.reward.c.a.a((CampaignEx) a.this.ae.get(0), a.this.f15391n, eVar, a.this.v, a.this.J, str3, this.f15422a.getRequestIdNotice());
            }
            c.b(a.this.t, eVar.d());
        }
    }

    private boolean c(String str, String str2) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
            if (cVar == null || !str.equals(cVar.b())) {
                com.mbridge.msdk.reward.adapter.c cVar2 = new com.mbridge.msdk.reward.adapter.c(this.f15391n, this.A, str);
                this.f15393p = cVar2;
                cVar2.b(this.I);
                this.f15393p.c(this.J);
            }
            this.f15393p.a(this.E);
            this.f15393p.a(this.f15394q);
        } catch (Exception unused) {
        }
        List<CampaignEx> a2 = com.mbridge.msdk.videocommon.a.a.a().a(str, 1, this.J);
        this.af = com.mbridge.msdk.videocommon.a.a.a().b(str, 1, this.J);
        if (a2 != null && a2.size() > 0) {
            com.mbridge.msdk.videocommon.a.a.a().a(str, a2, str2);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.ae;
            if (copyOnWriteArrayList == null) {
                this.ae = new CopyOnWriteArrayList<>();
            } else {
                copyOnWriteArrayList.clear();
            }
            for (CampaignEx campaignEx : a2) {
                campaignEx.setLocalRequestId(str2);
                this.ae.add(campaignEx);
            }
            a(this.ae);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.ae;
        if (copyOnWriteArrayList2 == null) {
            return false;
        }
        copyOnWriteArrayList2.clear();
        return false;
    }

    /* compiled from: RewardVideoController.java */
    private final class c {

        /* renamed from: b, reason: collision with root package name */
        private WeakReference<InterVideoOutListener> f15448b;

        /* renamed from: c, reason: collision with root package name */
        private volatile AtomicInteger f15449c;

        /* renamed from: d, reason: collision with root package name */
        private Handler f15450d;

        /* renamed from: e, reason: collision with root package name */
        private String f15451e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f15452f;

        private c(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.f15448b = new WeakReference<>(interVideoOutListener);
            this.f15449c = new AtomicInteger(0);
            this.f15450d = handler;
            this.f15451e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2) {
            Handler handler = this.f15450d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.f15448b == null || this.f15449c.get() == 2 || this.f15450d == null) {
                return;
            }
            this.f15449c.set(2);
            if (a.this.aa) {
                return;
            }
            a.this.aa = true;
            if (this.f15448b.get() == null) {
                if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                    m.a().a("2000048", a.this.w.getLocalRequestId(), a.this.R, a.this.v, "");
                    return;
                }
                return;
            }
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            obtain.setData(bundle);
            obtain.obj = str2;
            obtain.what = 9;
            this.f15450d.sendMessage(obtain);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str, String str2) {
            Handler handler = this.f15450d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.f15448b == null || this.f15449c.get() == 2 || this.f15450d == null) {
                return;
            }
            if (this.f15449c.get() == 1) {
                this.f15449c.set(3);
            }
            if (a.this.aa) {
                return;
            }
            a.this.aa = true;
            if (this.f15448b.get() == null) {
                if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                    m.a().a("2000048", a.this.w.getLocalRequestId(), a.this.R, a.this.v, "");
                }
            } else {
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                obtain.setData(bundle);
                obtain.obj = str2;
                obtain.what = 9;
                this.f15450d.sendMessage(obtain);
            }
            if (a.this.ab) {
                this.f15449c.set(2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(String str, String str2) {
            if (this.f15450d != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 18;
                if (!TextUtils.isEmpty(str2)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("local_id", str2);
                    obtain.setData(bundle);
                }
                this.f15450d.sendMessage(obtain);
            }
        }

        public final void a(boolean z) {
            this.f15452f = z;
        }

        static /* synthetic */ void a(c cVar, String str) {
            if (a.this.f15393p != null) {
                a.this.f15393p.a(a.this.f15384a);
                if (a.this.J) {
                    if (a.this.f15393p.a((a.this.R == null || a.this.R.size() == 0) ? null : (CampaignEx) a.this.R.get(0), true, m.a().b(cVar.f15451e, str), 2)) {
                        return;
                    }
                }
                a.this.f15393p.a((com.mbridge.msdk.reward.adapter.a) null);
            }
            Handler handler = cVar.f15450d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (cVar.f15448b == null || cVar.f15449c.get() == 2 || cVar.f15450d == null) {
                return;
            }
            a.this.ab = true;
            if (!a.this.ad || str.contains("resource load timeout")) {
                a.this.ac = true;
            }
            if (a.this.aa) {
                cVar.f15449c.set(2);
            }
            if (a.this.ab && a.this.ac && !a.this.aa) {
                cVar.f15449c.set(2);
                if (cVar.f15448b.get() == null) {
                    if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000047", a.this.x, a.this.R, a.this.v, str);
                        return;
                    }
                    return;
                }
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 16;
                cVar.f15450d.sendMessage(obtain);
            }
        }

        static /* synthetic */ int a(c cVar) {
            return cVar.f15449c.get();
        }

        static /* synthetic */ void a(c cVar, int i2) {
            cVar.f15449c.set(i2);
        }

        static /* synthetic */ void d(c cVar, String str, String str2) {
            cVar.f15449c.set(2);
            cVar.c(str, str2);
        }

        static /* synthetic */ void e(c cVar, String str, String str2) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f15448b;
            if (weakReference == null || weakReference.get() == null || cVar.f15450d == null || a.this.Z) {
                return;
            }
            a.this.Z = true;
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
            obtain.setData(bundle);
            obtain.obj = str2;
            obtain.what = 17;
            cVar.f15450d.sendMessage(obtain);
            if (ac.a().a("l_s_i_l_v_s", false)) {
                cVar.b(str, str2);
            }
        }

        static /* synthetic */ void b(c cVar, String str) {
            if (cVar.f15448b == null || cVar.f15449c.get() == 2 || cVar.f15450d == null) {
                return;
            }
            a.this.ac = true;
            if (str.contains("resource load timeout")) {
                a.this.ab = true;
            }
            if (a.this.ac && a.this.ab && !a.this.aa) {
                cVar.f15449c.set(2);
                Message obtain = Message.obtain();
                if (cVar.f15448b.get() == null) {
                    if (a.this.M && ac.a().a("r_l_b_m_t_r_i", true)) {
                        m.a().a("2000047", a.this.x, a.this.R, a.this.v, str);
                        return;
                    }
                    return;
                }
                obtain.obj = str;
                obtain.what = 16;
                cVar.f15450d.sendMessage(obtain);
            }
        }

        static /* synthetic */ void f(c cVar, String str, String str2) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f15448b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            if ((cVar.f15449c.get() != 1 && cVar.f15449c.get() != 3) || cVar.f15450d == null || a.this.Z) {
                return;
            }
            a.this.Z = true;
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
            obtain.setData(bundle);
            obtain.obj = str2;
            obtain.what = 17;
            cVar.f15450d.sendMessage(obtain);
            if (ac.a().a("l_s_i_l_v_s", false)) {
                cVar.a(str, str2);
            }
        }
    }

    private void f() {
        try {
            List<com.mbridge.msdk.videocommon.b.b> y = this.f15394q.y();
            if (y == null || y.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < y.size(); i2++) {
                com.mbridge.msdk.videocommon.b.b bVar = y.get(i2);
                ai.a(this.f15391n, this.A + "_" + bVar.a(), 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean g() {
        try {
            List<com.mbridge.msdk.videocommon.b.b> y = this.f15394q.y();
            if (this.f15395r == null) {
                this.f15395r = com.mbridge.msdk.videocommon.d.b.a().b();
            }
            Map<String, Integer> j2 = this.f15395r.j();
            if (y == null || y.size() <= 0) {
                return true;
            }
            for (int i2 = 0; i2 < y.size(); i2++) {
                com.mbridge.msdk.videocommon.b.b bVar = y.get(i2);
                int intValue = j2.containsKey(bVar.a() + "") ? j2.get(bVar.a() + "").intValue() : 0;
                Object b2 = ai.b(this.f15391n, this.A + "_" + bVar.a(), 0);
                if ((b2 != null ? ((Integer) b2).intValue() : 0) < intValue) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d("RewardVideoController", e2.getMessage());
            return true;
        }
    }

    private void a(Queue<Integer> queue, boolean z, String str, Map<String, String> map) {
        int intValue;
        try {
            if (queue != null) {
                try {
                    if (queue.size() > 0) {
                        intValue = queue.poll().intValue();
                        this.w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
                        a(1, intValue, z, str, map);
                        return;
                    }
                } catch (Exception e2) {
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.ae;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        com.mbridge.msdk.reward.c.a.a(this.ae.get(0), this.f15391n, new com.mbridge.msdk.foundation.entity.e(0, "can't show because unknow error"), this.v, this.J, "", "");
                    }
                    b("can't show because unknow error");
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            a(1, intValue, z, str, map);
            return;
        } catch (Exception e3) {
            if (this.ae != null && this.ae.size() > 0) {
                com.mbridge.msdk.reward.c.a.a(this.ae.get(0), this.f15391n, new com.mbridge.msdk.foundation.entity.e(0, "load mv api error:" + e3.getMessage()), this.v, this.J, "", "");
            }
            b("load mv api error:" + e3.getMessage());
            return;
        }
        intValue = 25;
        this.w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (this.t != null) {
            this.ac = true;
            c.a(this.t, str);
        }
    }

    private void a(int i2, int i3, boolean z, String str, Map<String, String> map) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
            if (cVar == null || !this.v.equals(cVar.b())) {
                com.mbridge.msdk.reward.adapter.c cVar2 = new com.mbridge.msdk.reward.adapter.c(this.f15391n, this.A, this.v);
                this.f15393p = cVar2;
                cVar2.b(this.I);
                this.f15393p.c(this.J);
            }
            if (this.I) {
                this.f15393p.a(this.F, this.G, this.H);
            }
            this.f15393p.a(this.E);
            this.f15393p.a(this.f15394q);
            RunnableC0290a runnableC0290a = new RunnableC0290a(this.f15393p, i2, z, str);
            runnableC0290a.a(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            runnableC0290a.a(i3);
            b bVar = new b(this.f15393p, z);
            this.f15384a = bVar;
            bVar.a(runnableC0290a);
            this.f15393p.a(this.f15384a);
            this.w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            this.y = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
            this.f15393p.a(i2, i3, z, str, this.N, map);
            this.D.postDelayed(runnableC0290a, i3 * 1000);
        } catch (Exception e2) {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.ae;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                com.mbridge.msdk.reward.c.a.a(this.ae.get(0), this.f15391n, new com.mbridge.msdk.foundation.entity.e(0, e2.getMessage()), this.v, this.J, "", "");
            }
            b(e2.getMessage());
        }
    }

    private void c(String str) {
        com.mbridge.msdk.videocommon.d.c cVar;
        com.mbridge.msdk.videocommon.d.c cVar2;
        boolean c2;
        boolean d2;
        Map<String, Integer> j2;
        int i2 = 1;
        try {
            com.mbridge.msdk.videocommon.d.a aVar = this.f15395r;
            int intValue = (aVar == null || (j2 = aVar.j()) == null || !j2.containsKey("1")) ? 0 : j2.get("1").intValue();
            if (ai.b(this.f15391n, this.A + "_1", 0) != null) {
                this.f15392o = ((Integer) ai.b(this.f15391n, this.A + "_1", 0)).intValue();
            }
            if (this.f15393p == null) {
                j();
            }
            if (this.f15393p != null) {
                aa.d("RewardVideoController", "controller 819");
                if (this.J) {
                    c2 = h();
                } else {
                    c2 = this.f15393p.c();
                }
                if (c2) {
                    if (this.f15392o >= intValue && intValue > 0) {
                        this.f15385e = false;
                        return;
                    }
                    aa.b("RewardVideoController", "invoke adapter show isReady");
                    d dVar = new d(this, 1, this.D);
                    f15383h.put(this.v, dVar);
                    this.f15393p.a(dVar, str, this.u, this.E, this.z);
                    this.f15385e = false;
                    return;
                }
                if (this.J) {
                    d2 = i();
                } else {
                    d2 = this.f15393p.d();
                }
                if (d2) {
                    aa.b("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    d dVar2 = new d(this, i2, this.D);
                    f15383h.put(this.v, dVar2);
                    this.f15393p.a(dVar2, str, this.u, this.E, this.z);
                    this.f15385e = false;
                    return;
                }
            }
            if (this.f15392o != 0) {
                ai.a(this.f15391n, this.A + "_1", 0);
                c(str);
                return;
            }
            this.f15385e = false;
            if (this.f15396s != null) {
                try {
                    this.f15396s.onShowFail(f15378b, this.w, "can't show because load is failed");
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            if (this.I || this.J || (cVar2 = this.f15394q) == null || !cVar2.s(4) || this.t == null || c.a(this.t) == 1 || c.a(this.t) == 3) {
                return;
            }
            HashMap hashMap = new HashMap();
            try {
                String md5 = SameMD5.getMD5(af.c());
                hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                com.mbridge.msdk.reward.c.a.a("2000123", this.v, md5, "auto_load", 94, false);
            } catch (Exception unused) {
            }
            a(false, (Map<String, String>) hashMap);
        } catch (Exception e3) {
            this.f15385e = false;
            if (MBridgeConstans.DEBUG) {
                aa.d("RewardVideoController", e3.getLocalizedMessage());
            }
            if (this.f15396s != null) {
                try {
                    this.f15396s.onShowFail(f15378b, this.w, "show exception");
                } catch (Exception unused2) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
            if (this.I || this.J || (cVar = this.f15394q) == null || !cVar.s(4) || this.t == null || c.a(this.t) == 1 || c.a(this.t) == 3) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            try {
                String md52 = SameMD5.getMD5(af.c());
                hashMap2.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md52);
                com.mbridge.msdk.reward.c.a.a("2000123", this.v, md52, "auto_load", 94, false);
            } catch (Exception unused3) {
            }
            a(false, (Map<String, String>) hashMap2);
        }
    }

    public final boolean d(boolean z) {
        try {
            if (k()) {
                return false;
            }
            if (this.J) {
                try {
                    return h();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (this.f15393p == null) {
                j();
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f15393p;
            if (cVar == null) {
                return false;
            }
            boolean c2 = cVar.c();
            return !c2 ? this.f15393p.d() : c2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private boolean h() {
        if (this.f15393p == null) {
            j();
        }
        List<com.mbridge.msdk.foundation.entity.b> a2 = com.mbridge.msdk.videocommon.a.a.a().a(this.v);
        if (a2 == null || a2.size() <= 0) {
            return false;
        }
        String c2 = com.mbridge.msdk.foundation.same.a.d.c(this.v);
        boolean a3 = TextUtils.isEmpty(c2) ? false : a(a2, c2);
        if (a3) {
            return a3;
        }
        for (com.mbridge.msdk.foundation.entity.b bVar : a2) {
            if (bVar != null) {
                this.f15393p.a(bVar.b());
                this.f15393p.f15271c = bVar.f();
                if (this.f15393p.c()) {
                    return true;
                }
            }
        }
        return a3;
    }

    private boolean a(List<com.mbridge.msdk.foundation.entity.b> list, String str) {
        if (list == null) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.b bVar : list) {
            if (bVar != null && str.equals(bVar.a())) {
                this.f15393p.a(bVar.b());
                this.f15393p.f15271c = bVar.f();
                if (this.f15393p.c()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        if (this.f15393p == null) {
            j();
        }
        List<com.mbridge.msdk.foundation.entity.b> a2 = com.mbridge.msdk.videocommon.a.a.a().a(this.v);
        if (a2 == null || a2.size() <= 0) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.b bVar : a2) {
            if (bVar != null) {
                this.f15393p.a(bVar.b());
                this.f15393p.f15271c = bVar.f();
                if (this.f15393p.d()) {
                    return true;
                }
                com.mbridge.msdk.videocommon.a.a.a().c(this.v, bVar.b());
            }
        }
        return false;
    }

    private void j() {
        com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(this.f15391n, this.A, this.v);
        this.f15393p = cVar;
        cVar.b(this.I);
        this.f15393p.c(this.J);
        if (this.I) {
            this.f15393p.a(this.F, this.G, this.H);
        }
        this.f15393p.a(this.f15394q);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.b.a.a(java.lang.String, java.lang.String, java.lang.String):void");
    }

    private boolean k() {
        try {
            if (this.W == null) {
                this.W = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
            }
            i a2 = i.a(this.W);
            if (this.f15394q == null) {
                this.f15394q = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.v, this.I);
            }
            int d2 = this.f15394q.d();
            if (a2 != null) {
                return a2.a(this.v, d2);
            }
            return false;
        } catch (Throwable unused) {
            aa.d("RewardVideoController", "cap check error");
            return false;
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$a, reason: collision with other inner class name */
    public class RunnableC0290a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final com.mbridge.msdk.reward.adapter.c f15436b;

        /* renamed from: c, reason: collision with root package name */
        private final int f15437c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f15438d;

        /* renamed from: g, reason: collision with root package name */
        private int f15441g;

        /* renamed from: h, reason: collision with root package name */
        private String f15442h;

        /* renamed from: f, reason: collision with root package name */
        private String f15440f = "";

        /* renamed from: e, reason: collision with root package name */
        private boolean f15439e = false;

        public RunnableC0290a(com.mbridge.msdk.reward.adapter.c cVar, int i2, boolean z, String str) {
            this.f15436b = cVar;
            this.f15437c = i2;
            this.f15438d = z;
            if (cVar != null) {
                cVar.d(false);
            }
            this.f15442h = str;
        }

        public final void a() {
            this.f15439e = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = "2";
            if (this.f15439e) {
                return;
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f15436b;
            if (cVar != null) {
                cVar.d(true);
            }
            aa.d("RewardVideoController", "adSource=" + this.f15437c + " CommonCancelTimeTask mIsDevCall：" + this.f15438d);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("timeout", this.f15441g + "");
                hashMap.put("result", "2");
                if (!this.f15438d) {
                    str = "1";
                }
                hashMap.put("auto_load", str.concat(""));
                if (TextUtils.isEmpty(this.f15440f)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, a.this.v);
                }
                hashMap.put("bid_tk", this.f15442h);
                m.a().a("2000126", this.f15440f, hashMap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
            try {
                com.mbridge.msdk.reward.c.a.a(null, a.this.f15391n, new com.mbridge.msdk.foundation.entity.e(2, "v3 is timeout"), a.this.v, a.this.J, "", "");
            } catch (Exception unused) {
            }
            a.this.b("v3 is timeout");
        }

        public final void a(String str) {
            this.f15440f = str;
        }

        public final void a(int i2) {
            this.f15441g = i2;
        }
    }

    /* compiled from: RewardVideoController.java */
    public class b implements com.mbridge.msdk.reward.adapter.a {

        /* renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.reward.adapter.c f15444b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f15445c;

        /* renamed from: d, reason: collision with root package name */
        private RunnableC0290a f15446d;

        public b(com.mbridge.msdk.reward.adapter.c cVar, boolean z) {
            this.f15444b = cVar;
            this.f15445c = z;
        }

        public final void a(RunnableC0290a runnableC0290a) {
            this.f15446d = runnableC0290a;
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public final void a(String str) {
            RunnableC0290a runnableC0290a = this.f15446d;
            if (runnableC0290a != null) {
                runnableC0290a.a();
                a.this.D.removeCallbacks(this.f15446d);
            }
            if (a.this.t != null) {
                c.f(a.this.t, a.this.A, a.this.v);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public final void a(List<CampaignEx> list) {
            RunnableC0290a runnableC0290a = this.f15446d;
            if (runnableC0290a != null) {
                runnableC0290a.a();
                a.this.D.removeCallbacks(this.f15446d);
            }
            a.this.a(list);
            if (a.this.t != null) {
                a.this.t.a(a.this.A, a.this.v);
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f15444b;
            if (cVar != null) {
                cVar.f15279k = false;
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public final void a(List<CampaignEx> list, String str) {
            RunnableC0290a runnableC0290a = this.f15446d;
            if (runnableC0290a != null) {
                runnableC0290a.a();
                a.this.D.removeCallbacks(this.f15446d);
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f15444b;
            if (cVar != null) {
                cVar.f15279k = false;
                this.f15444b.a((com.mbridge.msdk.reward.adapter.a) null);
                this.f15444b = null;
            }
            a.this.a(list);
            if (a.this.t != null) {
                c.a(a.this.t, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.R = list;
    }

    static /* synthetic */ void j(a aVar) {
        String str;
        if (aVar.w != null) {
            if (aVar.P) {
                String a2 = aVar.a();
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = T;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(a2) && !TextUtils.isEmpty(T.get(a2))) {
                    str = T.get(a2);
                    aVar.w.setBidToken(str);
                }
            }
            str = "";
            aVar.w.setBidToken(str);
        }
    }

    static /* synthetic */ void a(a aVar, String str, List list) {
        if (list != null) {
            try {
                if (list.size() <= 0 || aVar.aa) {
                    return;
                }
                com.mbridge.msdk.foundation.db.f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a((List<CampaignEx>) list, str);
            } catch (Throwable th) {
                aa.d("RewardVideoController", th.getMessage());
            }
        }
    }
}
