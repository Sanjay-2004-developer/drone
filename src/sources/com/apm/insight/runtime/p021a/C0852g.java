package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;

@Deprecated
/* renamed from: com.apm.insight.runtime.a.g */
/* loaded from: classes.dex */
class C0852g extends AbstractC0848c {
    C0852g(Context context, C0847b c0847b, C0849d c0849d) {
        super(CrashType.CUSTOM_JAVA, context, c0847b, c0849d);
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
        return mo1953a;
    }
}
