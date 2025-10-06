package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1989j;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1996q;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1942b;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1967c;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;

/* compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.d */
/* loaded from: classes.dex */
public final class C1952d implements InterfaceC2000u {

    /* renamed from: a */
    private final C1967c f6217a;

    public C1952d(C1967c c1967c) {
        this.f6217a = c1967c;
    }

    /* renamed from: a */
    static AbstractC1999t<?> m10736a(C1967c c1967c, C1985f c1985f, C1978a<?> c1978a, InterfaceC1942b interfaceC1942b) {
        AbstractC1999t<?> c1960l;
        Object mo10815a = c1967c.m10814a(C1978a.m10850a((Class) interfaceC1942b.m10720a())).mo10815a();
        if (mo10815a instanceof AbstractC1999t) {
            c1960l = (AbstractC1999t) mo10815a;
        } else if (mo10815a instanceof InterfaceC2000u) {
            c1960l = ((InterfaceC2000u) mo10815a).mo10730a(c1985f, c1978a);
        } else {
            boolean z = mo10815a instanceof InterfaceC1996q;
            if (z || (mo10815a instanceof InterfaceC1989j)) {
                c1960l = new C1960l<>(z ? (InterfaceC1996q) mo10815a : null, mo10815a instanceof InterfaceC1989j ? (InterfaceC1989j) mo10815a : null, c1985f, c1978a);
            } else {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo10815a.getClass().getName() + " as a @JsonAdapter for " + c1978a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
        }
        return (c1960l == null || !interfaceC1942b.m10721b()) ? c1960l : c1960l.m10912a();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
    /* renamed from: a */
    public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
        InterfaceC1942b interfaceC1942b = (InterfaceC1942b) c1978a.f6427b.getAnnotation(InterfaceC1942b.class);
        if (interfaceC1942b == null) {
            return null;
        }
        return (AbstractC1999t<T>) m10736a(this.f6217a, c1985f, c1978a, interfaceC1942b);
    }
}
