package sg.bigo.ads.common.p468i;

import java.lang.reflect.Constructor;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.i.a */
/* loaded from: classes4.dex */
public final class C9076a {
    /* renamed from: a */
    public static <T> T m30513a(String str, Class<T> cls) {
        try {
            Constructor declaredConstructor = Class.forName(str).asSubclass(cls).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return (T) declaredConstructor.newInstance(new Object[0]);
        } catch (Exception unused) {
            C9080a.m30531a(0, 5, "ReflectionHelper", "Cannot find class: ".concat(String.valueOf(str)));
            return null;
        }
    }
}
