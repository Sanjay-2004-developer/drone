package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.p337db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: MBBatchReportManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.k */
/* loaded from: classes3.dex */
public final class C7695k {

    /* renamed from: a */
    private static final String f20958a = "k";

    /* renamed from: b */
    private static volatile C7695k f20959b;

    /* renamed from: c */
    private Handler f20960c;

    /* renamed from: d */
    private boolean f20961d;

    /* renamed from: e */
    private int f20962e;

    /* renamed from: f */
    private long f20963f;

    /* renamed from: h */
    private BatchReportDao f20965h;

    /* renamed from: i */
    private AtomicInteger f20966i;

    /* renamed from: j */
    private Stack<Long> f20967j;

    /* renamed from: g */
    private String f20964g = C7658d.m25828a().f20754a;

    /* renamed from: k */
    private Executor f20968k = Executors.newSingleThreadExecutor();

    private C7695k() {
        this.f20961d = false;
        this.f20962e = 30;
        this.f20963f = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b != null) {
            this.f20962e = m24393b.m24298an();
            this.f20963f = m24393b.m24299ao() * 1000;
            this.f20961d = m24393b.m24300ap() == 1;
        }
        if (this.f20961d) {
            this.f20966i = new AtomicInteger(0);
            this.f20967j = new Stack<>();
            this.f20965h = BatchReportDao.getInstance(C7535b.m25216d().m25238g());
            HandlerThread handlerThread = new HandlerThread("mb_batch_report_thread");
            handlerThread.start();
            this.f20960c = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.k.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    Bundle data;
                    int i2 = message.what;
                    if (i2 == 1) {
                        Bundle data2 = message.getData();
                        if (C7695k.this.f20960c == null || C7695k.this.f20965h == null || data2 == null) {
                            return;
                        }
                        C7695k.this.f20960c.removeMessages(2);
                        long currentTimeMillis = System.currentTimeMillis();
                        C7695k.m26036a(C7695k.this, C7695k.this.f20965h.getBatchReportMessages(currentTimeMillis, 1), currentTimeMillis);
                        C7695k.this.f20966i.set(0);
                        return;
                    }
                    if (i2 != 2) {
                        if (i2 == 3 && (data = message.getData()) != null) {
                            C7695k.m26038b(C7695k.this, data.getParcelableArrayList("report_message"), data.getLong("last_report_time"));
                            return;
                        }
                        return;
                    }
                    Bundle data3 = message.getData();
                    if (C7695k.this.f20960c == null || C7695k.this.f20965h == null || data3 == null) {
                        return;
                    }
                    C7695k.this.f20960c.removeMessages(1);
                    long j2 = data3.getLong("last_report_time");
                    C7695k.m26036a(C7695k.this, C7695k.this.f20965h.getBatchReportMessages(j2, 1), j2);
                }
            };
        }
    }

    /* renamed from: a */
    public static C7695k m26035a() {
        if (f20959b == null) {
            synchronized (C7695k.class) {
                if (f20959b == null) {
                    f20959b = new C7695k();
                }
            }
        }
        return f20959b;
    }

    /* renamed from: b */
    public final void m26046b() {
        Handler handler;
        if (!this.f20961d || (handler = this.f20960c) == null || handler.hasMessages(1)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.f20960c.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* renamed from: c */
    public final synchronized boolean m26047c() {
        return this.f20961d;
    }

    /* renamed from: a */
    public final synchronized void m26045a(final String str) {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.k.3
            @Override // java.lang.Runnable
            public final void run() {
                if (C7695k.this.f20965h == null || !C7695k.this.f20961d) {
                    return;
                }
                C7712aa.m26192a(C7695k.f20958a, "接收到上报数据： " + str);
                C7695k.this.f20965h.addReportMessage(str, 1);
                if (C7695k.this.f20960c != null && C7695k.this.f20963f > 0 && !C7695k.this.f20960c.hasMessages(1)) {
                    Message obtain = Message.obtain();
                    obtain.what = 1;
                    C7695k.this.f20960c.sendMessageDelayed(obtain, C7695k.this.f20963f);
                }
                if (C7695k.this.f20966i.incrementAndGet() < C7695k.this.f20962e || C7695k.this.f20960c == null) {
                    return;
                }
                Message obtain2 = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putLong("last_report_time", System.currentTimeMillis());
                obtain2.setData(bundle);
                obtain2.what = 2;
                C7695k.this.f20960c.sendMessage(obtain2);
                C7695k.this.f20966i.set(0);
            }
        };
        C7536c.m25244a();
        Executor executor = this.f20968k;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26036a(C7695k c7695k, ArrayList arrayList, long j2) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j2);
        obtain.setData(bundle);
        obtain.what = 3;
        c7695k.f20960c.sendMessage(obtain);
    }

    /* renamed from: b */
    static /* synthetic */ void m26038b(C7695k c7695k, final ArrayList arrayList, final long j2) {
        Context m25238g;
        if (arrayList == null || arrayList.size() <= 0 || (m25238g = C7535b.m25216d().m25238g()) == null) {
            return;
        }
        C7663d m26123a = C7701q.m26123a(m25238g);
        m26123a.m25843a("app_id", C7535b.m25216d().m25239h());
        m26123a.m25843a("m_sdk", "msdk");
        m26123a.m25843a("lqswt", String.valueOf(1));
        StringBuilder sb = new StringBuilder();
        C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            BatchReportMessage batchReportMessage = (BatchReportMessage) arrayList.get(i2);
            if (batchReportMessage != null) {
                String reportMessage = batchReportMessage.getReportMessage();
                if (!TextUtils.isEmpty(reportMessage) && !reportMessage.contains("&ts=")) {
                    reportMessage = reportMessage + "&ts=" + batchReportMessage.getTimestamp();
                }
                if (C7701q.m26024a(m24403g, reportMessage)) {
                    sb.append(reportMessage);
                    if (i2 >= 0 && i2 < arrayList.size() - 1) {
                        sb.append("\n");
                    }
                }
            }
        }
        try {
            m26123a.m25843a("data", URLEncoder.encode(sb.toString(), C7199b.f17716L));
            new C7687a(C7535b.m25216d().m25238g()).post(0, c7695k.f20964g, m26123a, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.k.2
                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onSuccess(String str) {
                    try {
                        if (C7695k.this.f20965h != null) {
                            C7695k.this.f20965h.deleteBatchReportMessagesByTimestamp(j2);
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d(C7695k.f20958a, e2.getMessage());
                    }
                    synchronized (C7695k.this.f20967j) {
                        C7695k.this.f20967j.clear();
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                public final void onFailed(String str) {
                    Stack stack;
                    synchronized (C7695k.this.f20967j) {
                        C7695k.this.f20967j.add(Long.valueOf(j2));
                        if (C7695k.this.f20965h != null) {
                            C7695k.this.f20965h.updateMessagesReportState(arrayList);
                        }
                        try {
                            if (C7695k.this.f20967j.size() >= 5) {
                                try {
                                    C7695k.this.f20967j.pop();
                                    long longValue = ((Long) C7695k.this.f20967j.pop()).longValue();
                                    C7695k.this.f20967j.clear();
                                    if (C7695k.this.f20965h != null) {
                                        C7695k.this.f20965h.deleteBatchReportMessagesByTimestamp(longValue);
                                    }
                                    stack = C7695k.this.f20967j;
                                } catch (Exception e2) {
                                    C7712aa.m26198d(C7695k.f20958a, e2.getMessage());
                                    stack = C7695k.this.f20967j;
                                }
                                stack.clear();
                            }
                        } catch (Throwable th) {
                            C7695k.this.f20967j.clear();
                            throw th;
                        }
                    }
                }
            });
        } catch (Exception e2) {
            C7712aa.m26198d(f20958a, e2.getMessage());
        }
    }
}
