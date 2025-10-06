package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: SubBranchInterceptor.java */
/* loaded from: classes.dex */
public abstract class l<IN, OUT> extends d<IN, OUT> {

    /* renamed from: g, reason: collision with root package name */
    Map<String, a> f2050g;

    l() {
    }

    static boolean a(List<h> list) {
        return !list.isEmpty() && list.get(list.size() - 1).f2038a == f.class;
    }

    @Override // com.bykv.vk.openvk.preload.b.d
    protected final void a(Object... objArr) {
        Object obj;
        super.a(objArr);
        if (objArr == null || objArr.length != 1 || (obj = objArr[0]) == null) {
            throw new IllegalStateException("args error");
        }
        try {
            this.f2050g = (Map) obj;
        } catch (ClassCastException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* compiled from: SubBranchInterceptor.java */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Map<String, a> f2052a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.b.b.a f2053b;

        public final a a(String str) {
            if (this.f2052a.containsKey(str)) {
                throw new IllegalArgumentException("duplicated branch name");
            }
            a aVar = new a();
            this.f2052a.put(str, aVar);
            return aVar;
        }

        public final h a(Class<? extends l> cls) {
            h.a a2 = new h.a().a(cls);
            a2.f2043c = new Object[]{this.f2052a};
            a2.f2042b = this.f2053b;
            return a2.a();
        }
    }

    /* compiled from: SubBranchInterceptor.java */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        List<h> f2051a = new ArrayList();

        public final a a(h hVar) {
            this.f2051a.add(hVar);
            return this;
        }

        public final a a(List<h> list) {
            this.f2051a.addAll(list);
            return this;
        }
    }
}
