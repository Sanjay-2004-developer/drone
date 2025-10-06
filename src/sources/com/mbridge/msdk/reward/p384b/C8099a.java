package com.mbridge.msdk.reward.p384b;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7589b;
import com.mbridge.msdk.foundation.entity.C7592e;
import com.mbridge.msdk.foundation.entity.C7593f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7547i;
import com.mbridge.msdk.foundation.p337db.C7548j;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.reward.adapter.C8097b;
import com.mbridge.msdk.reward.adapter.C8098c;
import com.mbridge.msdk.reward.adapter.InterfaceC8096a;
import com.mbridge.msdk.reward.p383a.C8093a;
import com.mbridge.msdk.reward.p385c.C8100a;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p420a.C8512a;
import com.mbridge.msdk.videocommon.p421b.C8514b;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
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
/* renamed from: com.mbridge.msdk.reward.b.a */
/* loaded from: classes3.dex */
public class C8099a {

    /* renamed from: b */
    public static String f22485b = "";

    /* renamed from: c */
    public static String f22486c = "";

    /* renamed from: d */
    public static String f22487d = "";

    /* renamed from: f */
    public static String f22488f = null;

    /* renamed from: g */
    public static String f22489g = "";

    /* renamed from: A */
    private volatile String f22491A;

    /* renamed from: B */
    private String f22492B;

    /* renamed from: F */
    private int f22496F;

    /* renamed from: G */
    private int f22497G;

    /* renamed from: H */
    private int f22498H;

    /* renamed from: M */
    private boolean f22503M;

    /* renamed from: U */
    private Queue<Integer> f22509U;

    /* renamed from: V */
    private String f22510V;

    /* renamed from: a */
    b f22515a;

    /* renamed from: ae */
    private CopyOnWriteArrayList<CampaignEx> f22520ae;

    /* renamed from: af */
    private List<CampaignEx> f22521af;

    /* renamed from: n */
    private Context f22528n;

    /* renamed from: o */
    private int f22529o;

    /* renamed from: p */
    private C8098c f22530p;

    /* renamed from: q */
    private C8521c f22531q;

    /* renamed from: r */
    private C8519a f22532r;

    /* renamed from: s */
    private volatile InterVideoOutListener f22533s;

    /* renamed from: t */
    private volatile c f22534t;

    /* renamed from: u */
    private String f22535u;

    /* renamed from: v */
    private String f22536v;

    /* renamed from: w */
    private MBridgeIds f22537w;

    /* renamed from: z */
    private String f22540z;

    /* renamed from: S */
    private static ConcurrentHashMap<String, Integer> f22483S = new ConcurrentHashMap<>();

    /* renamed from: T */
    private static ConcurrentHashMap<String, String> f22484T = new ConcurrentHashMap<>();

    /* renamed from: h */
    public static ConcurrentHashMap<String, d> f22490h = new ConcurrentHashMap<>();

    /* renamed from: x */
    private String f22538x = "";

    /* renamed from: y */
    private String f22539y = "";

    /* renamed from: C */
    private int f22493C = 0;

    /* renamed from: E */
    private int f22495E = 2;

    /* renamed from: I */
    private boolean f22499I = false;

    /* renamed from: J */
    private boolean f22500J = false;

    /* renamed from: K */
    private boolean f22501K = false;

    /* renamed from: L */
    private boolean f22502L = false;

    /* renamed from: N */
    private boolean f22504N = false;

    /* renamed from: O */
    private ArrayList<Integer> f22505O = new ArrayList<>(7);

    /* renamed from: P */
    private boolean f22506P = false;

    /* renamed from: Q */
    private final Object f22507Q = new Object();

    /* renamed from: e */
    public boolean f22522e = false;

    /* renamed from: R */
    private List<CampaignEx> f22508R = new ArrayList();

    /* renamed from: W */
    private C7546h f22511W = null;

    /* renamed from: X */
    private volatile boolean f22512X = true;

    /* renamed from: Y */
    private volatile boolean f22513Y = false;

    /* renamed from: Z */
    private volatile boolean f22514Z = false;

    /* renamed from: aa */
    private volatile boolean f22516aa = false;

    /* renamed from: ab */
    private volatile boolean f22517ab = false;

    /* renamed from: ac */
    private volatile boolean f22518ac = false;

    /* renamed from: ad */
    private volatile boolean f22519ad = false;

    /* renamed from: i */
    volatile boolean f22523i = false;

    /* renamed from: j */
    volatile boolean f22524j = false;

    /* renamed from: k */
    volatile boolean f22525k = false;

    /* renamed from: l */
    volatile boolean f22526l = false;

    /* renamed from: m */
    volatile boolean f22527m = false;

