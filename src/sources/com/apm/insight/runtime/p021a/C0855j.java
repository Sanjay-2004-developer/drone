package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import com.apm.insight.p020l.C0830s;

/* renamed from: com.apm.insight.runtime.a.j */
/* loaded from: classes.dex */
class C0855j extends AbstractC0848c {
    C0855j(Context context, C0847b c0847b, C0849d c0849d) {
        super(CrashType.JAVA, context, c0847b, c0849d);
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    public C0772a mo2011a(int i2, C0772a c0772a) {
        C0772a mo2011a = super.mo2011a(i2, c0772a);
        if (i2 == 0) {
            mo2011a.m1329a("app_count", (Object) 1);
            mo2011a.m1329a("magic_tag", "ss_app_log");
            m2021g(mo2011a);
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
        } else if (i2 == 5) {
            Header.m1290b(mo2011a.m1344i());
        }
        return mo2011a;
    }
}
