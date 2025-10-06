package com.mbridge.msdk.d;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.i;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.reward.adapter.c;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LoopTimer.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private long f12543a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12544b;

    /* renamed from: c, reason: collision with root package name */
    private LinkedList<i> f12545c;

    /* renamed from: d, reason: collision with root package name */
    private LinkedList<i> f12546d;

    /* renamed from: e, reason: collision with root package name */
    private int f12547e;

    /* renamed from: f, reason: collision with root package name */
    private int f12548f;

    /* renamed from: g, reason: collision with root package name */
    private f f12549g;

    /* renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.d.a f12550h;

    /* renamed from: i, reason: collision with root package name */
    private o f12551i;

    /* renamed from: j, reason: collision with root package name */
    private h f12552j;

    /* renamed from: k, reason: collision with root package name */
    private Handler f12553k;

    /* compiled from: LoopTimer.java */
    /* renamed from: com.mbridge.msdk.d.a$a, reason: collision with other inner class name */
    static class C0253a {

        /* renamed from: a, reason: collision with root package name */
        static a f12557a = new a();
    }

    private a() {
        this.f12544b = false;
        this.f12545c = new LinkedList<>();
        this.f12546d = new LinkedList<>();
        this.f12547e = 0;
        this.f12548f = 0;
        this.f12553k = new Handler() { // from class: com.mbridge.msdk.d.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                synchronized (a.this) {
                    int i2 = message.what;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            a.c(a.this);
                        }
                    } else {
                        if (a.this.f12544b) {
                            return;
                        }
                        a aVar = a.this;
                        a.a(aVar, aVar.f12543a);
                        sendMessageDelayed(obtainMessage(1), a.this.f12543a);
                    }
                }
            }
        };
    }

    private boolean a(i iVar) {
        boolean z = false;
        if (iVar == null || TextUtils.isEmpty(iVar.a())) {
            return false;
        }
        String a2 = iVar.a();
        try {
            if (this.f12549g != null) {
                com.mbridge.msdk.videocommon.d.a aVar = this.f12550h;
                int a3 = this.f12549g.a(a2, aVar != null ? aVar.f() : 0L);
                if (a3 != -1) {
                    if (a3 != 1) {
                    }
                } else if (!TextUtils.isEmpty(a2)) {
                    LinkedList<i> linkedList = this.f12545c;
                    if (linkedList != null && linkedList.contains(a2)) {
                        this.f12545c.remove(a2);
                    } else {
                        LinkedList<i> linkedList2 = this.f12546d;
                        if (linkedList2 != null && linkedList2.contains(a2)) {
                            this.f12546d.remove(a2);
                        }
                    }
                    o oVar = this.f12551i;
                    if (oVar != null) {
                        oVar.a(a2);
                    }
                }
                try {
                    Handler handler = this.f12553k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    aa.b("LoopTimer", th.getMessage(), th);
                    return z;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z = true;
        }
    }

    private void a(String str, String str2, boolean z) {
        try {
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (g2 == null) {
                return;
            }
            final c cVar = new c(g2, str, str2);
            cVar.b(z);
            cVar.a(new com.mbridge.msdk.reward.adapter.a() { // from class: com.mbridge.msdk.d.a.2
                @Override // com.mbridge.msdk.reward.adapter.a
                public final void a(List<CampaignEx> list) {
                }

                @Override // com.mbridge.msdk.reward.adapter.a
                public final void a(List<CampaignEx> list, String str3) {
                    a.this.f12553k.sendMessage(a.this.f12553k.obtainMessage(2));
                    cVar.a((com.mbridge.msdk.reward.adapter.a) null);
                }

                @Override // com.mbridge.msdk.reward.adapter.a
                public final void a(String str3) {
                    a.this.f12553k.sendMessage(a.this.f12553k.obtainMessage(2));
                    cVar.a((com.mbridge.msdk.reward.adapter.a) null);
                }
            });
            cVar.a(1, 8000, false);
        } catch (Exception e2) {
            aa.b("LoopTimer", e2.getMessage(), e2);
        }
    }

    public final void a(String str, String str2) {
        if (this.f12545c.contains(str2)) {
            return;
        }
        this.f12545c.add(new i(str, str2, 94));
        o oVar = this.f12551i;
        if (oVar != null) {
            oVar.a(str, str2, 94);
        }
    }

    public final void b(String str, String str2) {
        if (this.f12546d.contains(str2)) {
            return;
        }
        this.f12546d.add(new i(str, str2, 287));
        o oVar = this.f12551i;
        if (oVar != null) {
            oVar.a(str, str2, 287);
        }
    }

    public final void a(long j2) {
        if (this.f12552j == null) {
            this.f12552j = h.a(com.mbridge.msdk.foundation.controller.b.d().g());
        }
        if (this.f12551i == null) {
            this.f12551i = o.a(this.f12552j);
        }
        List<i> a2 = this.f12551i.a(287);
        if (a2 != null) {
            this.f12546d.addAll(a2);
            for (i iVar : a2) {
                b(iVar.b(), iVar.a());
            }
        }
        List<i> a3 = this.f12551i.a(94);
        if (a3 != null) {
            this.f12545c.addAll(a3);
            for (i iVar2 : a3) {
                a(iVar2.b(), iVar2.a());
            }
        }
        if (this.f12549g == null) {
            this.f12549g = f.a(this.f12552j);
        }
        if (this.f12550h == null) {
            this.f12550h = com.mbridge.msdk.videocommon.d.b.a().b();
        }
        this.f12543a = j2;
        this.f12544b = false;
        Handler handler = this.f12553k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.f12543a);
    }

    static /* synthetic */ void a(a aVar, long j2) {
        LinkedList<i> linkedList = aVar.f12545c;
        if (linkedList == null || linkedList.size() <= 0 || aVar.f12547e == 0 || aVar.f12545c.size() <= aVar.f12547e) {
            LinkedList<i> linkedList2 = aVar.f12546d;
            if (linkedList2 == null || linkedList2.size() <= 0 || aVar.f12548f == 0 || aVar.f12546d.size() == aVar.f12548f) {
                aVar.f12548f = 0;
                aVar.f12547e = 0;
                Handler handler = aVar.f12553k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    static /* synthetic */ void c(a aVar) {
        try {
            LinkedList<i> linkedList = aVar.f12545c;
            if (linkedList != null && linkedList.size() > 0 && aVar.f12547e < aVar.f12545c.size()) {
                i iVar = aVar.f12545c.get(aVar.f12547e);
                aVar.f12547e++;
                if (aVar.a(iVar)) {
                    aVar.a(iVar.b(), iVar.a(), false);
                }
            } else {
                LinkedList<i> linkedList2 = aVar.f12546d;
                if (linkedList2 != null && linkedList2.size() > 0 && aVar.f12548f < aVar.f12546d.size()) {
                    i iVar2 = aVar.f12546d.get(aVar.f12548f);
                    aVar.f12548f++;
                    if (aVar.a(iVar2)) {
                        aVar.a(iVar2.b(), iVar2.a(), true);
                    }
                }
            }
        } catch (Throwable th) {
            aa.b("LoopTimer", th.getMessage(), th);
        }
    }
}
