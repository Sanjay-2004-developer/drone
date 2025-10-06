package com.bytedance.sdk.openadsdk.p221b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2927m;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: OpenAppSuccEvent.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.l */
/* loaded from: classes2.dex */
public class C2734l {

    /* renamed from: a */
    private static volatile C2734l f9715a;

    /* renamed from: b */
    private HandlerThread f9716b;

    /* renamed from: c */
    private final Handler f9717c;

    /* renamed from: d */
    private final Executor f9718d = Executors.newCachedThreadPool();

    /* renamed from: e */
    private b f9719e = b.m14430a();

    /* renamed from: f */
    private Map<String, Object> f9720f;

    /* renamed from: a */
    public static C2734l m14419a() {
        if (f9715a == null) {
            synchronized (C2734l.class) {
                if (f9715a == null) {
                    f9715a = new C2734l();
                }
            }
        }
        return f9715a;
    }

    /* renamed from: a */
    public C2734l m14424a(Map<String, Object> map) {
        this.f9720f = map;
        return m14419a();
    }

    private C2734l() {
        if (this.f9716b == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.f9716b = handlerThread;
            handlerThread.start();
        }
        this.f9717c = new Handler(this.f9716b.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.b.l.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                a aVar = (message.obj == null || !(message.obj instanceof a)) ? null : (a) message.obj;
                if (aVar == null) {
                    return true;
                }
                C2734l.this.m14422b(aVar);
                return true;
            }
        });
    }

    /* renamed from: a */
    public void m14425a(AbstractC2944q abstractC2944q, String str) {
        Message obtainMessage = this.f9717c.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = a.m14426a(abstractC2944q, str, this.f9720f);
        obtainMessage.sendToTarget();
    }

    /* renamed from: a */
    private void m14420a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.m14429b();
        if (aVar.m14427a() * this.f9719e.f9727a > this.f9719e.f9728b) {
            m14423c(aVar.m14428a(false));
            return;
        }
        Message obtainMessage = this.f9717c.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = aVar;
        this.f9717c.sendMessageDelayed(obtainMessage, this.f9719e.f9727a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14422b(a aVar) {
        if (aVar == null) {
            return;
        }
        boolean m15969d = C2927m.m15965a().m15969d();
        boolean m15966a = C2927m.m15965a().m15966a(true);
        if (m15969d || !m15966a) {
            if (aVar.f9726e == null) {
                aVar.f9726e = new HashMap();
            }
            aVar.f9726e.put("is_background", Boolean.valueOf(m15969d));
            aVar.f9726e.put("has_focus", Boolean.valueOf(m15966a));
            m14423c(aVar.m14428a(true));
            return;
        }
        m14420a(aVar);
    }

    /* renamed from: c */
    private void m14423c(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f9718d.execute(aVar);
    }

    /* compiled from: OpenAppSuccEvent.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.l$a */
    private static class a implements Serializable, Runnable {

        /* renamed from: a */
        public final AtomicInteger f9722a = new AtomicInteger(0);

        /* renamed from: b */
        public final AtomicBoolean f9723b = new AtomicBoolean(false);

        /* renamed from: c */
        public AbstractC2944q f9724c;

        /* renamed from: d */
        public String f9725d;

        /* renamed from: e */
        public Map<String, Object> f9726e;

        /* renamed from: a */
        public static a m14426a(AbstractC2944q abstractC2944q, String str, Map<String, Object> map) {
            return new a(abstractC2944q, str, map);
        }

        public a(AbstractC2944q abstractC2944q, String str, Map<String, Object> map) {
            this.f9724c = abstractC2944q;
            this.f9725d = str;
            this.f9726e = map;
        }

        /* renamed from: a */
        public a m14428a(boolean z) {
            this.f9723b.set(z);
            return this;
        }

        /* renamed from: a */
        public int m14427a() {
            return this.f9722a.get();
        }

        /* renamed from: b */
        public void m14429b() {
            this.f9722a.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9724c == null || TextUtils.isEmpty(this.f9725d)) {
                C2528l.m13476b("materialMeta or eventTag is null, pls check");
                return;
            }
            String str = this.f9723b.get() ? "dpl_success" : "dpl_failed";
            if (this.f9726e == null) {
                this.f9726e = new HashMap();
            }
            AbstractC2944q abstractC2944q = this.f9724c;
            if (abstractC2944q != null && abstractC2944q.mo16338be() == 0) {
                Map<String, Object> map = this.f9726e;
                AbstractC2944q abstractC2944q2 = this.f9724c;
                map.put("auto_click", Boolean.valueOf((abstractC2944q2 == null || abstractC2944q2.mo16361c()) ? false : true));
            }
            this.f9726e.put("lifeCycleInit", Boolean.valueOf(C2927m.m15965a().m15968c()));
            C2703c.m14223a(this.f9724c, this.f9725d, str, this.f9726e);
        }
    }

    /* compiled from: OpenAppSuccEvent.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.l$b */
    private static class b {

        /* renamed from: a */
        public int f9727a = IjkMediaCodecInfo.RANK_SECURE;

        /* renamed from: b */
        public int f9728b = 6000;

        private b() {
        }

        /* renamed from: a */
        public static b m14430a() {
            return new b();
        }
    }
}
