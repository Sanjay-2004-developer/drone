package com.bykv.vk.openvk.component.video.a.b;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: Urls.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<String> f1605a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private static final Set<String> f1606b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<a> f1607c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1608d;

    /* renamed from: e, reason: collision with root package name */
    private int f1609e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f1610f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1611g;

    l(List<String> list) {
        int i2;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.f1608d = size;
        this.f1607c = new ArrayList<>(size);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            a aVar = new a(str);
            if (f1605a.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(aVar);
            } else if (f1606b.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(aVar);
            } else {
                this.f1607c.add(aVar);
            }
        }
        if (arrayList != null) {
            this.f1607c.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.f1607c.addAll(arrayList2);
        }
        Integer num = e.f1522i;
        if (num == null || num.intValue() <= 0) {
            i2 = this.f1608d >= 2 ? 1 : 2;
        } else {
            i2 = num.intValue();
        }
        this.f1611g = i2;
    }

    l(String str) {
        ArrayList<a> arrayList = new ArrayList<>(1);
        this.f1607c = arrayList;
        arrayList.add(new a(str));
        this.f1608d = 1;
        this.f1611g = 1;
    }

    boolean a() {
        return this.f1610f < this.f1611g;
    }

    a b() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f1609e + 1;
        if (i2 >= this.f1608d - 1) {
            this.f1609e = -1;
            this.f1610f++;
        } else {
            this.f1609e = i2;
        }
        a aVar = this.f1607c.get(i2);
        aVar.f1613b = (this.f1610f * this.f1608d) + this.f1609e;
        return aVar;
    }

    /* compiled from: Urls.java */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        final String f1612a;

        /* renamed from: b, reason: collision with root package name */
        int f1613b;

        a(String str) {
            this.f1612a = str;
        }

        void a() {
            l.f1605a.add(this.f1612a);
        }

        void b() {
            l.f1606b.add(this.f1612a);
        }

        public String toString() {
            return this.f1612a;
        }
    }
}
