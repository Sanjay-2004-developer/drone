package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* loaded from: classes.dex */
class k extends c {
    k(Context context, b bVar, d dVar) {
        super(CrashType.LAUNCH, context, bVar, dVar);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(int i2, com.apm.insight.entity.a aVar) {
        com.apm.insight.entity.a a2 = super.a(i2, aVar);
        if (i2 == 0) {
            Header a3 = Header.a(this.f1263b);
            a3.c();
            a2.a(a3);
            s.a(a2, a3, this.f1262a);
        } else if (i2 == 1) {
            Header i3 = a2.i();
            i3.d();
            i3.e();
        } else if (i2 == 2) {
            Header.a(a2.i());
            try {
                a2.i().f().put("launch_did", com.apm.insight.i.a.a(this.f1263b));
            } catch (Throwable unused) {
            }
        } else if (i2 == 5) {
            Header.b(a2.i());
        }
        return a2;
    }
}
