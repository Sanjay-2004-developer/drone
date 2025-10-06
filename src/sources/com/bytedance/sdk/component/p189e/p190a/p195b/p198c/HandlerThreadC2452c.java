package com.bytedance.sdk.component.p189e.p190a.p195b.p198c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.p189e.p190a.C2443b;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2464e;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.p191a.C2431b;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2446b;
import com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2449c;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2455a;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.C2462b;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p203e.AbstractRunnableC2469e;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdPriorityLogThread.java */
/* renamed from: com.bytedance.sdk.component.e.a.b.c.c */
/* loaded from: classes2.dex */
public class HandlerThreadC2452c extends HandlerThread implements Handler.Callback {

    /* renamed from: q */
    private static int f8406q = 10;

    /* renamed from: r */
    private static int f8407r = 200;

    /* renamed from: a */
    protected InterfaceC2440d f8408a;

    /* renamed from: b */
    private volatile boolean f8409b;

    /* renamed from: c */
    private final Object f8410c;

    /* renamed from: d */
    private InterfaceC2449c f8411d;

    /* renamed from: e */
    private final PriorityBlockingQueue<InterfaceC2459a> f8412e;

    /* renamed from: f */
    private volatile int f8413f;

    /* renamed from: g */
    private volatile long f8414g;

    /* renamed from: h */
    private volatile long f8415h;

    /* renamed from: i */
    private final AtomicInteger f8416i;

    /* renamed from: j */
    private final long f8417j;

    /* renamed from: k */
    private final long f8418k;

    /* renamed from: l */
    private final AtomicInteger f8419l;

    /* renamed from: m */
    private volatile Handler f8420m;

    /* renamed from: n */
    private final List<InterfaceC2459a> f8421n;

    /* renamed from: o */
    private final AtomicInteger f8422o;

    /* renamed from: p */
    private final AtomicInteger f8423p;

    /* renamed from: s */
    private final int f8424s;

    /* renamed from: t */
    private final int f8425t;

    /* renamed from: u */
    private final int f8426u;

    /* renamed from: a */
    public static void m12961a(int i2) {
        f8406q = i2;
        C2457c.m13044b("PADLT", "config size=" + i2);
    }

    /* renamed from: b */
    public static void m12977b(int i2) {
        f8407r = i2;
        C2457c.m13044b("PADLT", "applog_interval=" + i2);
    }

    public HandlerThreadC2452c(PriorityBlockingQueue<InterfaceC2459a> priorityBlockingQueue) {
        super("csj_log");
        this.f8409b = true;
        this.f8410c = new Object();
        this.f8414g = 0L;
        this.f8415h = 0L;
        this.f8416i = new AtomicInteger(0);
        this.f8417j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.f8418k = 5000000000L;
        this.f8419l = new AtomicInteger(0);
        this.f8421n = new ArrayList();
        this.f8422o = new AtomicInteger(0);
        this.f8423p = new AtomicInteger(0);
        this.f8424s = 1;
        this.f8425t = 2;
        this.f8426u = 3;
        this.f8412e = priorityBlockingQueue;
        this.f8408a = new C2431b();
    }

    /* renamed from: a */
    public void m12992a(boolean z) {
        this.f8409b = z;
    }

