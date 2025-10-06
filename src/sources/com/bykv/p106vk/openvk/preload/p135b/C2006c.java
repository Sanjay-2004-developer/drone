package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2008e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Factory.java */
/* renamed from: com.bykv.vk.openvk.preload.b.c */
/* loaded from: classes.dex */
public final class C2006c {
    /* renamed from: a */
    public static <IN> InterfaceC2003b<IN> m10926a(List<C2011h> list, InterfaceC2008e interfaceC2008e, AbstractC2007d abstractC2007d) {
        if (list == null) {
            throw new IllegalArgumentException("interceptors == null !");
        }
        if (interfaceC2008e == null) {
            interfaceC2008e = new InterfaceC2008e.a();
        }
        return new C2012i(Collections.unmodifiableList(new ArrayList(list)), 0, interfaceC2008e, abstractC2007d);
    }
}
