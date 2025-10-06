package sg.bigo.ads.controller.p481a;

import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.controller.p481a.p482a.C9141b;

/* renamed from: sg.bigo.ads.controller.a.e */
/* loaded from: classes4.dex */
public final class C9151e implements InterfaceC9081a {

    /* renamed from: a */
    public C9155i f26653a;

    /* renamed from: b */
    public boolean f26654b;

    /* renamed from: c */
    public String f26655c;

    /* renamed from: d */
    InterfaceC9152f f26656d;

    /* renamed from: g */
    private final C9139a f26659g;

    /* renamed from: h */
    private final C9141b f26660h;

    /* renamed from: i */
    private final InterfaceC9053e f26661i;

    /* renamed from: j */
    private final InterfaceC8995e f26662j;

    /* renamed from: k */
    private final String f26663k;

    /* renamed from: l */
    private String f26664l;

    /* renamed from: m */
    private C9155i f26665m;

    /* renamed from: n */
    private final boolean f26666n;

    /* renamed from: o */
    private boolean f26667o;

    /* renamed from: p */
    private final AtomicBoolean f26668p = new AtomicBoolean(false);

    /* renamed from: e */
    public final AtomicBoolean f26657e = new AtomicBoolean(false);

    /* renamed from: f */
    public final Runnable f26658f = new Runnable() { // from class: sg.bigo.ads.controller.a.e.1
        @Override // java.lang.Runnable
        public final void run() {
            C9080a.m30531a(0, 3, "AntiBan", "[bigo url] run timeout task");
            C9151e.this.mo30537b();
        }
    };

    public C9151e(C9139a c9139a, InterfaceC9053e interfaceC9053e, InterfaceC8995e interfaceC8995e, String str) {
        boolean z = false;
        this.f26659g = c9139a;
        this.f26661i = interfaceC9053e;
        this.f26662j = interfaceC8995e;
        this.f26663k = str;
        str.hashCode();
        if (str.equals("/Ad/GetSDKConfig")) {
            this.f26660h = c9139a.f26545g;
            z = true;
        } else {
            this.f26660h = !str.equals("/Ad/ReportUniBaina") ? c9139a.f26547i : c9139a.f26546h;
        }
        this.f26666n = z;
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9081a
    /* renamed from: a */
    public final String mo30536a() {
        InterfaceC9152f interfaceC9152f;
        InterfaceC9152f interfaceC9152f2;
        if (C9132q.m30789a((CharSequence) this.f26664l)) {
            String mo30428x = this.f26661i.mo30428x();
            C9150d m30829a = this.f26660h.m30829a(mo30428x, this.f26662j.mo30000n());
            this.f26667o = this.f26659g.f26542a;
            this.f26654b = this.f26659g.f26543e;
            this.f26655c = this.f26659g.f26544f;
            this.f26653a = m30829a.f26650a;
            this.f26665m = this.f26660h.f26557a;
            String m30867a = this.f26653a.m30867a();
            String str = this.f26663k;
            C9135t.m30806a();
            this.f26664l = DtbConstants.HTTPS + m30867a + str;
            if (m30829a.f26652c && (interfaceC9152f2 = this.f26656d) != null) {
                interfaceC9152f2.mo30859a(this.f26663k);
            }
            if (m30829a.f26651b && (interfaceC9152f = this.f26656d) != null) {
                interfaceC9152f.mo30860a(mo30428x, this.f26666n);
            }
        }
        return this.f26664l;
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9081a
    /* renamed from: b */
    public final void mo30537b() {
        InterfaceC9152f interfaceC9152f;
        boolean z = false;
        if (!this.f26668p.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "AntiBan", "[bigo url] mark fail do nth, it has marked.");
            return;
        }
        C9060c.m30441a(this.f26658f);
        String mo30539d = mo30539d();
        C9080a.m30531a(0, 3, "AntiBan", "[bigo url] mark fail, url is " + this.f26664l);
        C9141b c9141b = this.f26660h;
        if (c9141b.f26558b != null && (z = TextUtils.equals(mo30539d, c9141b.f26558b.m30867a()))) {
            c9141b.f26559c++;
        }
        if (z && (interfaceC9152f = this.f26656d) != null) {
            interfaceC9152f.mo30859a(this.f26663k);
        }
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9081a
    /* renamed from: c */
    public final void mo30538c() {
        InterfaceC9152f interfaceC9152f;
        boolean z = false;
        if (!this.f26668p.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "AntiBan", "[bigo url] mark success do nth, it has marked.");
            return;
        }
        C9060c.m30441a(this.f26658f);
        String mo30539d = mo30539d();
        C9080a.m30531a(0, 3, "AntiBan", "[bigo url] mark success, url is " + this.f26664l);
        C9141b c9141b = this.f26660h;
        if (c9141b.f26558b != null) {
            boolean z2 = TextUtils.equals(mo30539d, c9141b.f26558b.m30867a()) && c9141b.f26559c > 0;
            if (z2) {
                c9141b.f26559c = 0;
            }
            z = z2;
        }
        if (z && (interfaceC9152f = this.f26656d) != null) {
            interfaceC9152f.mo30859a(this.f26663k);
        }
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9081a
    /* renamed from: d */
    public final String mo30539d() {
        C9155i c9155i = this.f26653a;
        return c9155i != null ? c9155i.m30867a() : "";
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9081a
    /* renamed from: e */
    public final String mo30540e() {
        C9155i c9155i = this.f26665m;
        return c9155i != null ? c9155i.m30867a() : "";
    }
}
