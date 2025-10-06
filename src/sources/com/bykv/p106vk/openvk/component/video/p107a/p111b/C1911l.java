package com.bykv.p106vk.openvk.component.video.p107a.p111b;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: Urls.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.l */
/* loaded from: classes.dex */
public class C1911l {

    /* renamed from: a */
    private static final Set<String> f6048a = new HashSet();

    /* renamed from: b */
    private static final Set<String> f6049b = new HashSet();

    /* renamed from: c */
    private final ArrayList<a> f6050c;

    /* renamed from: d */
    private final int f6051d;

    /* renamed from: e */
    private int f6052e = -1;

    /* renamed from: f */
    private int f6053f;

    /* renamed from: g */
    private final int f6054g;

    C1911l(List<String> list) {
        int i2;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.f6051d = size;
        this.f6050c = new ArrayList<>(size);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            a aVar = new a(str);
            if (f6048a.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(aVar);
            } else if (f6049b.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(aVar);
            } else {
                this.f6050c.add(aVar);
            }
        }
        if (arrayList != null) {
            this.f6050c.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.f6050c.addAll(arrayList2);
        }
        Integer num = C1897e.f5965i;
        if (num == null || num.intValue() <= 0) {
            i2 = this.f6051d >= 2 ? 1 : 2;
        } else {
            i2 = num.intValue();
        }
        this.f6054g = i2;
    }

    C1911l(String str) {
        ArrayList<a> arrayList = new ArrayList<>(1);
        this.f6050c = arrayList;
        arrayList.add(new a(str));
        this.f6051d = 1;
        this.f6054g = 1;
    }

    /* renamed from: a */
    boolean m10347a() {
        return this.f6053f < this.f6054g;
    }

    /* renamed from: b */
    a m10348b() {
        if (!m10347a()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f6052e + 1;
        if (i2 >= this.f6051d - 1) {
            this.f6052e = -1;
            this.f6053f++;
        } else {
            this.f6052e = i2;
        }
        a aVar = this.f6050c.get(i2);
        aVar.f6056b = (this.f6053f * this.f6051d) + this.f6052e;
        return aVar;
    }

    /* compiled from: Urls.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.b.l$a */
    public class a {

        /* renamed from: a */
        final String f6055a;

        /* renamed from: b */
        int f6056b;

        a(String str) {
            this.f6055a = str;
        }

        /* renamed from: a */
        void m10349a() {
            C1911l.f6048a.add(this.f6055a);
        }

        /* renamed from: b */
        void m10350b() {
            C1911l.f6049b.add(this.f6055a);
        }

        public String toString() {
            return this.f6055a;
        }
    }
}
