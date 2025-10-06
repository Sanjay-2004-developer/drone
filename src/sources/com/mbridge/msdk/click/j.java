package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.e.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import java.util.concurrent.Semaphore;

/* compiled from: SocketRequestTask.java */
/* loaded from: classes3.dex */
public final class j extends com.mbridge.msdk.foundation.same.e.a {

    /* renamed from: e, reason: collision with root package name */
    private Context f12472e;

    /* renamed from: f, reason: collision with root package name */
    private String f12473f;

    /* renamed from: g, reason: collision with root package name */
    private String f12474g;

    /* renamed from: h, reason: collision with root package name */
    private String f12475h;

    /* renamed from: i, reason: collision with root package name */
    private CampaignEx f12476i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12477j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f12478k;

    /* renamed from: l, reason: collision with root package name */
    private int f12479l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12480m;

    /* renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f12481n;

    /* renamed from: o, reason: collision with root package name */
    private JumpLoaderResult f12482o;

    /* renamed from: p, reason: collision with root package name */
    private e f12483p;

    /* renamed from: q, reason: collision with root package name */
    private i f12484q;

    /* renamed from: a, reason: collision with root package name */
    private final Semaphore f12471a = new Semaphore(0);

    /* renamed from: r, reason: collision with root package name */
    private final l.a f12485r = new l.a() { // from class: com.mbridge.msdk.click.j.1
        @Override // com.mbridge.msdk.click.l.a
        public final boolean c(String str) {
            return false;
        }

        @Override // com.mbridge.msdk.click.l.a
        public final boolean a(String str) {
            boolean a2 = j.a(j.this, str);
            if (a2) {
                a();
            }
            return a2;
        }

        @Override // com.mbridge.msdk.click.l.a
        public final boolean b(String str) {
            boolean a2 = j.a(j.this, str);
            if (a2) {
                a();
            }
            return a2;
        }

        @Override // com.mbridge.msdk.click.l.a
        public final void a(String str, boolean z, String str2) {
            j.a(j.this, str);
            j.this.f12482o.setContent(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                j.this.f12482o.setSuccess(true);
                if (j.this.f12484q != null) {
                    j.this.f12484q.a(j.this.f12482o);
                }
                j.c(j.this);
            }
        }

        @Override // com.mbridge.msdk.click.l.a
        public final void a(int i2, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                j.this.f12482o.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                j.this.f12482o.setContent(str3);
            }
            j.a(j.this, str);
            a();
        }
    };

    @Override // com.mbridge.msdk.foundation.same.e.a
    public final void b() {
    }

    public j(com.mbridge.msdk.click.entity.b bVar) {
        this.f12472e = bVar.a();
        this.f12473f = bVar.b();
        this.f12474g = bVar.c();
        this.f12475h = bVar.d();
        this.f12476i = bVar.e();
        this.f12477j = bVar.f();
        this.f12478k = bVar.g();
        this.f12479l = bVar.i();
        this.f12480m = bVar.h();
    }

    public final void a(e eVar) {
        this.f12483p = eVar;
    }

    public final void a(i iVar) {
        this.f12484q = iVar;
    }

    @Override // com.mbridge.msdk.foundation.same.e.a
    public final void a() {
        e eVar = this.f12483p;
        if (eVar != null) {
            eVar.a(null);
        }
        JumpLoaderResult jumpLoaderResult = new JumpLoaderResult();
        this.f12482o = jumpLoaderResult;
        jumpLoaderResult.setUrl(this.f12473f);
        JumpLoaderResult a2 = a(this.f12473f);
        this.f12482o = a2;
        if (!TextUtils.isEmpty(a2.getExceptionMsg())) {
            this.f12482o.setSuccess(true);
        }
        if (this.f13747c != a.b.RUNNING) {
            i iVar = this.f12484q;
            if (iVar != null) {
                iVar.a(this.f12482o);
                return;
            }
            return;
        }
        if (!this.f12482o.isSuccess()) {
            i iVar2 = this.f12484q;
            if (iVar2 != null) {
                iVar2.a(this.f12482o);
                return;
            }
            return;
        }
        com.mbridge.msdk.click.entity.a aVar = this.f12481n;
        if (aVar != null) {
            this.f12482o.setStatusCode(aVar.f12449f);
        }
        if (!ae.a.a(this.f12482o.getUrl()) && 200 == this.f12481n.f12449f && !TextUtils.isEmpty(this.f12482o.getContent()) && !this.f12482o.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
            this.f12482o.setType(2);
            if (!TextUtils.isEmpty(this.f12482o.getContent())) {
                new l().a(this.f12474g, this.f12475h, this.f12472e, this.f12482o.getUrl(), this.f12482o.getContent(), this.f12485r);
            } else {
                try {
                    new l().a(this.f12474g, this.f12475h, this.f12472e, this.f12482o.getUrl(), this.f12485r);
                } catch (Exception unused) {
                    aa.d("TAG", "webview spider start error");
                }
            }
            this.f12471a.acquireUninterruptibly();
            return;
        }
        if (this.f12481n != null) {
            this.f12482o.setType(1);
            this.f12482o.setExceptionMsg(this.f12481n.f12451h);
            this.f12482o.setStatusCode(this.f12481n.f12449f);
            this.f12482o.setHeader(this.f12481n.a());
            this.f12482o.setContent(this.f12481n.f12450g);
        }
        String url = this.f12482o.getUrl();
        if (ae.a.a(url)) {
            this.f12482o.setCode(1);
            this.f12482o.setUrl(url);
            this.f12482o.setjumpDone(true);
        } else {
            this.f12482o.setCode(2);
            this.f12482o.setUrl(url);
        }
        i iVar3 = this.f12484q;
        if (iVar3 != null) {
            iVar3.a(this.f12482o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0178 A[EDGE_INSN: B:72:0x0178->B:34:0x0178 BREAK  A[LOOP:0: B:11:0x003c->B:53:0x0170], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.mbridge.msdk.click.entity.JumpLoaderResult a(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.j.a(java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    private String b(String str) {
        if (!this.f12480m) {
            return str;
        }
        String a2 = com.mbridge.msdk.c.e.a(this.f12472e, str);
        if (TextUtils.isEmpty(a2)) {
            return str;
        }
        return str + a2;
    }

    static /* synthetic */ boolean a(j jVar, String str) {
        if (ae.a.a(jVar.f12482o.getUrl())) {
            jVar.f12482o.setCode(1);
            jVar.f12482o.setUrl(str);
            jVar.f12482o.setjumpDone(true);
            return true;
        }
        jVar.f12482o.setCode(2);
        jVar.f12482o.setUrl(str);
        return false;
    }

    static /* synthetic */ void c(j jVar) {
        jVar.f12471a.release();
    }
}
