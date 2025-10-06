package com.bytedance.sdk.openadsdk.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: OpenAppSuccEvent.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static volatile l f4869a;

    /* renamed from: b, reason: collision with root package name */
    private HandlerThread f4870b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f4871c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f4872d = Executors.newCachedThreadPool();

    /* renamed from: e, reason: collision with root package name */
    private b f4873e = b.a();

    /* renamed from: f, reason: collision with root package name */
    private Map<String, Object> f4874f;

    public static l a() {
        if (f4869a == null) {
            synchronized (l.class) {
                if (f4869a == null) {
                    f4869a = new l();
                }
            }
        }
        return f4869a;
    }

    public l a(Map<String, Object> map) {
        this.f4874f = map;
        return a();
    }

    private l() {
        if (this.f4870b == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.f4870b = handlerThread;
            handlerThread.start();
        }
        this.f4871c = new Handler(this.f4870b.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.b.l.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                a aVar = (message.obj == null || !(message.obj instanceof a)) ? null : (a) message.obj;
                if (aVar == null) {
                    return true;
                }
                l.this.b(aVar);
                return true;
            }
        });
    }

    public void a(q qVar, String str) {
        Message obtainMessage = this.f4871c.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = a.a(qVar, str, this.f4874f);
        obtainMessage.sendToTarget();
    }

    private void a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.b();
        if (aVar.a() * this.f4873e.f4881a > this.f4873e.f4882b) {
            c(aVar.a(false));
            return;
        }
        Message obtainMessage = this.f4871c.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = aVar;
        this.f4871c.sendMessageDelayed(obtainMessage, this.f4873e.f4881a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        if (aVar == null) {
            return;
        }
        boolean d2 = com.bytedance.sdk.openadsdk.core.m.a().d();
        boolean a2 = com.bytedance.sdk.openadsdk.core.m.a().a(true);
        if (d2 || !a2) {
            if (aVar.f4880e == null) {
                aVar.f4880e = new HashMap();
            }
            aVar.f4880e.put("is_background", Boolean.valueOf(d2));
            aVar.f4880e.put("has_focus", Boolean.valueOf(a2));
            c(aVar.a(true));
            return;
        }
        a(aVar);
    }

    private void c(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f4872d.execute(aVar);
    }

    /* compiled from: OpenAppSuccEvent.java */
    private static class a implements Serializable, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicInteger f4876a = new AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f4877b = new AtomicBoolean(false);

        /* renamed from: c, reason: collision with root package name */
        public q f4878c;

        /* renamed from: d, reason: collision with root package name */
        public String f4879d;

        /* renamed from: e, reason: collision with root package name */
        public Map<String, Object> f4880e;

        public static a a(q qVar, String str, Map<String, Object> map) {
            return new a(qVar, str, map);
        }

        public a(q qVar, String str, Map<String, Object> map) {
            this.f4878c = qVar;
            this.f4879d = str;
            this.f4880e = map;
        }

        public a a(boolean z) {
            this.f4877b.set(z);
            return this;
        }

        public int a() {
            return this.f4876a.get();
        }

        public void b() {
            this.f4876a.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4878c == null || TextUtils.isEmpty(this.f4879d)) {
                com.bytedance.sdk.component.utils.l.b("materialMeta or eventTag is null, pls check");
                return;
            }
            String str = this.f4877b.get() ? "dpl_success" : "dpl_failed";
            if (this.f4880e == null) {
                this.f4880e = new HashMap();
            }
            q qVar = this.f4878c;
            if (qVar != null && qVar.be() == 0) {
                Map<String, Object> map = this.f4880e;
                q qVar2 = this.f4878c;
                map.put("auto_click", Boolean.valueOf((qVar2 == null || qVar2.c()) ? false : true));
            }
            this.f4880e.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.m.a().c()));
            c.a(this.f4878c, this.f4879d, str, this.f4880e);
        }
    }

    /* compiled from: OpenAppSuccEvent.java */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f4881a = IjkMediaCodecInfo.RANK_SECURE;

        /* renamed from: b, reason: collision with root package name */
        public int f4882b = 6000;

        private b() {
        }

        public static b a() {
            return new b();
        }
    }
}
