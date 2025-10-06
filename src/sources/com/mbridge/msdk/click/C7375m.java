package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.click.C7374l;
import com.mbridge.msdk.click.entity.C7366a;
import com.mbridge.msdk.click.entity.C7367b;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.same.p343e.C7626b;
import com.mbridge.msdk.foundation.tools.C7716ae;
import java.util.concurrent.Semaphore;

/* compiled from: WebViewSpiderLoader.java */
/* renamed from: com.mbridge.msdk.click.m */
/* loaded from: classes3.dex */
public final class C7375m extends C7364d implements AbstractRunnableC7625a.a {

    /* renamed from: a */
    private InterfaceC7365e f19278a;

    /* renamed from: b */
    private JumpLoaderResult f19279b;

    /* renamed from: d */
    private boolean f19281d;

    /* renamed from: e */
    private Context f19282e;

    /* renamed from: f */
    private C7626b f19283f;

    /* renamed from: g */
    private C7366a f19284g;

    /* renamed from: c */
    private boolean f19280c = true;

    /* renamed from: h */
    private Handler f19285h = new Handler(Looper.getMainLooper());

    public C7375m(Context context) {
        this.f19282e = context;
        this.f19283f = new C7626b(context, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m24619a(String str, InterfaceC7365e interfaceC7365e, boolean z, String str2, String str3, CampaignEx campaignEx, boolean z2, boolean z3, int i2) {
        a aVar;
        this.f19278a = interfaceC7365e;
        this.f19281d = z;
        C7367b c7367b = new C7367b();
        c7367b.m24545a(this.f19282e);
        c7367b.m24547a(str);
        c7367b.m24554c(z);
        c7367b.m24550b(str2);
        c7367b.m24553c(str3);
        c7367b.m24546a(campaignEx);
        c7367b.m24548a(z2);
        c7367b.m24551b(z3);
        c7367b.m24544a(i2);
        if (str.startsWith("tcp")) {
            C7372j c7372j = new C7372j(c7367b);
            c7372j.m24571a(this.f19278a);
            c7372j.m24572a(new InterfaceC7371i() { // from class: com.mbridge.msdk.click.m.1
                @Override // com.mbridge.msdk.click.InterfaceC7371i
                /* renamed from: a */
                public final void mo24563a(JumpLoaderResult jumpLoaderResult) {
                    C7375m.this.f19279b = jumpLoaderResult;
                }
            });
            aVar = c7372j;
        } else {
            aVar = new a(this.f19282e, str, str2, str3, campaignEx, z2, z3, i2);
        }
        this.f19283f.m25747a(aVar, this);
    }

    @Override // com.mbridge.msdk.click.C7364d
    /* renamed from: a */
    public final void mo24539a() {
        this.f19280c = false;
    }

    /* compiled from: WebViewSpiderLoader.java */
    /* renamed from: com.mbridge.msdk.click.m$a */
    private class a extends AbstractRunnableC7625a {

        /* renamed from: f */
        private final Context f19290f;

        /* renamed from: g */
        private String f19291g;

        /* renamed from: h */
        private String f19292h;

        /* renamed from: i */
        private String f19293i;

        /* renamed from: j */
        private CampaignEx f19294j;

        /* renamed from: k */
        private boolean f19295k;

        /* renamed from: l */
        private boolean f19296l;

        /* renamed from: m */
        private int f19297m;

        /* renamed from: e */
        private final Semaphore f19289e = new Semaphore(0);

        /* renamed from: n */
        private C7374l.a f19298n = new C7374l.a() { // from class: com.mbridge.msdk.click.m.a.1
            @Override // com.mbridge.msdk.click.C7374l.a
            /* renamed from: c */
            public final boolean mo24579c(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.C7374l.a
            /* renamed from: a */
            public final boolean mo24577a(String str) {
                boolean m24623a = a.this.m24623a(str);
                if (m24623a) {
                    m24625a();
                }
                return m24623a;
            }

            @Override // com.mbridge.msdk.click.C7374l.a
            /* renamed from: b */
            public final boolean mo24578b(String str) {
                boolean m24623a = a.this.m24623a(str);
                if (m24623a) {
                    m24625a();
                }
                return m24623a;
            }

            @Override // com.mbridge.msdk.click.C7374l.a
            /* renamed from: a */
            public final void mo24576a(String str, boolean z, String str2) {
                a.this.m24623a(str);
                C7375m.this.f19279b.setContent(str2);
                m24625a();
            }

            /* renamed from: a */
            private void m24625a() {
                synchronized (C7375m.this) {
                    C7375m.this.f19279b.setSuccess(true);
                    a.m24621a(a.this);
                }
            }

            @Override // com.mbridge.msdk.click.C7374l.a
            /* renamed from: a */
            public final void mo24575a(int i2, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    C7375m.this.f19279b.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    C7375m.this.f19279b.setContent(str3);
                }
                a.this.m24623a(str);
                m24625a();
            }
        };

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: b */
        public final void mo24573b() {
        }

        public a(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z, boolean z2, int i2) {
            this.f19290f = context;
            this.f19291g = str;
            this.f19292h = str2;
            this.f19293i = str3;
            this.f19294j = campaignEx;
            this.f19295k = z;
            this.f19296l = z2;
            this.f19297m = i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01e9 A[EDGE_INSN: B:91:0x01e9->B:56:0x01e9 BREAK  A[LOOP:0: B:16:0x0056->B:51:0x0193], SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.mbridge.msdk.click.entity.JumpLoaderResult m24620a(java.lang.String r16, boolean r17, boolean r18, com.mbridge.msdk.foundation.entity.CampaignEx r19, int r20) {
            /*
                Method dump skipped, instructions count: 490
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7375m.a.m24620a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx, int):com.mbridge.msdk.click.entity.JumpLoaderResult");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m24623a(String str) {
            CampaignEx campaignEx = this.f19294j;
            if (campaignEx != null) {
                campaignEx.getLinkType();
            }
            if (C7716ae.a.m26238a(str)) {
                C7375m.this.f19279b.setCode(1);
                C7375m.this.f19279b.setUrl(str);
                C7375m.this.f19279b.setjumpDone(true);
                return true;
            }
            C7375m.this.f19279b.setCode(2);
            C7375m.this.f19279b.setUrl(str);
            return false;
        }

        /* renamed from: b */
        private boolean m24624b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: a */
        public final void mo24570a() {
            if (C7375m.this.f19278a != null) {
                C7375m.this.f19278a.mo24489a(null);
            }
            C7375m.this.f19279b = new JumpLoaderResult();
            C7375m.this.f19279b.setUrl(this.f19291g);
            C7375m.this.f19279b = m24620a(this.f19291g, this.f19295k, this.f19296l, this.f19294j, this.f19297m);
            if (!TextUtils.isEmpty(C7375m.this.f19279b.getExceptionMsg())) {
                C7375m.this.f19279b.setSuccess(true);
            }
            if (C7375m.this.f19280c && C7375m.this.f19279b.isSuccess()) {
                if (C7375m.this.f19284g != null) {
                    C7375m.this.f19279b.setStatusCode(C7375m.this.f19284g.f19206f);
                }
                if (C7716ae.a.m26238a(C7375m.this.f19279b.getUrl()) || 200 != C7375m.this.f19284g.f19206f || TextUtils.isEmpty(C7375m.this.f19279b.getContent()) || C7375m.this.f19279b.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
                    if (C7375m.this.f19284g != null) {
                        C7375m.this.f19279b.setType(1);
                        C7375m.this.f19279b.setExceptionMsg(C7375m.this.f19284g.f19208h);
                        C7375m.this.f19279b.setStatusCode(C7375m.this.f19284g.f19206f);
                        C7375m.this.f19279b.setHeader(C7375m.this.f19284g.m24542a());
                        C7375m.this.f19279b.setContent(C7375m.this.f19284g.f19207g);
                    }
                    m24623a(C7375m.this.f19279b.getUrl());
                    return;
                }
                C7375m.this.f19279b.setType(2);
                if (TextUtils.isEmpty(C7375m.this.f19279b.getContent())) {
                    try {
                        new C7374l().m24609a(this.f19292h, this.f19293i, this.f19290f, C7375m.this.f19279b.getUrl(), this.f19298n);
                    } catch (Exception unused) {
                    }
                } else {
                    new C7374l().m24610a(this.f19292h, this.f19293i, this.f19290f, C7375m.this.f19279b.getUrl(), C7375m.this.f19279b.getContent(), this.f19298n);
                }
                this.f19289e.acquireUninterruptibly();
            }
        }

        /* renamed from: a */
        static /* synthetic */ void m24621a(a aVar) {
            aVar.f19289e.release();
        }
    }

    @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a.a
    /* renamed from: a */
    public final void mo24618a(AbstractRunnableC7625a.b bVar) {
        if (bVar == AbstractRunnableC7625a.b.FINISH && this.f19280c) {
            this.f19285h.post(new Runnable() { // from class: com.mbridge.msdk.click.m.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C7375m.this.f19278a != null) {
                        if (C7375m.this.f19279b.isSuccess()) {
                            C7375m.this.f19278a.mo24491b(C7375m.this.f19279b);
                        } else {
                            C7375m.this.f19278a.mo24490a(C7375m.this.f19279b, C7375m.this.f19279b.getMsg());
                        }
                    }
                }
            });
        }
    }
}
