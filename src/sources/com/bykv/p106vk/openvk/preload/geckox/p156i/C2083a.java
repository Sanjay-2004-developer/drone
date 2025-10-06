package com.bykv.p106vk.openvk.preload.geckox.p156i;

import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.p144d.C2052b;
import com.bykv.p106vk.openvk.preload.geckox.p151e.AbstractC2070a;
import com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d;
import com.bykv.p106vk.openvk.preload.p135b.InterfaceC2003b;
import com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a;

/* compiled from: GeckoPipeline.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.i.a */
/* loaded from: classes.dex */
public final class C2083a {
    /* renamed from: a */
    public static AbstractC2004a m11025a(final AbstractC2070a abstractC2070a) {
        if (abstractC2070a == null) {
            return null;
        }
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.i.a.3
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                interfaceC2003b.mo10918b(C2052b.class);
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                interfaceC2003b.mo10916a(C2052b.class);
            }
        };
    }

    /* renamed from: a */
    public static AbstractC2004a m11026a(final AbstractC2070a abstractC2070a, final C2031b c2031b) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.i.a.4
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                if (AbstractC2070a.this != null) {
                    interfaceC2003b.mo10916a(C2052b.class);
                }
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* renamed from: b */
    public static AbstractC2004a m11027b(final AbstractC2070a abstractC2070a, final C2031b c2031b) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.i.a.5
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                if (AbstractC2070a.this != null) {
                    interfaceC2003b.mo10916a(C2052b.class);
                }
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                if (AbstractC2070a.this != null) {
                    interfaceC2003b.mo10918b(C2052b.class);
                }
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                if (AbstractC2070a.this != null) {
                    interfaceC2003b.mo10916a(C2052b.class);
                }
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                try {
                    c2031b.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* renamed from: a */
    public static AbstractC2004a m11024a(final C2031b c2031b) {
        return new AbstractC2004a() { // from class: com.bykv.vk.openvk.preload.geckox.i.a.7
            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10920a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10920a(interfaceC2003b, abstractC2007d, th);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10922b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d, Throwable th) {
                super.mo10922b(interfaceC2003b, abstractC2007d, th);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onChainException", th.toString());
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: a */
            public final <T> void mo10919a(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10919a(interfaceC2003b, abstractC2007d);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onStart", "");
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p135b.p137b.AbstractC2004a
            /* renamed from: b */
            public final <T> void mo10921b(InterfaceC2003b<T> interfaceC2003b, AbstractC2007d abstractC2007d) {
                super.mo10921b(interfaceC2003b, abstractC2007d);
                try {
                    C2031b.this.f6614r.put(abstractC2007d.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }
        };
    }
}
