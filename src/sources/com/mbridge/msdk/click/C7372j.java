package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.C7374l;
import com.mbridge.msdk.click.entity.C7366a;
import com.mbridge.msdk.click.entity.C7367b;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.p312c.C7353e;
import java.util.concurrent.Semaphore;

/* compiled from: SocketRequestTask.java */
/* renamed from: com.mbridge.msdk.click.j */
/* loaded from: classes3.dex */
public final class C7372j extends AbstractRunnableC7625a {

    /* renamed from: e */
    private Context f19229e;

    /* renamed from: f */
    private String f19230f;

    /* renamed from: g */
    private String f19231g;

    /* renamed from: h */
    private String f19232h;

    /* renamed from: i */
    private CampaignEx f19233i;

    /* renamed from: j */
    private boolean f19234j;

    /* renamed from: k */
    private boolean f19235k;

    /* renamed from: l */
    private int f19236l;

    /* renamed from: m */
    private boolean f19237m;

    /* renamed from: n */
    private C7366a f19238n;

    /* renamed from: o */
    private JumpLoaderResult f19239o;

    /* renamed from: p */
    private InterfaceC7365e f19240p;

    /* renamed from: q */
    private InterfaceC7371i f19241q;

    /* renamed from: a */
    private final Semaphore f19228a = new Semaphore(0);

