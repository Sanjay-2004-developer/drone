package com.bytedance.sdk.component.p173b.p174a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: FormBody.java */
/* renamed from: com.bytedance.sdk.component.b.a.e */
/* loaded from: classes2.dex */
public final class C2334e extends C2343n {

    /* renamed from: a */
    List<String> f7955a;

    /* renamed from: b */
    List<String> f7956b;

    C2334e(List<String> list, List<String> list2) {
        this.f7955a = list;
        this.f7956b = list2;
    }

    /* compiled from: FormBody.java */
    /* renamed from: com.bytedance.sdk.component.b.a.e$a */
    public static final class a {

        /* renamed from: a */
        private final List<String> f7957a = new ArrayList();

        /* renamed from: b */
        private final List<String> f7958b = new ArrayList();

        /* renamed from: a */
        public a m12387a(String str, String str2) {
            this.f7957a.add(str);
            this.f7958b.add(str2);
            return this;
        }

        /* renamed from: a */
        public C2334e m12388a() {
            return new C2334e(this.f7957a, this.f7958b);
        }
    }
}
