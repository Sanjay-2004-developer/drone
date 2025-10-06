package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.C2011h;
import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: SubBranchInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.l */
/* loaded from: classes.dex */
public abstract class AbstractC2015l<IN, OUT> extends AbstractC2007d<IN, OUT> {

    /* renamed from: g */
    Map<String, a> f6553g;

    AbstractC2015l() {
    }

    /* renamed from: a */
    static boolean m10939a(List<C2011h> list) {
        return !list.isEmpty() && list.get(list.size() - 1).f6541a == C2009f.class;
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    protected final void mo10928a(Object... objArr) {
        Object obj;
        super.mo10928a(objArr);
        if (objArr == null || objArr.length != 1 || (obj = objArr[0]) == null) {
            throw new IllegalStateException("args error");
        }
        try {
            this.f6553g = (Map) obj;
        } catch (ClassCastException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* compiled from: SubBranchInterceptor.java */
    /* renamed from: com.bykv.vk.openvk.preload.b.l$b */
    public static final class b {

        /* renamed from: a */
        private Map<String, a> f6555a = new HashMap();

        /* renamed from: b */
        private AbstractC2004a f6556b;

        /* renamed from: a */
        public final a m10943a(String str) {
            if (this.f6555a.containsKey(str)) {
                throw new IllegalArgumentException("duplicated branch name");
            }
            a aVar = new a();
            this.f6555a.put(str, aVar);
            return aVar;
        }

        /* renamed from: a */
        public final C2011h m10942a(Class<? extends AbstractC2015l> cls) {
            C2011h.a m10931a = new C2011h.a().m10931a(cls);
            m10931a.f6546c = new Object[]{this.f6555a};
            m10931a.f6545b = this.f6556b;
            return m10931a.m10932a();
        }
    }

    /* compiled from: SubBranchInterceptor.java */
    /* renamed from: com.bykv.vk.openvk.preload.b.l$a */
    public static final class a {

        /* renamed from: a */
        List<C2011h> f6554a = new ArrayList();

        /* renamed from: a */
        public final a m10940a(C2011h c2011h) {
            this.f6554a.add(c2011h);
            return this;
        }

        /* renamed from: a */
        public final a m10941a(List<C2011h> list) {
            this.f6554a.addAll(list);
            return this;
        }
    }
}
