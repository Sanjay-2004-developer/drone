package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import com.apm.insight.p020l.C0830s;

/* renamed from: com.apm.insight.runtime.a.i */
/* loaded from: classes.dex */
public class C0854i extends AbstractC0848c {
    C0854i(Context context, C0847b c0847b, C0849d c0849d) {
        super(CrashType.ENSURE, context, c0847b, c0849d);
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    public C0772a mo1953a(C0772a c0772a) {
        C0772a mo1953a = super.mo1953a(c0772a);
        m2021g(mo1953a);
        C0830s.m1786a(mo1953a, (Header) null, this.f1434a);
        return mo1953a;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: a */
    protected boolean mo1954a() {
        return false;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: c */
    protected boolean mo2016c() {
        return false;
    }

    @Override // com.apm.insight.runtime.p021a.AbstractC0848c
    /* renamed from: d */
    protected boolean mo2018d() {
        return false;
    }
}
