package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.e.a;
import com.mbridge.msdk.foundation.tools.ae;
import java.util.concurrent.Semaphore;

/* compiled from: WebViewSpiderLoader.java */
/* loaded from: classes3.dex */
public final class m extends d implements a.InterfaceC0265a {

    /* renamed from: a, reason: collision with root package name */
    private e f12521a;

    /* renamed from: b, reason: collision with root package name */
    private JumpLoaderResult f12522b;

    /* renamed from: d, reason: collision with root package name */
    private boolean f12524d;

    /* renamed from: e, reason: collision with root package name */
    private Context f12525e;

    /* renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.e.b f12526f;

    /* renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f12527g;

    /* renamed from: c, reason: collision with root package name */
    private boolean f12523c = true;

    /* renamed from: h, reason: collision with root package name */
    private Handler f12528h = new Handler(Looper.getMainLooper());

    public m(Context context) {
        this.f12525e = context;
        this.f12526f = new com.mbridge.msdk.foundation.same.e.b(context, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, e eVar, boolean z, String str2, String str3, CampaignEx campaignEx, boolean z2, boolean z3, int i2) {
        a aVar;
        this.f12521a = eVar;
        this.f12524d = z;
        com.mbridge.msdk.click.entity.b bVar = new com.mbridge.msdk.click.entity.b();
        bVar.a(this.f12525e);
        bVar.a(str);
        bVar.c(z);
        bVar.b(str2);
        bVar.c(str3);
        bVar.a(campaignEx);
        bVar.a(z2);
        bVar.b(z3);
        bVar.a(i2);
        if (str.startsWith("tcp")) {
            j jVar = new j(bVar);
            jVar.a(this.f12521a);
            jVar.a(new i() { // from class: com.mbridge.msdk.click.m.1
                @Override // com.mbridge.msdk.click.i
                public final void a(JumpLoaderResult jumpLoaderResult) {
                    m.this.f12522b = jumpLoaderResult;
                }
            });
            aVar = jVar;
        } else {
            aVar = new a(this.f12525e, str, str2, str3, campaignEx, z2, z3, i2);
        }
        this.f12526f.a(aVar, this);
    }

    @Override // com.mbridge.msdk.click.d
    public final void a() {
        this.f12523c = false;
    }

    /* compiled from: WebViewSpiderLoader.java */
    private class a extends com.mbridge.msdk.foundation.same.e.a {

        /* renamed from: f, reason: collision with root package name */
        private final Context f12533f;

        /* renamed from: g, reason: collision with root package name */
        private String f12534g;

        /* renamed from: h, reason: collision with root package name */
        private String f12535h;

        /* renamed from: i, reason: collision with root package name */
        private String f12536i;

        /* renamed from: j, reason: collision with root package name */
        private CampaignEx f12537j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f12538k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f12539l;

        /* renamed from: m, reason: collision with root package name */
        private int f12540m;

        /* renamed from: e, reason: collision with root package name */
        private final Semaphore f12532e = new Semaphore(0);

        /* renamed from: n, reason: collision with root package name */
        private l.a f12541n = new l.a() { // from class: com.mbridge.msdk.click.m.a.1
            @Override // com.mbridge.msdk.click.l.a
            public final boolean c(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.l.a
            public final boolean a(String str) {
                boolean a2 = a.this.a(str);
                if (a2) {
                    a();
                }
                return a2;
            }

            @Override // com.mbridge.msdk.click.l.a
            public final boolean b(String str) {
                boolean a2 = a.this.a(str);
                if (a2) {
                    a();
                }
                return a2;
            }

            @Override // com.mbridge.msdk.click.l.a
            public final void a(String str, boolean z, String str2) {
                a.this.a(str);
                m.this.f12522b.setContent(str2);
                a();
            }

            private void a() {
                synchronized (m.this) {
                    m.this.f12522b.setSuccess(true);
                    a.a(a.this);
                }
            }

            @Override // com.mbridge.msdk.click.l.a
            public final void a(int i2, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    m.this.f12522b.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    m.this.f12522b.setContent(str3);
                }
                a.this.a(str);
                a();
            }
        };

        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void b() {
        }

        public a(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z, boolean z2, int i2) {
            this.f12533f = context;
            this.f12534g = str;
            this.f12535h = str2;
            this.f12536i = str3;
            this.f12537j = campaignEx;
            this.f12538k = z;
            this.f12539l = z2;
            this.f12540m = i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01e9 A[EDGE_INSN: B:91:0x01e9->B:56:0x01e9 BREAK  A[LOOP:0: B:16:0x0056->B:51:0x0193], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.mbridge.msdk.click.entity.JumpLoaderResult a(java.lang.String r16, boolean r17, boolean r18, com.mbridge.msdk.foundation.entity.CampaignEx r19, int r20) {
            /*
                Method dump skipped, instructions count: 490
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.m.a.a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx, int):com.mbridge.msdk.click.entity.JumpLoaderResult");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(String str) {
            CampaignEx campaignEx = this.f12537j;
            if (campaignEx != null) {
                campaignEx.getLinkType();
            }
            if (ae.a.a(str)) {
                m.this.f12522b.setCode(1);
                m.this.f12522b.setUrl(str);
                m.this.f12522b.setjumpDone(true);
                return true;
            }
            m.this.f12522b.setCode(2);
            m.this.f12522b.setUrl(str);
            return false;
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void a() {
            if (m.this.f12521a != null) {
                m.this.f12521a.a(null);
            }
            m.this.f12522b = new JumpLoaderResult();
            m.this.f12522b.setUrl(this.f12534g);
            m.this.f12522b = a(this.f12534g, this.f12538k, this.f12539l, this.f12537j, this.f12540m);
            if (!TextUtils.isEmpty(m.this.f12522b.getExceptionMsg())) {
                m.this.f12522b.setSuccess(true);
            }
            if (m.this.f12523c && m.this.f12522b.isSuccess()) {
                if (m.this.f12527g != null) {
                    m.this.f12522b.setStatusCode(m.this.f12527g.f12449f);
                }
                if (ae.a.a(m.this.f12522b.getUrl()) || 200 != m.this.f12527g.f12449f || TextUtils.isEmpty(m.this.f12522b.getContent()) || m.this.f12522b.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
                    if (m.this.f12527g != null) {
                        m.this.f12522b.setType(1);
                        m.this.f12522b.setExceptionMsg(m.this.f12527g.f12451h);
                        m.this.f12522b.setStatusCode(m.this.f12527g.f12449f);
                        m.this.f12522b.setHeader(m.this.f12527g.a());
                        m.this.f12522b.setContent(m.this.f12527g.f12450g);
                    }
                    a(m.this.f12522b.getUrl());
                    return;
                }
                m.this.f12522b.setType(2);
                if (TextUtils.isEmpty(m.this.f12522b.getContent())) {
                    try {
                        new l().a(this.f12535h, this.f12536i, this.f12533f, m.this.f12522b.getUrl(), this.f12541n);
                    } catch (Exception unused) {
                    }
                } else {
                    new l().a(this.f12535h, this.f12536i, this.f12533f, m.this.f12522b.getUrl(), m.this.f12522b.getContent(), this.f12541n);
                }
                this.f12532e.acquireUninterruptibly();
            }
        }

        static /* synthetic */ void a(a aVar) {
            aVar.f12532e.release();
        }
    }

    @Override // com.mbridge.msdk.foundation.same.e.a.InterfaceC0265a
    public final void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.f12523c) {
            this.f12528h.post(new Runnable() { // from class: com.mbridge.msdk.click.m.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (m.this.f12521a != null) {
                        if (m.this.f12522b.isSuccess()) {
                            m.this.f12521a.b(m.this.f12522b);
                        } else {
                            m.this.f12521a.a(m.this.f12522b, m.this.f12522b.getMsg());
                        }
                    }
                }
            });
        }
    }
}
