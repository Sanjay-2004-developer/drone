package com.mbridge.msdk.foundation.same.p340b;

import java.util.ArrayList;
import java.util.List;

/* compiled from: DirectoryContext.java */
/* renamed from: com.mbridge.msdk.foundation.same.b.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7611b {

    /* renamed from: a */
    protected C7610a f20526a;

    /* renamed from: b */
    protected abstract List<C7610a> mo25682b();

    public AbstractC7611b(String str) {
        C7610a c7610a = new C7610a();
        c7610a.m25675a(str);
        c7610a.m25673a(EnumC7612c.AD_ROOT);
        List<C7610a> mo25682b = mo25682b();
        if (mo25682b != null && mo25682b.size() > 0) {
            c7610a.m25676a(mo25682b);
        }
        this.f20526a = c7610a;
    }

    /* renamed from: a */
    public final C7610a m25680a() {
        return this.f20526a;
    }

    /* renamed from: a */
    protected final C7610a m25681a(ArrayList<C7610a> arrayList, EnumC7612c enumC7612c, String str) {
        C7610a c7610a = new C7610a();
        c7610a.m25673a(enumC7612c);
        c7610a.m25675a(str);
        arrayList.add(c7610a);
        return c7610a;
    }
}
