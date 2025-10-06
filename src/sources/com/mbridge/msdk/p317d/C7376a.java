package com.mbridge.msdk.p317d;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7596i;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7553o;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.reward.adapter.C8098c;
import com.mbridge.msdk.reward.adapter.InterfaceC8096a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LoopTimer.java */
/* renamed from: com.mbridge.msdk.d.a */
/* loaded from: classes3.dex */
public final class C7376a {

    /* renamed from: a */
    private long f19300a;

    /* renamed from: b */
    private boolean f19301b;

    /* renamed from: c */
    private LinkedList<C7596i> f19302c;

    /* renamed from: d */
    private LinkedList<C7596i> f19303d;

    /* renamed from: e */
    private int f19304e;

    /* renamed from: f */
    private int f19305f;

    /* renamed from: g */
    private C7544f f19306g;

    /* renamed from: h */
    private C8519a f19307h;

    /* renamed from: i */
    private C7553o f19308i;

    /* renamed from: j */
    private C7546h f19309j;

    /* renamed from: k */
    private Handler f19310k;

    /* compiled from: LoopTimer.java */
    /* renamed from: com.mbridge.msdk.d.a$a */
    static class a {

        /* renamed from: a */
        static C7376a f19314a = new C7376a();
    }

    private C7376a() {
        this.f19301b = false;
        this.f19302c = new LinkedList<>();
        this.f19303d = new LinkedList<>();
        this.f19304e = 0;
        this.f19305f = 0;
        this.f19310k = new Handler() { // from class: com.mbridge.msdk.d.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                synchronized (C7376a.this) {
                    int i2 = message.what;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            C7376a.m24631c(C7376a.this);
                        }
                    } else {
                        if (C7376a.this.f19301b) {
                            return;
                        }
                        C7376a c7376a = C7376a.this;
                        C7376a.m24626a(c7376a, c7376a.f19300a);
                        sendMessageDelayed(obtainMessage(1), C7376a.this.f19300a);
                    }
                }
            }
        };
    }

    /* renamed from: a */
    private boolean m24629a(C7596i c7596i) {
        boolean z = false;
        if (c7596i == null || TextUtils.isEmpty(c7596i.m25510a())) {
            return false;
        }
        String m25510a = c7596i.m25510a();
        try {
            if (this.f19306g != null) {
                C8519a c8519a = this.f19307h;
                int m25297a = this.f19306g.m25297a(m25510a, c8519a != null ? c8519a.m28749f() : 0L);
                if (m25297a != -1) {
                    if (m25297a != 1) {
                    }
                } else if (!TextUtils.isEmpty(m25510a)) {
                    LinkedList<C7596i> linkedList = this.f19302c;
                    if (linkedList != null && linkedList.contains(m25510a)) {
                        this.f19302c.remove(m25510a);
                    } else {
                        LinkedList<C7596i> linkedList2 = this.f19303d;
                        if (linkedList2 != null && linkedList2.contains(m25510a)) {
                            this.f19303d.remove(m25510a);
                        }
                    }
                    C7553o c7553o = this.f19308i;
                    if (c7553o != null) {
                        c7553o.m25379a(m25510a);
                    }
                }
                try {
                    Handler handler = this.f19310k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    C7712aa.m26196b("LoopTimer", th.getMessage(), th);
                    return z;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z = true;
        }
    }

    /* renamed from: a */
    private void m24627a(String str, String str2, boolean z) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return;
            }
            final C8098c c8098c = new C8098c(m25238g, str, str2);
            c8098c.m27378b(z);
            c8098c.m27366a(new InterfaceC8096a() { // from class: com.mbridge.msdk.d.a.2
                @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
                /* renamed from: a */
                public final void mo24637a(List<CampaignEx> list) {
                }

                @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
                /* renamed from: a */
                public final void mo24638a(List<CampaignEx> list, String str3) {
                    C7376a.this.f19310k.sendMessage(C7376a.this.f19310k.obtainMessage(2));
                    c8098c.m27366a((InterfaceC8096a) null);
                }

                @Override // com.mbridge.msdk.reward.adapter.InterfaceC8096a
                /* renamed from: a */
                public final void mo24636a(String str3) {
                    C7376a.this.f19310k.sendMessage(C7376a.this.f19310k.obtainMessage(2));
                    c8098c.m27366a((InterfaceC8096a) null);
                }
            });
            c8098c.m27364a(1, 8000, false);
        } catch (Exception e2) {
            C7712aa.m26196b("LoopTimer", e2.getMessage(), e2);
        }
    }

    /* renamed from: a */
    public final void m24634a(String str, String str2) {
        if (this.f19302c.contains(str2)) {
            return;
        }
        this.f19302c.add(new C7596i(str, str2, 94));
        C7553o c7553o = this.f19308i;
        if (c7553o != null) {
            c7553o.m25380a(str, str2, 94);
        }
    }

    /* renamed from: b */
    public final void m24635b(String str, String str2) {
        if (this.f19303d.contains(str2)) {
            return;
        }
        this.f19303d.add(new C7596i(str, str2, 287));
        C7553o c7553o = this.f19308i;
        if (c7553o != null) {
            c7553o.m25380a(str, str2, 287);
        }
    }

    /* renamed from: a */
    public final void m24633a(long j2) {
        if (this.f19309j == null) {
            this.f19309j = C7546h.m25341a(C7535b.m25216d().m25238g());
        }
        if (this.f19308i == null) {
            this.f19308i = C7553o.m25377a(this.f19309j);
        }
        List<C7596i> m25378a = this.f19308i.m25378a(287);
        if (m25378a != null) {
            this.f19303d.addAll(m25378a);
            for (C7596i c7596i : m25378a) {
                m24635b(c7596i.m25511b(), c7596i.m25510a());
            }
        }
        List<C7596i> m25378a2 = this.f19308i.m25378a(94);
        if (m25378a2 != null) {
            this.f19302c.addAll(m25378a2);
            for (C7596i c7596i2 : m25378a2) {
                m24634a(c7596i2.m25511b(), c7596i2.m25510a());
            }
        }
        if (this.f19306g == null) {
            this.f19306g = C7544f.m25294a(this.f19309j);
        }
        if (this.f19307h == null) {
            this.f19307h = C8520b.m28756a().m28768b();
        }
        this.f19300a = j2;
        this.f19301b = false;
        Handler handler = this.f19310k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.f19300a);
    }

    /* renamed from: a */
    static /* synthetic */ void m24626a(C7376a c7376a, long j2) {
        LinkedList<C7596i> linkedList = c7376a.f19302c;
        if (linkedList == null || linkedList.size() <= 0 || c7376a.f19304e == 0 || c7376a.f19302c.size() <= c7376a.f19304e) {
            LinkedList<C7596i> linkedList2 = c7376a.f19303d;
            if (linkedList2 == null || linkedList2.size() <= 0 || c7376a.f19305f == 0 || c7376a.f19303d.size() == c7376a.f19305f) {
                c7376a.f19305f = 0;
                c7376a.f19304e = 0;
                Handler handler = c7376a.f19310k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m24631c(C7376a c7376a) {
        try {
            LinkedList<C7596i> linkedList = c7376a.f19302c;
            if (linkedList != null && linkedList.size() > 0 && c7376a.f19304e < c7376a.f19302c.size()) {
                C7596i c7596i = c7376a.f19302c.get(c7376a.f19304e);
                c7376a.f19304e++;
                if (c7376a.m24629a(c7596i)) {
                    c7376a.m24627a(c7596i.m25511b(), c7596i.m25510a(), false);
                }
            } else {
                LinkedList<C7596i> linkedList2 = c7376a.f19303d;
                if (linkedList2 != null && linkedList2.size() > 0 && c7376a.f19305f < c7376a.f19303d.size()) {
                    C7596i c7596i2 = c7376a.f19303d.get(c7376a.f19305f);
                    c7376a.f19305f++;
                    if (c7376a.m24629a(c7596i2)) {
                        c7376a.m24627a(c7596i2.m25511b(), c7596i2.m25510a(), true);
                    }
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b("LoopTimer", th.getMessage(), th);
        }
    }
}
