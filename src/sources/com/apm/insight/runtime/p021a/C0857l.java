package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.C0838b;
import com.apm.insight.p020l.C0830s;

/* renamed from: com.apm.insight.runtime.a.l */
/* loaded from: classes.dex */
class C0857l extends AbstractC0848c {
    C0857l(Context context, C0847b c0847b, C0849d c0849d) {
        super(CrashType.NATIVE, context, c0847b, c0849d);
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    public C0772a mo2011a(int i2, C0772a c0772a) {
        C0772a mo2011a = super.mo2011a(i2, c0772a);
        if (i2 == 0) {
            Header m1285a = Header.m1285a(this.f1435b);
            m1285a.m1305c();
            mo2011a.m1322a(m1285a);
            C0830s.m1786a(mo2011a, m1285a, this.f1434a);
        } else if (i2 == 1) {
            Header m1344i = mo2011a.m1344i();
            m1344i.m1306d();
            m1344i.m1307e();
        } else if (i2 == 2) {
            Header.m1287a(mo2011a.m1344i());
        }
        return mo2011a;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    protected boolean mo1954a() {
        return false;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: b */
    public int mo2013b() {
        return C0838b.m1875a();
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: d */
    protected boolean mo2018d() {
        return false;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: h */
    protected void mo2022h(C0772a c0772a) {
    }
}