    /* renamed from: a */
    public boolean m12993a() {
        return this.f8409b;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        try {
        } catch (Throwable th) {
            C2457c.m13047d("error:" + th.getMessage());
        }
        if (i2 == 1) {
            C2457c.m13041a("HANDLER_MESSAGE_INIT");
            C2456b.m13040a(C2453d.f8438d.m12917i(), 1);
            m12992a(true);
            m12982d();
        } else {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 11) {
                    C2457c.m13042a("_opt", "do upload");
                    ArrayList arrayList = new ArrayList(this.f8421n);
                    this.f8421n.clear();
                    m12973a((List<InterfaceC2459a>) arrayList, false, "timeout_dispatch");
                    m12989i();
                }
                return true;
            }
            C2457c.m13041a("-----------------server busy handleMessage---------------- ");
            m12976b();
        }
        return true;
    }

    /* renamed from: b */
    private void m12976b() {
        C2457c.m13041a("sendServerBusyOrRoutineErrorRetryMessage");
        m12981c();
        C2456b.m13040a(C2453d.f8438d.m12881I(), 1);
        m12995c(1);
    }

    /* renamed from: c */
    private void m12981c() {
        if (!isAlive()) {
            C2457c.m13041a("th dead");
            C2453d.f8437a.m13006d();
        } else {
            if (m12993a()) {
                return;
            }
            C2457c.m13041a("monitor  mLogThread ");
            m12995c(6);
        }
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.f8420m = new Handler(getLooper(), this);
        C2453d.f8437a.m13002a(this.f8420m);
        this.f8420m.sendEmptyMessage(1);
        C2457c.m13041a("onLooperPrepared");
    }

    /* renamed from: a */
    public boolean m12994a(int i2, boolean z) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || !m13201p.mo13121a(C2480i.m13173g().m13192f())) {
            C2457c.m13047d("AdThread NET IS NOT AVAILABLE!!!");
            return false;
        }
        return this.f8408a.mo12847a(i2, z);
    }

    /* renamed from: a */
    public void m12991a(InterfaceC2459a interfaceC2459a, boolean z) {
        if (interfaceC2459a == null) {
            return;
        }
        C2457c.m13041a("ignore result : " + z + ":" + this.f8409b + " adType: " + ((int) interfaceC2459a.mo13083d()));
        if (z) {
            if (this.f8420m != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(interfaceC2459a);
                m12973a((List<InterfaceC2459a>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            C2457c.m13047d("handler is null，ignore is true");
            return;
        }
        this.f8412e.add(interfaceC2459a);
        m12985e(2);
    }

    /* renamed from: c */
    public void m12995c(int i2) {
        try {
            boolean m12994a = m12994a(i2, C2453d.f8437a.f8443b);
            C2457c.m13045c("notify flush : " + m12994a + " " + i2);
            if (i2 == 6 || m12994a) {
                C2462b c2462b = new C2462b();
                c2462b.m13097b(i2);
                this.f8412e.add(c2462b);
                m12985e(3);
            }
        } catch (Throwable th) {
            C2457c.m13047d(th.getMessage());
        }
    }

    /* renamed from: a */
    private void m12967a(InterfaceC2459a interfaceC2459a, int i2) {
        this.f8416i.set(0);
        C2457c.m13041a("handleThreadMessage()");
        if (i2 == 0) {
            this.f8413f = ((C2462b) interfaceC2459a).m13098k();
            if (this.f8413f != 6) {
                C2456b.m13040a(C2453d.f8438d.m12886N(), 1);
                m12978b(interfaceC2459a);
                return;
            }
            return;
        }
        C2462b c2462b = (C2462b) interfaceC2459a;
        if (c2462b.m13098k() == 1) {
            this.f8413f = 1;
            m12978b(interfaceC2459a);
            return;
        }
        if (c2462b.m13098k() == 2) {
            C2457c.m13041a("before size:" + i2);
            m12986f();
            C2457c.m13041a("after size :" + i2);
            this.f8413f = 2;
            m12978b(interfaceC2459a);
        }
    }

    /* renamed from: d */
    private void m12982d() {
        while (m12993a()) {
            try {
                C2456b.m13040a(C2453d.f8438d.m12916h(), 1);
                InterfaceC2459a poll = this.f8412e.poll(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, TimeUnit.MILLISECONDS);
                int size = this.f8412e.size();
                C2457c.m13041a("poll size:" + size);
                if (poll instanceof C2462b) {
                    m12967a(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.f8416i.incrementAndGet();
                    C2456b.m13040a(C2453d.f8438d.m12887O(), 1);
                    if (m12983d(incrementAndGet)) {
                        m12984e();
                        return;
                    } else if (incrementAndGet < 4) {
                        C2457c.m13041a("timeoutCount:" + incrementAndGet);
                        this.f8413f = 1;
                        m12978b((InterfaceC2459a) null);
                    }
                } else {
                    m12966a(poll);
                    m12978b(poll);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                C2457c.m13047d("run exception:" + th.getMessage());
                C2456b.m13040a(C2453d.f8438d.m12883K(), 1);
            }
        }
    }

    /* renamed from: d */
    private boolean m12983d(int i2) {
        return i2 >= 4 && this.f8419l.get() == 0 && !C2453d.f8437a.f8443b && !C2453d.f8437a.f8444c;
    }

    /* renamed from: e */
    private void m12984e() {
        C2456b.m13040a(C2453d.f8438d.m12930v(), 1);
        m12992a(false);
        C2453d.f8437a.m13005c();
        C2457c.m13045c("exit log thread");
    }

    /* renamed from: f */
    private void m12986f() {
        if (this.f8412e.size() >= 100) {
            for (int i2 = 0; i2 < 100; i2++) {
                InterfaceC2459a poll = this.f8412e.poll();
                if (poll instanceof C2462b) {
                    C2457c.m13041a("ignore tm");
                } else if (poll != null) {
                    m12966a(poll);
                } else {
                    C2457c.m13047d("event == null");
                }
            }
        }
    }

    /* renamed from: a */
    private void m12966a(InterfaceC2459a interfaceC2459a) {
        this.f8416i.set(0);
        if (C2453d.f8437a.f8443b) {
            this.f8413f = 5;
        } else if (C2453d.f8437a.f8444c) {
            this.f8413f = 7;
        } else {
            this.f8413f = 4;
        }
        C2456b.m13040a(C2453d.f8438d.m12893U(), 1);
        this.f8408a.mo12846a(interfaceC2459a, this.f8413f);
        C2455a.m13035g(interfaceC2459a);
    }

    /* renamed from: g */
    private boolean m12987g() {
        return C2453d.f8437a.f8443b && (this.f8413f == 4 || this.f8413f == 7 || this.f8413f == 6 || this.f8413f == 5 || this.f8413f == 2);
    }

    /* renamed from: b */
    private void m12978b(InterfaceC2459a interfaceC2459a) {
        if (C2455a.m13024b() && C2480i.m13173g().m13183a()) {
            C2457c.m13045c("upload cancel meet delay");
            return;
        }
        int i2 = 0;
        if (m12987g()) {
            C2457c.m13045c("upload cancel:" + C2455a.m13011a(this.f8413f));
            C2456b.m13040a(C2453d.f8438d.m12920l(), 1);
            if (this.f8412e.size() != 0) {
                return;
            }
            if (!this.f8420m.hasMessages(2)) {
                C2453d.f8437a.f8443b = false;
                this.f8415h = 0L;
                this.f8414g = 0L;
                this.f8422o.set(0);
                this.f8423p.set(0);
            } else {
                m12992a(false);
                return;
            }
        }
        do {
            boolean m12994a = m12994a(this.f8413f, C2453d.f8437a.f8443b);
            C2455a.m13020a(m12994a, this.f8413f, interfaceC2459a);
            C2456b.m13040a(C2453d.f8438d.m12921m(), 1);
            if (m12994a) {
                List<InterfaceC2459a> mo12844a = this.f8408a.mo12844a(this.f8413f, -1, null);
                if (mo12844a != null) {
                    C2457c.m13044b("_opt", "prepare upload size=" + mo12844a.size() + "  times=" + i2);
                    m12969a(mo12844a);
                } else {
                    C2457c.m13044b("_opt", " no event need upload");
                    m12988h();
                }
            } else {
                m12988h();
            }
            i2++;
            C2457c.m13044b("_opt", "loop times=" + i2 + " needupload:" + m12994a);
            if (!m12994a) {
                return;
            }
        } while (i2 <= 6);
    }

    /* renamed from: h */
    private void m12988h() {
        try {
            if (this.f8412e.size() == 0 && this.f8420m.hasMessages(11) && m12993a()) {
                m12992a(false);
                C2457c.m13042a("_opt", "on handler block");
            } else {
                C2457c.m13042a("_opt", "on eventLoop block");
            }
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m12970a(List<InterfaceC2459a> list, String str) {
        m12968a(str);
        m12973a(list, false, str);
        m12989i();
    }

    /* renamed from: a */
    private void m12969a(List<InterfaceC2459a> list) {
        if (list.size() != 0) {
            C2455a.m13016a(list, this.f8412e.size());
            if (list.size() > 1 || C2455a.m13027c()) {
                C2457c.m13044b("PADLT", "Batch report（ local or stats ）");
                m12970a(list, "batchRead");
                return;
            }
            InterfaceC2459a interfaceC2459a = list.get(0);
            if (interfaceC2459a != null) {
                if (interfaceC2459a.mo13084e() == 1) {
                    m12970a(list, "highPriority");
                    C2457c.m13044b("PADLT", "Single high priority （ applog ）");
                    return;
                }
                if (interfaceC2459a.mo13083d() == 0 && interfaceC2459a.mo13084e() == 2) {
                    if (interfaceC2459a.mo13077b() == 3) {
                        m12970a(list, "version_v3");
                        return;
                    } else {
                        m12979b(list);
                        return;
                    }
                }
                if (interfaceC2459a.mo13083d() == 1) {
                    C2457c.m13044b("PADLT", "Stats batch report （ stats ）");
                    m12970a(list, "stats");
                    return;
                } else if (interfaceC2459a.mo13083d() == 3) {
                    m12970a(list, "adType_v3");
                    return;
                } else if (interfaceC2459a.mo13083d() == 2) {
                    C2457c.m13044b("PADLT", "Single high priority （ stats ）");
                    m12970a(list, "other");
                    return;
                } else {
                    C2457c.m13042a("_opt", "adLogEvent adType error");
                    return;
                }
            }
            C2457c.m13042a("_opt", "adLogEvent is null");
            return;
        }
        m12988h();
        C2457c.m13042a("_opt", "list is empty");
    }

    /* renamed from: b */
    private void m12979b(List<InterfaceC2459a> list) {
        this.f8421n.addAll(list);
        C2457c.m13044b("PADLT", "a batch applog generation cur=" + this.f8421n.size());
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p != null && m13201p.mo13134m() != null) {
            f8406q = m13201p.mo13134m().m13170b();
        }
        if (this.f8421n.size() >= f8406q) {
            if (this.f8420m.hasMessages(11)) {
                this.f8420m.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.f8421n);
            this.f8421n.clear();
            m12973a((List<InterfaceC2459a>) arrayList, false, "max_size_dispatch");
            m12989i();
            C2457c.m13044b("PADLT", "batch applog report ( size ) " + f8406q);
            return;
        }
        if (this.f8412e.size() == 0) {
            m12992a(false);
            if (this.f8420m.hasMessages(11)) {
                this.f8420m.removeMessages(11);
            }
            if (this.f8420m.hasMessages(1)) {
                this.f8420m.removeMessages(1);
            }
            long j2 = f8407r;
            if (m13201p != null && m13201p.mo13134m() != null) {
                j2 = m13201p.mo13134m().m13168a();
            }
            this.f8420m.sendEmptyMessageDelayed(11, j2);
            C2457c.m13044b("PADLT", "batch applog report delay ( time )" + j2);
            return;
        }
        C2457c.m13042a("_opt", "continue save event until size >= 10 ：" + this.f8409b + " " + this.f8421n.size());
    }

    /* renamed from: a */
    private void m12968a(String str) {
        if (this.f8420m.hasMessages(11)) {
            this.f8420m.removeMessages(11);
            C2457c.m13042a("_opt", "handler remove delay opt message");
        }
        if (this.f8421n.size() != 0) {
            ArrayList arrayList = new ArrayList(this.f8421n);
            this.f8421n.clear();
            m12973a((List<InterfaceC2459a>) arrayList, false, "before_" + str);
            m12989i();
            C2457c.m13046c("PADLT", "applog batch reporting size = " + arrayList.size());
            return;
        }
        C2457c.m13042a("_opt", " delayList is empty ：" + str);
    }

    /* renamed from: a */
    private void m12973a(List<InterfaceC2459a> list, boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        C2455a.m13017a(list, this.f8413f, str);
        InterfaceC2449c m13193h = C2480i.m13173g().m13193h();
        this.f8411d = m13193h;
        if (m13193h != null) {
            m12980b(list, z, currentTimeMillis);
        } else {
            m12971a(list, z, currentTimeMillis);
        }
    }

    /* renamed from: a */
    private void m12971a(final List<InterfaceC2459a> list, final boolean z, final long j2) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p != null) {
            Executor mo13127f = m13201p.mo13127f();
            if (list.get(0).mo13084e() == 1) {
                mo13127f = m13201p.mo13126e();
            }
            if (mo13127f == null) {
                return;
            }
            this.f8419l.incrementAndGet();
            mo13127f.execute(new AbstractRunnableC2469e("csj_log_upload") { // from class: com.bytedance.sdk.component.e.a.b.c.c.1
                @Override // java.lang.Runnable
                public void run() {
                    HandlerThreadC2452c handlerThreadC2452c = HandlerThreadC2452c.this;
                    handlerThreadC2452c.m12972a((List<InterfaceC2459a>) list, z, j2, handlerThreadC2452c.f8413f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12972a(List<InterfaceC2459a> list, boolean z, long j2, int i2) {
        C2451b mo13106a;
        try {
            InterfaceC2459a interfaceC2459a = list.get(0);
            C2456b.m13040a(C2453d.f8438d.m12904ad(), 1);
            if (interfaceC2459a.mo13083d() == 0) {
                mo13106a = C2480i.m13172e().mo13105a(list);
                m12963a(mo13106a, list);
                if (mo13106a != null) {
                    C2455a.m13018a(list, mo13106a.f8404d);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<InterfaceC2459a> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().mo13086g());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e2) {
                    C2457c.m13047d("json exception:" + e2.getMessage());
                }
                mo13106a = C2480i.m13172e().mo13106a(jSONObject);
            }
            C2451b c2451b = mo13106a;
            this.f8419l.decrementAndGet();
            m12974a(z, c2451b, list, j2);
        } catch (Throwable th) {
            C2457c.m13047d("inner exception:" + th.getMessage());
            C2456b.m13040a(C2453d.f8438d.m12883K(), 1);
            this.f8419l.decrementAndGet();
        }
    }

    /* renamed from: b */
    private void m12980b(List<InterfaceC2459a> list, final boolean z, final long j2) {
        this.f8419l.incrementAndGet();
        C2456b.m13040a(C2453d.f8438d.m12904ad(), 1);
        try {
            HashMap hashMap = new HashMap();
            Iterator<InterfaceC2459a> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC2459a next = it.next();
                int mo13089j = next == null ? 0 : next.mo13089j();
                if (hashMap.get(Integer.valueOf(mo13089j)) == null) {
                    hashMap.put(Integer.valueOf(mo13089j), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(mo13089j))).add(next);
            }
            Iterator it2 = hashMap.keySet().iterator();
            while (it2.hasNext()) {
                int intValue = ((Integer) it2.next()).intValue();
                if (intValue != 0 && C2480i.m13173g().m13187c() != null && C2480i.m13173g().m13187c().get(Integer.valueOf(intValue)) != null) {
                    C2480i.m13173g().m13187c().get(Integer.valueOf(intValue)).mo12957a(list, new InterfaceC2446b() { // from class: com.bytedance.sdk.component.e.a.b.c.c.3
                        @Override // com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2446b
                        /* renamed from: a */
                        public void mo12935a(List<C2450a> list2) {
                            try {
                                HandlerThreadC2452c.this.f8419l.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    C2450a c2450a = list2.get(i2);
                                    if (c2450a != null) {
                                        HandlerThreadC2452c.this.m12974a(z, c2450a.m12958a(), c2450a.m12959b(), j2);
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    });
                }
                this.f8411d.mo12957a(list, new InterfaceC2446b() { // from class: com.bytedance.sdk.component.e.a.b.c.c.2
                    @Override // com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2446b
                    /* renamed from: a */
                    public void mo12935a(List<C2450a> list2) {
                        try {
                            HandlerThreadC2452c.this.f8419l.decrementAndGet();
                            if (list2 == null || list2.size() == 0) {
                                return;
                            }
                            int size = list2.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                C2450a c2450a = list2.get(i2);
                                if (c2450a != null) {
                                    HandlerThreadC2452c.this.m12974a(z, c2450a.m12958a(), c2450a.m12959b(), j2);
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e2) {
            C2457c.m13047d("outer exception：" + e2.getMessage());
            C2456b.m13040a(C2453d.f8438d.m12883K(), 1);
            this.f8419l.decrementAndGet();
        }
    }

    /* renamed from: e */
    private void m12985e(int i2) {
        if (!m12993a()) {
            if (this.f8420m == null) {
                return;
            }
            C2456b.m13040a(C2453d.f8438d.m12911c(), 1);
            if (this.f8420m.hasMessages(1)) {
                return;
            }
            if (i2 == 1) {
                C2456b.m13040a(C2453d.f8438d.m12914f(), 1);
            } else if (i2 == 2) {
                C2456b.m13040a(C2453d.f8438d.m12912d(), 1);
            } else if (i2 == 3) {
                C2456b.m13040a(C2453d.f8438d.m12913e(), 1);
            }
            this.f8420m.sendEmptyMessage(1);
            return;
        }
        C2456b.m13040a(C2453d.f8438d.m12899a(), 1);
    }

    /* renamed from: a */
    private void m12963a(C2451b c2451b, List<InterfaceC2459a> list) {
        if (c2451b == null || !c2451b.f8401a) {
            return;
        }
        List<InterfaceC2464e> m12854a = C2443b.m12854a();
        if (list == null || m12854a == null || m12854a.size() == 0) {
            return;
        }
        for (InterfaceC2459a interfaceC2459a : list) {
            if (interfaceC2459a.mo13084e() == 1) {
                String m13012a = C2455a.m13012a(interfaceC2459a);
                String m13031e = C2455a.m13031e(interfaceC2459a);
                for (InterfaceC2464e interfaceC2464e : m12854a) {
                    if (interfaceC2464e != null) {
                        interfaceC2464e.m13104a(m13012a, m13031e);
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m12989i() {
        long nanoTime;
        StringBuilder sb;
        boolean z;
        if (this.f8420m.hasMessages(11)) {
            m12988h();
        } else {
            m12985e(1);
        }
        C2457c.m13041a("afterUpload message:" + this.f8413f);
        C2456b.m13040a(C2453d.f8438d.m12909b(), 1);
        if (this.f8413f == 2) {
            C2456b.m13040a(C2453d.f8438d.m12915g(), 1);
            synchronized (this.f8410c) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.f8410c.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        nanoTime = System.nanoTime() - nanoTime2;
                        sb = new StringBuilder("afterUpload delta:");
                        sb.append(nanoTime);
                        sb.append(" start:");
                        sb.append(nanoTime2);
                        sb.append(" condition:");
                    } catch (InterruptedException e2) {
                        C2457c.m13047d("wait exception:" + e2.getMessage());
                        e2.printStackTrace();
                    }
                    if (!C2453d.f8437a.f8443b && !C2453d.f8437a.f8444c) {
                        z = false;
                        sb.append(z);
                        C2457c.m13041a(sb.toString());
                        if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                            if (!C2453d.f8437a.f8443b && !C2453d.f8437a.f8444c) {
                                C2457c.m13045c("afterUpload meet notifyRunOnce again");
                                C2456b.m13040a(C2453d.f8438d.m12882J(), 1);
                                m12995c(2);
                                return;
                            }
                            C2456b.m13040a(C2453d.f8438d.m12919k(), 1);
                            C2457c.m13047d("afterUpload wait serverBusy");
                            return;
                        }
                        C2457c.m13047d("afterUpload wait timeout");
                        C2456b.m13040a(C2453d.f8438d.m12918j(), 1);
                    }
                    z = true;
                    sb.append(z);
                    C2457c.m13041a(sb.toString());
                    if (nanoTime < 5000000000L) {
                        if (!C2453d.f8437a.f8443b) {
                            C2457c.m13045c("afterUpload meet notifyRunOnce again");
                            C2456b.m13040a(C2453d.f8438d.m12882J(), 1);
                            m12995c(2);
                            return;
                        }
                        C2456b.m13040a(C2453d.f8438d.m12919k(), 1);
                        C2457c.m13047d("afterUpload wait serverBusy");
                        return;
                    }
                    C2457c.m13047d("afterUpload wait timeout");
                    C2456b.m13040a(C2453d.f8438d.m12918j(), 1);
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12974a(boolean z, C2451b c2451b, List<InterfaceC2459a> list, long j2) {
        if (z || c2451b == null) {
            return;
        }
        int i2 = c2451b.f8402b;
        int i3 = -2;
        if (c2451b.f8405e) {
            i2 = -1;
        } else if (i2 < 0) {
            i2 = -2;
        }
        if (i2 == 510 || i2 == 511) {
            i2 = -2;
        }
        if (c2451b.f8401a || ((i2 < 500 || i2 >= 509) && i2 <= 513)) {
            i3 = i2;
        }
        if (list != null) {
            C2457c.m13041a("preprocessResult code is " + i3 + " sz:" + list.size() + "  count:" + this.f8419l.get());
        }
        m12962a(i3, list, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x011e A[Catch: all -> 0x0157, TryCatch #0 {, blocks: (B:8:0x0005, B:11:0x000b, B:13:0x001d, B:15:0x0023, B:26:0x011a, B:28:0x011e, B:29:0x0128, B:32:0x003c, B:34:0x0051, B:35:0x0056, B:37:0x0058, B:39:0x0065, B:40:0x006a, B:42:0x006c, B:44:0x007f, B:45:0x0084, B:46:0x0089, B:48:0x008f, B:50:0x0095, B:52:0x00a5, B:53:0x00aa, B:55:0x00b2, B:56:0x00b7, B:57:0x00d9, B:59:0x00e9, B:60:0x00ee, B:62:0x00f0, B:64:0x00fd, B:65:0x0102, B:67:0x0104, B:69:0x0112, B:70:0x0117, B:4:0x0155), top: B:7:0x0005 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m12962a(int r6, java.util.List<com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a> r7, long r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p189e.p190a.p195b.p198c.HandlerThreadC2452c.m12962a(int, java.util.List, long):void");
    }

    /* renamed from: a */
    public void m12990a(int i2, long j2) {
        if (this.f8420m == null) {
            C2457c.m13047d("mHandler == null");
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i2;
        if (i2 == 2) {
            long j3 = (((r1 - 1) % 4) + 1) * j2;
            C2457c.m13041a("sendMonitorMessage:" + i2 + "  busy:" + this.f8422o.incrementAndGet() + "  l:" + j3);
            this.f8420m.sendMessageDelayed(obtain, j3);
            return;
        }
        if (i2 == 3) {
            int incrementAndGet = this.f8423p.incrementAndGet();
            C2457c.m13041a("sendMonitorMessage:" + i2 + "  error:" + incrementAndGet);
            this.f8420m.sendMessageDelayed(obtain, ((long) (((incrementAndGet + (-1)) % 4) + 1)) * j2);
            return;
        }
        C2457c.m13047d("sendMonitorMessage error state");
    }
}
