package com.bykv.p106vk.openvk.preload.p135b;

/* compiled from: InterceptorFactory.java */
/* renamed from: com.bykv.vk.openvk.preload.b.e */
/* loaded from: classes.dex */
public interface InterfaceC2008e {
    /* renamed from: a */
    <T> T mo10930a(Class<T> cls);

    /* compiled from: InterceptorFactory.java */
    /* renamed from: com.bykv.vk.openvk.preload.b.e$a */
    public static class a implements InterfaceC2008e {
        @Override // com.bykv.p106vk.openvk.preload.p135b.InterfaceC2008e
        /* renamed from: a */
        public final <T> T mo10930a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }
}
