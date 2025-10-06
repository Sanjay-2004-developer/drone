package com.nineoldandroids.util;

/* loaded from: classes4.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    public abstract void setValue(T t, float f2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.nineoldandroids.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Float f2) {
        set2((FloatProperty<T>) obj, f2);
    }

    public FloatProperty(String str) {
        super(Float.class, str);
    }

    /* renamed from: set, reason: avoid collision after fix types in other method */
    public final void set2(T t, Float f2) {
        setValue(t, f2.floatValue());
    }
}
