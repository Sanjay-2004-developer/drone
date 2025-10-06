package com.bykv.p106vk.openvk.preload.p127a.p129b.p132b;

import com.bykv.p106vk.openvk.preload.p127a.C1991l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: UnsafeReflectionAccessor.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.b.c */
/* loaded from: classes.dex */
final class C1966c extends AbstractC1965b {

    /* renamed from: a */
    private static Class f6347a;

    /* renamed from: b */
    private final Object f6348b = m10810b();

    /* renamed from: c */
    private final Field f6349c = m10812c();

    C1966c() {
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.p132b.AbstractC1965b
    /* renamed from: a */
    public final void mo10808a(AccessibleObject accessibleObject) {
        if (m10811b(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e2) {
            throw new C1991l("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e2);
        }
    }

    /* renamed from: b */
    private boolean m10811b(AccessibleObject accessibleObject) {
        if (this.f6348b != null && this.f6349c != null) {
            try {
                f6347a.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f6348b, accessibleObject, Long.valueOf(((Long) f6347a.getMethod("objectFieldOffset", Field.class).invoke(this.f6348b, this.f6349c)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static Object m10810b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f6347a = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Field m10812c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
