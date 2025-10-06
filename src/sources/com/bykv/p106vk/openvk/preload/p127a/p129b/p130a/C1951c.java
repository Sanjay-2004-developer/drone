package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1969e;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1974j;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.p131a.C1949a;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: DateTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.c */
/* loaded from: classes.dex */
public final class C1951c extends AbstractC1999t<Date> {

    /* renamed from: a */
    public static final InterfaceC2000u f6215a = new InterfaceC2000u() { // from class: com.bykv.vk.openvk.preload.a.b.a.c.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
        /* renamed from: a */
        public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
            if (c1978a.f6427b == Date.class) {
                return new C1951c();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final List<DateFormat> f6216b;

    public C1951c() {
        ArrayList arrayList = new ArrayList();
        this.f6216b = arrayList;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C1969e.m10829b()) {
            arrayList.add(C1974j.m10842a(2, 2));
        }
    }

    /* renamed from: a */
    private synchronized Date m10735a(String str) {
        Iterator<DateFormat> it = this.f6216b.iterator();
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

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo10717a(C1982c c1982c, Date date) throws IOException {
        if (date == null) {
            c1982c.mo10769e();
        } else {
            c1982c.mo10766b(this.f6216b.get(0).format(date));
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final /* synthetic */ Date mo10716a(C1980a c1980a) throws IOException {
        if (c1980a.mo10746f() == EnumC1981b.NULL) {
            c1980a.mo10751k();
            return null;
        }
        return m10735a(c1980a.mo10749i());
    }
}
