package com.bytedance.sdk.component.b.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: FormBody.java */
/* loaded from: classes2.dex */
public final class e extends n {

    /* renamed from: a, reason: collision with root package name */
    List<String> f3313a;

    /* renamed from: b, reason: collision with root package name */
    List<String> f3314b;

    e(List<String> list, List<String> list2) {
        this.f3313a = list;
        this.f3314b = list2;
    }

    /* compiled from: FormBody.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f3315a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List<String> f3316b = new ArrayList();

        public a a(String str, String str2) {
            this.f3315a.add(str);
            this.f3316b.add(str2);
            return this;
        }

        public e a() {
            return new e(this.f3315a, this.f3316b);
        }
    }
}