    /* renamed from: D */
    private Handler f22494D = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.reward.b.a.1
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
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.p384b.C8099a.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    };

    /* renamed from: a */
    public final void m27457a(boolean z) {
        this.f22499I = z;
    }

    /* renamed from: b */
    public final void m27462b(boolean z) {
        this.f22500J = z;
    }

    /* renamed from: a */
    public final void m27452a(int i2) {
        this.f22495E = i2;
    }

    /* renamed from: a */
    public final String m27451a() {
        C8098c c8098c = this.f22530p;
        return c8098c != null ? c8098c.m27361a(this.f22506P) : "";
    }

    /* renamed from: b */
    public final String m27460b() {
        C8098c c8098c = this.f22530p;
        return c8098c != null ? c8098c.m27360a() : "";
    }

    /* renamed from: a */
    public final void m27456a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            C7720ai.m26315a(this.f22528n, "MBridge_ConfirmTitle" + this.f22536v, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            C7720ai.m26315a(this.f22528n, "MBridge_ConfirmContent" + this.f22536v, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            C7720ai.m26315a(this.f22528n, "MBridge_CancelText" + this.f22536v, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        C7720ai.m26315a(this.f22528n, "MBridge_ConfirmText" + this.f22536v, str3.trim());
    }

    /* renamed from: c */
    public final void m27464c(boolean z) {
        this.f22504N = z;
    }

    /* renamed from: a */
    public final void m27453a(int i2, int i3, int i4) {
        this.f22496F = i2;
        this.f22497G = i3;
        if (i3 == C7604a.f20494r) {
            this.f22498H = i4 < 0 ? 5 : i4;
        }
        if (this.f22497G == C7604a.f20493q) {
            this.f22498H = i4 < 0 ? 80 : i4;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i2 == C7604a.f20491o ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i3 == C7604a.f20493q ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i4);
            C7354f.m24384a();
            String str = this.f22536v;
            String jSONObject2 = jSONObject.toString();
            C7525a.m25066a().m25070a("ivreward_" + str, jSONObject2);
        } catch (Exception unused) {
            C7712aa.m26198d("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    /* renamed from: a */
    public static void m27400a(String str, int i2) {
        try {
            if (f22483S == null || !C7722ak.m26318b(str)) {
                return;
            }
            f22483S.put(str, Integer.valueOf(i2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static int m27392a(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        try {
            if (!C7722ak.m26318b(str) || (concurrentHashMap = f22483S) == null || !concurrentHashMap.containsKey(str) || (num = f22483S.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static void m27401a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = f22484T) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        f22484T.put(str, str2);
    }

    /* renamed from: c */
    public final void m27463c() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.f22506P || (concurrentHashMap = f22484T) == null || concurrentHashMap.containsKey(m27451a())) {
            return;
        }
        f22484T.remove(m27451a());
    }

    public static void insertExcludeId(String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(str) || campaignEx == null || C7535b.m25216d().m25238g() == null) {
            return;
        }
        C7548j m25349a = C7548j.m25349a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        C7593f c7593f = new C7593f();
        c7593f.m25476a(System.currentTimeMillis());
        c7593f.m25479b(str);
        c7593f.m25477a(campaignEx.getId());
        m25349a.m25351a(c7593f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$d */
    public final class d implements InterfaceC8265h {

        /* renamed from: b */
        private C8099a f22598b;

        /* renamed from: c */
        private int f22599c;

        /* renamed from: d */
        private Handler f22600d;

        /* renamed from: e */
        private int f22601e;

        private d(C8099a c8099a, int i2, Handler handler) {
            this.f22601e = 0;
            this.f22598b = c8099a;
            this.f22599c = i2;
            this.f22600d = handler;
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27488a() {
            C8099a.this.f22522e = false;
            try {
                C8093a c8093a = new C8093a(C8099a.this.f22536v, C8099a.this.f22499I);
                C8099a c8099a = this.f22598b;
                c8093a.m27257a(C8099a.f22486c, (c8099a == null || c8099a.f22530p == null) ? "" : this.f22598b.f22530p.f22368b, 3, C8099a.f22487d);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                C8099a c8099a2 = this.f22598b;
                if (c8099a2 != null) {
                    c8099a2.f22506P = true;
                    if (this.f22598b.f22530p != null) {
                        this.f22598b.f22530p.f22368b = "";
                    }
                    final C8099a c8099a3 = this.f22598b;
                    final int i2 = this.f22599c;
                    C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (C8099a.this.f22511W == null) {
                                    C8099a.this.f22511W = C7546h.m25341a(C7535b.m25216d().m25238g());
                                }
                                C7547i m25344a = C7547i.m25344a(C8099a.this.f22511W);
                                if (m25344a != null) {
                                    m25344a.m25347a(C8099a.this.f22536v);
                                }
                            } catch (Throwable unused) {
                                C7712aa.m26198d("RewardVideoController", "can't find DailyPlayCapDao");
                            }
                            if (i2 != 1) {
                                return;
                            }
                            C7720ai.m26315a(C8099a.this.f22528n, C8099a.this.f22491A + "_" + i2, Integer.valueOf(C8099a.this.f22529o + 1));
                        }
                    });
                    if (C8099a.this.f22500J) {
                        C8099a.m27433j(C8099a.this);
                    }
                    if (this.f22598b.f22533s != null) {
                        if (TextUtils.isEmpty(C8099a.f22485b) && !TextUtils.isEmpty(C8099a.f22489g)) {
                            C8099a.f22485b = C8099a.f22489g;
                        }
                        this.f22598b.f22533s.onAdShow(C8099a.f22485b, C8099a.this.f22537w);
                        this.f22601e = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27493a(boolean z, C8515c c8515c) {
            try {
                C8099a c8099a = this.f22598b;
                if (c8099a == null || c8099a.f22533s == null) {
                    return;
                }
                if (c8515c == null) {
                    c8515c = C8515c.m28725b(this.f22598b.f22492B);
                }
                if (C8099a.this.f22500J) {
                    C8099a.m27433j(C8099a.this);
                    C8099a.this.m27463c();
                    C7608d.m25669d(C8099a.this.f22536v, C8099a.this.m27451a());
                }
                RewardInfo rewardInfo = new RewardInfo(z, c8515c.m28727a(), String.valueOf(c8515c.m28730b()));
                if (TextUtils.isEmpty(C8099a.f22485b) && !TextUtils.isEmpty(C8099a.f22489g)) {
                    C8099a.f22485b = C8099a.f22489g;
                }
                this.f22598b.f22533s.onAdClose(C8099a.f22485b, C8099a.this.f22537w, rewardInfo);
                this.f22601e = 7;
                this.f22598b.f22506P = false;
                C8099a.this.f22505O.clear();
                this.f22598b = null;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27490a(String str) {
            try {
                C8099a.this.f22522e = false;
                if (this.f22598b != null) {
                    if (C8099a.this.f22500J) {
                        C8099a.m27433j(C8099a.this);
                    }
                    this.f22598b.f22506P = false;
                    if (this.f22598b.f22533s != null) {
                        try {
                            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                C8100a.m27502a((CampaignEx) C8099a.this.f22520ae.get(0), C7535b.m25216d().m25238g(), "show failed: " + str, C8099a.this.f22536v, C8099a.this.f22500J, "", "", 0L);
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            this.f22598b.f22533s.onShowFail(C8099a.f22485b, C8099a.this.f22537w, str);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                e2.printStackTrace();
                            }
                        }
                        this.f22601e = 4;
                    }
                }
            } catch (Exception e3) {
                this.f22601e = 0;
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27494a(boolean z, String str, String str2) {
            try {
                C8099a c8099a = this.f22598b;
                if (c8099a == null || c8099a.f22533s == null) {
                    return;
                }
                if (C8099a.this.f22500J) {
                    C8099a.m27433j(C8099a.this);
                }
                this.f22598b.f22506P = false;
                try {
                    this.f22598b.f22533s.onVideoAdClicked(z, C8099a.this.f22537w);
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

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27491a(String str, String str2) {
            try {
                C8099a c8099a = this.f22598b;
                if (c8099a == null || c8099a.f22533s == null) {
                    return;
                }
                try {
                    this.f22598b.f22533s.onVideoComplete(C8099a.this.f22537w);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
                this.f22601e = 5;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27492a(boolean z, int i2) {
            try {
                C8099a c8099a = this.f22598b;
                if (c8099a == null || c8099a.f22533s == null) {
                    return;
                }
                try {
                    this.f22598b.f22533s.onAdCloseWithIVReward(C8099a.this.f22537w, new RewardInfo(z, i2));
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

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: b */
        public final void mo27495b(String str, String str2) {
            try {
                C8099a c8099a = this.f22598b;
                if (c8099a == null || c8099a.f22533s == null) {
                    return;
                }
                try {
                    this.f22598b.f22533s.onEndcardShow(C8099a.this.f22537w);
                    C7532b.m25161a().m25178b(str2 + "_2", 2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
                this.f22601e = 6;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
        /* renamed from: a */
        public final void mo27489a(int i2, String str, String str2) {
            this.f22601e = i2;
            C8099a c8099a = this.f22598b;
            if (c8099a == null || c8099a.f22500J || this.f22598b.f22499I || this.f22598b.f22531q == null || !this.f22598b.f22531q.m28827s(this.f22601e) || this.f22598b.f22534t == null || c.m27472a(this.f22598b.f22534t) == 1 || c.m27472a(this.f22598b.f22534t) == 3 || C8099a.this.f22505O.contains(Integer.valueOf(this.f22601e))) {
                return;
            }
            C8099a.this.f22505O.add(Integer.valueOf(this.f22601e));
            int m28779B = this.f22598b.f22531q.m28779B() * 1000;
            if (this.f22601e == 4) {
                m28779B = PathInterpolatorCompat.MAX_NUM_POINTS;
            }
            Handler handler = this.f22600d;
            if (handler != null) {
                handler.removeMessages(1001001);
                this.f22600d.sendEmptyMessageDelayed(1001001, m28779B);
                return;
            }
            final HashMap hashMap = new HashMap();
            try {
                String md5 = SameMD5.getMD5(C7717af.m26279c());
                hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                C8100a.m27503a("2000123", C8099a.this.f22536v, md5, "auto_load", 94, false);
            } catch (Exception unused) {
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f22598b != null) {
                        d.this.f22598b.m27459a(false, hashMap);
                    }
                }
            }, m28779B);
        }
    }

    /* renamed from: a */
    public final void m27454a(InterVideoOutListener interVideoOutListener) {
        this.f22533s = interVideoOutListener;
        this.f22534t = new c(interVideoOutListener, this.f22494D, this.f22536v);
    }

    /* renamed from: b */
    public final void m27461b(String str, String str2) {
        try {
            this.f22528n = C7535b.m25216d().m25238g();
            this.f22536v = str2;
            this.f22491A = str;
            this.f22537w = new MBridgeIds(this.f22491A, this.f22536v);
            if (!TextUtils.isEmpty(f22485b)) {
                this.f22537w.setLocalRequestId(f22485b);
            }
            this.f22532r = C8520b.m28756a().m28768b();
            C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList<CampaignEx> m28700a;
                    if (C8099a.this.f22528n == null || TextUtils.isEmpty(C8099a.this.f22536v)) {
                        return;
                    }
                    try {
                        C8100a.m27498a(C8099a.this.f22528n, C8099a.this.f22536v);
                        C7750y.m26484b();
                        C7750y.m26487c(C7614e.m25687b(EnumC7612c.MBRIDGE_700_RES));
                        C7750y.m26487c(C7614e.m25687b(EnumC7612c.MBRIDGE_700_HTML));
                        C8520b.m28756a().m28769b(C8099a.this.f22536v);
                        if (C7714ac.m26204a().m26215a("c_d_v_w_i", false) || TextUtils.isEmpty(C8099a.this.f22536v) || (m28700a = C8512a.m28696a().m28700a(C8099a.this.f22536v, 1)) == null || m28700a.size() <= 0) {
                            return;
                        }
                        C8524c.getInstance().createUnitCache(C8099a.this.f22528n, C8099a.this.f22536v, m28700a, 94, (InterfaceC8536a) null);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26196b("RewardVideoController", "initRewardVideoController task ", e2);
                        }
                    }
                }
            });
            if (this.f22511W == null) {
                this.f22511W = C7546h.m25341a(C7535b.m25216d().m25238g());
            }
        } catch (Throwable th) {
            C7712aa.m26196b("RewardVideoController", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public final void m27459a(boolean z, Map<String, String> map) {
        m27458a(z, "", map);
    }

    /* renamed from: d */
    private void m27419d() {
        C7544f.m25294a(C7546h.m25341a(this.f22528n)).m25304a(this.f22536v);
    }

    /* renamed from: e */
    private void m27421e() {
        try {
            List<CampaignEx> m25319b = C7544f.m25294a(C7546h.m25341a(this.f22528n)).m25319b(this.f22536v);
            if (m25319b == null || m25319b.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : m25319b) {
                if (!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                    C8511a.m28686b(this.f22536v + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl());
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m25412e())) {
                        C8511a.m28686b(this.f22536v + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m25412e());
                    }
                } else {
                    C8511a.m28684b(campaignEx.getAdType(), campaignEx);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m27458a(boolean r30, java.lang.String r31, java.util.Map<java.lang.String, java.lang.String> r32) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.p384b.C8099a.m27458a(boolean, java.lang.String, java.util.Map):void");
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
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m27412b(boolean r23, java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.p384b.C8099a.m27412b(boolean, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00b5 -> B:13:0x00be). Please report as a decompilation issue!!! */
    /* renamed from: a */
    private void m27405a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, String str2) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        HashMap hashMap = new HashMap();
        this.f22519ad = true;
        this.f22534t.m27486a(this.f22500J);
        c.m27484e(this.f22534t, this.f22491A, this.f22536v);
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        m27401a(campaignEx.getRequestId(), str);
        C8098c c8098c = this.f22530p;
        if (c8098c != null && c8098c.m27375a(copyOnWriteArrayList, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
            m27402a(copyOnWriteArrayList);
            this.f22534t.m27480b(this.f22491A, this.f22536v);
        } else {
            m27404a(copyOnWriteArrayList, this.f22530p);
        }
        try {
            C7697m.m26065a().m26086a(str2, this.f22536v, copyOnWriteArrayList.get(0).getAdType() + "", "1", str);
            hashMap.put("cache", "1");
            C7697m.m26065a().m26099c(str2, "2000127", hashMap);
            C7697m.m26065a().m26099c(str2, "2000048", hashMap);
            if (copyOnWriteArrayList.size() > 1) {
                C7697m.m26065a().m26097b(copyOnWriteArrayList);
            } else {
                C7697m.m26065a().m26080a(copyOnWriteArrayList.get(0));
            }
        } catch (Exception e2) {
            C7712aa.m26198d("RewardVideoController", e2.getMessage());
        }
    }

    /* renamed from: a */
    private CopyOnWriteArrayList<CampaignEx> m27396a(String str, List<CampaignEx> list) {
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
                        C7608d.m25661a(this.f22536v, str, i2);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: b */
    private CopyOnWriteArrayList<CampaignEx> m27409b(String str, List<CampaignEx> list) {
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

    /* renamed from: a */
    private void m27404a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C8098c c8098c) {
        final CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        final boolean z = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        final int nscpt = campaignEx.getNscpt();
        this.f22523i = false;
        this.f22524j = false;
        this.f22525k = false;
        this.f22526l = false;
        this.f22527m = false;
        C8097b.m27266a().m27278a(this.f22528n, z, nscpt, this.f22500J, this.f22499I ? 287 : 94, this.f22491A, this.f22536v, campaignEx.getRequestId(), copyOnWriteArrayList, new AnonymousClass4(z, campaignEx, c8098c, nscpt), new C8097b.i() { // from class: com.mbridge.msdk.reward.b.a.5
            @Override // com.mbridge.msdk.reward.adapter.C8097b.i
            /* renamed from: a */
            public final void mo27298a(String str, String str2, String str3, String str4) {
            }

            @Override // com.mbridge.msdk.reward.adapter.C8097b.i
            /* renamed from: a */
            public final void mo27299a(String str, String str2, String str3, String str4, C7592e c7592e) {
                C8099a c8099a = C8099a.this;
                C8099a.m27398a(c8099a, str2, c8099a.f22521af);
                if (!z && C8099a.this.f22534t != null) {
                    if (C8099a.this.f22526l) {
                        return;
                    }
                    C8099a.this.f22526l = true;
                    if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                        c7592e.m25468b("errorCode: 3202 errorMessage: temp resource download failed");
                        C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str3, campaignEx.getRequestIdNotice());
                    }
                    c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                    return;
                }
                if (nscpt != 1 || C8099a.this.f22526l || C8099a.this.f22534t == null) {
                    return;
                }
                C8099a.this.f22526l = true;
                if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                    c7592e.m25468b("errorCode: 3202 errorMessage: temp resource download failed");
                    C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str3, campaignEx.getRequestIdNotice());
                }
                c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
            }
        });
        if (z) {
            C8097b.m27266a().m27277a(this.f22528n, campaignEx, this.f22491A, this.f22536v, campaignEx.getRequestId(), new AnonymousClass6(campaignEx, copyOnWriteArrayList, c8098c, z, nscpt));
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$4, reason: invalid class name */
    final class AnonymousClass4 implements C8097b.c {

        /* renamed from: a */
        final /* synthetic */ boolean f22544a;

        /* renamed from: b */
        final /* synthetic */ CampaignEx f22545b;

        /* renamed from: c */
        final /* synthetic */ C8098c f22546c;

        /* renamed from: d */
        final /* synthetic */ int f22547d;

        AnonymousClass4(boolean z, CampaignEx campaignEx, C8098c c8098c, int i2) {
            this.f22544a = z;
            this.f22545b = campaignEx;
            this.f22546c = c8098c;
            this.f22547d = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.c
        /* renamed from: a */
        public final void mo27281a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            C8099a.this.f22523i = true;
            if (!this.f22544a) {
                Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    final CampaignEx next = it.next();
                    if (next != null && next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().m25412e()) && !next.getRewardTemplateMode().m25412e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && C8099a.this.f22494D != null) {
                        C8099a.this.f22494D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C8097b.m27266a().m27279a(C8099a.this.f22504N, C8099a.this.f22494D, C8099a.this.f22499I, C8099a.this.f22500J, null, next.getRewardTemplateMode().m25412e(), C8099a.this.f22495E, AnonymousClass4.this.f22545b, copyOnWriteArrayList, C8528g.m28933a().m28939b(next.getRewardTemplateMode().m25412e()), str, str2, str3, next.getRequestIdNotice(), C8099a.this.f22531q, new C8097b.j() { // from class: com.mbridge.msdk.reward.b.a.4.1.1
                                    @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                                    /* renamed from: a */
                                    public final void mo27300a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar) {
                                        if (AnonymousClass4.this.f22546c == null || !AnonymousClass4.this.f22546c.m27375a(copyOnWriteArrayList, AnonymousClass4.this.f22544a, AnonymousClass4.this.f22547d)) {
                                            C8099a.m27398a(C8099a.this, str6, C8099a.this.f22521af);
                                            if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                                return;
                                            }
                                            C8099a.this.f22526l = true;
                                            C7592e c7592e = new C7592e(15, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                                C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str7, next.getRequestIdNotice());
                                            }
                                            c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                                            return;
                                        }
                                        if (C8099a.this.f22534t == null || C8099a.this.f22527m) {
                                            return;
                                        }
                                        C8099a.this.f22527m = true;
                                        C8099a.this.m27402a(copyOnWriteArrayList);
                                        C8099a.this.f22534t.m27480b(str5, str6);
                                    }

                                    @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                                    /* renamed from: a */
                                    public final void mo27301a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar, C7592e c7592e) {
                                        C8099a.m27398a(C8099a.this, str6, C8099a.this.f22521af);
                                        if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                            return;
                                        }
                                        C8099a.this.f22526l = true;
                                        if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                            c7592e.m25468b("errorCode: 3301 errorMessage: temp preload failed: " + c7592e.m25471d());
                                            C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str7, next.getRequestIdNotice());
                                        }
                                        c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                                    }
                                });
                            }
                        });
                    } else {
                        C8098c c8098c = this.f22546c;
                        if (c8098c != null && c8098c.m27375a(copyOnWriteArrayList, this.f22544a, this.f22547d)) {
                            if (C8099a.this.f22534t != null && !C8099a.this.f22527m) {
                                C8099a.this.f22527m = true;
                                C7712aa.m26192a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                                C8099a.this.m27402a(copyOnWriteArrayList);
                                C8099a.this.f22534t.m27480b(str, str2);
                            }
                        } else {
                            C8099a c8099a = C8099a.this;
                            C8099a.m27398a(c8099a, str2, c8099a.f22521af);
                            if (C8099a.this.f22534t != null && !C8099a.this.f22526l) {
                                C8099a.this.f22526l = true;
                                C7712aa.m26192a("RewardVideoController", "Cache onVideoLoadFailForCache");
                                C7592e c7592e = new C7592e(15, "errorCode: 3503 errorMessage: have no temp but isReady false");
                                if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                    C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str3, next.getRequestIdNotice());
                                }
                                c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                            }
                        }
                    }
                }
                return;
            }
            if (!C8099a.this.f22524j || C8099a.this.f22525k || C8099a.this.f22494D == null) {
                return;
            }
            C8099a.this.f22525k = true;
            C8099a.this.f22494D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.4.2
                @Override // java.lang.Runnable
                public final void run() {
                    C8097b.m27266a().m27280a(C8099a.this.f22504N, C8099a.this.f22494D, C8099a.this.f22499I, C8099a.this.f22500J, str3, AnonymousClass4.this.f22545b.getRequestIdNotice(), str, str2, AnonymousClass4.this.f22545b.getCMPTEntryUrl(), C8099a.this.f22495E, AnonymousClass4.this.f22545b, copyOnWriteArrayList, C8528g.m28933a().m28939b(AnonymousClass4.this.f22545b.getCMPTEntryUrl()), str2, C8099a.this.f22531q, new C8097b.j() { // from class: com.mbridge.msdk.reward.b.a.4.2.1
                        @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                        /* renamed from: a */
                        public final void mo27300a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar) {
                            if (AnonymousClass4.this.f22546c == null || !AnonymousClass4.this.f22546c.m27375a(copyOnWriteArrayList, AnonymousClass4.this.f22544a, AnonymousClass4.this.f22547d)) {
                                C8099a.m27398a(C8099a.this, str6, C8099a.this.f22521af);
                                if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                    return;
                                }
                                C8099a.this.f22526l = true;
                                C7592e c7592e2 = new C7592e(15, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                                if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                    C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e2, C8099a.this.f22536v, C8099a.this.f22500J, str7, AnonymousClass4.this.f22545b.getRequestIdNotice());
                                }
                                c.m27478b(C8099a.this.f22534t, c7592e2.m25471d());
                                return;
                            }
                            if (C8099a.this.f22534t == null || C8099a.this.f22527m) {
                                return;
                            }
                            C8099a.this.f22527m = true;
                            C7712aa.m26192a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                            C8099a.this.m27402a(copyOnWriteArrayList);
                            C8099a.this.f22534t.m27480b(str5, str6);
                        }

                        @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                        /* renamed from: a */
                        public final void mo27301a(String str4, String str5, String str6, String str7, String str8, C8511a.a aVar, C7592e c7592e2) {
                            C8099a.m27398a(C8099a.this, str6, C8099a.this.f22521af);
                            if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                return;
                            }
                            C8099a.this.f22526l = true;
                            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                c7592e2.m25468b("errorCode: 3302 errorMessage: tpl temp preload failed: " + c7592e2.m25471d());
                                C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e2, C8099a.this.f22536v, C8099a.this.f22500J, str7, AnonymousClass4.this.f22545b.getRequestIdNotice());
                            }
                            c.m27478b(C8099a.this.f22534t, c7592e2.m25471d());
                        }
                    }, true);
                }
            });
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.c
        /* renamed from: a */
        public final void mo27282a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, C7592e c7592e) {
            C8099a.this.f22523i = false;
            C8099a c8099a = C8099a.this;
            C8099a.m27398a(c8099a, str2, c8099a.f22521af);
            if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                return;
            }
            C8099a.this.f22526l = true;
            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                c7592e.m25468b("errorCode: 3201 errorMessage: campaign resource download failed");
                C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str3, this.f22545b.getRequestIdNotice());
            }
            c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$6, reason: invalid class name */
    final class AnonymousClass6 implements C8097b.i {

        /* renamed from: a */
        final /* synthetic */ CampaignEx f22566a;

        /* renamed from: b */
        final /* synthetic */ CopyOnWriteArrayList f22567b;

        /* renamed from: c */
        final /* synthetic */ C8098c f22568c;

        /* renamed from: d */
        final /* synthetic */ boolean f22569d;

        /* renamed from: e */
        final /* synthetic */ int f22570e;

        AnonymousClass6(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, C8098c c8098c, boolean z, int i2) {
            this.f22566a = campaignEx;
            this.f22567b = copyOnWriteArrayList;
            this.f22568c = c8098c;
            this.f22569d = z;
            this.f22570e = i2;
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.i
        /* renamed from: a */
        public final void mo27298a(final String str, final String str2, final String str3, String str4) {
            C8099a.this.f22524j = true;
            if (!C8099a.this.f22523i || C8099a.this.f22525k || C8099a.this.f22494D == null) {
                return;
            }
            C8099a.this.f22525k = true;
            C8099a.this.f22494D.post(new Runnable() { // from class: com.mbridge.msdk.reward.b.a.6.1
                @Override // java.lang.Runnable
                public final void run() {
                    C8097b.m27266a().m27280a(C8099a.this.f22504N, C8099a.this.f22494D, C8099a.this.f22499I, C8099a.this.f22500J, str3, AnonymousClass6.this.f22566a.getRequestIdNotice(), str, str2, AnonymousClass6.this.f22566a.getCMPTEntryUrl(), C8099a.this.f22495E, AnonymousClass6.this.f22566a, AnonymousClass6.this.f22567b, C8528g.m28933a().m28939b(AnonymousClass6.this.f22566a.getCMPTEntryUrl()), str2, C8099a.this.f22531q, new C8097b.j() { // from class: com.mbridge.msdk.reward.b.a.6.1.1
                        @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                        /* renamed from: a */
                        public final void mo27300a(String str5, String str6, String str7, String str8, String str9, C8511a.a aVar) {
                            if (AnonymousClass6.this.f22568c == null || !AnonymousClass6.this.f22568c.m27375a(AnonymousClass6.this.f22567b, AnonymousClass6.this.f22569d, AnonymousClass6.this.f22570e)) {
                                C8099a.m27398a(C8099a.this, str7, C8099a.this.f22521af);
                                if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                    return;
                                }
                                C8099a.this.f22526l = true;
                                C7592e c7592e = new C7592e(15, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                    C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str8, AnonymousClass6.this.f22566a.getRequestIdNotice());
                                }
                                c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                                return;
                            }
                            if (C8099a.this.f22534t == null || C8099a.this.f22527m) {
                                return;
                            }
                            C8099a.this.f22527m = true;
                            C7712aa.m26192a("RewardVideoController", "Cache onVideoLoadSuccess");
                            C8099a.this.m27402a(AnonymousClass6.this.f22567b);
                            C8099a.this.f22534t.m27480b(str6, str7);
                        }

                        @Override // com.mbridge.msdk.reward.adapter.C8097b.j
                        /* renamed from: a */
                        public final void mo27301a(String str5, String str6, String str7, String str8, String str9, C8511a.a aVar, C7592e c7592e) {
                            C8099a.m27398a(C8099a.this, str7, C8099a.this.f22521af);
                            if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                                return;
                            }
                            C8099a.this.f22526l = true;
                            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                                c7592e.m25468b("errorCode: 3303 errorMessage: tpl temp preload failed: " + c7592e.m25471d());
                                C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str8, AnonymousClass6.this.f22566a.getRequestIdNotice());
                            }
                            c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
                        }
                    }, true);
                }
            });
        }

        @Override // com.mbridge.msdk.reward.adapter.C8097b.i
        /* renamed from: a */
        public final void mo27299a(String str, String str2, String str3, String str4, C7592e c7592e) {
            C8099a c8099a = C8099a.this;
            C8099a.m27398a(c8099a, str2, c8099a.f22521af);
            C8099a.this.f22524j = false;
            if (C8099a.this.f22534t == null || C8099a.this.f22526l) {
                return;
            }
            C8099a.this.f22526l = true;
            if (C8099a.this.f22520ae != null && C8099a.this.f22520ae.size() > 0) {
                c7592e.m25468b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                C8100a.m27501a((CampaignEx) C8099a.this.f22520ae.get(0), C8099a.this.f22528n, c7592e, C8099a.this.f22536v, C8099a.this.f22500J, str3, this.f22566a.getRequestIdNotice());
            }
            c.m27478b(C8099a.this.f22534t, c7592e.m25471d());
        }
    }

    /* renamed from: c */
    private boolean m27417c(String str, String str2) {
        try {
            C8098c c8098c = this.f22530p;
            if (c8098c == null || !str.equals(c8098c.m27377b())) {
                C8098c c8098c2 = new C8098c(this.f22528n, this.f22491A, str);
                this.f22530p = c8098c2;
                c8098c2.m27378b(this.f22499I);
                this.f22530p.m27379c(this.f22500J);
            }
            this.f22530p.m27362a(this.f22495E);
            this.f22530p.m27368a(this.f22531q);
        } catch (Exception unused) {
        }
        List<CampaignEx> m28698a = C8512a.m28696a().m28698a(str, 1, this.f22500J);
        this.f22521af = C8512a.m28696a().m28711b(str, 1, this.f22500J);
        if (m28698a != null && m28698a.size() > 0) {
            C8512a.m28696a().m28708a(str, m28698a, str2);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22520ae;
            if (copyOnWriteArrayList == null) {
                this.f22520ae = new CopyOnWriteArrayList<>();
            } else {
                copyOnWriteArrayList.clear();
            }
            for (CampaignEx campaignEx : m28698a) {
                campaignEx.setLocalRequestId(str2);
                this.f22520ae.add(campaignEx);
            }
            m27402a(this.f22520ae);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f22520ae;
        if (copyOnWriteArrayList2 == null) {
            return false;
        }
        copyOnWriteArrayList2.clear();
        return false;
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$c */
    private final class c {

        /* renamed from: b */
        private WeakReference<InterVideoOutListener> f22592b;

        /* renamed from: c */
        private volatile AtomicInteger f22593c;

        /* renamed from: d */
        private Handler f22594d;

        /* renamed from: e */
        private String f22595e;

        /* renamed from: f */
        private boolean f22596f;

        private c(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.f22592b = new WeakReference<>(interVideoOutListener);
            this.f22593c = new AtomicInteger(0);
            this.f22594d = handler;
            this.f22595e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m27476a(String str, String str2) {
            Handler handler = this.f22594d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.f22592b == null || this.f22593c.get() == 2 || this.f22594d == null) {
                return;
            }
            this.f22593c.set(2);
            if (C8099a.this.f22516aa) {
                return;
            }
            C8099a.this.f22516aa = true;
            if (this.f22592b.get() == null) {
                if (C8099a.this.f22503M && C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                    C7697m.m26065a().m26089a("2000048", C8099a.this.f22537w.getLocalRequestId(), C8099a.this.f22508R, C8099a.this.f22536v, "");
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
            this.f22594d.sendMessage(obtain);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m27480b(String str, String str2) {
            Handler handler = this.f22594d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (this.f22592b == null || this.f22593c.get() == 2 || this.f22594d == null) {
                return;
            }
            if (this.f22593c.get() == 1) {
                this.f22593c.set(3);
            }
            if (C8099a.this.f22516aa) {
                return;
            }
            C8099a.this.f22516aa = true;
            if (this.f22592b.get() == null) {
                if (C8099a.this.f22503M && C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                    C7697m.m26065a().m26089a("2000048", C8099a.this.f22537w.getLocalRequestId(), C8099a.this.f22508R, C8099a.this.f22536v, "");
                }
            } else {
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                obtain.setData(bundle);
                obtain.obj = str2;
                obtain.what = 9;
                this.f22594d.sendMessage(obtain);
            }
            if (C8099a.this.f22517ab) {
                this.f22593c.set(2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m27482c(String str, String str2) {
            if (this.f22594d != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 18;
                if (!TextUtils.isEmpty(str2)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("local_id", str2);
                    obtain.setData(bundle);
                }
                this.f22594d.sendMessage(obtain);
            }
        }

        /* renamed from: a */
        public final void m27486a(boolean z) {
            this.f22596f = z;
        }

        /* renamed from: a */
        static /* synthetic */ void m27474a(c cVar, String str) {
            if (C8099a.this.f22530p != null) {
                C8099a.this.f22530p.m27366a(C8099a.this.f22515a);
                if (C8099a.this.f22500J) {
                    if (C8099a.this.f22530p.m27373a((C8099a.this.f22508R == null || C8099a.this.f22508R.size() == 0) ? null : (CampaignEx) C8099a.this.f22508R.get(0), true, C7697m.m26065a().m26093b(cVar.f22595e, str), 2)) {
                        return;
                    }
                }
                C8099a.this.f22530p.m27366a((InterfaceC8096a) null);
            }
            Handler handler = cVar.f22594d;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            if (cVar.f22592b == null || cVar.f22593c.get() == 2 || cVar.f22594d == null) {
                return;
            }
            C8099a.this.f22517ab = true;
            if (!C8099a.this.f22519ad || str.contains("resource load timeout")) {
                C8099a.this.f22518ac = true;
            }
            if (C8099a.this.f22516aa) {
                cVar.f22593c.set(2);
            }
            if (C8099a.this.f22517ab && C8099a.this.f22518ac && !C8099a.this.f22516aa) {
                cVar.f22593c.set(2);
                if (cVar.f22592b.get() == null) {
                    if (C8099a.this.f22503M && C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                        C7697m.m26065a().m26089a("2000047", C8099a.this.f22538x, C8099a.this.f22508R, C8099a.this.f22536v, str);
                        return;
                    }
                    return;
                }
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 16;
                cVar.f22594d.sendMessage(obtain);
            }
        }

        /* renamed from: a */
        static /* synthetic */ int m27472a(c cVar) {
            return cVar.f22593c.get();
        }

        /* renamed from: a */
        static /* synthetic */ void m27473a(c cVar, int i2) {
            cVar.f22593c.set(i2);
        }

        /* renamed from: d */
        static /* synthetic */ void m27483d(c cVar, String str, String str2) {
            cVar.f22593c.set(2);
            cVar.m27482c(str, str2);
        }

        /* renamed from: e */
        static /* synthetic */ void m27484e(c cVar, String str, String str2) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f22592b;
            if (weakReference == null || weakReference.get() == null || cVar.f22594d == null || C8099a.this.f22514Z) {
                return;
            }
            C8099a.this.f22514Z = true;
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
            obtain.setData(bundle);
            obtain.obj = str2;
            obtain.what = 17;
            cVar.f22594d.sendMessage(obtain);
            if (C7714ac.m26204a().m26215a("l_s_i_l_v_s", false)) {
                cVar.m27480b(str, str2);
            }
        }

        /* renamed from: b */
        static /* synthetic */ void m27478b(c cVar, String str) {
            if (cVar.f22592b == null || cVar.f22593c.get() == 2 || cVar.f22594d == null) {
                return;
            }
            C8099a.this.f22518ac = true;
            if (str.contains("resource load timeout")) {
                C8099a.this.f22517ab = true;
            }
            if (C8099a.this.f22518ac && C8099a.this.f22517ab && !C8099a.this.f22516aa) {
                cVar.f22593c.set(2);
                Message obtain = Message.obtain();
                if (cVar.f22592b.get() == null) {
                    if (C8099a.this.f22503M && C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true)) {
                        C7697m.m26065a().m26089a("2000047", C8099a.this.f22538x, C8099a.this.f22508R, C8099a.this.f22536v, str);
                        return;
                    }
                    return;
                }
                obtain.obj = str;
                obtain.what = 16;
                cVar.f22594d.sendMessage(obtain);
            }
        }

        /* renamed from: f */
        static /* synthetic */ void m27485f(c cVar, String str, String str2) {
            WeakReference<InterVideoOutListener> weakReference = cVar.f22592b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            if ((cVar.f22593c.get() != 1 && cVar.f22593c.get() != 3) || cVar.f22594d == null || C8099a.this.f22514Z) {
                return;
            }
            C8099a.this.f22514Z = true;
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
            obtain.setData(bundle);
            obtain.obj = str2;
            obtain.what = 17;
            cVar.f22594d.sendMessage(obtain);
            if (C7714ac.m26204a().m26215a("l_s_i_l_v_s", false)) {
                cVar.m27476a(str, str2);
            }
        }
    }

    /* renamed from: f */
    private void m27425f() {
        try {
            List<C8514b> m28838y = this.f22531q.m28838y();
            if (m28838y == null || m28838y.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < m28838y.size(); i2++) {
                C8514b c8514b = m28838y.get(i2);
                C7720ai.m26315a(this.f22528n, this.f22491A + "_" + c8514b.m28721a(), 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    private boolean m27427g() {
        try {
            List<C8514b> m28838y = this.f22531q.m28838y();
            if (this.f22532r == null) {
                this.f22532r = C8520b.m28756a().m28768b();
            }
            Map<String, Integer> m28753j = this.f22532r.m28753j();
            if (m28838y == null || m28838y.size() <= 0) {
                return true;
            }
            for (int i2 = 0; i2 < m28838y.size(); i2++) {
                C8514b c8514b = m28838y.get(i2);
                int intValue = m28753j.containsKey(c8514b.m28721a() + "") ? m28753j.get(c8514b.m28721a() + "").intValue() : 0;
                Object m26316b = C7720ai.m26316b(this.f22528n, this.f22491A + "_" + c8514b.m28721a(), 0);
                if ((m26316b != null ? ((Integer) m26316b).intValue() : 0) < intValue) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d("RewardVideoController", e2.getMessage());
            return true;
        }
    }

    /* renamed from: a */
    private void m27403a(Queue<Integer> queue, boolean z, String str, Map<String, String> map) {
        int intValue;
        try {
            if (queue != null) {
                try {
                    if (queue.size() > 0) {
                        intValue = queue.poll().intValue();
                        this.f22537w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
                        m27397a(1, intValue, z, str, map);
                        return;
                    }
                } catch (Exception e2) {
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22520ae;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        C8100a.m27501a(this.f22520ae.get(0), this.f22528n, new C7592e(0, "can't show because unknow error"), this.f22536v, this.f22500J, "", "");
                    }
                    m27411b("can't show because unknow error");
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            m27397a(1, intValue, z, str, map);
            return;
        } catch (Exception e3) {
            if (this.f22520ae != null && this.f22520ae.size() > 0) {
                C8100a.m27501a(this.f22520ae.get(0), this.f22528n, new C7592e(0, "load mv api error:" + e3.getMessage()), this.f22536v, this.f22500J, "", "");
            }
            m27411b("load mv api error:" + e3.getMessage());
            return;
        }
        intValue = 25;
        this.f22537w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27411b(String str) {
        if (this.f22534t != null) {
            this.f22518ac = true;
            c.m27474a(this.f22534t, str);
        }
    }

    /* renamed from: a */
    private void m27397a(int i2, int i3, boolean z, String str, Map<String, String> map) {
        try {
            C8098c c8098c = this.f22530p;
            if (c8098c == null || !this.f22536v.equals(c8098c.m27377b())) {
                C8098c c8098c2 = new C8098c(this.f22528n, this.f22491A, this.f22536v);
                this.f22530p = c8098c2;
                c8098c2.m27378b(this.f22499I);
                this.f22530p.m27379c(this.f22500J);
            }
            if (this.f22499I) {
                this.f22530p.m27363a(this.f22496F, this.f22497G, this.f22498H);
            }
            this.f22530p.m27362a(this.f22495E);
            this.f22530p.m27368a(this.f22531q);
            a aVar = new a(this.f22530p, i2, z, str);
            aVar.m27470a(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            aVar.m27469a(i3);
            b bVar = new b(this.f22530p, z);
            this.f22515a = bVar;
            bVar.m27471a(aVar);
            this.f22530p.m27366a(this.f22515a);
            this.f22537w.setLocalRequestId(map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            this.f22539y = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
            this.f22530p.m27365a(i2, i3, z, str, this.f22504N, map);
            this.f22494D.postDelayed(aVar, i3 * 1000);
        } catch (Exception e2) {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f22520ae;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                C8100a.m27501a(this.f22520ae.get(0), this.f22528n, new C7592e(0, e2.getMessage()), this.f22536v, this.f22500J, "", "");
            }
            m27411b(e2.getMessage());
        }
    }

    /* renamed from: c */
    private void m27415c(String str) {
        C8521c c8521c;
        C8521c c8521c2;
        boolean m27380c;
        boolean m27382d;
        Map<String, Integer> m28753j;
        int i2 = 1;
        try {
            C8519a c8519a = this.f22532r;
            int intValue = (c8519a == null || (m28753j = c8519a.m28753j()) == null || !m28753j.containsKey("1")) ? 0 : m28753j.get("1").intValue();
            if (C7720ai.m26316b(this.f22528n, this.f22491A + "_1", 0) != null) {
                this.f22529o = ((Integer) C7720ai.m26316b(this.f22528n, this.f22491A + "_1", 0)).intValue();
            }
            if (this.f22530p == null) {
                m27432j();
            }
            if (this.f22530p != null) {
                C7712aa.m26198d("RewardVideoController", "controller 819");
                if (this.f22500J) {
                    m27380c = m27429h();
                } else {
                    m27380c = this.f22530p.m27380c();
                }
                if (m27380c) {
                    if (this.f22529o >= intValue && intValue > 0) {
                        this.f22522e = false;
                        return;
                    }
                    C7712aa.m26195b("RewardVideoController", "invoke adapter show isReady");
                    d dVar = new d(this, 1, this.f22494D);
                    f22490h.put(this.f22536v, dVar);
                    this.f22530p.m27367a(dVar, str, this.f22535u, this.f22495E, this.f22540z);
                    this.f22522e = false;
                    return;
                }
                if (this.f22500J) {
                    m27382d = m27430i();
                } else {
                    m27382d = this.f22530p.m27382d();
                }
                if (m27382d) {
                    C7712aa.m26195b("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    d dVar2 = new d(this, i2, this.f22494D);
                    f22490h.put(this.f22536v, dVar2);
                    this.f22530p.m27367a(dVar2, str, this.f22535u, this.f22495E, this.f22540z);
                    this.f22522e = false;
                    return;
                }
            }
            if (this.f22529o != 0) {
                C7720ai.m26315a(this.f22528n, this.f22491A + "_1", 0);
                m27415c(str);
                return;
            }
            this.f22522e = false;
            if (this.f22533s != null) {
                try {
                    this.f22533s.onShowFail(f22485b, this.f22537w, "can't show because load is failed");
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            if (this.f22499I || this.f22500J || (c8521c2 = this.f22531q) == null || !c8521c2.m28827s(4) || this.f22534t == null || c.m27472a(this.f22534t) == 1 || c.m27472a(this.f22534t) == 3) {
                return;
            }
            HashMap hashMap = new HashMap();
            try {
                String md5 = SameMD5.getMD5(C7717af.m26279c());
                hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                C8100a.m27503a("2000123", this.f22536v, md5, "auto_load", 94, false);
            } catch (Exception unused) {
            }
            m27459a(false, (Map<String, String>) hashMap);
        } catch (Exception e3) {
            this.f22522e = false;
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoController", e3.getLocalizedMessage());
            }
            if (this.f22533s != null) {
                try {
                    this.f22533s.onShowFail(f22485b, this.f22537w, "show exception");
                } catch (Exception unused2) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
            if (this.f22499I || this.f22500J || (c8521c = this.f22531q) == null || !c8521c.m28827s(4) || this.f22534t == null || c.m27472a(this.f22534t) == 1 || c.m27472a(this.f22534t) == 3) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            try {
                String md52 = SameMD5.getMD5(C7717af.m26279c());
                hashMap2.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md52);
                C8100a.m27503a("2000123", this.f22536v, md52, "auto_load", 94, false);
            } catch (Exception unused3) {
            }
            m27459a(false, (Map<String, String>) hashMap2);
        }
    }

    /* renamed from: d */
    public final boolean m27465d(boolean z) {
        try {
            if (m27435k()) {
                return false;
            }
            if (this.f22500J) {
                try {
                    return m27429h();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (this.f22530p == null) {
                m27432j();
            }
            C8098c c8098c = this.f22530p;
            if (c8098c == null) {
                return false;
            }
            boolean m27380c = c8098c.m27380c();
            return !m27380c ? this.f22530p.m27382d() : m27380c;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    private boolean m27429h() {
        if (this.f22530p == null) {
            m27432j();
        }
        List<C7589b> m28697a = C8512a.m28696a().m28697a(this.f22536v);
        if (m28697a == null || m28697a.size() <= 0) {
            return false;
        }
        String m25667c = C7608d.m25667c(this.f22536v);
        boolean m27407a = TextUtils.isEmpty(m25667c) ? false : m27407a(m28697a, m25667c);
        if (m27407a) {
            return m27407a;
        }
        for (C7589b c7589b : m28697a) {
            if (c7589b != null) {
                this.f22530p.m27369a(c7589b.m25421b());
                this.f22530p.f22369c = c7589b.m25431f();
                if (this.f22530p.m27380c()) {
                    return true;
                }
            }
        }
        return m27407a;
    }

    /* renamed from: a */
    private boolean m27407a(List<C7589b> list, String str) {
        if (list == null) {
            return false;
        }
        for (C7589b c7589b : list) {
            if (c7589b != null && str.equals(c7589b.m25416a())) {
                this.f22530p.m27369a(c7589b.m25421b());
                this.f22530p.f22369c = c7589b.m25431f();
                if (this.f22530p.m27380c()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    private boolean m27430i() {
        if (this.f22530p == null) {
            m27432j();
        }
        List<C7589b> m28697a = C8512a.m28696a().m28697a(this.f22536v);
        if (m28697a == null || m28697a.size() <= 0) {
            return false;
        }
        for (C7589b c7589b : m28697a) {
            if (c7589b != null) {
                this.f22530p.m27369a(c7589b.m25421b());
                this.f22530p.f22369c = c7589b.m25431f();
                if (this.f22530p.m27382d()) {
                    return true;
                }
                C8512a.m28696a().m28718c(this.f22536v, c7589b.m25421b());
            }
        }
        return false;
    }

    /* renamed from: j */
    private void m27432j() {
        C8098c c8098c = new C8098c(this.f22528n, this.f22491A, this.f22536v);
        this.f22530p = c8098c;
        c8098c.m27378b(this.f22499I);
        this.f22530p.m27379c(this.f22500J);
        if (this.f22499I) {
            this.f22530p.m27363a(this.f22496F, this.f22497G, this.f22498H);
        }
        this.f22530p.m27368a(this.f22531q);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m27455a(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.p384b.C8099a.m27455a(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* renamed from: k */
    private boolean m27435k() {
        try {
            if (this.f22511W == null) {
                this.f22511W = C7546h.m25341a(C7535b.m25216d().m25238g());
            }
            C7547i m25344a = C7547i.m25344a(this.f22511W);
            if (this.f22531q == null) {
                this.f22531q = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f22536v, this.f22499I);
            }
            int m28796d = this.f22531q.m28796d();
            if (m25344a != null) {
                return m25344a.m25348a(this.f22536v, m28796d);
            }
            return false;
        } catch (Throwable unused) {
            C7712aa.m26198d("RewardVideoController", "cap check error");
            return false;
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$a */
    public class a implements Runnable {

        /* renamed from: b */
        private final C8098c f22580b;

        /* renamed from: c */
        private final int f22581c;

        /* renamed from: d */
        private final boolean f22582d;

        /* renamed from: g */
        private int f22585g;

        /* renamed from: h */
        private String f22586h;

        /* renamed from: f */
        private String f22584f = "";

        /* renamed from: e */
        private boolean f22583e = false;

        public a(C8098c c8098c, int i2, boolean z, String str) {
            this.f22580b = c8098c;
            this.f22581c = i2;
            this.f22582d = z;
            if (c8098c != null) {
                c8098c.m27381d(false);
            }
            this.f22586h = str;
        }

        /* renamed from: a */
        public final void m27468a() {
            this.f22583e = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = "2";
            if (this.f22583e) {
                return;
            }
            C8098c c8098c = this.f22580b;
            if (c8098c != null) {
                c8098c.m27381d(true);
            }
            C7712aa.m26198d("RewardVideoController", "adSource=" + this.f22581c + " CommonCancelTimeTask mIsDevCall：" + this.f22582d);
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("timeout", this.f22585g + "");
                hashMap.put("result", "2");
                if (!this.f22582d) {
                    str = "1";
                }
                hashMap.put("auto_load", str.concat(""));
                if (TextUtils.isEmpty(this.f22584f)) {
                    hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, C8099a.this.f22536v);
                }
                hashMap.put("bid_tk", this.f22586h);
                C7697m.m26065a().m26090a("2000126", this.f22584f, hashMap);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
            try {
                C8100a.m27501a(null, C8099a.this.f22528n, new C7592e(2, "v3 is timeout"), C8099a.this.f22536v, C8099a.this.f22500J, "", "");
            } catch (Exception unused) {
            }
            C8099a.this.m27411b("v3 is timeout");
        }

        /* renamed from: a */
        public final void m27470a(String str) {
            this.f22584f = str;
        }

        /* renamed from: a */
        public final void m27469a(int i2) {
            this.f22585g = i2;
        }
    }

    /* compiled from: RewardVideoController.java */
    /* renamed from: com.mbridge.msdk.reward.b.a$b */
    public class b implements InterfaceC8096a {

        /* renamed from: b */
        private C8098c f22588b;

        /* renamed from: c */
        private boolean f22589c;

        /* renamed from: d */
        private a f22590d;

        public b(C8098c c8098c, boolean z) {
            this.f22588b = c8098c;
            this.f22589c = z;
        }

        /* renamed from: a */
        public final void m27471a(a aVar) {
            this.f22590d = aVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
        /* renamed from: a */
        public final void mo24636a(String str) {
            a aVar = this.f22590d;
            if (aVar != null) {
                aVar.m27468a();
                C8099a.this.f22494D.removeCallbacks(this.f22590d);
            }
            if (C8099a.this.f22534t != null) {
                c.m27485f(C8099a.this.f22534t, C8099a.this.f22491A, C8099a.this.f22536v);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
        /* renamed from: a */
        public final void mo24637a(List<CampaignEx> list) {
            a aVar = this.f22590d;
            if (aVar != null) {
                aVar.m27468a();
                C8099a.this.f22494D.removeCallbacks(this.f22590d);
            }
            C8099a.this.m27402a(list);
            if (C8099a.this.f22534t != null) {
                C8099a.this.f22534t.m27476a(C8099a.this.f22491A, C8099a.this.f22536v);
            }
            C8098c c8098c = this.f22588b;
            if (c8098c != null) {
                c8098c.f22377k = false;
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
        /* renamed from: a */
        public final void mo24638a(List<CampaignEx> list, String str) {
            a aVar = this.f22590d;
            if (aVar != null) {
                aVar.m27468a();
                C8099a.this.f22494D.removeCallbacks(this.f22590d);
            }
            C8098c c8098c = this.f22588b;
            if (c8098c != null) {
                c8098c.f22377k = false;
                this.f22588b.m27366a((InterfaceC8096a) null);
                this.f22588b = null;
            }
            C8099a.this.m27402a(list);
            if (C8099a.this.f22534t != null) {
                c.m27474a(C8099a.this.f22534t, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27402a(List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f22508R = list;
    }

    /* renamed from: j */
    static /* synthetic */ void m27433j(C8099a c8099a) {
        String str;
        if (c8099a.f22537w != null) {
            if (c8099a.f22506P) {
                String m27451a = c8099a.m27451a();
                if (TextUtils.isEmpty(m27451a)) {
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = f22484T;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(m27451a) && !TextUtils.isEmpty(f22484T.get(m27451a))) {
                    str = f22484T.get(m27451a);
                    c8099a.f22537w.setBidToken(str);
                }
            }
            str = "";
            c8099a.f22537w.setBidToken(str);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27398a(C8099a c8099a, String str, List list) {
        if (list != null) {
            try {
                if (list.size() <= 0 || c8099a.f22516aa) {
                    return;
                }
                C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25316a((List<CampaignEx>) list, str);
            } catch (Throwable th) {
                C7712aa.m26198d("RewardVideoController", th.getMessage());
            }
        }
    }
}
