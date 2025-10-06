package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6659d;
import com.iab.omid.library.bytedance2.utils.C6676f;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.bytedance2.internal.a */
/* loaded from: classes3.dex */
public class C6656a implements C6659d.a {

    /* renamed from: f */
    private static C6656a f14067f = new C6656a(new C6659d());

    /* renamed from: a */
    protected C6676f f14068a = new C6676f();

    /* renamed from: b */
    private Date f14069b;

    /* renamed from: c */
    private boolean f14070c;

    /* renamed from: d */
    private C6659d f14071d;

    /* renamed from: e */
    private boolean f14072e;

    private C6656a(C6659d c6659d) {
        this.f14071d = c6659d;
    }

    /* renamed from: a */
    public static C6656a m19600a() {
        return f14067f;
    }

    /* renamed from: c */
    private void m19601c() {
        if (!this.f14070c || this.f14069b == null) {
            return;
        }
        Iterator<C6648a> it = C6658c.m19609c().m19610a().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m19675a(m19604b());
        }
    }

    /* renamed from: a */
    public void m19602a(Context context) {
        if (this.f14070c) {
            return;
        }
        this.f14071d.m19618a(context);
        this.f14071d.m19619a(this);
        this.f14071d.m19622e();
        this.f14072e = this.f14071d.m19621c();
        this.f14070c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.C6659d.a
    /* renamed from: a */
    public void mo19603a(boolean z) {
        if (!this.f14072e && z) {
            m19605d();
        }
        this.f14072e = z;
    }

    /* renamed from: b */
    public Date m19604b() {
        Date date = this.f14069b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    /* renamed from: d */
    public void m19605d() {
        Date m19722a = this.f14068a.m19722a();
        Date date = this.f14069b;
        if (date == null || m19722a.after(date)) {
            this.f14069b = m19722a;
            m19601c();
        }
    }
}