    /* renamed from: r */
    private final C7374l.a f19242r = new C7374l.a() { // from class: com.mbridge.msdk.click.j.1
        @Override // com.mbridge.msdk.click.C7374l.a
        /* renamed from: c */
        public final boolean mo24579c(String str) {
            return false;
        }

        @Override // com.mbridge.msdk.click.C7374l.a
        /* renamed from: a */
        public final boolean mo24577a(String str) {
            boolean m24566a = C7372j.m24566a(C7372j.this, str);
            if (m24566a) {
                m24574a();
            }
            return m24566a;
        }

        @Override // com.mbridge.msdk.click.C7374l.a
        /* renamed from: b */
        public final boolean mo24578b(String str) {
            boolean m24566a = C7372j.m24566a(C7372j.this, str);
            if (m24566a) {
                m24574a();
            }
            return m24566a;
        }

        @Override // com.mbridge.msdk.click.C7374l.a
        /* renamed from: a */
        public final void mo24576a(String str, boolean z, String str2) {
            C7372j.m24566a(C7372j.this, str);
            C7372j.this.f19239o.setContent(str2);
            m24574a();
        }

        /* renamed from: a */
        private void m24574a() {
            synchronized (this) {
                C7372j.this.f19239o.setSuccess(true);
                if (C7372j.this.f19241q != null) {
                    C7372j.this.f19241q.mo24563a(C7372j.this.f19239o);
                }
                C7372j.m24569c(C7372j.this);
            }
        }

        @Override // com.mbridge.msdk.click.C7374l.a
        /* renamed from: a */
        public final void mo24575a(int i2, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                C7372j.this.f19239o.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                C7372j.this.f19239o.setContent(str3);
            }
            C7372j.m24566a(C7372j.this, str);
            m24574a();
        }
    };

    @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
    /* renamed from: b */
    public final void mo24573b() {
    }

    public C7372j(C7367b c7367b) {
        this.f19229e = c7367b.m24543a();
        this.f19230f = c7367b.m24549b();
        this.f19231g = c7367b.m24552c();
        this.f19232h = c7367b.m24555d();
        this.f19233i = c7367b.m24556e();
        this.f19234j = c7367b.m24557f();
        this.f19235k = c7367b.m24558g();
        this.f19236l = c7367b.m24560i();
        this.f19237m = c7367b.m24559h();
    }

    /* renamed from: a */
    public final void m24571a(InterfaceC7365e interfaceC7365e) {
        this.f19240p = interfaceC7365e;
    }

    /* renamed from: a */
    public final void m24572a(InterfaceC7371i interfaceC7371i) {
        this.f19241q = interfaceC7371i;
    }

    @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
    /* renamed from: a */
    public final void mo24570a() {
        InterfaceC7365e interfaceC7365e = this.f19240p;
        if (interfaceC7365e != null) {
            interfaceC7365e.mo24489a(null);
        }
        JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
        this.f19239o = jumpLoaderResult;
        jumpLoaderResult.setUrl(this.f19230f);
        JumpLoaderResult m24565a = m24565a(this.f19230f);
        this.f19239o = m24565a;
        if (!TextUtils.isEmpty(m24565a.getExceptionMsg())) {
            this.f19239o.setSuccess(true);
        }
        if (this.f20610c != AbstractRunnableC7625a.b.RUNNING) {
            InterfaceC7371i interfaceC7371i = this.f19241q;
            if (interfaceC7371i != null) {
                interfaceC7371i.mo24563a(this.f19239o);
                return;
            }
            return;
        }
        if (!this.f19239o.isSuccess()) {
            InterfaceC7371i interfaceC7371i2 = this.f19241q;
            if (interfaceC7371i2 != null) {
                interfaceC7371i2.mo24563a(this.f19239o);
                return;
            }
            return;
        }
        C7366a c7366a = this.f19238n;
        if (c7366a != null) {
            this.f19239o.setStatusCode(c7366a.f19206f);
        }
        if (!C7716ae.a.m26238a(this.f19239o.getUrl()) && 200 == this.f19238n.f19206f && !TextUtils.isEmpty(this.f19239o.getContent()) && !this.f19239o.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
            this.f19239o.setType(2);
            if (!TextUtils.isEmpty(this.f19239o.getContent())) {
                new C7374l().m24610a(this.f19231g, this.f19232h, this.f19229e, this.f19239o.getUrl(), this.f19239o.getContent(), this.f19242r);
            } else {
                try {
                    new C7374l().m24609a(this.f19231g, this.f19232h, this.f19229e, this.f19239o.getUrl(), this.f19242r);
                } catch (Exception unused) {
                    C7712aa.m26198d("TAG", "webview spider start error");
                }
            }
            this.f19228a.acquireUninterruptibly();
            return;
        }
        if (this.f19238n != null) {
            this.f19239o.setType(1);
            this.f19239o.setExceptionMsg(this.f19238n.f19208h);
            this.f19239o.setStatusCode(this.f19238n.f19206f);
            this.f19239o.setHeader(this.f19238n.m24542a());
            this.f19239o.setContent(this.f19238n.f19207g);
        }
        String url = this.f19239o.getUrl();
        if (C7716ae.a.m26238a(url)) {
            this.f19239o.setCode(1);
            this.f19239o.setUrl(url);
            this.f19239o.setjumpDone(true);
        } else {
            this.f19239o.setCode(2);
            this.f19239o.setUrl(url);
        }
        InterfaceC7371i interfaceC7371i3 = this.f19241q;
        if (interfaceC7371i3 != null) {
            interfaceC7371i3.mo24563a(this.f19239o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0178 A[EDGE_INSN: B:72:0x0178->B:34:0x0178 BREAK  A[LOOP:0: B:11:0x003c->B:53:0x0170], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.mbridge.msdk.click.entity.JumpLoaderResult m24565a(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.C7372j.m24565a(java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    /* renamed from: b */
    private String m24568b(String str) {
        if (!this.f19237m) {
            return str;
        }
        String m24238a = C7353e.m24238a(this.f19229e, str);
        if (TextUtils.isEmpty(m24238a)) {
            return str;
        }
        return str + m24238a;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m24566a(C7372j c7372j, String str) {
        if (C7716ae.a.m26238a(c7372j.f19239o.getUrl())) {
            c7372j.f19239o.setCode(1);
            c7372j.f19239o.setUrl(str);
            c7372j.f19239o.setjumpDone(true);
            return true;
        }
        c7372j.f19239o.setCode(2);
        c7372j.f19239o.setUrl(str);
        return false;
    }

    /* renamed from: c */
    static /* synthetic */ void m24569c(C7372j c7372j) {
        c7372j.f19228a.release();
    }
}
