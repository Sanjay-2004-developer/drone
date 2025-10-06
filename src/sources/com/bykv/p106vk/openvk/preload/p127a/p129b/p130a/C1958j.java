package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: SqlDateTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.j */
/* loaded from: classes.dex */
public final class C1958j extends AbstractC1999t<Date> {

    /* renamed from: a */
    public static final InterfaceC2000u f6255a = new InterfaceC2000u() { // from class: com.bykv.vk.openvk.preload.a.b.a.j.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
        /* renamed from: a */
        public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
            if (c1978a.f6427b == Date.class) {
                return new C1958j();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f6256b = new SimpleDateFormat("MMM d, yyyy");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Date mo10716a(C1980a c1980a) throws IOException {
        if (c1980a.mo10746f() == EnumC1981b.NULL) {
            c1980a.mo10751k();
            return null;
        }
        try {
            return new Date(this.f6256b.parse(c1980a.mo10749i()).getTime());
        } catch (ParseException e2) {
            throw new C1997r(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo10717a(C1982c c1982c, Date date) throws IOException {
        c1982c.mo10766b(date == null ? null : this.f6256b.format((java.util.Date) date));
    }
}
