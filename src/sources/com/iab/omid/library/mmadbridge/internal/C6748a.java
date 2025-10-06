package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6751d;
import com.iab.omid.library.mmadbridge.utils.C6768f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.mmadbridge.internal.a */
/* loaded from: classes3.dex */
public class C6748a implements C6751d.a {

    /* renamed from: f */
    private static C6748a f14318f = new C6748a(new C6751d());

    /* renamed from: a */
    protected C6768f f14319a = new C6768f();

    /* renamed from: b */
    private Date f14320b;

    /* renamed from: c */
    private boolean f14321c;

    /* renamed from: d */
    private C6751d f14322d;

    /* renamed from: e */
    private boolean f14323e;

    private C6748a(C6751d c6751d) {
        this.f14322d = c6751d;
    }

    /* renamed from: a */
    public static C6748a m20070a() {
        return f14318f;
    }

    /* renamed from: c */
    private void m20071c() {
        if (!this.f14321c || this.f14320b == null) {
            return;
        }
        Iterator<C6740a> it = C6750c.m20079c().m20080a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m20145a(m20074b());
        }
    }

    /* renamed from: a */
    public void m20072a(Context context) {
        if (this.f14321c) {
            return;
        }
        this.f14322d.m20088a(context);
        this.f14322d.m20089a(this);
        this.f14322d.m20092e();
        this.f14323e = this.f14322d.m20091c();
        this.f14321c = true;
    }

    @Override // com.iab.omid.library.mmadbridge.internal.C6751d.a
    /* renamed from: a */
    public void mo20073a(boolean z) {
        if (!this.f14323e && z) {
            m20075d();
        }
        this.f14323e = z;
    }

    /* renamed from: b */
    public Date m20074b() {
        Date date = this.f14320b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m20075d() {
        Date m20192a = this.f14319a.m20192a();
        Date date = this.f14320b;
        if (date == null || m20192a.after(date)) {
            this.f14320b = m20192a;
            m20071c();
        }
    }
}
