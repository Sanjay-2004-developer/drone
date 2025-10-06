package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1969e;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1974j;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.p131a.C1949a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: DefaultDateTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.a */
/* loaded from: classes.dex */
public final class C1940a extends AbstractC1999t<Date> {

    /* renamed from: a */
    private final Class<? extends Date> f6206a;

    /* renamed from: b */
    private final List<DateFormat> f6207b;

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final /* synthetic */ void mo10717a(C1982c c1982c, Date date) throws IOException {
        Date date2 = date;
        if (date2 == null) {
            c1982c.mo10769e();
            return;
        }
        synchronized (this.f6207b) {
            c1982c.mo10766b(this.f6207b.get(0).format(date2));
        }
    }

    public C1940a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f6207b = arrayList;
        this.f6206a = m10714a(cls);
        arrayList.add(new SimpleDateFormat(str, Locale.US));
        if (Locale.getDefault().equals(Locale.US)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public C1940a(Class<? extends Date> cls, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        this.f6207b = arrayList;
        this.f6206a = m10714a(cls);
        arrayList.add(DateFormat.getDateTimeInstance(i2, i3, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            arrayList.add(DateFormat.getDateTimeInstance(i2, i3));
        }
        if (C1969e.m10829b()) {
            arrayList.add(C1974j.m10842a(i2, i3));
        }
    }

    /* renamed from: a */
    private static Class<? extends Date> m10714a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* renamed from: a */
    private Date m10715a(String str) {
        synchronized (this.f6207b) {
            Iterator<DateFormat> it = this.f6207b.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return C1949a.m10733a(str, new ParsePosition(0));
            } catch (ParseException e2) {
                throw new C1997r(str, e2);
            }
        }
    }

    public final String toString() {
        DateFormat dateFormat = this.f6207b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final /* synthetic */ Date mo10716a(C1980a c1980a) throws IOException {
        if (c1980a.mo10746f() == EnumC1981b.NULL) {
            c1980a.mo10751k();
            return null;
        }
        Date m10715a = m10715a(c1980a.mo10749i());
        Class<? extends Date> cls = this.f6206a;
        if (cls == Date.class) {
            return m10715a;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(m10715a.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(m10715a.getTime());
        }
        throw new AssertionError();
    }
}
