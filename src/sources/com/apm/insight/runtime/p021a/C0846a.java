package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0830s;

/* renamed from: com.apm.insight.runtime.a.a */
/* loaded from: classes.dex */
class C0846a extends AbstractC0848c {
    C0846a(Context context, C0847b c0847b, C0849d c0849d) {
        super(CrashType.ANR, context, c0847b, c0849d);
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    public C0772a mo1953a(C0772a c0772a) {
        C0772a mo1953a = super.mo1953a(c0772a);
        Header m1285a = Header.m1285a(this.f1435b);
        Header.m1287a(m1285a);
        Header.m1290b(m1285a);
        m1285a.m1305c();
        m1285a.m1306d();
        m1285a.m1307e();
        mo1953a.m1322a(m1285a);
        mo1953a.m1329a("process_name", (Object) C0812a.m1632c(this.f1435b));
        C0830s.m1786a(mo1953a, m1285a, this.f1434a);
        return mo1953a;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    protected boolean mo1954a() {
        return true;
    }
}
