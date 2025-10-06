package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: MBBatchReportManager.java */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14049a = "k";

    /* renamed from: b, reason: collision with root package name */
    private static volatile k f14050b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f14051c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14052d;

    /* renamed from: e, reason: collision with root package name */
    private int f14053e;

    /* renamed from: f, reason: collision with root package name */
    private long f14054f;

    /* renamed from: h, reason: collision with root package name */
    private BatchReportDao f14056h;

    /* renamed from: i, reason: collision with root package name */
    private AtomicInteger f14057i;

    /* renamed from: j, reason: collision with root package name */
    private Stack<Long> f14058j;

    /* renamed from: g, reason: collision with root package name */
    private String f14055g = com.mbridge.msdk.foundation.same.net.g.d.a().f13865a;

    /* renamed from: k, reason: collision with root package name */
    private Executor f14059k = Executors.newSingleThreadExecutor();

    private k() {
        this.f14052d = false;
        this.f14053e = 30;
        this.f14054f = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 != null) {
            this.f14053e = b2.an();
            this.f14054f = b2.ao() * 1000;
            this.f14052d = b2.ap() == 1;
        }
        if (this.f14052d) {
            this.f14057i = new AtomicInteger(0);
            this.f14058j = new Stack<>();
            this.f14056h = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.b.d().g());
            HandlerThread handlerThread = new HandlerThread("mb_batch_report_thread");
            handlerThread.start();
            this.f14051c = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.k.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    Bundle data;
                    int i2 = message.what;
                    if (i2 == 1) {
                        Bundle data2 = message.getData();
                        if (k.this.f14051c == null || k.this.f14056h == null || data2 == null) {
                            return;
                        }
                        k.this.f14051c.removeMessages(2);
                        long currentTimeMillis = System.currentTimeMillis();
                        k.a(k.this, k.this.f14056h.getBatchReportMessages(currentTimeMillis, 1), currentTimeMillis);
                        k.this.f14057i.set(0);
                        return;
                    }
                    if (i2 != 2) {
                        if (i2 == 3 && (data = message.getData()) != null) {
                            k.b(k.this, data.getParcelableArrayList("report_message"), data.getLong("last_report_time"));
                            return;
                        }
                        return;
                    }
                    Bundle data3 = message.getData();
                    if (k.this.f14051c == null || k.this.f14056h == null || data3 == null) {
                        return;
                    }
                    k.this.f14051c.removeMessages(1);
                    long j2 = data3.getLong("last_report_time");
                    k.a(k.this, k.this.f14056h.getBatchReportMessages(j2, 1), j2);
                }
            };
        }
    }

    public static k a() {
        if (f14050b == null) {
            synchronized (k.class) {
                if (f14050b == null) {
                    f14050b = new k();
                }
            }
        }
        return f14050b;
    }

    public final void b() {
        Handler handler;
        if (!this.f14052d || (handler = this.f14051c) == null || handler.hasMessages(1)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.f14051c.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public final synchronized boolean c() {
        return this.f14052d;
    }

    public final synchronized void a(final String str) {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.k.3
            @Override // java.lang.Runnable
            public final void run() {
                if (k.this.f14056h == null || !k.this.f14052d) {
                    return;
                }
                aa.a(k.f14049a, "接收到上报数据： " + str);
                k.this.f14056h.addReportMessage(str, 1);
                if (k.this.f14051c != null && k.this.f14054f > 0 && !k.this.f14051c.hasMessages(1)) {
                    Message obtain = Message.obtain();
                    obtain.what = 1;
                    k.this.f14051c.sendMessageDelayed(obtain, k.this.f14054f);
                }
                if (k.this.f14057i.incrementAndGet() < k.this.f14053e || k.this.f14051c == null) {
                    return;
                }
                Message obtain2 = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putLong("last_report_time", System.currentTimeMillis());
                obtain2.setData(bundle);
                obtain2.what = 2;
                k.this.f14051c.sendMessage(obtain2);
                k.this.f14057i.set(0);
            }
        };
        com.mbridge.msdk.foundation.controller.c.a();
        Executor executor = this.f14059k;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    static /* synthetic */ void a(k kVar, ArrayList arrayList, long j2) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j2);
        obtain.setData(bundle);
        obtain.what = 3;
        kVar.f14051c.sendMessage(obtain);
    }

    static /* synthetic */ void b(k kVar, final ArrayList arrayList, final long j2) {
        Context g2;
        if (arrayList == null || arrayList.size() <= 0 || (g2 = com.mbridge.msdk.foundation.controller.b.d().g()) == null) {
            return;
        }
        com.mbridge.msdk.foundation.same.net.h.d a2 = q.a(g2);
        a2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
        a2.a("m_sdk", "msdk");
        a2.a("lqswt", String.valueOf(1));
        StringBuilder sb = new StringBuilder();
        com.mbridge.msdk.c.e g3 = com.mbridge.msdk.c.f.a().g(com.mbridge.msdk.foundation.controller.b.d().h());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            BatchReportMessage batchReportMessage = (BatchReportMessage) arrayList.get(i2);
            if (batchReportMessage != null) {
                String reportMessage = batchReportMessage.getReportMessage();
                if (!TextUtils.isEmpty(reportMessage) && !reportMessage.contains("&ts=")) {
                    reportMessage = reportMessage + "&ts=" + batchReportMessage.getTimestamp();
                }
                if (q.a(g3, reportMessage)) {
                    sb.append(reportMessage);
                    if (i2 >= 0 && i2 < arrayList.size() - 1) {
                        sb.append("\n");
                    }
                }
            }
        }
        try {
            a2.a("data", URLEncoder.encode(sb.toString(), com.ironsource.sdk.constants.b.L));
            new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g()).post(0, kVar.f14055g, a2, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.k.2
                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onSuccess(String str) {
                    try {
                        if (k.this.f14056h != null) {
                            k.this.f14056h.deleteBatchReportMessagesByTimestamp(j2);
                        }
                    } catch (Exception e2) {
                        aa.d(k.f14049a, e2.getMessage());
                    }
                    synchronized (k.this.f14058j) {
                        k.this.f14058j.clear();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.report.d.b
                public final void onFailed(String str) {
                    Stack stack;
                    synchronized (k.this.f14058j) {
                        k.this.f14058j.add(Long.valueOf(j2));
                        if (k.this.f14056h != null) {
                            k.this.f14056h.updateMessagesReportState(arrayList);
                        }
                        try {
                            if (k.this.f14058j.size() >= 5) {
                                try {
                                    k.this.f14058j.pop();
                                    long longValue = ((Long) k.this.f14058j.pop()).longValue();
                                    k.this.f14058j.clear();
                                    if (k.this.f14056h != null) {
                                        k.this.f14056h.deleteBatchReportMessagesByTimestamp(longValue);
                                    }
                                    stack = k.this.f14058j;
                                } catch (Exception e2) {
                                    aa.d(k.f14049a, e2.getMessage());
                                    stack = k.this.f14058j;
                                }
                                stack.clear();
                            }
                        } catch (Throwable th) {
                            k.this.f14058j.clear();
                            throw th;
                        }
                    }
                }
            });
        } catch (Exception e2) {
            aa.d(f14049a, e2.getMessage());
        }
    }
}
