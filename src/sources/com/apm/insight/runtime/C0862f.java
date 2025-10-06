package com.apm.insight.runtime;

import com.apm.insight.C0790i;
import com.apm.insight.entity.Header;

/* renamed from: com.apm.insight.runtime.f */
/* loaded from: classes.dex */
public class C0862f {

    /* renamed from: b */
    private static final C0862f f1465b = new C0862f() { // from class: com.apm.insight.runtime.f.1

        /* renamed from: a */
        Header f1467a = null;

        @Override // com.apm.insight.runtime.C0862f
        /* renamed from: b */
        public Object mo2067b(String str) {
            if (this.f1467a == null) {
                this.f1467a = Header.m1289b(C0790i.m1486g());
            }
            return this.f1467a.m1308f().opt(str);
        }
    };

    /* renamed from: a */
    private C0862f f1466a;

    C0862f() {
        this(f1465b);
    }

    C0862f(C0862f c0862f) {
        this.f1466a = c0862f;
    }

    /* renamed from: a */
    public Object mo1932a(String str) {
        C0862f c0862f = this.f1466a;
        if (c0862f != null) {
            return c0862f.mo1932a(str);
        }
        return null;
    }

    /* renamed from: b */
    public Object mo2067b(String str) {
        C0862f c0862f = this.f1466a;
        if (c0862f != null) {
            return c0862f.mo2067b(str);
        }
        return null;
    }
}
