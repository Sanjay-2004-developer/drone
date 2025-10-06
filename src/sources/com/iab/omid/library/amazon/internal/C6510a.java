package com.iab.omid.library.amazon.internal;

import android.content.Context;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6513d;
import com.iab.omid.library.amazon.utils.C6530f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.amazon.internal.a */
/* loaded from: classes3.dex */
public class C6510a implements C6513d.a {

    /* renamed from: f */
    private static C6510a f13634f = new C6510a(new C6513d());

    /* renamed from: a */
    protected C6530f f13635a = new C6530f();

    /* renamed from: b */
    private Date f13636b;

    /* renamed from: c */
    private boolean f13637c;

    /* renamed from: d */
    private C6513d f13638d;

    /* renamed from: e */
    private boolean f13639e;

    private C6510a(C6513d c6513d) {
        this.f13638d = c6513d;
    }

    /* renamed from: a */
    public static C6510a m19017a() {
        return f13634f;
    }

    /* renamed from: c */
    private void m19018c() {
        if (!this.f13637c || this.f13636b == null) {
            return;
        }
        Iterator<C6502a> it = C6512c.m19026c().m19027a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19092a(m19021b());
        }
    }

    /* renamed from: a */
    public void m19019a(Context context) {
        if (this.f13637c) {
            return;
        }
        this.f13638d.m19035a(context);
        this.f13638d.m19036a(this);
        this.f13638d.m19039e();
        this.f13639e = this.f13638d.m19038c();
        this.f13637c = true;
    }

    @Override // com.iab.omid.library.amazon.internal.C6513d.a
    /* renamed from: a */
    public void mo19020a(boolean z) {
        if (!this.f13639e && z) {
            m19022d();
        }
        this.f13639e = z;
    }

    /* renamed from: b */
    public Date m19021b() {
        Date date = this.f13636b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m19022d() {
        Date m19139a = this.f13635a.m19139a();
        Date date = this.f13636b;
        if (date == null || m19139a.after(date)) {
            this.f13636b = m19139a;
            m19018c();
        }
    }
}
